package com.example.data

object MockData {

    val initialNews = listOf(
        NewsItem(
            id = 1,
            titleRu = "Новая набережная Сырдарьи открыта для жителей Бекабада",
            titleUz = "Sirdaryo sohilidagi yangi sayilgoh Bekobod aholisi uchun ochildi",
            contentRu = "В Бекабаде завершилось благоустройство новой набережной зоны вдоль реки Сырдарья. Новый променад протяженностью более 1.5 км включает в себя велодорожки, зоны отдыха, спортивные и детские площадки, а также современное вечернее освещение и озеленение. На открытии хоким города отметил важность создания экологических зон для здорового отдыха горожан.",
            contentUz = "Bekobodda Sirdaryo daryosi bo'yidagi yangi sayilgoh hududini obodonlashtirish ishlari yakunlandi. Uzunligi 1.5 km dan ortiq bo'lgan sayilgoh tarkibiga velosiped yo'laklari, dam olish zonalari, sport va bolalar maydonchalari, shuningdek, zamonaviy tungi yoritish hamda ko'kalamzorlashtirish kiradi. Ochilishda shahar hokimi sog'lom hordiq uchun bunday ekologik hududlar yaratish muhimligini ta'kidladi.",
            date = "18.06.2026",
            imageUrl = "https://images.unsplash.com/photo-1541963463532-d68292c34b19?w=600",
            categoryRu = "Общество",
            categoryUz = "Jamiyat",
            views = 1532
        ),
        NewsItem(
            id = 2,
            titleRu = "Узметкомбинат увеличивает производство эко-стали",
            titleUz = "O'zmetkombinat ekologik toza po'lat ishlab chiqarishni oshirmoqda",
            contentRu = "Градообразующее предприятие АО 'Узбекский металлургический комбинат' (Узметкомбинат) запустило новую систему улавливания выбросов диоксида углерода и обновило сталеплавильные линии. Это позволит производить продукцию высшей прочности с минимальным углеродным следом для экспорта на европейские рынки, а также улучшить качество воздуха в городе.",
            contentUz = "Shahar hayotida muhim o'rin tutgan 'O'zbekiston metallurgiya kombinati' (O'zmetkombinat) AJ karbonat angidrid chiqindilarini ushlab qolish bo'yicha yangi tizimni ishga tushirdi va po'lat quyish yo'nalishlarini yangiladi. Bu esa Yevropa bozorlariga eksport qilish uchun minimal uglerod iziga ega yuqori mustahkamlikdagi mahsulot ishlab chiqarish va shahardagi havo tozaligini yaxshilash imkonini beradi.",
            date = "17.06.2026",
            imageUrl = "https://images.unsplash.com/photo-1504917595217-d4dc5ebe6122?w=600",
            categoryRu = "Промышленность",
            categoryUz = "Sanoat",
            views = 984
        ),
        NewsItem(
            id = 3,
            titleRu = "Фестиваль традиционной кухни Поволжья и Центральной Азии",
            titleUz = "Markaziy Osiyo milliy taomlari festivali Bekobodda tashkil etildi",
            contentRu = "В эти выходные в центральном парке искусств Alisher Navoiy пройдет гастрономический фестиваль с участием шеф-поваров из Ташкента, Самарканда и Бекабада. В программе — кулинарные мастер-классы, бесплатная дегустация бекабадского плова на костре, восточные сладости и ярмарка ремесленников города.",
            contentUz = "Ushbu dam olish kunlari Alisher Navoiy nomidagi markaziy bog'da Toshkent, Samarqand va Bekobod oshpazlari ishtirokida gastronomik festival bo'lib o'tadi. Dasturda — oshpazlik mahorat darslari, o'choqda pishgan Bekobod oshidan bepul tatib ko'rish, sharq shirinliklari va shahar hunarmandlari yarmarkasi o'rin olgan.",
            date = "16.06.2026",
            imageUrl = "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=600",
            categoryRu = "Культура",
            categoryUz = "Madaniyat",
            views = 1245
        )
    )

