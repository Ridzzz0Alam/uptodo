package com.uptodo.app.ui.components

import android.graphics.BitmapFactory
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uptodo.app.R
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import com.uptodo.app.ui.theme.UpType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

/** Cards, fields, buttons, date chips (radius 15). */
val ShapeCard = RoundedCornerShape(UpDimens.Radius)
/** Pills and small icon tiles (radius 7). */
val ShapePill = RoundedCornerShape(UpDimens.ChipRadius)
/** 34dp icon tiles (radius 9). */
val ShapeTile = RoundedCornerShape(UpDimens.TileRadius)

@Composable
fun UpIcon(@DrawableRes res: Int, modifier: Modifier = Modifier, tint: Color = UpColors.Text, size: Dp = 24.dp) {
    Icon(painterResource(res), contentDescription = null, tint = tint, modifier = modifier.size(size))
}

/** Click without the Material ripple, for text-only actions like "Skip" and "Cancel". */
fun Modifier.plainClickable(enabled: Boolean = true, onClick: () -> Unit): Modifier =
    this.clickable(enabled = enabled, interactionSource = MutableInteractionSource(), indication = null, onClick = onClick)

/**
 * The kit's screen background: the base colour with large, very blurred colour blobs
 * (purple, blue, green, yellow) giving a soft pastel glow. Drawn as radial gradients.
 */
@Composable
fun Modifier.upBackground(): Modifier {
    val bg = UpColors.Bg
    val glow = UpColors.Glow
    return this.drawBehind {
        drawRect(bg)
        val k = size.width / 375f
        // centre x, centre y (design px on the 375×812 frame), radius, colour
        val blobs = listOf(
            Triple(Offset(19f, 21f), 190f, Color(0xFF46F080)),
            Triple(Offset(363f, 262f), 200f, Color(0xFF4682F0)),
            Triple(Offset(109f, 247f), 190f, Color(0xFF3D7BFF)),
            Triple(Offset(363f, 390f), 230f, Color(0xFFEDF046)),
            Triple(Offset(19f, 588f), 210f, Color(0xFF46BDF0)),
            Triple(Offset(269f, 796f), 190f, Color(0xFFF0B646)),
        )
        blobs.forEach { (c, r, color) ->
            val center = Offset(c.x * k, c.y * size.height / 812f)
            val radius = r * k
            drawCircle(
                Brush.radialGradient(
                    0f to color.copy(alpha = 0.16f * glow),
                    0.55f to color.copy(alpha = 0.07f * glow),
                    1f to Color.Transparent,
                    center = center, radius = radius,
                ),
                radius = radius, center = center,
            )
        }
    }
}

/** White card with the kit's very soft shadow (0 4 32 #0000000a). */
@Composable
fun Modifier.upCard(shape: Shape = ShapeCard, color: Color = UpColors.Surface): Modifier =
    this
        .dropShadow(shape, Shadow(radius = 24.dp, color = UpColors.CardShadow, offset = DpOffset(0.dp, 4.dp)))
        .clip(shape)
        .background(color)

/** Category icon library: the 10 icons from the design plus a few Vuesax icons. */
object CategoryIcons {
    val all: Map<String, Int> = linkedMapOf(
        "bread" to R.drawable.cat_bread,
        "briefcase" to R.drawable.cat_briefcase,
        "sport" to R.drawable.cat_sport,
        "design" to R.drawable.cat_design,
        "university" to R.drawable.cat_university,
        "megaphone" to R.drawable.cat_megaphone,
        "music" to R.drawable.cat_music,
        "heartbeat" to R.drawable.cat_heartbeat,
        "video" to R.drawable.cat_video,
        "home" to R.drawable.cat_home,
        "home2" to R.drawable.ic_outline_home_2,
        "calendar" to R.drawable.ic_outline_calendar,
        "timer" to R.drawable.ic_outline_timer,
        "flag" to R.drawable.ic_outline_flag,
        "like" to R.drawable.ic_outline_like,
        "flash" to R.drawable.ic_outline_flash,
        "brush" to R.drawable.ic_outline_brush,
        "camera" to R.drawable.ic_outline_camera,
        "key" to R.drawable.ic_outline_key,
        "user" to R.drawable.ic_outline_user,
        "tag" to R.drawable.ic_outline_tag,
        "send" to R.drawable.ic_outline_send,
        "text" to R.drawable.ic_outline_text,
        "language" to R.drawable.ic_outline_language_square,
    )

