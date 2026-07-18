package lk.printxpress.app.util

object Validators {
    private val emailRegex = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
    private val phoneRegex = Regex("^(\\+94|0)7\\d{8}$")
    fun name(v: String) = v.trim().length >= 3
    fun email(v: String) = emailRegex.matches(v.trim())
    fun phone(v: String) = phoneRegex.matches(v.replace(" ", ""))
    fun password(v: String) = v.length >= 6
}
