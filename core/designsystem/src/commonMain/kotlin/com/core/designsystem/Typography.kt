package com.core.designsystem

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import org.jetbrains.compose.resources.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.core.designsystem.generated.resources.Res
import com.core.designsystem.generated.resources.kantumruy_pro_bold
import com.core.designsystem.generated.resources.kantumruy_pro_medium
import com.core.designsystem.generated.resources.kantumruy_pro_regular
import com.core.designsystem.generated.resources.kantumruy_pro_semibold
import com.core.designsystem.generated.resources.poppins_bold
import com.core.designsystem.generated.resources.poppins_medium
import com.core.designsystem.generated.resources.poppins_regular
import com.core.designsystem.generated.resources.poppins_semibold

@Composable
fun englishFontFamily() = FontFamily(
    Font(
        resource = Res.font.poppins_regular,
        weight = FontWeight.Normal,
    ),
    Font(
        resource = Res.font.poppins_medium,
        weight = FontWeight.Medium,
    ),
    Font(
        resource = Res.font.poppins_semibold,
        weight = FontWeight.SemiBold,
    ),
    Font(
        resource = Res.font.poppins_bold,
        weight = FontWeight.Bold,
    ),
)

@Composable
fun khmerFontFamily() = FontFamily(
    Font(
        resource = Res.font.kantumruy_pro_regular,
        weight = FontWeight.Normal,
    ),
    Font(
        resource = Res.font.kantumruy_pro_medium,
        weight = FontWeight.Medium,
    ),
    Font(
        resource = Res.font.kantumruy_pro_semibold,
        weight = FontWeight.SemiBold,
    ),
    Font(
        resource = Res.font.kantumruy_pro_bold,
        weight = FontWeight.Bold,
    ),
)


internal val Regular12: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
    )

internal val Medium12: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
    )

internal val SemiBold12: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
    )

internal val Bold12: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
    )

internal val Regular14: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    )

internal val Medium14: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
    )

internal val SemiBold14: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
    )

internal val Bold14: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
    )

internal val Regular16: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
    )

internal val Medium16: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
    )

internal val SemiBold16: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
    )

internal val Bold16: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
    )

internal val Regular18: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
    )

internal val Medium18: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
    )

internal val SemiBold18: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
    )

internal val Bold18: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
    )

internal val Regular22: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
    )

internal val Medium22: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
    )

internal val SemiBold22: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
    )

internal val Bold22: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
    )

internal val Regular24: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
    )

internal val Medium24: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Medium,
        fontSize = 24.sp,
    )

internal val SemiBold24: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
    )

internal val Bold24: TextStyle
    @Composable get() = TextStyle(
        fontFamily = englishFontFamily(),
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
    )

@Immutable
data class LYTTypography(
    val regular12: TextStyle,
    val medium12: TextStyle,
    val semibold12: TextStyle,
    val bold12: TextStyle,
    val regular14: TextStyle,
    val medium14: TextStyle,
    val semibold14: TextStyle,
    val bold14: TextStyle,
    val regular16: TextStyle,
    val medium16: TextStyle,
    val semibold16: TextStyle,
    val bold16: TextStyle,
    val regular18: TextStyle,
    val medium18: TextStyle,
    val semibold18: TextStyle,
    val bold18: TextStyle,
    val regular22: TextStyle,
    val medium22: TextStyle,
    val semibold22: TextStyle,
    val bold22: TextStyle,
    val regular24: TextStyle,
    val medium24: TextStyle,
    val semibold24: TextStyle,
    val bold24: TextStyle,
)