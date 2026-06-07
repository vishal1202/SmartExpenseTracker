package com.vishaltulsani.smartexpensetracker.network

import com.vishaltulsani.smartexpensetracker.ai.ParsedExpense
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

class OpenAIService(
    private val apiKey: String,
    private val httpClient: HttpClient = createHttpClient(),
) {
    suspend fun parseExpenseInput(input: String): ParsedExpense {
        require(apiKey.isNotBlank()) {
            "OpenAI API key is missing. Add OPENAI_API_KEY to local.properties."
        }

        val response = httpClient.post("https://api.openai.com/v1/chat/completions") {
            contentType(ContentType.Application.Json)
            header("Authorization", "Bearer $apiKey")
            setBody(
                OpenAIRequest(
                    model = "gpt-4o-mini",
                    messages = listOf(
                        Message(
                            role = "system",
                            content = """
                                You extract expense details from natural language.
                                Return ONLY valid JSON with keys:
                                amount (number), category (string), merchant (string), description (string).
                                Categories must be one of:
                                Food, Transport, Shopping, Entertainment, Bills, Health, Travel, Other.
                                If currency is mentioned in rupees/INR, keep amount as a number only.
                            """.trimIndent(),
                        ),
                        Message(
                            role = "user",
                            content = input,
                        ),
                    ),
                    temperature = 0.2,
                    responseFormat = ResponseFormat(type = "json_object"),
                ),
            )
        }.body<OpenAIResponse>()

        val content = response.choices.firstOrNull()?.message?.content
            ?: throw IllegalStateException("OpenAI returned an empty response.")

        return Json {
            ignoreUnknownKeys = true
            isLenient = true
        }.decodeFromString<ParsedExpense>(content)
    }

    fun close() {
        httpClient.close()
    }

    companion object {
        private fun createHttpClient(): HttpClient = HttpClient {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        encodeDefaults = true
                    },
                )
            }
        }
    }
}

@Serializable
private data class OpenAIRequest(
    val model: String,
    val messages: List<Message>,
    val temperature: Double,
    @SerialName("response_format")
    val responseFormat: ResponseFormat,
)

@Serializable
private data class Message(
    val role: String,
    val content: String,
)

@Serializable
private data class ResponseFormat(
    val type: String,
)

@Serializable
private data class OpenAIResponse(
    val choices: List<Choice>,
)

@Serializable
private data class Choice(
    val message: Message,
)
