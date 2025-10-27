package com.example.duck_hunting

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.util.Log
import android.view.View

class GameView : View {
    private var paint : Paint = Paint()
    private var width : Int = 0
    private var height : Int = 0

    private lateinit var duck : Bitmap
    private lateinit var duckRect : Rect

    constructor(context : Context, width : Int, height : Int ) : super( context ) {
        this.width = width
        this.height = height

        paint.strokeWidth = 20f
        paint.color = Color.BLACK
        paint.isAntiAlias = true

        duck = BitmapFactory.decodeResource( resources, R.drawable.duck )
        var scale : Float = width.toFloat()  / ( 5 * duck.width )
        duckRect = Rect( width - width / 5,0,width,(duck.height * scale).toInt() )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        Log.w( "MainActivity", "Inside onDraw" )

        // draw the cannon
        // canvas.drawCircle( 250f, 250f, 100f, paint )
        canvas.drawCircle( 0f, height.toFloat(), 100f, paint )
        canvas.drawLine( 0f,height.toFloat(),
            200f,height - 200f, paint)

        // draw the duck
        canvas.drawBitmap( duck, null, duckRect, paint )
    }
}