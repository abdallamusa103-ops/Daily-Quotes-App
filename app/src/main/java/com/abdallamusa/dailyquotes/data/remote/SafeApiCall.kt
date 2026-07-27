package com.abdallamusa.dailyquotes.data.remote

import com.abdallamusa.dailyquotes.domain.model.Resource
import org.json.JSONObject
import retrofit2.Response
import java.io.IOException

suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): Resource<T> {
    try {
        val response = apiCall()
        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                return Resource.Success(body)
            }
        }
        
        // Parse error message
        val errorMessage = try {
            val errorString = response.errorBody()?.string()
            if (errorString != null) {
                val jsonObject = JSONObject(errorString)
                jsonObject.getString("message")
            } else {
                parseStatusCodeMessage(response.code())
            }
        } catch (e: Exception) {
            parseStatusCodeMessage(response.code())
        }

        return Resource.Error(errorMessage ?: "An unexpected error occurred")
    } catch (e: IOException) {
        return Resource.Error("No internet connection. Please check your network and try again.")
    } catch (e: Exception) {
        return Resource.Error(e.localizedMessage ?: "An unexpected error occurred")
    }
}

private fun parseStatusCodeMessage(code: Int): String {
    return when (code) {
        400 -> "Bad Request"
        401 -> "Unauthorized. Please login again."
        403 -> "Forbidden access."
        404 -> "Resource not found."
        500 -> "Internal Server Error."
        502 -> "Bad Gateway."
        503 -> "Service Unavailable."
        504 -> "Gateway Timeout."
        else -> "Error code: $code"
    }
}
