package com.example.myapplication.ui

import android.os.Build
import android.view.HapticFeedbackConstants
import android.view.View
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView

@Composable
fun Modifier.pressScale(source: MutableInteractionSource, to: Float = 0.97f): Modifier {
    val pressed by source.collectIsPressedAsState()
    val view = LocalView.current
    LaunchedEffect(pressed) {
        if (pressed) view.performHaptic(HapticStyle.LIGHT)
    }
    val scale by animateFloatAsState(if (pressed) to else 1f,
        tween(160, easing = CubicBezierEasing(0.23f, 1f, 0.32f, 1f)), label = "press")
    return graphicsLayer { scaleX = scale; scaleY = scale }
}

enum class HapticStyle { LIGHT, CONFIRM, REJECT }

fun View.performHaptic(style: HapticStyle = HapticStyle.LIGHT) {
    val constant = when (style) {
        HapticStyle.LIGHT -> HapticFeedbackConstants.CLOCK_TICK
        HapticStyle.CONFIRM -> if (Build.VERSION.SDK_INT >= 30) HapticFeedbackConstants.CONFIRM
            else HapticFeedbackConstants.LONG_PRESS
        HapticStyle.REJECT -> if (Build.VERSION.SDK_INT >= 30) HapticFeedbackConstants.REJECT
            else HapticFeedbackConstants.LONG_PRESS
    }
    performHapticFeedback(constant)
}