    val initialEvents = listOf(
        EventItem(
            id = 1,
            titleRu = "Футбольный матч: ФК Металлург (Бекабад) vs ФК Пахтакор",
            titleUz = "Futbol uchrashuvi: FK Metallurg (Bekobod) - FK Paxtakor",
            date = "21 Июня, 18:00",
            locationRu = "Стадион 'Металлург', ул. Истиклол",
            locationUz = "Metallurg stadioni, Istiqlol ko'chasi",
            priceRu = "20 000 сум",
            priceUz = "20 000 so'm",
            imageUrl = "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?w=400"
        ),
        EventItem(
            id = 2,
            titleRu = "Концерт классической музыки на берегу Сырдарьи",
            titleUz = "Sirdaryo bo'yida klassik musiqa konserti",
            date = "25 Июня, 19:30",
            locationRu = "Амфитеатр новой набережной",
            locationUz = "Yangi sayilgoh amfiteatri",
            priceRu = "Вход свободный",
            priceUz = "Kirish bepul",
            imageUrl = "https://images.unsplash.com/photo-1465847899084-d164df4dedc6?w=400"
        )
    )

    val emergencyNumbers = listOf(
        Triple("Единая служба спасения / Favqulodda vaziyatlar", "101 / 112", "ic_emergency"),
        Triple("Милиция / Ichki ishlar (МВД)", "102", "ic_police"),
        Triple("Скорая помощь / Tez yordam", "103", "ic_ambulance"),
        Triple("Служба газа / Gaz xizmati", "104", "ic_gas"),
        Triple("Телефон доверия Хокимията / Hokimiyat ishonch telefoni", "+998 (71) 150-18-00", "ic_hokimiyat"),
        Triple("Диспетчерская электросетей / Elektr tarmoqlari", "+998 (70) 913-20-44", "ic_electricity"),
        Triple("Водоканал города / Suvsoz", "+998 (70) 913-14-12", "ic_water")
    )

