package com.khang.toeic.core.database

import androidx.room.TypeConverter
import com.khang.toeic.core.model.Graphic
import com.khang.toeic.core.model.Passage
import com.khang.toeic.core.model.PracticeSpec
import com.khang.toeic.core.model.TranscriptLine
import kotlinx.serialization.json.Json
import java.time.LocalDate

/** Stores nested content structures as JSON text and dates as ISO strings (sortable). */
class Converters {

    @TypeConverter
    fun stringListToJson(value: List<String>): String = json.encodeToString(value)

    @TypeConverter
    fun jsonToStringList(value: String): List<String> = json.decodeFromString(value)

    @TypeConverter
    fun passagesToJson(value: List<Passage>): String = json.encodeToString(value)

    @TypeConverter
    fun jsonToPassages(value: String): List<Passage> = json.decodeFromString(value)

    @TypeConverter
    fun transcriptToJson(value: List<TranscriptLine>): String = json.encodeToString(value)

    @TypeConverter
    fun jsonToTranscript(value: String): List<TranscriptLine> = json.decodeFromString(value)

    @TypeConverter
    fun graphicToJson(value: Graphic?): String? = value?.let { json.encodeToString(it) }

    @TypeConverter
    fun jsonToGraphic(value: String?): Graphic? = value?.let { json.decodeFromString(it) }

    @TypeConverter
    fun practiceSpecsToJson(value: List<PracticeSpec>): String = json.encodeToString(value)

    @TypeConverter
    fun jsonToPracticeSpecs(value: String): List<PracticeSpec> = json.decodeFromString(value)

    @TypeConverter
    fun localDateToString(value: LocalDate?): String? = value?.toString()

    @TypeConverter
    fun stringToLocalDate(value: String?): LocalDate? = value?.let(LocalDate::parse)

    private companion object {
        val json = Json { ignoreUnknownKeys = true }
    }
}
