package takagi.ru.monica.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import top.yukonga.miuix.kmp.theme.Colors
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.defaultTextStyles

/**
 * 把 Monica 现有的 M3 调色板换算成 Miuix 的 [Colors]，让 Miuix 组件与 App 其它部分
 * 共用同一套品牌色，而不是退回 Miuix 默认蓝。
 *
 * 取色原则：
 * - 品牌色（primary / container 系列）直接沿用用户选择或动态取色的结果；
 * - Miuix 的 secondary 语义是中性控件底色，故取承载面而非 M3 的 secondary；
 * - 三档文字（onSurfaceSecondary / Summary / Actions）用 onSurface 递减 alpha 还原 Miuix 的层次；
 * - 分隔线走 dividerLine（比 M3 的 outline 更淡），保证列表、卡片之间是细线而不是色块。
 */
internal fun miuixColorsFrom(base: ColorScheme, dark: Boolean): Colors {
    val onSurface = base.onSurface
    val surfaceContainerHigh = base.surfaceContainerHigh

    return Colors(
        primary = base.primary,
        onPrimary = base.onPrimary,
        primaryVariant = base.primary,
        onPrimaryVariant = base.onPrimary.copy(alpha = 0.85f),
        error = base.error,
        onError = base.onError,
        errorContainer = base.errorContainer,
        onErrorContainer = base.onErrorContainer,
        disabledPrimary = base.primary.copy(alpha = 0.35f),
        disabledOnPrimary = base.onPrimary.copy(alpha = 0.60f),
        disabledPrimaryButton = base.primary.copy(alpha = 0.35f),
        disabledOnPrimaryButton = if (dark) base.onSurface.copy(alpha = 0.40f) else Color.White.copy(alpha = 0.80f),
        disabledPrimarySlider = base.primary.copy(alpha = 0.35f),
        primaryContainer = base.primaryContainer,
        onPrimaryContainer = base.onPrimaryContainer,
        // Miuix 的 secondary 用于中性控件底，不承担品牌语义。
        secondary = surfaceContainerHigh,
        onSecondary = onSurface,
        secondaryVariant = surfaceContainerHigh,
        onSecondaryVariant = onSurface.copy(alpha = 0.80f),
        disabledSecondary = surfaceContainerHigh.copy(alpha = 0.60f),
        disabledOnSecondary = onSurface.copy(alpha = 0.35f),
        disabledSecondaryVariant = surfaceContainerHigh.copy(alpha = 0.60f),
        disabledOnSecondaryVariant = onSurface.copy(alpha = 0.35f),
        secondaryContainer = surfaceContainerHigh,
        onSecondaryContainer = onSurface.copy(alpha = 0.75f),
        secondaryContainerVariant = surfaceContainerHigh,
        onSecondaryContainerVariant = onSurface.copy(alpha = 0.75f),
        tertiaryContainer = base.tertiaryContainer,
        onTertiaryContainer = base.onTertiaryContainer,
        tertiaryContainerVariant = base.tertiaryContainer,
        background = base.background,
        onBackground = base.onBackground,
        onBackgroundVariant = base.onBackground.copy(alpha = 0.60f),
        surface = base.surface,
        onSurface = onSurface,
        surfaceVariant = base.surfaceVariant,
        onSurfaceSecondary = onSurface.copy(alpha = 0.65f),
        onSurfaceVariantSummary = onSurface.copy(alpha = 0.50f),
        onSurfaceVariantActions = onSurface.copy(alpha = 0.38f),
        disabledOnSurface = onSurface.copy(alpha = 0.30f),
        surfaceContainer = base.surfaceContainer,
        onSurfaceContainer = onSurface,
        onSurfaceContainerVariant = onSurface.copy(alpha = 0.55f),
        surfaceContainerHigh = surfaceContainerHigh,
        onSurfaceContainerHigh = onSurface.copy(alpha = 0.55f),
        surfaceContainerHighest = base.surfaceContainerHighest,
        onSurfaceContainerHighest = onSurface,
        outline = base.outline,
        dividerLine = base.outlineVariant,
        windowDimming = Color.Black.copy(alpha = 0.32f),
        sliderKeyPoint = base.primary.copy(alpha = 0.30f),
        sliderKeyPointForeground = base.primary,
        sliderBackground = if (dark) Color.White.copy(alpha = 0.06f) else Color.Black.copy(alpha = 0.06f),
    )
}

/**
 * 在 Miuix 风格下用 MiuixTheme 包裹内容。保留 M3 的 MaterialTheme 在外层，
 * 这样同一个 App 内既有 Miuix 组件也能继续使用 MaterialTheme 的排版与形状。
 */
@Composable
internal fun MiuixStyleProvider(
    enabled: Boolean,
    m3Scheme: ColorScheme,
    dark: Boolean,
    content: @Composable () -> Unit,
) {
    if (!enabled) {
        content()
        return
    }
    val colors = remember(m3Scheme, dark) { miuixColorsFrom(m3Scheme, dark) }
    val textStyles = remember {
        defaultTextStyles(
            main = MiuixTextStyles.main,
            paragraph = MiuixTextStyles.paragraph,
            body1 = MiuixTextStyles.body1,
            body2 = MiuixTextStyles.body2,
            button = MiuixTextStyles.button,
            footnote1 = MiuixTextStyles.footnote1,
            footnote2 = MiuixTextStyles.footnote2,
            headline1 = MiuixTextStyles.headline1,
            headline2 = MiuixTextStyles.headline2,
            subtitle = MiuixTextStyles.subtitle,
            title1 = MiuixTextStyles.title1,
            title2 = MiuixTextStyles.title2,
            title3 = MiuixTextStyles.title3,
            title4 = MiuixTextStyles.title4,
        )
    }
    MiuixTheme(colors = colors, textStyles = textStyles, content = content)
}

/** Miuix 的 14 档字号，取自 Miuix v0.9.4 的 TextStyles.kt。 */
internal object MiuixTextStyles {
    val main = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Main)
    val paragraph = androidx.compose.ui.text.TextStyle(
        fontSize = MiuixTokens.Main,
        lineHeight = MiuixTokens.Main * 1.2f,
    )
    val body1 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Body1)
    val body2 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Body2)
    val button = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.ButtonText)
    val footnote1 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Footnote1)
    val footnote2 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Footnote2)
    val headline1 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Main)
    val headline2 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Headline2)
    val subtitle = androidx.compose.ui.text.TextStyle(
        fontSize = MiuixTokens.Subtitle,
        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
    )
    val title1 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Title1)
    val title2 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Title2)
    val title3 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Title3)
    val title4 = androidx.compose.ui.text.TextStyle(fontSize = MiuixTokens.Title4)
}