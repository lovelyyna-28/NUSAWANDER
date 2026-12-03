package id.nusawander.app.core.navigation

object AppDestinations {
    const val HOME = "beranda"
    const val CATALOG = "destinasi"
    const val DETAIL_ROUTE = "detail/{destinationId}"
    const val PLAN = "rencanakan"
    const val RESULT = "hasil"
    const val ITINERARY = "itinerary"
    const val ACCOUNT = "akun"
    const val AUTH = "masuk"
    const val ADMIN = "admin"
    const val ADMIN_DASHBOARD = "admin/dashboard"

    fun detail(destinationId: String) = "detail/$destinationId"
}
