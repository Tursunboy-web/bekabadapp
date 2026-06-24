package com.example.data

import java.io.Serializable

enum class Language {
    RU, UZ
}

enum class Section {
    HOME, DIRECTORY, MAP, MASTERS, CLASSIFIEDS, DELIVERY, CHATS, ISSUES, CABINET, BUSINESS, ADMIN
}

data class NewsItem(
    val id: Int,
    val titleRu: String,
    val titleUz: String,
    val contentRu: String,
    val contentUz: String,
    val date: String,
    val imageUrl: String,
    val categoryRu: String,
    val categoryUz: String,
    val views: Int = 42
)

data class EventItem(
    val id: Int,
    val titleRu: String,
    val titleUz: String,
    val date: String,
    val locationRu: String,
    val locationUz: String,
    val priceRu: String,
    val priceUz: String,
    val imageUrl: String
)

data class Review(
    val id: Int,
    val authorName: String,
    val rating: Int,
    val text: String,
    val date: String,
    val isAnonymous: Boolean = false,
    val isReported: Boolean = false
)

data class SimpleLocation(
    val lat: Double,
    val lng: Double,
    val nameRu: String,
    val nameUz: String
)

data class Organization(
    val id: Int,
    val nameRu: String,
    val nameUz: String,
    val category: String, // HOSPITALS, SCHOOLS, RESTAURANTS, GOVERNMENT, BANKS, etc.
    val addressRu: String,
    val addressUz: String,
    val phone: String,
    val hoursRu: String,
    val hoursUz: String,
    val descriptionRu: String,
    val descriptionUz: String,
    val imageUrl: String,
    val lat: Double,
    val lng: Double,
    val rating: Float,
    val reviews: List<Review> = emptyList()
)

data class Master(
    val id: Int,
    val name: String,
    val specialtyRu: String,
    val specialtyUz: String,
    val phone: String,
    val descriptionRu: String,
    val descriptionUz: String,
    val priceRu: String,
    val priceUz: String,
    val imageUrl: String,
    val rating: Float,
    val worksGallery: List<String>,
    val reviews: List<Review> = emptyList()
)

data class ClassifiedAd(
    val id: Int,
    val titleRu: String,
    val titleUz: String,
    val descriptionRu: String,
    val descriptionUz: String,
    val category: String, // PROPERTY, CARS, JOBS, PHONES, ELECTRONICS, CLOTHING, OTHER
    val priceRu: String,
    val priceUz: String,
    val phone: String,
    val imageUrl: String,
    val date: String,
    val views: Int = 12,
    val viewsDaily: Int = 3,
    val isRaised: Boolean = false,
    val authorName: String = "Александр"
)

data class DeliveryDish(
    val id: Int,
    val nameRu: String,
    val nameUz: String,
    val descriptionRu: String,
    val descriptionUz: String,
    val price: Int, // in Uzbek Som (UZS)
    val imageUrl: String
)

data class DeliveryStore(
    val id: Int,
    val name: String,
    val categoryRu: String,
    val categoryUz: String,
    val rating: Float,
    val deliveryTimeRu: String,
    val deliveryTimeUz: String,
    val isHalal: Boolean = true,
    val dishes: List<DeliveryDish>
)

data class DeliveryOrder(
    val id: String,
    val storeName: String,
    val items: Map<DeliveryDish, Int>,
    val totalSum: Int,
    val status: OrderStatus,
    val timestamp: Long,
    val courierLat: Double = 40.2185,
    val courierLng: Double = 69.2635
)

enum class OrderStatus {
    SUBMITTED, PREPARING, SHIPPED, DELIVERED
}

data class ChatRoom(
    val id: String,
    val nameRu: String,
    val nameUz: String,
    val icon: String // Icon asset key
)

data class ChatMessage(
    val id: Int,
    val senderName: String,
    val senderAvatar: String,
    val text: String,
    val time: String,
    val isMe: Boolean = false,
    val roomId: String = "" // If master chat, can contain master's id like "master_1"
)

enum class IssueCategory {
    ROADS, LIGHTS, WATER, TRASH, TRAFFIC, OTHER
}

enum class IssueStatus {
    SUBMITTED, UNDER_REVIEW, WORK_IN_PROGRESS, RESOLVED
}

data class CityIssue(
    val id: Int,
    val title: String,
    val description: String,
    val category: IssueCategory,
    val address: String,
    val photoUri: String? = null,
    val status: IssueStatus = IssueStatus.SUBMITTED,
    val date: String,
    val upvotes: Int = 0,
    val comments: List<Review> = emptyList(),
    val lat: Double = 40.2201,
    val lng: Double = 69.2612
)

data class UserCabinetProfile(
    val name: String = "Турсунбой Шукуров",
    val phone: String = "+998 90 123-4567",
    val email: String = "shukurov.tursunboy@gmail.com",
    val userRole: UserRole = UserRole.ADMIN, // Set to ADMIN by default to demo Admin panel, user can toggle in Cabinet!
    val favoritesList: Set<Int> = emptySet(), // ids of favorited organizations/ads
    val pushEnabled: Boolean = true,
    val isSmsVerified: Boolean = true
)

enum class UserRole {
    USER, BUSINESS, ADMIN
}

data class BusinessPromo(
    val id: Int,
    val titleRu: String,
    val titleUz: String,
    val businessName: String,
    val descriptionRu: String,
    val descriptionUz: String,
    val discountPercent: Int,
    val promoCode: String
)
