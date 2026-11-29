package com.jaystings.tribreathekotlin

/**
 * Cross-platform vertex class.
 * Created by James on 2/17/2016.
 */
class Vertex {
    var x: Float
        private set
    @JvmField
    val y: Float
    var size: Float = 0f
        private set

    // Android color code below.
    var color: Int

    constructor() {
        x = 0f
        y = 0f
        this.color = 0
    }

    constructor(aX: Float, aY: Float, aColor: Int) {
        x = aX
        y = aY
        this.color = aColor
        this.size = 30f
    }

    fun setX(aX: Int) {
        x = aX.toFloat()
    }
}
