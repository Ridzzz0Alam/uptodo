package com.uptodo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.core.graphics.ColorUtils
import com.uptodo.app.R
import com.uptodo.app.ui.components.CategoryIcons
import com.uptodo.app.ui.components.PrimaryButton
import com.uptodo.app.ui.components.ShapeCard
import com.uptodo.app.ui.components.ShapePill
import com.uptodo.app.ui.components.TextAction
import com.uptodo.app.ui.components.UpDialog
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.UpTextField
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import com.uptodo.app.ui.components.ShapeTile
import com.uptodo.app.ui.components.TopBar
import com.uptodo.app.ui.components.upCard
import androidx.compose.foundation.border
import com.uptodo.app.ui.theme.UpType

/** High-contrast tint for a category's icon: dark saturated tint on light pastels, white on darker swatches. */
fun iconColorFor(bg: Color): Color {
    val argb = bg.toArgb()
    if (ColorUtils.calculateLuminance(argb) <= 0.45) return Color.White
    val hsl = FloatArray(3)
    ColorUtils.colorToHSL(argb, hsl)
    hsl[1] = 1f
    hsl[2] = 0.30f
    return Color(ColorUtils.HSLToColor(hsl))
}

/** 24–27 Create new category. */
@Composable
fun CreateCategoryScreen(onCancel: () -> Unit, onCreate: (name: String, icon: String, color: Color) -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var icon by rememberSaveable { mutableStateOf<String?>(null) }
    var colorIndex by rememberSaveable { mutableStateOf(0) }
    var pickIcon by remember { mutableStateOf(false) }
    val color = UpColors.CategorySwatches[colorIndex]

    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().imePadding()) {
        TopBar("New Category", onBack = onCancel)
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Column(Modifier.padding(horizontal = UpDimens.ScreenX)) {
                Spacer(Modifier.height(8.dp))
                UpTextField(name, { name = it }, "Category name", label = "Category Name", height = 63.dp)
                Spacer(Modifier.height(16.dp))
                Row(
                    Modifier.fillMaxWidth().upCard().clickable { pickIcon = true }.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        Modifier.size(40.dp).clip(ShapeTile).background(color),
                        contentAlignment = Alignment.Center,
                    ) { UpIcon(CategoryIcons.res(icon ?: "tag"), tint = iconColorFor(color), size = 24.dp) }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Category Icon", style = UpType.micro, color = UpColors.TextMuted)
                        Text(if (icon == null) "Choose icon from library" else "Tap to change", style = UpType.body)
                    }
                    Box(Modifier.clip(ShapePill).background(UpColors.PrimarySoft).padding(horizontal = 12.dp, vertical = 6.dp)) {
                        Text("Choose", style = UpType.caption, color = UpColors.OnPrimarySoft)
                    }
                }
                Spacer(Modifier.height(20.dp))
                Text("Category Colour", style = UpType.label)
            }
            LazyRow(
                contentPadding = PaddingValues(horizontal = UpDimens.ScreenX),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(top = 16.dp, bottom = 24.dp),
            ) {
                itemsIndexed(UpColors.CategorySwatches) { i, c ->
                    Box(
                        Modifier.size(40.dp).clip(CircleShape).background(c)
                            .border(2.dp, if (i == colorIndex) MaterialTheme.colorScheme.primary else UpColors.Border, CircleShape)
                            .clickable { colorIndex = i },
                        contentAlignment = Alignment.Center,
                    ) {
                        if (i == colorIndex) UpIcon(R.drawable.ic_check, tint = iconColorFor(c), size = 20.dp)
                    }
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = UpDimens.ScreenX, vertical = 16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            TextAction("Cancel", onCancel, Modifier.weight(1f))
            PrimaryButton(
                "Create Category",
                onClick = { onCreate(name.trim(), icon ?: "tag", color) },
                enabled = name.isNotBlank(),
                modifier = Modifier.weight(1f),
            )
        }
    }

    if (pickIcon) {
        var chosen by remember { mutableStateOf(icon) }
        UpDialog("Choose icon", onDismiss = { pickIcon = false }, confirmText = "Choose", onConfirm = { icon = chosen; pickIcon = false }, confirmEnabled = chosen != null) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                CategoryIcons.all.keys.chunked(5).forEach { row ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        row.forEach { k ->
                            Box(
                                Modifier
                                    .size(48.dp)
                                    .clip(ShapeCard)
                                    .background(if (k == chosen) MaterialTheme.colorScheme.primary else UpColors.PrimarySoft)
                                    .clickable { chosen = k },
                                contentAlignment = Alignment.Center,
                            ) { UpIcon(CategoryIcons.res(k), tint = if (k == chosen) Color.White else UpColors.OnPrimarySoft, size = 24.dp) }
                        }
                        repeat(5 - row.size) { Spacer(Modifier.width(48.dp)) }
                    }
                }
            }
        }
    }
}
