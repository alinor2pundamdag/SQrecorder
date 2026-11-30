package com.alinor.sqrecorder.asr

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/** Platform/model-neutral translation contract; implementations may wrap Marian MT or a platform model. */
fun interface TranslationBackend {
    suspend fun translate(text: String, targetLanguageTag: String): String
}

/** No network/model is silently selected; inject a backend matching the app's privacy/offline policy. */
class TranslationEngine(private val backend: TranslationBackend) {
    fun translate(text: String, targetLang: String): Flow<String> = flow {
        require(text.isNotBlank()) { "Text to translate must not be blank" }
        val language = targetLang.trim()
        require(language.matches(Regex("^[A-Za-z]{2,8}(-[A-Za-z0-9]{1,8})*$"))) {
            "targetLang must be a BCP-47-like language tag"
        }
        emit(backend.translate(text, language))
    }
}

/** Adapter boundary for JNI Marian MT; model loading and native ownership stay outside this API. */
fun interface MarianMtRuntime {
    suspend fun translateText(text: String, targetLanguageTag: String): String
}

class MarianMtTranslationBackend(private val runtime: MarianMtRuntime) : TranslationBackend {
    override suspend fun translate(text: String, targetLanguageTag: String): String =
        runtime.translateText(text, targetLanguageTag)
}
