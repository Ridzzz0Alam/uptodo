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
import com.uptodo.app.ui.components.Shape4
import com.uptodo.app.ui.components.Shape6
import com.uptodo.app.ui.components.TextAction
import com.uptodo.app.ui.components.UpDialog
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.UpTextField
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpType

/** Dark tint for a category's icon, like the design's (e.g. #21a300 on #ccff80). */
fun iconColorFor(bg: Color): Color {
    val hsl = FloatArray(3)
    ColorUtils.colorToHSL(bg.toArgb(), hsl)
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

    Column(Modifier.fillMaxSize().background(UpColors.Bg).statusBarsPadding().navigationBarsPadding().imePadding()) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Column(Modifier.padding(horizontal = 24.dp)) {
                Spacer(Modifier.height(26.dp))
                Text("Create new category", style = UpType.title)
                Spacer(Modifier.height(20.dp))
                Text("Category name :", style = UpType.body)
                Spacer(Modifier.height(16.dp))
                UpTextField(name, { name = it }, "Category name")
                Spacer(Modifier.height(20.dp))
                Text("Category icon :", style = UpType.body)
                Spacer(Modifier.height(16.dp))
                if (icon == null) {
                    Box(Modifier.clip(Shape6).background(UpColors.Chip).clickable { pickIcon = true }.padding(horizontal = 16.dp, vertical = 8.dp)) {
                        Text("Choose icon from library", style = UpType.caption)
                    }
                } else {
                    Box(
                        Modifier.size(42.dp).clip(Shape4).background(color).clickable { pickIcon = true },
                        contentAlignment = Alignment.Center,
                    ) { UpIcon(CategoryIcons.res(icon!!), tint = iconColorFor(color), size = 24.dp) }
                }
                Spacer(Modifier.height(20.dp))
                Text("Category color :", style = UpType.body)
            }
            LazyRow(
                contentPadding = PaddingValues(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(top = 16.dp, bottom = 24.dp),
            ) {
                itemsIndexed(UpColors.CategorySwatches) { i, c ->
                    Box(Modifier.size(36.dp).clip(CircleShape).background(c).clickable { colorIndex = i }, contentAlignment = Alignment.Center) {
                        if (i == colorIndex) UpIcon(R.drawable.ic_check, tint = Color.White, size = 20.dp)
                    }
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 20.dp), horizontalArrangement = Arrangement.spacedBy(20.dp)) {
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
                                    .clip(Shape4)
                                    .background(if (k == chosen) MaterialTheme.colorScheme.primary else UpColors.Surface2)
                                    .clickable { chosen = k },
                                contentAlignment = Alignment.Center,
                            ) { UpIcon(CategoryIcons.res(k), tint = Color.White, size = 26.dp) }
                        }
                        repeat(5 - row.size) { Spacer(Modifier.width(48.dp)) }
                    }
                }
            }
        }
    }
}