    val initialOrganizations = listOf(
        Organization(
            id = 1,
            nameRu = "Хокимият города Бекабад",
            nameUz = "Bekobod shahar Hokimligi",
            category = "GOVERNMENT",
            addressRu = "ул. Мукими, 1",
            addressUz = "Muqimiy ko'chasi, 1",
            phone = "+998 (70) 913-11-20",
            hoursRu = "09:00 - 18:00 (Обед 13:00-14:00), Сб-Вс: Выходные",
            hoursUz = "09:00 - 18:00 (Tushlik 13:00-14:00), Sh-Yak: Dam olish",
            descriptionRu = "Государственный орган исполнительной власти города Бекабад. Осуществляет координацию коммунальных служб, рассмотрение обращений граждан и благоустройство районов.",
            descriptionUz = "Bekobod shahar davlat ijro hokimiyati organi. Kommunal xizmatlarni muvofiqlashtirish, fuqarolar murojaatlarini ko'rib chiqish va hududlarni obodonlashtirish ishlarini olib boradi.",
            imageUrl = "https://images.unsplash.com/photo-1577083552431-6e5fd01aa342?w=400",
            lat = 40.2223,
            lng = 69.2644,
            rating = 4.5f,
            reviews = listOf(
                Review(1, "Сардор Умаров", 5, "Быстро принял хоким на приеме граждан и помог решить наш вопрос с крышей дома. Спасибо!", "12.06.2026"),
                Review(2, "Dilshod", 4, "Ish joylarida mas'uliyat oshgan, navbatlar ancha kamaygan. Lekin ariza topshirgandan keyin javobini biroz kutdik.", "01.06.2026")
            )
        ),
        Organization(
            id = 2,
            nameRu = "Бекабадская центральная многопрофильная больница",
            nameUz = "Bekobod shahar markaziy ko'p tarmoqli shifoxonasi",
            category = "HOSPITALS",
            addressRu = "ул. Спортивная, 15",
            addressUz = "Sport ko'chasi, 15",
            phone = "+998 (70) 913-44-03",
            hoursRu = "Круглосуточно (Приемный покой 24/7). Профильные врачи: Пн-Сб 08:30 - 16:00",
            hoursUz = "24 soat (Qabul bo'limi 24/7). Shifokorlar ko'rigi: Dsh-Sh 08:30 - 16:00",
            descriptionRu = "Главное медицинское учреждение города со стационарным отделением, педиатрией, хирургией и квалифицированными кардиологами. Оснащено современным диагностическим оборудованием УЗИ и КТ.",
            descriptionUz = "Shaharning asosiy shifoxonasi bo'lib, statsionar, pediatriya, xirurgiya va malakali kardiologiya bo'limlariga ega. Zamonaviy ultratovush va KT diagnostika uskunalari bilan jihozlangan.",
            imageUrl = "https://images.unsplash.com/photo-1586773860418-d3b3de97e963?w=400",
            lat = 40.2155,
            lng = 69.2550,
            rating = 4.2f,
            reviews = listOf(
                Review(1, "Татьяна", 5, "Хочу выразить огромную благодарность кардиологическому отделению! Спасли моего отца при инфаркте. Профессионализм на высоте.", "10.05.2026"),
                Review(2, "Bekzod Tojiyev", 3, "Tashxis qo'yish yaxshi, lekin navbat judayam ko'p. Elektron navbat o'rnatilsa yaxshi bo'lardi.", "18.04.2026")
            )
        ),
        Organization(
            id = 3,
            nameRu = "Гостиница 'Metallurg'",
            nameUz = "Metallurg mehmonxonasi",
            category = "HOTELS",
            addressRu = "ул. Истиклол, 12",
            addressUz = "Istiqlol ko'chasi, 12",
            phone = "+998 (70) 913-75-00",
            hoursRu = "Круглосуточно 24/7",
            hoursUz = "24 soat 24/7",
            descriptionRu = "Премиальная городская гостиница, расположенная недалеко от центрального стадиона. Уютные современные номера, бесплатный Wi-Fi, конференц-зал и ресторан европейской кухни 'Sirdaryo' на первом этаже.",
            descriptionUz = "Markaziy stadion yaqinida joylashgan shahar mehmonxonasi. Shinam va zamonaviy xonalar, bepul Wi-Fi, majlislar zali hamda birinchi qavatda 'Sirdaryo' yevropa taomlari restorani faoliyat yuritadi.",
            imageUrl = "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=400",
            lat = 40.2198,
            lng = 69.2612,
            rating = 4.7f,
            reviews = listOf(
                Review(1, "Иван К.", 5, "Отличный отель для командировочных. Номера чистые, персонал вежливый и разговаривает на русском и английском. Хорошие завтраки.", "05.06.2026")
            )
        ),
        Organization(
            id = 4,
            nameRu = "Супермаркет 'Korzinka' - Бекабад",
            nameUz = "Korzinka supermarketi - Bekobod",
            category = "MARKETS",
            addressRu = "ул. Узбекистанская, 45",
            addressUz = "O'zbekiston ko'chasi, 45",
            phone = "+998 (78) 140-14-14",
            hoursRu = "08:00 - 23:00 Без выходных",
            hoursUz = "08:00 - 23:00 Dam olish kunlarisiz",
            descriptionRu = "Семейный супермаркет с огромным ассортиментом свежих продуктов питания, выпечки собственного производства, бытовой химии и товаров для дома. Постоянные скидки по карте лояльности.",
            descriptionUz = "Keng turdagi yangi oziq-ovqat mahsulotlari, shaxsiy pishiriqlar, maishiy kimyo va uy-ro'zg'or buyumlari mavjud bo'lgan oilaviy supermarket. Sodiqlik kartalari orqali doimiy chegirmalar mavjud.",
            imageUrl = "https://images.unsplash.com/photo-1542838132-92c53300491e?w=400",
            lat = 40.2250,
            lng = 69.2599,
            rating = 4.6f,
            reviews = listOf(
                Review(1, "Madina", 5, "Mahsulotlar har doim yangi, kassirlar tez va xushmuomala xizmat ko'rsatishadi.", "15.06.2026")
            )
        ),
        Organization(
            id = 5,
            nameRu = "Бекабадский профессиональный колледж металлургии",
            nameUz = "Bekobod metallurgiya kasb-hunar kolleji",
            category = "COLLEGES",
            addressRu = "ул. Навои, 82",
            addressUz = "Navoiy ko'chasi, 82",
            phone = "+998 (70) 913-28-55",
            hoursRu = "08:30 - 17:00, Вс: Выходной",
            hoursUz = "08:30 - 17:00, Yak: Dam olish kuni",
            descriptionRu = "Историческое учебное заведение, подготавливающее квалифицированные кадры для градообразующего металлургического комбината. Направления: электротехника, плавка металлов, робототехника.",
            descriptionUz = "Metallurgiya kombinati uchun malakali mutaxassislar tayyorlaydigan tarixiy o'quv yurti. Yo'nalishlar: elektrotexnika, metall quyish, robototexnika va AKT.",
            imageUrl = "https://images.unsplash.com/photo-1523050854058-8df90110c9f1?w=400",
            lat = 40.2110,
            lng = 69.2488,
            rating = 4.4f,
            reviews = listOf(
                Review(1, "Тимур", 5, "Сам закончил его в прошлом году. Преподаватели практики — реальные цеховые мастера со стажем Узметкомбината. Трудоустроили сразу!", "22.05.2026")
            )
        ),
        Organization(
            id = 6,
            nameRu = "Центральное отделение Народного Банка (Халк Банки)",
            nameUz = "Xalq banki Bekobod markaziy filiali",
            category = "BANKS",
            addressRu = "ул. Сырдарья, 5",
            addressUz = "Sirdaryo ko'chasi, 5",
            phone = "+998 (70) 913-90-12",
            hoursRu = "09:00 - 17:00 (Обед 13:00-14:00), Сб-Вс: Выходные. Банкоматы 24/7",
            hoursUz = "09:00 - 17:00 (Tushlik 13:00-14:00), Sh-Yak: Dam olish. Bankomatlar 24/7",
            descriptionRu = "Ведущее государственное банковское отделение в Бекабаде. Осуществляет выплату пенсий, отправку международных денежных переводов (Золотая Корона, MoneyGram, Western Union), оформление кредитов и карт HUMO/UZCARD.",
            descriptionUz = "Bekoboddagi yetakchi davlat banki filiali. Pensiya to'lovlari, xalqaro pul o'tkazmalari (Zolotaya Korona, MoneyGram, Western Union), kreditlar rasmiylashtirish hamda HUMO/UZCARD ochish xizmatlarini taqdim etadi.",
            imageUrl = "https://images.unsplash.com/photo-1501167786227-4cba60f6d58f?w=400",
            lat = 40.2210,
            lng = 69.2680,
            rating = 4.1f,
            reviews = listOf(
                Review(1, "Алишер", 4, "Пользовался валютным обменом. Курс выгодный, но пришлось постоять в кассу минут 15.", "14.06.2026")
            )
        )
    )

