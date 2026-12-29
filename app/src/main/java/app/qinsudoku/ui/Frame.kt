package app.qinsudoku.ui

import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.drawable.Drawable

/** A panel with continuous ("squircle") corners; the curve eases into the straight edges. */
class Frame(fill: Int, private val radius: Float) : Drawable() {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = fill }
    private val path = Path()

    override fun draw(canvas: Canvas) {
        val l = bounds.left.toFloat()
        val t = bounds.top.toFloat()
        val r = bounds.right.toFloat()
        val d = bounds.bottom.toFloat()
        val k = minOf(radius * 1.35f, minOf(r - l, d - t) / 2f)
        val h = k * 0.245f
        path.rewind()
        path.moveTo(l + k, t)
        path.lineTo(r - k, t)
        path.cubicTo(r - h, t, r, t + h, r, t + k)
        path.lineTo(r, d - k)
        path.cubicTo(r, d - h, r - h, d, r - k, d)
        path.lineTo(l + k, d)
        path.cubicTo(l + h, d, l, d - h, l, d - k)
        path.lineTo(l, t + k)
        path.cubicTo(l, t + h, l + h, t, l + k, t)
        path.close()
        canvas.drawPath(path, paint)
    }

    override fun setAlpha(alpha: Int) {
        paint.alpha = alpha
    }

    override fun setColorFilter(colorFilter: ColorFilter?) {
        paint.colorFilter = colorFilter
    }

    @Deprecated("Deprecated in Java")
    override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
}
