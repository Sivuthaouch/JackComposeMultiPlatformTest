package com.core.designsystem

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

val LocalLYTColor = staticCompositionLocalOf {
    AppColorScheme(
        primary = Color.Unspecified,
        secondary = Color.Unspecified,
        black = Color.Unspecified,
        background = Color.Unspecified,
        border = Color.Unspecified,
        white = Color.Unspecified,
        disable = Color.Unspecified,
        error = Color.Unspecified,
        warning = Color.Unspecified,
        info = Color.Unspecified,
        success = Color.Unspecified,
        title = Color.Unspecified,
        subtitle = Color.Unspecified,
        primary100 = Color.Unspecified,
        primary200 = Color.Unspecified,
        primary300 = Color.Unspecified,
        primary400 = Color.Unspecified,
        primary500 = Color.Unspecified,
        primary600 = Color.Unspecified,
        primary700 = Color.Unspecified,
        primary800 = Color.Unspecified,
        primary900 = Color.Unspecified,
        primary1000 = Color.Unspecified,
        secondary100 = Color.Unspecified,
        secondary200 = Color.Unspecified,
        secondary300 = Color.Unspecified,
        secondary400 = Color.Unspecified,
        secondary500 = Color.Unspecified,
        secondary600 = Color.Unspecified,
        secondary700 = Color.Unspecified,
        secondary800 = Color.Unspecified,
        secondary900 = Color.Unspecified,
        secondary1000 = Color.Unspecified,
        orange100 = Color.Unspecified,
        orange200 = Color.Unspecified,
        orange300 = Color.Unspecified,
        orange400 = Color.Unspecified,
        orange500 = Color.Unspecified,
        orange600 = Color.Unspecified,
        orange700 = Color.Unspecified,
        orange800 = Color.Unspecified,
        orange900 = Color.Unspecified,
        orange1000 = Color.Unspecified,
        red100 = Color.Unspecified,
        red200 = Color.Unspecified,
        red300 = Color.Unspecified,
        red400 = Color.Unspecified,
        red500 = Color.Unspecified,
        red600 = Color.Unspecified,
        red700 = Color.Unspecified,
        red800 = Color.Unspecified,
        red900 = Color.Unspecified,
        red1000 = Color.Unspecified,
        green100 = Color.Unspecified,
        green200 = Color.Unspecified,
        green300 = Color.Unspecified,
        green400 = Color.Unspecified,
        green500 = Color.Unspecified,
        green600 = Color.Unspecified,
        green700 = Color.Unspecified,
        green800 = Color.Unspecified,
        green900 = Color.Unspecified,
        green1000 = Color.Unspecified,
        brown100 = Color.Unspecified,
        brown200 = Color.Unspecified,
        brown300 = Color.Unspecified,
        brown400 = Color.Unspecified,
        brown500 = Color.Unspecified,
        brown600 = Color.Unspecified,
        brown700 = Color.Unspecified,
        brown800 = Color.Unspecified,
        brown900 = Color.Unspecified,
        brown1000 = Color.Unspecified,
        grey100 = Color.Unspecified,
        grey200 = Color.Unspecified,
        grey300 = Color.Unspecified,
        grey400 = Color.Unspecified,
        grey500 = Color.Unspecified,
        grey600 = Color.Unspecified,
        grey700 = Color.Unspecified,
        grey800 = Color.Unspecified,
        grey900 = Color.Unspecified,
        grey1000 = Color.Unspecified,
    )
}

val LocalLYTTypography = staticCompositionLocalOf {
    LYTTypography(
        regular12 = TextStyle.Default,
        medium12 = TextStyle.Default,
        semibold12 = TextStyle.Default,
        bold12 = TextStyle.Default,
        regular14 = TextStyle.Default,
        medium14 = TextStyle.Default,
        semibold14 = TextStyle.Default,
        bold14 = TextStyle.Default,
        regular16 = TextStyle.Default,
        medium16 = TextStyle.Default,
        semibold16 = TextStyle.Default,
        bold16 = TextStyle.Default,
        regular18 = TextStyle.Default,
        medium18 = TextStyle.Default,
        semibold18 = TextStyle.Default,
        bold18 = TextStyle.Default,
        regular22 = TextStyle.Default,
        medium22 = TextStyle.Default,
        semibold22 = TextStyle.Default,
        bold22 = TextStyle.Default,
        regular24 = TextStyle.Default,
        medium24 = TextStyle.Default,
        semibold24 = TextStyle.Default,
        bold24 = TextStyle.Default,
    )
}

@Composable
fun LYTTheme(
    content: @Composable () -> Unit,
) {
    val colorScheme = LYTColorScheme
    val typography = LYTTypography(
        regular12 = Regular12,
        medium12 = Medium12,
        semibold12 = SemiBold12,
        bold12 = Bold12,
        regular14 = Regular14,
        medium14 = Medium14,
        semibold14 = SemiBold14,
        bold14 = Bold14,
        regular16 = Regular16,
        medium16 = Medium16,
        semibold16 = SemiBold16,
        bold16 = Bold16,
        regular18 = Regular18,
        medium18 = Medium18,
        semibold18 = SemiBold18,
        bold18 = Bold18,
        regular22 = Regular22,
        medium22 = Medium22,
        semibold22 = SemiBold22,
        bold22 = Bold22,
        regular24 = Regular24,
        medium24 = Medium24,
        semibold24 = SemiBold24,
        bold24 = Bold24,
    )
    CompositionLocalProvider(
        LocalLYTColor provides colorScheme,
        LocalLYTTypography provides typography,
        LocalTextSelectionColors provides TextSelectionColors(
            handleColor = colorScheme.primary,
            backgroundColor = colorScheme.primary.copy(alpha = 0.2f),
        ),
    ) {
        content()
    }
}

object LYTTheme {
    val colors: AppColorScheme
        @Composable
        get() = LocalLYTColor.current

    val typography: LYTTypography
        @Composable
        get() = LocalLYTTypography.current
}

val WindowInsets.Companion.none: WindowInsets
    @Stable
    get() = WindowInsets(left = 0, top = 0, right = 0, bottom = 0)