    val initialMasters = listOf(
        Master(
            id = 1,
            name = "Рустам Мухтаров",
            specialtyRu = "Сантехник / Сварщик",
            specialtyUz = "Santexnik / Payvandchi",
            phone = "+998 (93) 321-44-55",
            descriptionRu = "Мастер сантехники со стажем более 12 лет. Установка отопления, замена пластиковых труб под ключ, сварочные работы любой сложности, ликвидация аварийных протечек. Быстрый выезд со своими профессиональными инструментами. Гарантия качества.",
            descriptionUz = "12 yildan ortiq tajribaga ega tajribali santexnik ustasi. Isitish tizimlarini o'rnatish, plastik quvurlarni to'liq almashtirish, har qanday murakkablikdagi payvandlash ishlari. O'z uskunalarim bilan tez yetib boraman. Sifat kafolati.",
            priceRu = "от 100 000 сум за вызов",
            priceUz = "chaqiruv uchun 100 000 so'mdan boshlab",
            imageUrl = "https://images.unsplash.com/photo-1581578731548-c64695cc6952?w=300",
            rating = 4.9f,
            worksGallery = listOf(
                "https://images.unsplash.com/photo-1542013936693-8848e57c4373?w=400",
                "https://images.unsplash.com/photo-1607472586893-edb5ca094e9d?w=400"
            ),
            reviews = listOf(
                Review(1, "Одил Исмаилов", 5, "Заменил все батареи отопления в квартире за полдня. Работает аккуратно, швы идеальные. Рекомендую всем в Бекабаде!", "14.06.2026"),
                Review(2, "Зарина", 5, "Kran oqayotgandi, qo'ng'iroq qildim, 20 daqiqada kelib tuzatib berdi. Rahmat!", "08.06.2026")
            )
        ),
        Master(
            id = 2,
            name = "Жасур Туляганов",
            specialtyRu = "Электрик / Муж на час",
            specialtyUz = "Elektrik / Bir soatlik usta",
            phone = "+998 (90) 555-12-34",
            descriptionRu = "Дипломированный электромонтажник. Штробление стен без пыли (пылесосом), укладка новой проводки в новостройках и хрущевках, установка электрощитов, генераторов, автоматики, люстр и розеток. Выезжаю также на мелкий бытовой ремонт.",
            descriptionUz = "Diplomli elektromontaj ustasi. Changsiz devor o'yish, yangi uylarda to'liq sim tortish xizmatlari, elektr qalqonlari, generator ulanishi, avtomatlar, qandil va rozetkalar o'rnatish. Mayda ro'zg'or ishlariga ham boraman.",
            priceRu = "от 80 000 сум в час",
            priceUz = "soatiga 80 000 so'mdan boshlab",
            imageUrl = "https://images.unsplash.com/photo-1621905251189-08b45d6a269e?w=300",
            rating = 4.8f,
            worksGallery = listOf(
                "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=400"
            ),
            reviews = listOf(
                Review(1, "Фаррух", 5, "Жасур укам чаккон экан. Уйнинг бутун автоматикасини монтаж қилиб кетди. Схемалари жуда аниқ.", "11.06.2026")
            )
        ),
        Master(
            id = 3,
            name = "Дильмурод Абдуллаев",
            specialtyRu = "Кондиционеры / Техника",
            specialtyUz = "Konditsionerlar / Maishiy texnika",
            phone = "+998 (99) 701-02-03",
            descriptionRu = "Чистка, заправка фреоном кондиционеров (зима-лето). Ремонт стиральных машин, холодильников, телевизоров и пылесосов на дому. Только качественные оригинальные запчасти с гарантией 1 год. Быстро, надежно, выезд в любой микрорайон Бекабада.",
            descriptionUz = "Konditsionerlarni tozalash, freon quyish (qish-yoz). Kir yuvish mashinalari, muzlatgichlar, televizorlar va changyutgichlarni uyda ta'mirlash. 1 yillik kafolatli original ehtiyot qismlar.",
            priceRu = "от 120 000 сум за диагностику",
            priceUz = "tashxis uchun 120 000 so'mdan",
            imageUrl = "https://images.unsplash.com/photo-1504307651254-35680f356dfd?w=300",
            rating = 4.7f,
            worksGallery = emptyList(),
            reviews = listOf(
                Review(1, "Татьяна Петровна", 4, "Заправил сплит-систему быстро, теперь дует ледяным воздухом как новый. Прибыл в назначенное время.", "16.06.2026")
            )
        )
    )

