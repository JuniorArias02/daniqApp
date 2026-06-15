package com.juniordev.daniq.core.common.storage

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

/**
 * Copia una imagen desde una URI externa (galería) a la carpeta interna de la aplicación
 * para que persista aunque se borre la original o se reinicie el dispositivo.
 */
fun guardarImagenInterna(context: Context, uri: Uri): String? {
    return try {
        val inputStream: InputStream? = context.contentResolver.openInputStream(uri)
        val nombreArchivo = "perfil_${System.currentTimeMillis()}.jpg"
        val file = File(context.filesDir, nombreArchivo)
        
        val outputStream = FileOutputStream(file)
        inputStream?.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }
        
        // Retornamos la ruta absoluta del archivo guardado
        file.absolutePath
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

fun borrarTodosLosArchivos(context: Context) {
    try {
        val files = context.filesDir.listFiles()
        files?.forEach { it.delete() }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}
