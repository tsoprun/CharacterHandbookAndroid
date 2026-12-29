package hr.algebra.dnd5e.framework

import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException

fun Throwable.toUserMessage(): String = when (this) {
    is HttpException -> {
        val body = response()?.errorBody()?.string()
        runCatching { JSONObject(body ?: "").getString("message") }
            .getOrDefault("Server error")
    }
    is IOException -> "No connection to server"
    else -> "Error, contact support"
}