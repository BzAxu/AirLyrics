package com.andsi.airlyrics.core.model

/** Configurable whole-line transition; karaoke word-by-word ticks remain untouched. */
enum class LyricsTransitionPreset(val key: String) {
    FAST("fast"), NORMAL("normal"), SOFT("soft"), SLOW("slow"), CUSTOM("custom");
    companion object {
        fun fromKey(key: String?): LyricsTransitionPreset = entries.firstOrNull { it.key == key } ?: NORMAL
    }
}

enum class LyricsTransitionEasing(val key: String) {
    SOFT("soft"), SMOOTH("smooth"), LINEAR("linear"), OVERSHOOT("overshoot"),
    ELASTIC("elastic"), BOUNCE("bounce");
    companion object {
        fun fromKey(key: String?): LyricsTransitionEasing = entries.firstOrNull { it.key == key } ?: SMOOTH
    }
}

data class LyricsTransitionSettings(
    val blurEnabled: Boolean = true,
    val slideEnabled: Boolean = true,
    val scaleEnabled: Boolean = false,
    val rotateEnabled: Boolean = false,
    val fadeEnabled: Boolean = true,
    val durationMs: Int = 320,
    val blurRadius: Int = 12,
    val slideDistanceDp: Int = 18,
    val startScalePercent: Int = 92,
    val startRotationDegrees: Int = 3,
    val easing: LyricsTransitionEasing = LyricsTransitionEasing.SOFT,
    val preset: LyricsTransitionPreset = LyricsTransitionPreset.NORMAL,
) {
    fun normalized() = copy(
        durationMs = durationMs.coerceIn(100, 1200),
        blurRadius = blurRadius.coerceIn(0, 24),
        slideDistanceDp = slideDistanceDp.coerceIn(0, 48),
        startScalePercent = startScalePercent.coerceIn(70, 100),
        startRotationDegrees = startRotationDegrees.coerceIn(0, 12),
    )

    companion object {
        fun forPreset(preset: LyricsTransitionPreset): LyricsTransitionSettings = when (preset) {
            LyricsTransitionPreset.FAST -> LyricsTransitionSettings(
                blurEnabled = false, slideEnabled = true, fadeEnabled = true,
                durationMs = 180, slideDistanceDp = 10, easing = LyricsTransitionEasing.SMOOTH, preset = preset,
            )
            LyricsTransitionPreset.NORMAL -> LyricsTransitionSettings(preset = preset)
            LyricsTransitionPreset.SOFT -> LyricsTransitionSettings(
                scaleEnabled = true, durationMs = 480, blurRadius = 16,
                startScalePercent = 95, easing = LyricsTransitionEasing.SOFT, preset = preset,
            )
            LyricsTransitionPreset.SLOW -> LyricsTransitionSettings(
                scaleEnabled = true, rotateEnabled = true, durationMs = 720, blurRadius = 20,
                slideDistanceDp = 24, startScalePercent = 90, startRotationDegrees = 4,
                easing = LyricsTransitionEasing.ELASTIC, preset = preset,
            )
            LyricsTransitionPreset.CUSTOM -> LyricsTransitionSettings(preset = preset)
        }
    }
}
