package com.core.network

import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.statement.HttpResponse

suspend inline fun <reified T: Any, reified E: Any> handleRequest(
    execute: suspend () -> HttpResponse
): NetworkResult<T, E> {
    return try {
        val response = execute()
        NetworkResult.Success(data = response.body())
    } catch (exception: RedirectResponseException) {
        NetworkResult.Error(errorData = exception.response.body())
    } catch (exception: ClientRequestException) {
        NetworkResult.Error(errorData = exception.response.body())
    } catch (exception: ServerResponseException) {
        NetworkResult.Error(errorData = exception.response.body())
    } catch (exception: Exception) {
        NetworkResult.Exception(exception)
    }
}