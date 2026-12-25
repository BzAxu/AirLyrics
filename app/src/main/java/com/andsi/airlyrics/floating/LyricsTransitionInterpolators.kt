package com.andsi.airlyrics.floating

import android.animation.TimeInterpolator
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.BounceInterpolator
import android.view.animation.DecelerateInterpolator
import android.view.animation.LinearInterpolator
import android.view.animation.OvershootInterpolator
import com.andsi.airlyrics.core.model.LyricsTransitionEasing
import kotlin.math.PI
import kotlin.math.pow
import kotlin.math.sin

internal object LyricsTransitionInterpolators {
    fun forEasing(easing: LyricsTransitionEasing): TimeInterpolator = when (easing) {
        LyricsTransitionEasing.SOFT -> DecelerateInterpolator(1.6f)
        LyricsTransitionEasing.SMOOTH -> AccelerateDecelerateInterpolator()
        LyricsTransitionEasing.LINEAR -> LinearInterpolator()
        LyricsTransitionEasing.OVERSHOOT -> OvershootInterpolator(1.5f)
        LyricsTransitionEasing.ELASTIC -> TimeInterpolator { input ->
            if (input == 0f || input == 1f) input
            else (2.0.pow(-10.0 * input) * sin((input - 0.075) * (2.0 * PI) / 0.3) + 1.0).toFloat()
        }
        LyricsTransitionEasing.BOUNCE -> BounceInterpolator()
    }
}
