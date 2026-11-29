package com.jaystings.tribreathekotlin

import android.content.pm.ActivityInfo
import android.graphics.Color
import android.os.Bundle
import android.util.DisplayMetrics
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    var Cx: Float = 0f
    var Cy: Float = 0f

    private val height = 500f

    public override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        @Suppress("DEPRECATION")
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        val metrics = DisplayMetrics()
        @Suppress("DEPRECATION")
        windowManager.defaultDisplay.getMetrics(metrics)

        Cx = (metrics.widthPixels / 2).toFloat()
        Cy = (metrics.heightPixels / 2).toFloat()

        val message = Note("Breathe In", Cx, Cy + 200f)

        // Create the array of vertices in order which they are highlighted.
        val circles: Array<Vertex?> = arrayOfNulls(12)
        circles[0] = Vertex(Cx, Cy, Color.RED)
        circles[6] = Vertex(Cx, Cy - height, Color.DKGRAY)
        var cirCount = 1
        for (pair in 1..5) {
            val posX = Cx + (height * pair) / 15
            val negX = Cx - (height * pair) / 15
            val y = Cy - (height * pair) / 5
            if (pair == 5) {
                circles[cirCount] = Vertex(negX, y, Color.DKGRAY)
                circles[12 - cirCount] = Vertex(posX, y, Color.BLUE)
                continue
            }
            circles[cirCount] = Vertex(negX, y, Color.RED)
            circles[12 - cirCount] = Vertex(posX, y, Color.BLUE)
            cirCount++
        }

        val web = Web(this, circles, message)
        setContentView(web)
    }
}