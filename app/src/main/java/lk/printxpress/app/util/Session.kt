package lk.printxpress.app.util

object Session {
    var userId: Long = -1
    var name: String = ""
    var email: String = ""
    var phone: String = ""
    fun clear() { userId = -1; name = ""; email = ""; phone = "" }
}
