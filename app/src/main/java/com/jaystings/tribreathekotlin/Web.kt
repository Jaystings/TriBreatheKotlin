package com.jaystings.tribreathekotlin

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

/**
 * Android platform web drawer. Utilizes hardware-independent Vertex class.
 * Animates clockwise, lighting each circle sequentially every second.
 * Created by James C Hastings on 2/13/2016.
 */

class Web : View {
    private val circlePaint = Paint().apply {
        isAntiAlias = true
    }
    private val textPaint = Paint().apply {
        isAntiAlias = true
        textSize = 64f
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
    }
    private val circles: Array<Vertex?>
    private var numSec = 0
    private var message: Note? = null

    constructor(context: Context?, attrs: AttributeSet?) : super(context, attrs) {
        circles = Array(12) { Vertex() }
        message = Note("Breathe In", 0f, 0f)
    }

    constructor(context: Context?, aCircles: Array<Vertex?>, aMessage: Note) : super(context) {
        circles = aCircles
        numSec = 0
        message = aMessage
    }

    public override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.BLACK)

        // Reset previous circle color
        val prevIndex = if (numSec > 0) numSec - 1 else 11
        circles[prevIndex]?.let { prevVertex ->
            when (prevVertex.color) {
                Color.CYAN -> prevVertex.color = Color.BLUE
                Color.WHITE -> prevVertex.color = Color.DKGRAY
                Color.MAGENTA -> prevVertex.color = Color.RED
            }
        }

        // Highlight current circle and update instruction message
        val currentVertex = circles[numSec]
        if (currentVertex != null) {
            when (currentVertex.color) {
                Color.RED -> {
                    currentVertex.color = Color.MAGENTA
                    message?.message = "Breathe In"
                }
                Color.DKGRAY -> {
                    currentVertex.color = Color.WHITE
                    message?.message = "Hold"
                }
                Color.BLUE -> {
                    currentVertex.color = Color.CYAN
                    message?.message = "Breathe Out"
                }
                Color.MAGENTA -> message?.message = "Breathe In"
                Color.WHITE -> message?.message = "Hold"
                Color.CYAN -> message?.message = "Breathe Out"
            }
        }

        // Draw all vertices
        for (vert in circles.indices) {
            circles[vert]?.let { vertex ->
                circlePaint.color = vertex.color
                canvas.drawCircle(
                    vertex.x, vertex.y,
                    vertex.size, circlePaint
                )
            }
        }

        // Draw instruction message at the bottom
        message?.let { msg ->
            val drawX = if (msg.x != 0f) msg.x else width / 2f
            val drawY = if (msg.y != 0f) msg.y else height - 100f
            canvas.drawText(msg.message ?: "", drawX, drawY, textPaint)
        }

        // Advance to next circle index
        numSec = (numSec + 1) % 12

        postInvalidateDelayed(1000)
    }
}