package mx.ipn.upiicsa.programacionmovil.citas.services

import android.util.Log
import mx.ipn.upiicsa.programacionmovil.citas.crypto.HashUtil
import mx.ipn.upiicsa.programacionmovil.citas.data.dao.UserDao

class AuthService(
    private val userDao: UserDao = UserDao()
) {
    fun validateCredentials(username: String, rawPassword: String): Boolean {
        val user = userDao.findByUsername(username.trim()) ?: return false
        val inputHash = HashUtil.sha512Base64(rawPassword.trim())


        Log.i("AuthService", "Usuario: $username")
        Log.i("AuthService", "Hash calculado: $inputHash")
        Log.i("AuthService", "Hash esperado: ${user.passwordHashBase64}")

        return inputHash == user.passwordHashBase64
    }
}