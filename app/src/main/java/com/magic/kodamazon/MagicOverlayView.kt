package com.magic.kodamazon

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.view.View
import kotlin.math.min

class MagicOverlayView(context: Context) : View(context) {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private var tx = -1f
    private var ty = -1f
    private var started = 0L
    private var running = false
    fun setTarget(x: Float, y: Float) { tx = x; ty = y; invalidate() }
    fun startShow() { if (tx < 0f) { tx = width * .5f; ty = height * .58f }; started = System.currentTimeMillis(); running = true; invalidate() }
    override fun onDraw(c: Canvas) {
        super.onDraw(c)
        if (!running) { if (tx < 0f) { p.color = Color.WHITE; p.textAlign = Paint.Align.CENTER; p.textSize = 15f; c.drawText("DOTKNIJ EKRANU, ABY USTAWIĆ EFEKT", width / 2f, height * .58f, p) }; return }
        val t = ((System.currentTimeMillis() - started) / 15000f).coerceIn(0f, 1f)
        if (t >= 1f) running = false
        val u = min(width, height) * .19f
        val x = tx; val y = ty
        if (t < .82f) { p.color = Color.argb((220 * (1f - t * .6f)).toInt(), 255, 190, 65); p.style = Paint.Style.STROKE; p.strokeWidth = 7f; c.drawRoundRect(RectF(x-u*.48f,y-u*.8f,x+u*.48f,y+u*.55f),22f,22f,p); p.style = Paint.Style.FILL }
        val cp = ((t - .18f) / .34f).coerceIn(0f,1f)
        if (cp > 0f && cp < 1f) {
            val cy = y + u * (.25f - cp * .55f); val s = u * (.25f + cp * .38f)
            p.color = Color.rgb(45,43,48); c.drawOval(RectF(x-s*.58f,cy,x+s*.58f,cy+s*1.1f),p); c.drawCircle(x,cy-s*.35f,s*.52f,p)
            val ears = android.graphics.Path().apply { moveTo(x-s*.48f,cy-s*.55f); lineTo(x-s*.42f,cy-s*1.05f); lineTo(x-s*.08f,cy-s*.7f); close(); moveTo(x+s*.48f,cy-s*.55f); lineTo(x+s*.42f,cy-s*1.05f); lineTo(x+s*.08f,cy-s*.7f); close() }; c.drawPath(ears,p)
            p.color = Color.WHITE; c.drawCircle(x-s*.18f,cy-s*.4f,s*.055f,p); c.drawCircle(x+s*.18f,cy-s*.4f,s*.055f,p)
            p.color = Color.rgb(255,170,35); c.drawRect(x+s*.48f,cy-s*.8f,x+s*.52f,cy-s*.05f,p); c.drawRect(x+s*.52f,cy-s*.78f,x+s*1.05f,cy-s*.48f,p)
        }
        val bp = ((t - .52f) / .20f).coerceIn(0f,1f)
        if (bp > 0f) { val bx=x+u*(.7f-bp*.15f); val by=y+u*(.25f+bp*.2f); p.color=Color.rgb(190,130,70); c.drawRoundRect(RectF(bx-u*.22f,by-u*.18f,bx+u*.22f,by+u*.18f),5f,5f,p); p.color=Color.rgb(255,190,70); c.drawRect(bx-3f,by-u*.18f,bx+3f,by+u*.18f,p); p.color=Color.DKGRAY; p.textAlign=Paint.Align.CENTER; p.textSize=u*.12f; c.drawText("amazon",bx,by+4f,p) }
        if (t > .76f) { p.color=Color.WHITE; p.textAlign=Paint.Align.CENTER; p.textSize=min(width,height)*.055f; p.isFakeBoldText=true; c.drawText("DELIVERED BY AMAZON",width/2f,height*.82f,p); p.isFakeBoldText=false }
        if (running) postInvalidateDelayed(33)
    }
}
