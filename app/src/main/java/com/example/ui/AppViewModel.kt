package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AppViewModel(application: Application) : AndroidViewModel(application) {

    // --- Core UI State ---
    private val _language = MutableStateFlow(Language.RU)
    val language: StateFlow<Language> = _language.asStateFlow()

    private val _currentSection = MutableStateFlow(Section.HOME)
    val currentSection: StateFlow<Section> = _currentSection.asStateFlow()

    // --- Sub-Route Navigation States ---
    private val _selectedOrgId = MutableStateFlow<Int?>(null)
    val selectedOrgId: StateFlow<Int?> = _selectedOrgId.asStateFlow()

    private val _selectedMasterId = MutableStateFlow<Int?>(null)
    val selectedMasterId: StateFlow<Int?> = _selectedMasterId.asStateFlow()

    private val _selectedNewsId = MutableStateFlow<Int?>(null)
    val selectedNewsId: StateFlow<Int?> = _selectedNewsId.asStateFlow()

    private val _selectedAdId = MutableStateFlow<Int?>(null)
    val selectedAdId: StateFlow<Int?> = _selectedAdId.asStateFlow()

    private val _chattingMasterId = MutableStateFlow<Int?>(null)
    val chattingMasterId: StateFlow<Int?> = _chattingMasterId.asStateFlow()

    // --- Lists Data State ---
    private val _news = MutableStateFlow(MockData.initialNews)
    val news: StateFlow<List<NewsItem>> = _news.asStateFlow()

    private val _events = MutableStateFlow(MockData.initialEvents)
    val events: StateFlow<List<EventItem>> = _events.asStateFlow()

    private val _organizations = MutableStateFlow(MockData.initialOrganizations)
    val organizations: StateFlow<List<Organization>> = _organizations.asStateFlow()

    private val _masters = MutableStateFlow(MockData.initialMasters)
    val masters: StateFlow<List<Master>> = _masters.asStateFlow()

    private val _classifieds = MutableStateFlow(MockData.initialClassifieds)
    val classifieds: StateFlow<List<ClassifiedAd>> = _classifieds.asStateFlow()

    private val _deliveryStores = MutableStateFlow(MockData.initialDeliveryStores)
    val deliveryStores: StateFlow<List<DeliveryStore>> = _deliveryStores.asStateFlow()

    private val _chatRooms = MutableStateFlow(MockData.initialChatRooms)
    val chatRooms: StateFlow<List<ChatRoom>> = _chatRooms.asStateFlow()

    private val _chatMessages = MutableStateFlow(MockData.initialChatMessages)
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _issues = MutableStateFlow(MockData.initialIssues)
    val issues: StateFlow<List<CityIssue>> = _issues.asStateFlow()

    private val _promos = MutableStateFlow(MockData.initialPromos)
    val promos: StateFlow<List<BusinessPromo>> = _promos.asStateFlow()

    // --- User Portfolio State ---
    private val _userProfile = MutableStateFlow(UserCabinetProfile())
    val userProfile: StateFlow<UserCabinetProfile> = _userProfile.asStateFlow()

    // --- Active Delivery Order State ---
    private val _activeOrder = MutableStateFlow<DeliveryOrder?>(null)
    val activeOrder: StateFlow<DeliveryOrder?> = _activeOrder.asStateFlow()

    // --- Delivery Cart State ---
    private val _cart = MutableStateFlow<Map<DeliveryDish, Int>>(emptyMap())
    val cart: StateFlow<Map<DeliveryDish, Int>> = _cart.asStateFlow()

    // --- AI Assistant State ---
    private val _aiMessages = MutableStateFlow<List<ChatMessage>>(listOf(
        ChatMessage(
            id = 0,
            senderName = "Bekabad AI",
            senderAvatar = "🤖",
            text = "Привет! Я ИИ-гид по городу Бекабад. Спросите меня об истории города, реке Сырдарья, Фархадской плотине или о том, где погулять.\n\nSalom! Men Bekobod bo'yicha sun'iy intellekt yo'l ko'rsatuvchisiman. Savollaringizga javob berishga tayyorman.",
            time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date()),
            isMe = false
        )
    ))
    val aiMessages: StateFlow<List<ChatMessage>> = _aiMessages.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    // Client for REST calls
    private val httpClient = OkHttpClient()

    // --- State Toggles ---
    fun toggleLanguage() {
        _language.update { if (it == Language.RU) Language.UZ else Language.RU }
    }

    fun setSection(section: Section) {
        _currentSection.value = section
        _selectedOrgId.value = null
        _selectedMasterId.value = null
        _selectedNewsId.value = null
        _selectedAdId.value = null
        _chattingMasterId.value = null
    }

    fun selectOrganization(id: Int?) {
        _selectedOrgId.value = id
    }

    fun selectMaster(id: Int?) {
        _selectedMasterId.value = id
    }

    fun selectNews(id: Int?) {
        _selectedNewsId.value = id
    }

    fun selectAd(id: Int?) {
        _selectedAdId.value = id
    }

    fun chatWithMaster(masterId: Int?) {
        _chattingMasterId.value = masterId
    }

    // --- Action Handlers ---

    // 1. Directory Search / Review Insertion
    fun addOrgReview(orgId: Int, rating: Int, text: String, isAnonymous: Boolean) {
        val today = SimpleDateFormat("dd. My.yyyy", Locale.getDefault()).format(Date())
        val name = if (isAnonymous) "Анонимный житель" else _userProfile.value.name
        val newReview = Review(
            id = (System.currentTimeMillis() % 100000).toInt(),
            authorName = name,
            rating = rating,
            text = text,
            date = today,
            isAnonymous = isAnonymous
        )
        _organizations.update { list ->
            list.map { org ->
                if (org.id == orgId) {
                    val updatedReviews = org.reviews + newReview
                    val newRating = updatedReviews.map { it.rating }.average().toFloat()
                    org.copy(reviews = updatedReviews, rating = newRating)
                } else org
            }
        }
        logActivity("Написал отзыв для организации ID $orgId")
    }

    // 2. Masters Interaction
    fun addMasterReview(masterId: Int, rating: Int, text: String) {
        val today = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        val newReview = Review(
            id = (System.currentTimeMillis() % 100000).toInt(),
            authorName = _userProfile.value.name,
            rating = rating,
            text = text,
            date = today
        )
        _masters.update { list ->
            list.map { master ->
                if (master.id == masterId) {
                    val updatedReviews = master.reviews + newReview
                    val newRating = updatedReviews.map { it.rating }.average().toFloat()
                    master.copy(reviews = updatedReviews, rating = newRating)
                } else master
            }
        }
        logActivity("Написал отзыв мастеру ID $masterId")
    }

    // 3. Classified Ads (Avito Style)
    fun addClassifiedAd(title: String, description: String, category: String, price: String) {
        val today = SimpleDateFormat("dd. My.yyyy", Locale.getDefault()).format(Date())
        val newAd = ClassifiedAd(
            id = _classifieds.value.size + 1,
            titleRu = title,
            titleUz = title,
            descriptionRu = description,
            descriptionUz = description,
            category = category,
            priceRu = "$price сум",
            priceUz = "$price so'm",
            phone = _userProfile.value.phone,
            imageUrl = "https://images.unsplash.com/photo-1512428559087-560fa5ceab42?w=500", // Generic classified
            date = today,
            authorName = _userProfile.value.name
        )
        _classifieds.update { listOf(newAd) + it }
        logActivity("Опубликовал объявление: $title")
    }

    fun raiseAd(id: Int) {
        _classifieds.update { list ->
            list.map { ad -> if (ad.id == id) ad.copy(isRaised = true) else ad }
        }
        logActivity("Поднял объявление ID $id в каталоге")
    }

    fun deleteAd(id: Int) {
        _classifieds.update { list -> list.filter { it.id != id } }
        logActivity("Удалил объявление ID $id")
    }

    // Favorites Toggle
    fun toggleFavorite(id: Int) {
        _userProfile.update { prof ->
            val favs = prof.favoritesList.toMutableSet()
            if (favs.contains(id)) favs.remove(id) else favs.add(id)
            prof.copy(favoritesList = favs)
        }
    }

    // 4. Delivery Operations
    fun addToCart(dish: DeliveryDish) {
        _cart.update { current ->
            val count = current[dish] ?: 0
            current + (dish to (count + 1))
        }
    }

    fun removeFromCart(dish: DeliveryDish) {
        _cart.update { current ->
            val count = current[dish] ?: 1
            if (count > 1) {
                current + (dish to (count - 1))
            } else {
                current - dish
            }
        }
    }

    fun clearCart() {
        _cart.value = emptyMap()
    }

    fun placeOrder(storeName: String) {
        val currentCart = _cart.value
        if (currentCart.isEmpty()) return

        val sum = currentCart.map { it.key.price * it.value }.sum()
        val orderId = "BEK-" + (1000 + (Math.random() * 9000).toInt())
        val order = DeliveryOrder(
            id = orderId,
            storeName = storeName,
            items = currentCart,
            totalSum = sum,
            status = OrderStatus.SUBMITTED,
            timestamp = System.currentTimeMillis()
        )
        
        _activeOrder.value = order
        clearCart()
        logActivity("Оформил доставку из $storeName на сумму $sum UZS")

        // Progress Simulation Loop
        viewModelScope.launch {
            delay(5000)
            _activeOrder.update { it?.copy(status = OrderStatus.PREPARING, courierLat = 40.2195, courierLng = 69.2635) }
            
            delay(6000)
            _activeOrder.update { it?.copy(status = OrderStatus.SHIPPED, courierLat = 40.2215, courierLng = 69.2612) }
            
            delay(6000)
            _activeOrder.update { it?.copy(status = OrderStatus.DELIVERED, courierLat = 40.2223, courierLng = 69.2644) }
        }
    }

    // 5. General & Private Messenger Chats
    fun sendChatMessage(roomId: String, text: String) {
        val timeNow = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val newMessage = ChatMessage(
            id = _chatMessages.value.size + 1,
            senderName = _userProfile.value.name,
            senderAvatar = "👤",
            text = text,
            time = timeNow,
            isMe = true,
            roomId = roomId
        )
        _chatMessages.update { it + newMessage }

        // Spawn a friendly local auto-response to feel interactive
        viewModelScope.launch {
            delay(1500)
            val autoReplies = listOf(
                "Салам Аллейкум! 👍 Да, согласен с вами.",
                "Интересный вопрос. А в каком квартале вы живете?",
                "Привет! Попробуйте поискать в справочнике организаций нашего приложения, там всё очень подробно расписано.",
                "Rahmat! Bekobod ahliga salomlar bo’lsin! 😊"
            )
            val botMsg = ChatMessage(
                id = _chatMessages.value.size + 2,
                senderName = listOf("Дилшод", "Шахзод", "Мадина", "Фаррух").random(),
                senderAvatar = listOf("👨", "👱‍♂️", "👩", "🧔").random(),
                text = autoReplies.random(),
                time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date()),
                isMe = false,
                roomId = roomId
            )
            _chatMessages.update { it + botMsg }
        }
    }

    fun sendPrivateMessage(masterId: Int, text: String) {
        val timeNow = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        val roomKey = "master_$masterId"
        val newMessage = ChatMessage(
            id = _chatMessages.value.size + 1,
            senderName = _userProfile.value.name,
            senderAvatar = "👤",
            text = text,
            time = timeNow,
            isMe = true,
            roomId = roomKey
        )
        _chatMessages.update { it + newMessage }

        // Master custom auto-reply
        viewModelScope.launch {
            delay(1500)
            val masterName = _masters.value.firstOrNull { it.id == masterId }?.name ?: "Мастер"
            val masterReply = "Приветствую! Я на замере сейчас. Напишите, пожалуйста, ваш адрес и в чем заключается задача. Как освобожусь — сразу наберу вас! 🤝"
            val botMsg = ChatMessage(
                id = _chatMessages.value.size + 2,
                senderName = masterName,
                senderAvatar = "🛠️",
                text = masterReply,
                time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date()),
                isMe = false,
                roomId = roomKey
            )
            _chatMessages.update { it + botMsg }
        }
    }

    // 6. Cities Problems Ticketing (Public Submissions)
    fun submitCityIssue(title: String, description: String, category: IssueCategory, address: String) {
        val today = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        val newIssue = CityIssue(
            id = _issues.value.size + 1,
            title = title,
            description = description,
            category = category,
            address = address,
            status = IssueStatus.SUBMITTED,
            date = today,
            upvotes = 1
        )
        _issues.update { listOf(newIssue) + it }
        logActivity("Создано городское обращение: $title")
    }

    fun upvoteIssue(issueId: Int) {
        _issues.update { list ->
            list.map { issue -> if (issue.id == issueId) issue.copy(upvotes = issue.upvotes + 1) else issue }
        }
    }

    fun updateIssueStatus(issueId: Int, status: IssueStatus) {
        _issues.update { list ->
            list.map { issue -> if (issue.id == issueId) issue.copy(status = status) else issue }
        }
        logActivity("Изменил статус обращения ID $issueId на $status")
    }

    // 7. Cabinet Profile Updates
    fun updateProfile(name: String, phone: String, email: String, role: UserRole) {
        _userProfile.update {
            it.copy(name = name, phone = phone, email = email, userRole = role)
        }
        logActivity("Обновил настройки профиля")
    }

    // 8. Business Cabinet Operations
    fun addPromo(title: String, desc: String, disc: Int, code: String) {
        val newPromo = BusinessPromo(
            id = _promos.value.size + 1,
            titleRu = title,
            titleUz = title,
            businessName = "Мой Бизнес",
            descriptionRu = desc,
            descriptionUz = desc,
            discountPercent = disc,
            promoCode = code
        )
        _promos.update { _promos.value + newPromo }
        logActivity("Создал промоакцию: $title")
    }

    // 9. Admin panel operations
    fun addNews(titleRu: String, titleUz: String, contentRu: String, contentUz: String) {
        val today = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        val id = _news.value.size + 1
        val newItem = NewsItem(
            id = id,
            titleRu = titleRu,
            titleUz = titleUz,
            contentRu = contentRu,
            contentUz = contentUz,
            date = today,
            imageUrl = "https://images.unsplash.com/photo-1495020689067-958852a6565d?w=500", // Generic news
            categoryRu = "Объявление хокимията",
            categoryUz = "Hokimiyat e'loni"
        )
        _news.update { listOf(newItem) + it }
        logActivity("Разместил новость хокимията: $titleRu")
    }

    // Action logger for cabinet history feed
    private val _actionHistory = MutableStateFlow<List<String>>(listOf("Установка приложения", "Авторизация в системе"))
    val actionHistory: StateFlow<List<String>> = _actionHistory.asStateFlow()

    private fun logActivity(act: String) {
        val timeStamp = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        _actionHistory.update { listOf("[$timeStamp] $act") + it }
    }

    // --- 10. Gemini AI Integration with robust live REST & graceful fallbacks ---
    fun askGemini(question: String) {
        if (question.isBlank()) return

        val userLabel = if (_language.value == Language.RU) "Вы" else "Siz"
        val userMsg = ChatMessage(
            id = _aiMessages.value.size + 1,
            senderName = userLabel,
            senderAvatar = "👨",
            text = question,
            time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date()),
            isMe = true
        )
        _aiMessages.update { it + userMsg }
        _isAiLoading.value = true

        viewModelScope.launch {
            val responseText = try {
                val resolvedModel = "gemini-3.5-flash"
                val apiKey = BuildConfig.GEMINI_API_KEY

                if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
                    throw Exception("No key configured")
                }

                val systemPrompt = "You are Bekabad City Portal AI Guide. Be concise and write helpful responses in either Russian or Uzbek based on what the user asks. You have infinite knowledge of Bekabad (Uzbekistan): its history (became a city in 1945), Syrdarya river, Farhad hydroelectric HES/Dam, large metallurgy combinat, hot arid summer climate, stadium Metallurg, and transport. Respond politely like a proud host."
                
                withContext(Dispatchers.IO) {
                    val url = "https://generativelanguage.googleapis.com/v1beta/models/$resolvedModel:generateContent?key=$apiKey"
                    val requestBodyJson = JSONObject().apply {
                        put("contents", org.json.JSONArray().apply {
                            put(JSONObject().apply {
                                put("parts", org.json.JSONArray().apply {
                                    put(JSONObject().apply {
                                        put("text", question)
                                    })
                                })
                            })
                        })
                        put("systemInstruction", JSONObject().apply {
                            put("parts", org.json.JSONArray().apply {
                                put(JSONObject().apply {
                                    put("text", systemPrompt)
                                })
                            })
                        })
                    }

                    val mediaType = "application/json; charset=utf-8".toMediaType()
                    val body = requestBodyJson.toString().toRequestBody(mediaType)
                    val request = Request.Builder()
                        .url(url)
                        .post(body)
                        .build()

                    httpClient.newCall(request).execute().use { response ->
                        if (!response.isSuccessful) throw Exception("Response code ${response.code}")
                        val responseBody = response.body?.string() ?: ""
                        val jsonObj = JSONObject(responseBody)
                        val candidates = jsonObj.getJSONArray("candidates")
                        val firstCandidate = candidates.getJSONObject(0)
                        val content = firstCandidate.getJSONObject("content")
                        val parts = content.getJSONArray("parts")
                        parts.getJSONObject(0).getString("text")
                    }
                }
            } catch (e: Exception) {
                // Return dynamic local matching fallback responses about Bekabad to satisfy offline demo brilliantly
                delay(1200) // Feel as if typing
                getOfflineBekabadResponse(question, _language.value)
            }

            val botMsg = ChatMessage(
                id = _aiMessages.value.size + 1,
                senderName = "Bekabad AI",
                senderAvatar = "🤖",
                text = responseText,
                time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date()),
                isMe = false
            )
            _aiMessages.update { it + botMsg }
            _isAiLoading.value = false
        }
    }

    private fun getOfflineBekabadResponse(query: String, lang: Language): String {
        val q = query.lowercase(Locale.getDefault())
        return if (lang == Language.RU) {
            when {
                "истори" in q || "когда" in q || "194" in q || "основан" in q -> {
                    "Бекабад (до 1964 г. — Беговат) официально получил статус города в 1945 году в связи со строительством первого в Узбекистане крупного металлургического завода и плотины Фархадской ГЭС. Это ключевой промышленный узел Ташкентской области!"
                }
                "фархад" in q || "гэс" in q || "плотин" in q || "плотина" in q -> {
                    "Фархадская ГЭС — знаменитый гидроэлектроузел на реке Сырдарья у города Бекабад. Её строительство началось в 1943 году легендарным архитектором Романовым и стало грандиозным памятником мужества и дружбы народов."
                }
                "металл" in q || "завод" in q || "комбинат" in q || "производств" in q -> {
                    "Бекабад — это стальное сердце Узбекистана! Здесь расположен АО 'Узбекский металлургический комбинат' (Узметкомбинат). Он производит большую часть стали и проката в стране."
                }
                "сырдарь" in q || "рек" in q || "вода" in q -> {
                    "Река Сырдарья делит Бекабад на две части. Она является второй по длине рекой Средней Азии. Вдоль набережной устроен живописный променад, который сейчас модернизируется для отдыха горожан."
                }
                "куда" in q || "погулять" in q || "места" in q || "парк" in q -> {
                    "Рекомендую прогуляться по новой Набережной Сырдарьи, посетить Центральный парк имени Алишера Навои, посмотреть футбольный матч на стадионе 'Металлург' или посмотреть Монумент Сталеваров."
                }
                else -> {
                    "Спасибо за вопрос о Бекабаде! Наш южный город богат историей (статус города с 1945 года), знаменит своей Фархадской ГЭС и выдающимся Узметкомбинатом. Напишите подробнее, что именно вас интересует, и я помогу вам сориентироваться!"
                }
            }
        } else {
            when {
                "tarix" in q || "qachon" in q || "tashkil" in q -> {
                    "Bekobod (1964 yilgacha — Begovat) 1945 yilda O'zbekistondagi birinchi yirik metallurgiya zavodi va Farhod GESi qurilishi munosabati bilan shahar maqomini olgan. Toshkent viloyatining sanoat markazidir!"
                }
                "farhod" in q || "ges" in q || "to'g'on" in q || "tog'on" in q -> {
                    "Farhod GES — Bekobod shahri yaqinidagi Sirdaryoda joylashgan mashhur gidroelektr tarmoq. Uning qurilishi 1943 yilda boshlangan va u xalq qahramonligi hamda do'stligining buyuk ramzi hisoblanadi."
                }
                "metall" in q || "zavod" in q || "kombinat" in q -> {
                    "Bekobod — O'zbekistonning metall yuragi! Bu yerda ulkan 'O'zbekiston metallurgiya kombinati' (O'zmetkombinat) joylashgan bo'lib, mamlakatdagi aksariyat po'lat ashyolarini ishlab chiqaradi."
                }
                "sirdaryo" in q || "daryo" in q -> {
                    "Sirdaryo daryosi Bekobodni ikki qismga ajratib turadi. U O'rta Osiyodagi eng uzun daryolardan biridir. Daryo bo'yidagi yangi sayilgoh esa shahar ahlining eng sevimli maskanidir."
                }
                "qayer" in q || "aylanish" in q || "joy" in q || "bog'" in q || "park" in q -> {
                    "Sirdaryo bo'yidagi yangi sayilgohda sayr qilishni, Alisher Navoiy nomidagi markaziy bog'ga borishni yoki 'Metallurg' stadionida futbol tomosha qilishni tavsiya etaman."
                }
                else -> {
                    "Bekobod haqidagi savolingiz uchun rahmat! Shahrimiz boy tarixga ega (shahar maqomi 1945 yildan), Farhod GES va O'zmetkombinat bilan mashhurdir. Savolingizni batafsilroq yozing, albatta javob beraman!"
                }
            }
        }
    }
}
