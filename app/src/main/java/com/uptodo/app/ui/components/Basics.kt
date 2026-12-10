package com.uptodo.app.ui.components

import android.graphics.BitmapFactory
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uptodo.app.R
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import com.uptodo.app.ui.theme.UpType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

val Shape4 = RoundedCornerShape(UpDimens.Radius)
val Shape6 = RoundedCornerShape(UpDimens.ChipRadius)

@Composable
fun UpIcon(@DrawableRes res: Int, modifier: Modifier = Modifier, tint: Color = UpColors.Text, size: Dp = 24.dp) {
    Icon(painterResource(res), contentDescription = null, tint = tint, modifier = modifier.size(size))
}

/** Click without the Material ripple, for text-only actions like "Skip" and "Cancel". */
fun Modifier.plainClickable(enabled: Boolean = true, onClick: () -> Unit): Modifier =
    this.clickable(enabled = enabled, interactionSource = MutableInteractionSource(), indication = null, onClick = onClick)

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

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true) {
    val primary = MaterialTheme.colorScheme.primary
    Box(
        modifier
            .height(UpDimens.ButtonHeight)
            .clip(Shape4)
            .background(if (enabled) primary else primary.copy(alpha = 0.5f))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text, style = UpType.body, color = if (enabled) Color.White else Color.White.copy(alpha = 0.5f), maxLines = 1)
    }
}

@Composable
fun OutlineButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, @DrawableRes icon: Int? = null) {
    Row(
        modifier
            .height(UpDimens.ButtonHeight)
            .clip(Shape4)
            .border(BorderStroke(if (icon == null) 2.dp else 1.dp, MaterialTheme.colorScheme.primary), Shape4)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Image(painterResource(icon), null, Modifier.size(24.dp))
            Spacer(Modifier.width(10.dp))
        }
        Text(text, style = UpType.body, color = if (icon == null) Color.White else UpColors.Text)
    }
}

@Composable
fun TextAction(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, color: Color = MaterialTheme.colorScheme.primary) {
    Box(
        modifier.height(UpDimens.ButtonHeight).clip(Shape4).clickable(onClick = onClick).padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = UpType.body, color = color) }
}

@Composable
fun OrDivider(modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(1f).height(1.dp).background(UpColors.Border))
        Text("or", style = UpType.body, color = UpColors.Border, modifier = Modifier.padding(horizontal = 4.dp))
        Box(Modifier.weight(1f).height(1.dp).background(UpColors.Border))
    }
}

/** 48dp input: #1d1d1d, 0.8dp #979797 border (white while focused), radius 4. */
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
    contentPadding: PaddingValues = PaddingValues(horizontal = 12.dp),
    focusRequester: FocusRequester? = null,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: () -> Unit = {},
    @DrawableRes leadingIcon: Int? = null,
    bordered: Boolean = true,
) {
    var focused by remember { mutableStateOf(false) }
    val border = if (focused) UpColors.TextStrong else UpColors.Border
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = singleLine,
        textStyle = textStyle.copy(color = UpColors.Text, letterSpacing = if (password) 2.sp else textStyle.letterSpacing),
        cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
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
                    .let { if (height != null) it.height(height) else it }
                    .clip(Shape4)
                    .background(background)
                    .let { if (bordered) it.border(if (focused) 1.dp else 0.8.dp, border, Shape4) else it }
                    .padding(contentPadding),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (leadingIcon != null) {
                    UpIcon(leadingIcon, tint = UpColors.TextMuted)
                    Spacer(Modifier.width(12.dp))
                }
                Box(Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        Text(placeholder, style = textStyle, color = if (bordered) UpColors.TextFaint else UpColors.TextMuted)
                    }
                    inner()
                }
            }
        },
    )
}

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
    androidx.compose.foundation.layout.Column(modifier.fillMaxWidth()) {
        Text(label, style = UpType.body)
        Spacer(Modifier.height(8.dp))
        UpTextField(value, onValueChange, placeholder, password = password, imeAction = imeAction, onImeAction = onImeAction)
    }
}

@Composable
fun BackButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier.size(42.dp).clip(Shape4).clickable(onClick = onClick), contentAlignment = Alignment.CenterStart) {
        UpIcon(R.drawable.ic_outline_arrow_left)
    }
}

/** Square 32dp #1d1d1d icon button used on the task screen (close / repeat). */
@Composable
fun SquareIconButton(@DrawableRes icon: Int, onClick: () -> Unit, modifier: Modifier = Modifier, rotation: Float = 0f) {
    Box(
        modifier.size(32.dp).clip(Shape4).background(UpColors.Input).clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { UpIcon(icon, Modifier.rotate(rotation)) }
}

/** Centered 20sp page title used by Index, Calendar, Focus Mode and Profile. */
@Composable
fun PageTitle(text: String, modifier: Modifier = Modifier) {
    Text(text, style = UpType.header, textAlign = TextAlign.Center, modifier = modifier.fillMaxWidth())
}

/** Grey dropdown chip ("Today ⌄", "Completed ⌄", "This Week ⌄"). */
@Composable
fun DropdownChip(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier.height(31.dp).clip(Shape6).background(UpColors.Chip).clickable(onClick = onClick).padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text, style = UpType.caption)
        Spacer(Modifier.width(10.dp))
        UpIcon(R.drawable.ic_outline_arrow_down, size = 16.dp)
    }
}

/** Value pill on the task screen ("Today At 16:45", "Default"…). */
@Composable
fun ValuePill(modifier: Modifier = Modifier, onClick: () -> Unit, content: @Composable () -> Unit) {
    Row(
        modifier.height(37.dp).clip(Shape6).background(UpColors.Chip).clickable(onClick = onClick).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) { content() }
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
            Text(initials.ifEmpty { "?" }, style = UpType.body.copy(fontSize = (size.value * 0.38f).sp), color = Color.White)
        }
    }
}