    val initialClassifieds = listOf(
        ClassifiedAd(
            id = 1,
            titleRu = "Продается 3-комнатная квартира с ремонтом",
            titleUz = "3 xonali ta'mirlangan kvartira sotiladi",
            descriptionRu = "Продается уютная, теплая трехкомнатная квартира на 3-м этаже 4-этажного дома в центре Бекабада (ориентир - гостиница Металлург). Свежий евроремонт, пластиковые окна, раздельный санузел, кондиционер зима-лето остается. Отличная инфраструктура: рядом школа №1, детский сад, супермаркет.",
            descriptionUz = "Bekobod markazida (mo'ljal - Metallurg mehmonxonasi) 4 qavatli uyning 3-qavatida shinam, issiq 3 xonali kvartira sotiladi. Yangi yevrot`amirlangan, plastik romlar, alohida hammom/hojatxona, konditsioner qoladi. Yaxshi infratuzilma: maktab va bog'cha yaqin.",
            category = "PROPERTY",
            priceRu = "350 000 000 сум",
            priceUz = "350 000 000 so'm",
            phone = "+998 (90) 333-22-11",
            imageUrl = "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?w=500",
            date = "18.06.2026",
            isRaised = true,
            authorName = "Дониёр"
        ),
        ClassifiedAd(
            id = 2,
            titleRu = "Chevrolet Cobalt 2022 года, 4-я позиция автомат",
            titleUz = "Cobalt 2022-yil sotiladi, 4-pozitsiya avtomat",
            descriptionRu = "Машина в отличном состоянии, один владелец. Цвет мокрый асфальт, пробег всего 24 000 км (родной ездил только по Бекабаду на работу), не бита, не крашена (пятен нет, любые проверки). Установлена сигнализация Magicar, новые чехлы и полики. Бензин исключительно 92.",
            descriptionUz = "Cobalt a'lo holatda, birinchi qo'l. Rangi ho'l asfalt, yurgani bor-yo'g'i 24 000 km (halol faqat shahar ichida yurilgan), kaltak yemagan, bo'yoq toza. Magicar signalizatsiyasi, yangi g'ilof (chexol) va poliklar. Faqat 92 benzin solingan.",
            category = "CARS",
            priceRu = "135 000 000 сум",
            priceUz = "135 000 000 so'm",
            phone = "+998 (94) 888-77-66",
            imageUrl = "https://images.unsplash.com/photo-1617788138017-80ad40651399?w=500",
            date = "17.06.2026",
            isRaised = false,
            authorName = "Жахонгир"
        ),
        ClassifiedAd(
            id = 3,
            titleRu = "Куплю холодильник б/у в рабочем состоянии",
            titleUz = "Ishlaydigan eskiroq muzlatgich sotib olaman",
            descriptionRu = "Куплю рабочий холодильник для студенческого общежития. Можно старый, главное чтобы морозил исправно и не сильно гудел. Самовывоз гарантирую, бюджет до 1 500 000 сум.",
            descriptionUz = "Talabalar yotoqxonasi uchun ishlaydigan muzlatgich sotib olaman. Eski bo'lsa ham bo'laveradi, asosiysi yaxshi muzlatsin. O'zim olib ketaman, byudjet 1 500 000 so'mgacha.",
            category = "BUY",
            priceRu = "Куплю до 1 500 000 сум",
            priceUz = "1 500 000 so'mgacha olaman",
            phone = "+998 (97) 123-99-88",
            imageUrl = "https://images.unsplash.com/photo-1571175432247-50a0ca9fcf5c?w=500",
            date = "15.06.2026",
            isRaised = false,
            authorName = "Мурод"
        ),
        ClassifiedAd(
            id = 4,
            titleRu = "Ищу работу сварщиком (стаж 5 лет)",
            titleUz = "Payvandchi bo'lib ish qidiryapman (5 yil staj)",
            descriptionRu = "Опытный электрогазосварщик с 4 разрядом ищет постоянную работу на строительных объектах или фабриках Бекабада. Знаю технику безопасности, читаю чертежи, варю ровные швы без пор. Имеется личный сварочный аппарат.",
            descriptionUz = "4-razryadli payvandchi doimiy ish qidirmoqda. Qurilish ob'yektlari yoki zavodlar ma'qul. Chizmalarni o'qiyman, choklarni tekis tushiraman. Shaxsiy payvandlash apparatim bor.",
            category = "JOBS",
            priceRu = "Желаемая ЗП от 4 000 000 сум",
            priceUz = "Kutilayotgan oylik 4 000 000 so'mdan",
            phone = "+998 (99) 456-32-10",
            imageUrl = "https://images.unsplash.com/photo-1504307651254-35680f356dfd?w=500",
            date = "14.06.2026",
            isRaised = false,
            authorName = "Шерзод"
        )
    )

