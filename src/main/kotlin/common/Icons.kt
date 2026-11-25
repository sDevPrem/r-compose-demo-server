package com.sdevprem.common

import androidx.compose.remote.creation.dsl.RcCanvasScope
import androidx.compose.remote.creation.dsl.RcPaintStyle
import androidx.compose.remote.creation.dsl.RcStrokeCap
import androidx.compose.remote.creation.dsl.RcStrokeJoin
import androidx.compose.remote.creation.dsl.setStrokeCap
import androidx.compose.remote.creation.dsl.setStrokeJoin
import androidx.compose.remote.creation.dsl.setStyle

fun RcCanvasScope.drawSearchIcon(s: Float, color: Int) {
    stroke(color, s * 0.09f)
    drawCircle(s * 0.43f, s * 0.43f, s * 0.27f)
    drawLine(s * 0.63f, s * 0.63f, s * 0.86f, s * 0.86f)
}

fun RcCanvasScope.drawBellIcon(s: Float, color: Int, dotColor: Int) {
    stroke(color, s * 0.08f)
    val bell = remotePath(s * 0.18f, s * 0.74f)
    bell.lineTo(s * 0.27f, s * 0.62f)
    bell.lineTo(s * 0.27f, s * 0.44f)
    bell.quadTo(s * 0.27f, s * 0.18f, s * 0.5f, s * 0.18f)
    bell.quadTo(s * 0.73f, s * 0.18f, s * 0.73f, s * 0.44f)
    bell.lineTo(s * 0.73f, s * 0.62f)
    bell.lineTo(s * 0.82f, s * 0.74f)
    bell.close()
    drawPath(bell.getPath())
    drawLine(s * 0.42f, s * 0.86f, s * 0.58f, s * 0.86f)
    // Unread indicator
    fill(dotColor)
    drawCircle(s * 0.78f, s * 0.2f, s * 0.13f)
}

fun RcCanvasScope.drawPersonIcon(s: Float, color: Int) {
    stroke(color, s * 0.1f)
    drawCircle(s * 0.5f, s * 0.34f, s * 0.17f)
    val shoulders = remotePath(s * 0.18f, s * 0.86f)
    shoulders.quadTo(s * 0.18f, s * 0.6f, s * 0.5f, s * 0.6f)
    shoulders.quadTo(s * 0.82f, s * 0.6f, s * 0.82f, s * 0.86f)
    drawPath(shoulders.getPath())
}

fun RcCanvasScope.drawProfileIcon(s: Float, color: Int) {
    stroke(color, s * 0.08f)
    drawCircle(s * 0.5f, s * 0.5f, s * 0.42f)
    drawCircle(s * 0.5f, s * 0.4f, s * 0.13f)
    val shoulders = remotePath(s * 0.24f, s * 0.8f)
    shoulders.quadTo(s * 0.3f, s * 0.6f, s * 0.5f, s * 0.6f)
    shoulders.quadTo(s * 0.7f, s * 0.6f, s * 0.76f, s * 0.8f)
    drawPath(shoulders.getPath())
}

fun RcCanvasScope.drawCupIcon(s: Float, color: Int) {
    stroke(color, s * 0.08f)
    val cup = remotePath(s * 0.16f, s * 0.28f)
    cup.lineTo(s * 0.7f, s * 0.28f)
    cup.lineTo(s * 0.66f, s * 0.74f)
    cup.lineTo(s * 0.2f, s * 0.74f)
    cup.close()
    drawPath(cup.getPath())
    val handle = remotePath(s * 0.69f, s * 0.38f)
    handle.quadTo(s * 0.9f, s * 0.38f, s * 0.88f, s * 0.52f)
    handle.quadTo(s * 0.86f, s * 0.64f, s * 0.67f, s * 0.64f)
    drawPath(handle.getPath())
    drawLine(s * 0.1f, s * 0.88f, s * 0.78f, s * 0.88f)
}

fun RcCanvasScope.drawUtensilsIcon(s: Float, color: Int) {
    stroke(color, s * 0.08f)
    // Knife
    drawLine(s * 0.22f, s * 0.88f, s * 0.82f, s * 0.2f)
    val blade = remotePath(s * 0.82f, s * 0.2f)
    blade.quadTo(s * 0.88f, s * 0.36f, s * 0.66f, s * 0.42f)
    drawPath(blade.getPath())
    // Fork
    drawLine(s * 0.78f, s * 0.88f, s * 0.3f, s * 0.34f)
    drawLine(s * 0.3f, s * 0.34f, s * 0.14f, s * 0.18f)
    drawLine(s * 0.3f, s * 0.34f, s * 0.24f, s * 0.12f)
    drawLine(s * 0.3f, s * 0.34f, s * 0.08f, s * 0.28f)
}

fun RcCanvasScope.drawTagIcon(s: Float, color: Int) {
    stroke(color, s * 0.08f)
    val tag = remotePath(s * 0.14f, s * 0.14f)
    tag.lineTo(s * 0.5f, s * 0.14f)
    tag.lineTo(s * 0.88f, s * 0.52f)
    tag.lineTo(s * 0.52f, s * 0.88f)
    tag.lineTo(s * 0.14f, s * 0.5f)
    tag.close()
    drawPath(tag.getPath())
    fill(color)
    drawCircle(s * 0.33f, s * 0.33f, s * 0.07f)
}

fun RcCanvasScope.drawFlameIcon(s: Float, color: Int) {
    stroke(color, s * 0.11f)
    val flame = remotePath(s * 0.5f, s * 0.08f)
    flame.quadTo(s * 0.88f, s * 0.42f, s * 0.8f, s * 0.68f)
    flame.quadTo(s * 0.72f, s * 0.92f, s * 0.5f, s * 0.92f)
    flame.quadTo(s * 0.28f, s * 0.92f, s * 0.2f, s * 0.68f)
    flame.quadTo(s * 0.14f, s * 0.42f, s * 0.5f, s * 0.08f)
    flame.close()
    drawPath(flame.getPath())
}

fun RcCanvasScope.drawMinusIcon(s: Float, color: Int) {
    stroke(color, s * 0.13f)
    drawLine(s * 0.12f, s * 0.5f, s * 0.88f, s * 0.5f)
}

fun RcCanvasScope.drawPlusIcon(s: Float, color: Int) {
    stroke(color, s * 0.13f)
    drawLine(s * 0.5f, s * 0.12f, s * 0.5f, s * 0.88f)
    drawLine(s * 0.12f, s * 0.5f, s * 0.88f, s * 0.5f)
}

fun RcCanvasScope.drawPlayBadge(s: Float, colorInk: Int) {
    fill(0xF2FFFFFF.toInt())
    drawCircle(s * 0.5f, s * 0.5f, s * 0.5f)
    fill(colorInk)
    val triangle = remotePath(s * 0.4f, s * 0.3f)
    triangle.lineTo(s * 0.72f, s * 0.5f)
    triangle.lineTo(s * 0.4f, s * 0.7f)
    triangle.close()
    drawPath(triangle.getPath())
}

fun RcCanvasScope.stroke(color: Int, width: Float) {
    applyPaint {
        setStyle(RcPaintStyle.Stroke)
        setColor(color)
        setStrokeWidth(width)
        setStrokeCap(RcStrokeCap.Round)
        setStrokeJoin(RcStrokeJoin.Round)
    }
}

fun RcCanvasScope.fill(color: Int) {
    applyPaint {
        setStyle(RcPaintStyle.Fill)
        setColor(color)
    }
}


