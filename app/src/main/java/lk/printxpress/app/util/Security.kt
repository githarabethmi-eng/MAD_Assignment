package lk.printxpress.app.util

import java.security.MessageDigest

object Security {
    fun hash(pw: String): String =
        MessageDigest.getInstance("SHA-256").digest(pw.toByteArray())
            .joinToString("") { "%02x".format(it) }
    fun verify(pw: String, stored: String) = hash(pw) == stored
}