    fun res(key: String): Int = all[key] ?: R.drawable.ic_outline_tag
}

/** 52dp purple button with the kit's purple glow underneath; optional trailing icon. */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    @DrawableRes trailingIcon: Int? = null,
    height: Dp = UpDimens.ButtonHeight,
) {
    val primary = MaterialTheme.colorScheme.primary
    Box(
        modifier
            .height(height)
            .let {
                if (enabled) it.dropShadow(ShapeCard, Shadow(radius = 18.dp, color = primary.copy(alpha = 0.35f), offset = DpOffset(0.dp, 8.dp), spread = (-6).dp))
                else it
            }
            .clip(ShapeCard)
            .background(if (enabled) primary else primary.copy(alpha = 0.4f))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text, style = UpType.button, color = if (enabled) Color.White else Color.White.copy(alpha = 0.7f),
            maxLines = 1, overflow = TextOverflow.Ellipsis,
        )
        if (trailingIcon != null) {
            UpIcon(trailingIcon, Modifier.align(Alignment.CenterEnd).padding(end = 4.dp), tint = Color.White)
        }
    }
}

/**
 * Secondary button. Without an icon: light purple with a purple label ("View Task", "Change Logo").
 * With an icon (Google/Apple sign-in): a white card.
 */
@Composable
fun OutlineButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, @DrawableRes icon: Int? = null) {
    Row(
        modifier
            .height(UpDimens.ButtonHeight)
            .let { if (icon == null) it.clip(ShapeCard).background(UpColors.PrimarySoft) else it.upCard() }
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Image(painterResource(icon), null, Modifier.size(22.dp))
            Spacer(Modifier.width(10.dp))
            Text(text, style = UpType.body, color = UpColors.Text)
        } else {
            Text(text, style = UpType.button, color = UpColors.OnPrimarySoft)
        }
    }
}

@Composable
fun TextAction(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, color: Color = UpColors.OnPrimarySoft) {
    Box(
        modifier.height(UpDimens.ButtonHeight).clip(ShapeCard).clickable(onClick = onClick).padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = UpType.label, color = color) }
}

@Composable
fun OrDivider(modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(1f).height(1.dp).background(UpColors.Border))
        Text("or", style = UpType.bodySm, color = UpColors.TextMuted, modifier = Modifier.padding(horizontal = 8.dp))
        Box(Modifier.weight(1f).height(1.dp).background(UpColors.Border))
    }
}

/**
 * Text input. By default the kit's field: a white card with a soft shadow, purple outline while
 * focused, and an optional small label inside above the value. With a transparent background it
 * becomes an outlined field (used inside dialogs and the Add Task sheet).
 */
@Composable
fun UpTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    password: Boolean = false,
    singleLine: Boolean = true,
    textStyle: TextStyle = UpType.body,
    background: Color = UpColors.Input,
    height: Dp? = UpDimens.ButtonHeight,
    maxHeight: Dp? = null,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp),
    focusRequester: FocusRequester? = null,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: () -> Unit = {},
    @DrawableRes leadingIcon: Int? = null,
    clearable: Boolean = false,
    bordered: Boolean = true,
    label: String? = null,
) {
    var focused by remember { mutableStateOf(false) }
    val primary = MaterialTheme.colorScheme.primary
    val isCard = background != Color.Transparent
    val border = when {
        focused -> primary
        isCard -> Color.Transparent
        else -> UpColors.Border
    }
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = singleLine,
        textStyle = textStyle.copy(color = UpColors.Text, letterSpacing = if (password) 2.sp else textStyle.letterSpacing),
        cursorBrush = SolidColor(primary),
        visualTransformation = if (password) PasswordVisualTransformation('●') else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (password) KeyboardType.Password else KeyboardType.Text,
            imeAction = imeAction,
        ),
        keyboardActions = KeyboardActions(onAny = { onImeAction() }),
        modifier = modifier
            .fillMaxWidth()
            .let { if (focusRequester != null) it.focusRequester(focusRequester) else it }
            .onFocusChanged { focused = it.isFocused },
        decorationBox = { inner ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .let {
                        when {
                            height != null && maxHeight != null -> it.heightIn(min = height, max = maxHeight)
                            height != null -> it.heightIn(min = height)
                            maxHeight != null -> it.heightIn(max = maxHeight)
                            else -> it
                        }
                    }
                    .let { if (isCard) it.upCard(color = background) else it.clip(ShapeCard) }
                    .let { if (bordered) it.border(1.dp, border, ShapeCard) else it }
                    .padding(contentPadding),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (leadingIcon != null) {
                    UpIcon(leadingIcon, tint = if (focused) UpColors.OnPrimarySoft else UpColors.TextMuted, size = 20.dp)
                    Spacer(Modifier.width(12.dp))
                }
                Column(Modifier.weight(1f)) {
                    if (label != null) {
                        Text(label, style = UpType.micro, color = UpColors.TextMuted)
                        Spacer(Modifier.height(4.dp))
                    }
                    Box {
                        if (value.isEmpty()) {
                            Text(placeholder, style = textStyle, color = UpColors.TextFaint)
                        }
                        inner()
                    }
                }
                if (clearable && value.isNotEmpty()) {
                    Spacer(Modifier.width(4.dp))
                    Box(
                        Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .clickable { onValueChange("") }
                            .semantics { contentDescription = "Clear" },
                        contentAlignment = Alignment.Center,
                    ) { UpIcon(R.drawable.ic_close, tint = UpColors.TextMuted, size = 16.dp) }
                }
            }
        },
    )
}