    val initialDeliveryStores = listOf(
        DeliveryStore(
            id = 1,
            name = "Choyxona 'Sirdaryo'",
            categoryRu = "Национальная кухня",
            categoryUz = "Milliy taomlar",
            rating = 4.8f,
            deliveryTimeRu = "30-40 мин",
            deliveryTimeUz = "30-40 daqiqa",
            dishes = listOf(
                DeliveryDish(11, "Плов Бекабадский Особый", "Bekobodcha Maxsus Osh", "Ароматный плов из риса лазер с нежной бараниной, чесноком, перепелиными яйцами и специями.", "Lazer guruchidan tayyorlangan xushbo'y maxsus osh.", 45000, "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=300"),
                DeliveryDish(12, "Казан-кебаб из телятины", "Mol go'shtidan Qozon-kabob", "Нежные кусочки молодого мяса, обжаренные до золотистой корочки с картофелем во фритюре и луком.", "Tilla rang qarsillaydigan qovurilgan mayda go'sht va kartoshqa.", 55000, "https://images.unsplash.com/photo-1603360946369-dc9bb6258143?w=300"),
                DeliveryDish(13, "Шурпа домашняя", "Sershira Shurva", "Густой мясной бульон с крупными овощами и ребрышками барашка.", "Qo'y qovurg'asi va yirik sabzavotlar bilan quyuq sho'rva.", 32000, "https://images.unsplash.com/photo-1547592165-e1d17fed6006?w=300")
            )
        ),
        DeliveryStore(
            id = 2,
            name = "Aero Burger Bekabad",
            categoryRu = "Фастфуд / Бургеры",
            categoryUz = "Fastfud / Burgerlar",
            rating = 4.5f,
            deliveryTimeRu = "20-30 мин",
            deliveryTimeUz = "20-30 daqiqa",
            dishes = listOf(
                DeliveryDish(21, "Шеф Бургер Дабл Чи́з", "Shef Burger Dabl Chiz", "Две сочные котлеты из говядины, плавленый сыр чеддер, соленые огурцы, томаты и фирменный соус.", "Ikkita sershira qiymali go'sht, pishloq, bodring va pomidor.", 35000, "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=300"),
                DeliveryDish(22, "Картофель Фри хрустящий", "Kartoshka Fri", "Золотистые ломтики отборного картофеля с морской солью. Подается с кетчупом.", "Dengiz tuzi bilan oltin rangli kartoshka bo'laklari.", 15000, "https://images.unsplash.com/photo-1573080496219-bb080dd4f877?w=300"),
                DeliveryDish(23, "Классический Донер-кебаб (Лаваш)", "Lavash Klassik Doner", "Горячий лаваш с куриным филе, свежими огурцами, помидорами, чипсами и пикантным чесночным соусом.", "Tovuq go'shti, bodring, pomidor va sarimsoqli sous bilan issiq lavash.", 28000, "https://images.unsplash.com/photo-1626700051175-6518c4793f4f?w=300")
            )
        )
    )

