package takagi.ru.monica.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

import androidx.compose.ui.unit.sp

/**
 * Miuix（HyperOS / MIUI）设计令牌到 Material 3 语义的映射层。
 *
 * 目的：在不改动任何既有组件调用点的前提下，让 [MonicaTheme] 能整体切换到一个
 * Miuix 外观。M3 的视觉全部来自 MaterialTheme 的 colorScheme / typography / shapes，
 * 因此在这里把 Miuix 的色板、字号层级与圆角换算出来，即可全局生效。
 *
 * 数值取自 Miuix v0.9.4 的 `lightColorScheme()` / `darkColorScheme()` 与 `TextStyles.kt`。
 */
internal object MiuixTokens {

    // ---------- 圆角（Miuix 卡片 16dp、按钮 12dp 基线）----------
    val CardCorner: Dp = 16.dp
    val ButtonCorner: Dp = 12.dp
    val SheetCorner: Dp = 28.dp
    val FieldCorner: Dp = 12.dp

    // ---------- 字号（Miuix TextStyles 的 14 档）----------
    val Main: androidx.compose.ui.unit.TextUnit = 17.sp
    val Body1 = 16.sp
    val Body2 = 14.sp
    val ButtonText = 17.sp
    val Footnote1 = 13.sp
    val Footnote2 = 11.sp
    val Headline2 = 16.sp
    val Subtitle = 14.sp
    val Title1 = 32.sp
    val Title2 = 24.sp
    val Title3 = 20.sp
    val Title4 = 18.sp
}

/** 当前是否处于 Miuix 风格。组件层如需特殊处理可直接读取。 */
val LocalMiuixStyle = staticCompositionLocalOf { false }

/**
 * 以当前调色板为种子，重铺 Miuix 的语义层次。
 *
 * 只覆盖「影响整体观感」的槽位，用户自定义的品牌色与错误色一律保留；
 * 未覆盖的槽位沿用原方案，保证任何预设配色（含 Monet 动态取色）切到 Miuix 后依然自洽。
 *
 * 映射原则（与 Miuix 自身一致）：
 * - `background` 是页面底色，`surface` 是列表承载面，`surfaceContainer*` 逐级抬升；
 * - 次要文字用 `onSurfaceVariant`，取更低的 alpha（Miuix 的 onSurfaceSecondary）；
 * - 分隔线走 `outlineVariant`，比 M3 更细更淡。
 */
internal fun miuixColorScheme(base: ColorScheme, dark: Boolean, oled: Boolean): ColorScheme {
    val adjusted = base.copy(
        // Miuix 的承载面层次比 M3 更平：卡片与页面几乎同色，靠分隔线区分。
        surfaceVariant = if (dark) base.surfaceContainerHigh else base.surfaceContainerHigh,
        onSurfaceVariant = if (dark) {
            base.onSurface.copy(alpha = 0.65f)
        } else {
            base.onSurface.copy(alpha = 0.60f)
        },
        // 容器色统一走中性，避免次要按钮抢品牌色（Miuix 的 secondary 是中性灰）。
        secondaryContainer = base.surfaceContainerHigh,
        onSecondaryContainer = base.onSurface.copy(alpha = 0.85f),
        // 分隔/描边更淡。
        outline = if (dark) base.outline.copy(alpha = 0.80f) else base.outline.copy(alpha = 0.85f),
        outlineVariant = if (dark) base.outline.copy(alpha = 0.45f) else base.outlineVariant.copy(alpha = 0.70f),
        surfaceTint = base.primary,
    )
    return if (dark && oled) adjusted.withMiuixPureBlack() else adjusted
}

/**
 * OLED 纯黑在 Miuix 风格下的等价处理：页面与承载面压到纯黑，
 * 抬升面保留极弱层次，结构靠 outline 而非底色区分。
 */
private fun ColorScheme.withMiuixPureBlack(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceVariant = Color.Black,
    surfaceContainer = Color.Black,
    surfaceContainerLow = Color.Black,
    surfaceContainerLowest = Color.Black,
    surfaceContainerHigh = Color(0xFF101010),
    surfaceContainerHighest = Color(0xFF161616),
    surfaceBright = Color(0xFF1C1C1C),
    surfaceDim = Color.Black,
)

/**
 * Miuix 的 14 档字号映射到 M3 的 15 档 typography。
 * 关键差异：Miuix 正文更大（17sp）、标题更收敛，不使用 M3 的巨大 display 字号。
 */
internal val MiuixTypography: Typography = Typography(
    displayLarge = TextStyle(fontSize = MiuixTokens.Title1, lineHeight = 40.sp),
    displayMedium = TextStyle(fontSize = MiuixTokens.Title2, lineHeight = 32.sp),
    displaySmall = TextStyle(fontSize = MiuixTokens.Title2, lineHeight = 32.sp),

    headlineLarge = TextStyle(fontSize = MiuixTokens.Title3, lineHeight = 28.sp),
    headlineMedium = TextStyle(fontSize = MiuixTokens.Title4, lineHeight = 26.sp),
    headlineSmall = TextStyle(fontSize = MiuixTokens.Main, fontWeight = FontWeight.SemiBold, lineHeight = 24.sp),

    titleLarge = TextStyle(fontSize = MiuixTokens.Title4, fontWeight = FontWeight.Medium, lineHeight = 24.sp),
    titleMedium = TextStyle(fontSize = MiuixTokens.Headline2, fontWeight = FontWeight.Medium, lineHeight = 22.sp),
    titleSmall = TextStyle(fontSize = MiuixTokens.Subtitle, fontWeight = FontWeight.Medium, lineHeight = 20.sp),

    bodyLarge = TextStyle(fontSize = MiuixTokens.Main, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontSize = MiuixTokens.Body1, lineHeight = 22.sp),
    bodySmall = TextStyle(fontSize = MiuixTokens.Body2, lineHeight = 20.sp),

    labelLarge = TextStyle(fontSize = MiuixTokens.ButtonText, fontWeight = FontWeight.Medium, lineHeight = 22.sp),
    labelMedium = TextStyle(fontSize = MiuixTokens.Footnote1, fontWeight = FontWeight.Medium, lineHeight = 18.sp),
    labelSmall = TextStyle(fontSize = MiuixTokens.Footnote2, fontWeight = FontWeight.Medium, lineHeight = 16.sp),
)

/**
 * Miuix 的圆角比 M3 更克制：大面 16dp、按钮 12dp、弹层 28dp。
 */
internal val MiuixShapes: Shapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(MiuixTokens.FieldCorner),
    medium = RoundedCornerShape(MiuixTokens.ButtonCorner),
    large = RoundedCornerShape(MiuixTokens.CardCorner),
    extraLarge = RoundedCornerShape(MiuixTokens.SheetCorner),
)