/** The kit's form field: a 63dp card with a small label above the value. */
@Composable
fun LabeledField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    password: Boolean = false,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: () -> Unit = {},
) {
    UpTextField(
        value, onValueChange, placeholder, modifier,
        password = password, imeAction = imeAction, onImeAction = onImeAction,
        height = 63.dp, label = label,
    )
}

/** The kit's bold left arrow. */
@Composable
fun BackButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier.size(40.dp).clip(CircleShape).clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        UpIcon(R.drawable.ic_kit_arrow_left)
    }
}

/** Round 40dp icon button on a light purple tile. */
@Composable
fun SquareIconButton(@DrawableRes icon: Int, onClick: () -> Unit, modifier: Modifier = Modifier, rotation: Float = 0f, tint: Color = UpColors.OnPrimarySoft) {
    Box(
        modifier.size(40.dp).clip(ShapeCard).background(UpColors.PrimarySoft).clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { UpIcon(icon, Modifier.rotate(rotation), tint = tint, size = 22.dp) }
}

/** Centered 19sp page title. */
@Composable
fun PageTitle(text: String, modifier: Modifier = Modifier) {
    Text(text, style = UpType.header, textAlign = TextAlign.Center, modifier = modifier.fillMaxWidth())
}

/** The kit's top bar: back arrow, centred title, an optional action on the right. */
@Composable
fun TopBar(title: String, onBack: (() -> Unit)?, modifier: Modifier = Modifier, actions: @Composable RowScope.() -> Unit = {}) {
    Box(modifier.fillMaxWidth().height(56.dp).padding(horizontal = UpDimens.ScreenX - 8.dp), contentAlignment = Alignment.Center) {
        if (onBack != null) BackButton(onBack, Modifier.align(Alignment.CenterStart))
        Text(title, style = UpType.header, textAlign = TextAlign.Center, maxLines = 1, modifier = Modifier.padding(horizontal = 48.dp))
        Row(Modifier.align(Alignment.CenterEnd), verticalAlignment = Alignment.CenterVertically, content = actions)
    }
}

/** Section title with a small count badge ("In Progress ⁶"). */
@Composable
fun SectionTitle(text: String, count: Int? = null, modifier: Modifier = Modifier, trailing: @Composable () -> Unit = {}) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(text, style = UpType.title)
        if (count != null) {
            Spacer(Modifier.width(8.dp))
            Box(
                Modifier.heightIn(min = 20.dp).widthIn(min = 20.dp).clip(CircleShape).background(UpColors.PrimarySoft).padding(horizontal = 6.dp),
                contentAlignment = Alignment.Center,
            ) { Text("$count", style = UpType.micro, color = UpColors.OnPrimarySoft) }
        }
        Spacer(Modifier.weight(1f))
        trailing()
    }
}