    val initialChatRooms = listOf(
        ChatRoom("gen", "Общий чат города 💬", "Shaharning umumiy chati 💬", "ic_chat_general"),
        ChatRoom("help", "Чат взаимопомощи 🤝", "Sahovat va yordam chati 🤝", "ic_chat_help"),
        ChatRoom("lost", "Бюро находок (Потерял/Нашёл) 🔑", "Yo'qotilgan buyumlar va topilmalar 🔑", "ic_chat_lost"),
        ChatRoom("districts", "Новости районов (Махалля) 🏡", "Mahallalar yangiliklari va suhbatlar 🏡", "ic_chat_mahalla")
    )

    val initialChatMessages = listOf(
        ChatMessage(1, "Сардор Умаров", "👨‍💼", "Салам всем! Никто не знает, со скольки завтра начинает работать паспортный стол в Бекабаде?", "10:15", false, "help"),
        ChatMessage(2, "Дилшодбек", "🧔", "Ваалайкум ассалом! Паспортный стол Хокимията работает с 09:00. Обеденный перерыв с 13:00 до 14:00. Возьмите с собой ID карту и квитанцию об оплате.", "10:17", false, "help"),
        ChatMessage(3, "Шахло Ахмедова", "👩‍⚕️", "Привет всем! Сегодня ходила гулять по новой набережной. Очень красиво сделали! Только, пожалуйста, забирайте свой мусор с собой, давайте сохраним эту красоту!", "12:10", false, "gen"),
        ChatMessage(4, "Алишер Назаров", "👱‍♂️", "Согласен на все 100%! Вчера видел, как семья убрала за собой всё в пакет. Достойное воспитание!", "12:12", false, "gen"),
        ChatMessage(5, "Тимур К.", "👨", "Потерял сегодня кошелек коричневого цвета в районе Korzinka на ул. Узбекистанская. Там были права на имя Каримова Т. Просьба нашедшего вернуть за вознаграждение!", "14:15", false, "lost"),
        ChatMessage(6, "Нодира", "👩", "Тимур ака, в группе Телеграм Бекабад Находки выкладывали коричневый кошелек, посмотрите там обязательно, может ваш!", "14:22", false, "lost")
    )

