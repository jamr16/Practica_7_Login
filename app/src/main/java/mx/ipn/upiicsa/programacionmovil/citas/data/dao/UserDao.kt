package mx.ipn.upiicsa.programacionmovil.citas.data.dao

import mx.ipn.upiicsa.programacionmovil.citas.crypto.HashUtil
import android.util.Log

data class UserRecord(
    val username: String,
    val passwordHashBase64: String
)

class UserDao {
    private val users: Map<String, UserRecord> = mapOf(
        "admin" to UserRecord("admin", HashUtil.sha512Base64("admin123")),
        "root" to UserRecord("root", HashUtil.sha512Base64("r0ot.")),
        "administrator" to UserRecord("administrator", HashUtil.sha512Base64("prueba123"))
    )

    init {
        Log.i("UserDao", "admin123 → ${HashUtil.sha512Base64("admin123")}")
        Log.i("UserDao", "r0ot. → ${HashUtil.sha512Base64("r0ot.")}")
        Log.i("UserDao", "prueba123 → ${HashUtil.sha512Base64("prueba123")}")
    }

    fun findByUsername(username: String): UserRecord? = users[username.trim().lowercase()]
}