/** Light purple dropdown pill ("Today ⌄", "Completed ⌄", "This Week ⌄"). */
@Composable
fun DropdownChip(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val primary = UpColors.OnPrimarySoft
    Row(
        modifier.height(32.dp).clip(ShapeCard).background(UpColors.PrimarySoft).clickable(onClick = onClick).padding(start = 14.dp, end = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text, style = UpType.bodySm, color = primary)
        Spacer(Modifier.width(6.dp))
        UpIcon(R.drawable.ic_kit_arrow_down, size = 16.dp, tint = primary)
    }
}

/** Filter pill (Today's Tasks): solid purple when selected, light purple otherwise. */
@Composable
fun FilterPill(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val primary = MaterialTheme.colorScheme.primary
    Box(
        modifier.height(34.dp).clip(ShapeCard).background(if (selected) primary else UpColors.PrimarySoft)
            .clickable(onClick = onClick).padding(horizontal = 18.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text, style = if (selected) UpType.label else UpType.body, color = if (selected) Color.White else UpColors.OnPrimarySoft, maxLines = 1)
    }
}

/** Value pill on the task screen ("Today At 16:45", "Default"…). */
@Composable
fun ValuePill(modifier: Modifier = Modifier, onClick: () -> Unit, content: @Composable () -> Unit) {
    Row(
        modifier.height(34.dp).clip(ShapeCard).background(UpColors.PrimarySoft).clickable(onClick = onClick).padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) { content() }
}

/** Status pill: 9sp text in the accent colour on its light tint, radius 7. */
@Composable
fun StatusPill(text: String, accent: Color, modifier: Modifier = Modifier) {
    Box(
        modifier.clip(ShapePill).background(UpColors.tint(accent)).padding(horizontal = 7.dp, vertical = 3.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = UpType.micro, color = UpColors.onTint(accent), maxLines = 1) }
}

/** Rounded icon tile: an icon in its accent colour on a light tint (task groups, cards, fields). */
@Composable
fun IconTile(@DrawableRes icon: Int, accent: Color, modifier: Modifier = Modifier, size: Dp = 34.dp, background: Color? = null) {
    Box(
        modifier.size(size).clip(if (size < 30.dp) ShapePill else ShapeTile).background(background ?: UpColors.tint(accent)),
        contentAlignment = Alignment.Center,
    ) { UpIcon(icon, tint = if (background == null) UpColors.onTint(accent) else accent, size = size * 0.6f) }
}

/** Circular progress with a rounded arc and centred label. */
@Composable
fun ProgressRing(
    progress: Float,
    color: Color,
    modifier: Modifier = Modifier,
    size: Dp = 52.dp,
    stroke: Dp = 5.dp,
    track: Color = UpColors.tint(color),
    label: String? = "${(progress * 100).toInt()}%",
    labelColor: Color = UpColors.Text,
    labelStyle: TextStyle = UpType.caption,
) {
    Box(modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(size)) {
            val sw = stroke.toPx()
            val arc = Size(this.size.width - sw, this.size.height - sw)
            val tl = Offset(sw / 2, sw / 2)
            drawArc(track, 0f, 360f, false, tl, arc, style = Stroke(sw))
            if (progress > 0f) drawArc(color, -90f, 360f * progress.coerceIn(0f, 1f), false, tl, arc, style = Stroke(sw, cap = StrokeCap.Round))
        }
        if (label != null) Text(label, style = labelStyle, color = labelColor)
    }
}

@Composable
private fun rememberAvatarBitmap(path: String?, version: Long): ImageBitmap? {
    val bitmap by produceState<ImageBitmap?>(null, path, version) {
        value = if (path == null) null else withContext(Dispatchers.IO) {
            runCatching { BitmapFactory.decodeFile(File(path).absolutePath)?.asImageBitmap() }.getOrNull()
        }
    }
    return bitmap
}

/** User avatar: their photo, or their initials on the primary colour. */
@Composable
fun Avatar(path: String?, version: Long, name: String, size: Dp, modifier: Modifier = Modifier) {
    val bmp = rememberAvatarBitmap(path, version)
    Box(
        modifier.size(size).clip(CircleShape).background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center,
    ) {
        if (bmp != null) {
            Image(bmp, null, contentScale = ContentScale.Crop, modifier = Modifier.size(size))
        } else {
            val initials = name.split(" ").filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercase() }
            Text(initials.ifEmpty { "?" }, style = UpType.label.copy(fontSize = (size.value * 0.38f).sp), color = Color.White)
        }
    }
}