    val initialIssues = listOf(
        CityIssue(
            id = 1,
            title = "Огромная яма на проезжей части по ул. Навои",
            description = "Прямо перед поворотом к коледжу металлургии образовалась глубокая яма в асфальте. Машинам приходится резко выезжать на встречную полосу, создавая крайне аварийную ситуацию. Срочно нужен ямочный ремонт!",
            category = IssueCategory.ROADS,
            address = "ул. Навои, д. 80 (ориентир Металлургический Колледж)",
            status = IssueStatus.WORK_IN_PROGRESS,
            date = "12.06.2026",
            upvotes = 34,
            comments = listOf(
                Review(1, "Дмитрий В.", 5, "Да, вчера чуть колесо там не оставил ночью! Освещения там тоже не хватает.", "13.06.2026"),
                Review(2, "Модератор службы дорог", 4, "Заявка принята ГорДорСтроем Бекабада. Бригада направлена для ямочного ремонта. Срок завершения работ - до 20 июня.", "14.06.2026")
            )
        ),
        CityIssue(
            id = 2,
            title = "Не горят фонари уличного освещения на набережной",
            description = "Вдоль новых пешеходных дорожек за мостом не горят 4 столба освещения подряд. Вечером очень темно, страшно гулять с детьми. Просьба заменить лампы.",
            category = IssueCategory.LIGHTS,
            address = "Проспект Сырдарья, парковая зона у воды",
            status = IssueStatus.SUBMITTED,
            date = "16.06.2026",
            upvotes = 18
        ),
        CityIssue(
            id = 3,
            title = "Прорыв водопровода во дворе дома по ул. Мукими",
            description = "Из люка во дворе дома №5 уже вторые сутки течет питьевая вода прямо на детскую площадку. Образовалось целое болото. Телефон аварийной службы водоканала постоянно занят.",
            category = IssueCategory.WATER,
            address = "ул. Мукими, двор дома 5",
            status = IssueStatus.RESOLVED,
            date = "08.06.2026",
            upvotes = 42,
            comments = listOf(
                Review(1, "Мунира", 5, "Аварийная служба приехала сегодня утром и заварила трубу. Воду дали, яму засыпали щебнем. Спасибо городскому порталу за огласку!", "10.06.2026")
            )
        )
    )

    val initialPromos = listOf(
        BusinessPromo(
            id = 1,
            titleRu = "Скидка 15% на весь Чайный Сет в Choyxona 'Sirdaryo'",
            titleUz = "Choyxona 'Sirdaryo'da Choy to'plamiga 15% chegirma",
            businessName = "Choyxona 'Sirdaryo'",
            descriptionRu = "Покажите промокод официанту и получите скидку 15% на фирменный чай с горными травами, лимоном, медом и восточными сладостями при заказе от 2-х порций плова.",
            descriptionUz = "Choyxonada buyurtma paytida promokodni ko'rsating va maxsus tog' giyohlaridan tayyorlangan choy hamda birgalikdagi sharq shirinliklariga 15% chegirmaga ega bo'ling.",
            discountPercent = 15,
            promoCode = "BEKABADTEA"
        )
    )
}
