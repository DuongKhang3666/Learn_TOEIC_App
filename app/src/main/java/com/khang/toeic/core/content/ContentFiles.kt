package com.khang.toeic.core.content

import android.content.Context
import android.net.Uri
import java.io.File

/**
 * Media of imported content packs lives under files/content/ (spec 5.12); bundled media lives
 * in assets/. Imported files win so a pack can ship its own pictures and recordings.
 */
object ContentFiles {
    fun root(context: Context): File = File(context.filesDir, "content")

    /** Coil model for a Part 1 picture: an imported file, else the bundled asset. */
    fun imageModel(context: Context, imageRef: String): Any =
        File(root(context), "images/$imageRef").takeIf { it.isFile } ?: "file:///android_asset/images/$imageRef"

    /** Whether a Part 1 picture exists (imported pack or bundled asset); else the UI shows its description. */
    fun imageAvailable(context: Context, imageRef: String): Boolean =
        File(root(context), "images/$imageRef").isFile ||
            runCatching { context.assets.open("images/$imageRef").close() }.isSuccess

    /** Media3 URI for a group's audioRef (relative to the pack root or to audio/). */
    fun audioUri(context: Context, ref: String): String =
        listOf(File(root(context), ref), File(root(context), "audio/$ref"))
            .firstOrNull { it.isFile }
            ?.let { Uri.fromFile(it).toString() }
            ?: "asset:///$ref"
}
