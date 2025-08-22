package com.example.alarmapp.ui

import org.junit.rules.TestWatcher
import org.junit.runner.Description
import androidx.test.runner.screenshot.Screenshot
import java.io.File
import java.io.FileOutputStream
import android.graphics.Bitmap
import androidx.test.platform.app.InstrumentationRegistry

class ScreenshotOnFailureRule : TestWatcher() {
    override fun failed(e: Throwable?, description: Description) {
        val capture = Screenshot.capture()
        val bitmap = capture.bitmap
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val dir = File(context.getExternalFilesDir(null), "failure_screenshots")
        dir.mkdirs()
        val file = File(dir, "${description.methodName}.png")
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
    }
}
