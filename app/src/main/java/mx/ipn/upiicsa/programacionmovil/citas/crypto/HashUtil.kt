package mx.ipn.upiicsa.programacionmovil.citas.crypto

import java.security.MessageDigest
import android.util.Base64

object HashUtil {
    fun sha512Base64(input: String): String {
        val bytes = input.toByteArray(Charsets.UTF_8)
        val digest = MessageDigest.getInstance("SHA-512").digest(bytes)
        return Base64.encodeToString(digest, Base64.NO_WRAP)
    }
}