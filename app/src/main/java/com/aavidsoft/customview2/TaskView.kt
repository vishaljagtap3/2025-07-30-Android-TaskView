package com.aavidsoft.customview2

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet

class TaskView(context: Context, attrs: AttributeSet?) :
    androidx.appcompat.widget.AppCompatTextView(context, attrs) {

    private var status = false
        set(value) {
            field = value
            if(value) {
                setTextColor(Color.GREEN)
            }
            else {
                setTextColor(Color.MAGENTA)
            }
        }

    init {
        setPadding(150, 16, 16, 16)
        setTextColor(Color.MAGENTA)

        setOnClickListener {
            status = !status
        }
    }

    constructor(context: Context) : this(context, null)

    private val paint = Paint()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        paint.strokeWidth = 5f
        paint.color = Color.RED
        canvas.drawLine(100F, 0F, 100F, height.toFloat(), paint)
        canvas.drawLine(120F, 0F, 120F, height.toFloat(), paint)
    }

}