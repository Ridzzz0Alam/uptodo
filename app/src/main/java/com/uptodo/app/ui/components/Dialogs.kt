package com.uptodo.app.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import com.uptodo.app.R
import com.uptodo.app.data.CategoryEntity
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpType
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.YearMonth
import java.time.format.TextStyle as JTextStyle
import java.util.Locale

/**
 * The design's modal: a 327dp #363636 card over a 74% black scrim, with a centred title,
 * a 1dp divider, the content, then Cancel + primary action.
 */
@Composable
fun UpDialog(
    title: String,
    onDismiss: () -> Unit,
    confirmText: String?,
    onConfirm: () -> Unit = {},
    confirmEnabled: Boolean = true,
    cancelText: String? = "Cancel",
    onCancel: () -> Unit = onDismiss,
    showDivider: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        val view = LocalView.current
        val dim = if (UpColors.IsDark) 0.74f else 0.45f
        SideEffect { (view.parent as? DialogWindowProvider)?.window?.setDimAmount(dim) }
        Column(
            Modifier
                .padding(horizontal = 22.dp)
                .fillMaxWidth()
                .imePadding()
                .clip(RoundedCornerShape(24.dp))
                .background(UpColors.Surface)
                .padding(horizontal = 12.dp, vertical = 14.dp),
        ) {
            if (title.isNotEmpty()) {
                Text(title, style = UpType.title, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 4.dp, bottom = 12.dp))
            }
            if (showDivider) Box(Modifier.fillMaxWidth().padding(horizontal = 8.dp).height(1.dp).background(UpColors.Border))
            Column(Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 8.dp)) { content() }
            if (cancelText != null || confirmText != null) {
                Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (cancelText != null) TextAction(cancelText, onCancel, Modifier.weight(1f))
                    if (confirmText != null) {
                        PrimaryButton(confirmText, onConfirm, Modifier.weight(1f), enabled = confirmEnabled)
                    }
                }
            }
        }
    }
}

@Composable
fun ConfirmDialog(
    title: String,
    message: String,
    confirmText: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    cancelText: String = "Cancel",
    onCancel: () -> Unit = onDismiss,
) {
    UpDialog(title = title, onDismiss = onDismiss, confirmText = confirmText, onConfirm = onConfirm, cancelText = cancelText, onCancel = onCancel) {
        Text(message, style = UpType.body.copy(lineHeight = 22.sp), color = UpColors.TextMuted, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp))
    }
}

/** Single text field dialog: change name, add sub-task. */
@Composable
fun TextInputDialog(
    title: String,
    initial: String,
    placeholder: String,
    confirmText: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
) {
    var text by rememberSaveable { mutableStateOf(initial) }
    val focus = remember { FocusRequester() }
    LaunchedEffect(Unit) { focus.requestFocus() }
    UpDialog(title, onDismiss, confirmText, onConfirm = { onConfirm(text) }, confirmEnabled = text.isNotBlank()) {
        UpTextField(
            text, { text = it }, placeholder,
            modifier = Modifier.padding(horizontal = 8.dp),
            background = Color.Transparent,
            focusRequester = focus,
            imeAction = ImeAction.Done,
            onImeAction = { if (text.isNotBlank()) onConfirm(text) },
        )
    }
}

/** Pick one option from a list (settings). */
@Composable
fun ChoiceDialog(title: String, options: List<String>, selected: Int, onDismiss: () -> Unit, onSelect: (Int) -> Unit) {
    var current by remember { mutableStateOf(selected) }
    UpDialog(title, onDismiss, "Save", onConfirm = { onSelect(current) }) {
        options.forEachIndexed { i, label ->
            Row(
                Modifier.fillMaxWidth().clip(ShapeCard).clickable { current = i }.padding(horizontal = 8.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CheckCircle(checked = i == current)
                Spacer(Modifier.width(12.dp))
                Text(label, style = UpType.body)
            }
        }
    }
}

/** "Task Priority" modal: a 4-column grid of 1–10 flags plus "None", selected tile in primary. */
@Composable
fun PriorityDialog(initial: Int?, onDismiss: () -> Unit, onSave: (Int?) -> Unit, confirmText: String = "Save", title: String = "Task Priority") {
    var selected by remember { mutableStateOf(initial) }
    UpDialog(title, onDismiss, confirmText, onConfirm = { onSave(selected) }) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 3.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            (1..10).chunked(4).forEachIndexed { rowIdx, row ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    row.forEach { p ->
                        val isSel = p == selected
                        Column(
                            Modifier
                                .weight(1f)
                                .height(60.dp)
                                .clip(ShapeCard)
                                .background(if (isSel) MaterialTheme.colorScheme.primary else UpColors.PrimarySoft)
                                .clickable { selected = if (isSel) null else p },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                        ) {
                            val fg = if (isSel) Color.White else UpColors.OnPrimarySoft
                            UpIcon(R.drawable.ic_outline_flag, tint = fg, size = 20.dp)
                            Spacer(Modifier.height(4.dp))
                            Text("$p", style = UpType.label, color = fg)
                        }
                    }
                    if (rowIdx == 2) {
                        val isNone = selected == null
                        Row(
                            Modifier
                                .weight(2f)
                                .height(60.dp)
                                .clip(ShapeCard)
                                .background(if (isNone) MaterialTheme.colorScheme.primary else UpColors.PrimarySoft)
                                .clickable { selected = null },
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("None", style = UpType.label, color = if (isNone) Color.White else UpColors.OnPrimarySoft)
                        }
                    }
                }
            }
        }
    }
}

/** Category tile: 64dp coloured square with icon, label below. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CategoryTile(
    name: String,
    icon: Int,
    color: Color,
    iconColor: Color,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null,
) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier
                .size(64.dp)
                .clip(ShapeCard)
                .background(color)
                .let { if (selected) it.border(3.dp, MaterialTheme.colorScheme.primary, ShapeCard) else it }
                .combinedClickable(onClick = onClick, onLongClick = onLongClick),
            contentAlignment = Alignment.Center,
        ) { UpIcon(icon, tint = iconColor, size = 32.dp) }
        Spacer(Modifier.height(5.dp))
        Text(name, style = UpType.bodySm, maxLines = 1, textAlign = TextAlign.Center)
    }
}

/** "Choose Category" modal: 3-column grid, plus "Create New". Long-press a category to delete it. */
@Composable
fun CategoryDialog(
    categories: List<CategoryEntity>,
    initial: Long?,
    onDismiss: () -> Unit,
    onSave: (Long?) -> Unit,
    onCreateNew: () -> Unit,
    onDelete: (CategoryEntity) -> Unit,
    confirmText: String = "Add Category",
) {
    var selected by remember { mutableStateOf(initial) }
    var toDelete by remember { mutableStateOf<CategoryEntity?>(null) }
    UpDialog("Choose Category", onDismiss, confirmText = null, cancelText = null) {
        Column(
            Modifier.fillMaxWidth().heightIn(max = 420.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            val items: List<CategoryEntity?> = categories + listOf(null)
            items.chunked(3).forEach { row ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    row.forEach { c ->
                        if (c == null) {
                            val addAccent = Color(0xFF1FAF8A)
                            CategoryTile(
                                "Create New", R.drawable.cat_add, UpColors.tint(addAccent), UpColors.onTint(addAccent),
                                selected = false, onClick = onCreateNew, modifier = Modifier.width(80.dp),
                            )
                        } else {
                            CategoryTile(
                                c.name, CategoryIcons.res(c.icon), Color(c.color), Color(c.iconColor),
                                selected = c.id == selected,
                                onClick = { selected = if (selected == c.id) null else c.id },
                                onLongClick = { toDelete = c },
                                modifier = Modifier.width(80.dp),
                            )
                        }
                    }
                    repeat(3 - row.size) { Spacer(Modifier.width(80.dp)) }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        PrimaryButton(confirmText, { onSave(selected) }, Modifier.fillMaxWidth().padding(horizontal = 11.dp))
        Spacer(Modifier.height(4.dp))
    }
    toDelete?.let { c ->
        ConfirmDialog(
            "Delete Category", "Delete \"${c.name}\"? Its tasks will keep existing without a category.", "Delete",
            onDismiss = { toDelete = null },
            onConfirm = { onDelete(c); if (selected == c.id) selected = null; toDelete = null },
        )
    }
}

private val weekDays = listOf(DayOfWeek.SUNDAY, DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY)

fun DayOfWeek.short(): String = getDisplayName(JTextStyle.SHORT, Locale.ENGLISH).uppercase()
fun DayOfWeek.isWeekend() = this == DayOfWeek.SATURDAY || this == DayOfWeek.SUNDAY

/** Month calendar modal. */
@Composable
fun CalendarDialog(
    initial: LocalDate,
    confirmText: String,
    onDismiss: () -> Unit,
    onClear: (() -> Unit)? = null,
    onConfirm: (LocalDate) -> Unit,
) {
    var selected by remember { mutableStateOf(initial) }
    var month by remember { mutableStateOf(YearMonth.from(initial)) }
    UpDialog(title = "", onDismiss = onDismiss, confirmText = confirmText, onConfirm = { onConfirm(selected) }, showDivider = false) {
        Column(Modifier.fillMaxWidth().padding(top = 0.dp)) {
            MonthHeader(month, onPrev = { month = month.minusMonths(1) }, onNext = { month = month.plusMonths(1) })
            Box(Modifier.padding(horizontal = 8.dp).fillMaxWidth().height(1.dp).background(UpColors.Border))
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth()) {
                weekDays.forEach { d ->
                    Text(
                        d.short(), style = UpType.micro, textAlign = TextAlign.Center,
                        color = if (d.isWeekend()) UpColors.Error else UpColors.Text,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            val first = month.atDay(1)
            val start = first.minusDays((first.dayOfWeek.value % 7).toLong())
            val today = LocalDate.now()
            for (week in 0 until 6) {
                val weekStart = start.plusDays(week * 7L)
                if (week == 5 && weekStart.month != month.month) break
                Row(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                    for (i in 0 until 7) {
                        val day = weekStart.plusDays(i.toLong())
                        val inMonth = day.month == month.month
                        val isSel = day == selected
                        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            Box(
                                Modifier
                                    .size(32.dp)
                                    .clip(ShapeTile)
                                    .background(
                                        when {
                                            isSel -> MaterialTheme.colorScheme.primary
                                            inMonth -> UpColors.PrimarySoft
                                            else -> Color.Transparent
                                        },
                                    )
                                    .clickable { selected = day; if (!inMonth) month = YearMonth.from(day) },
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    "${day.dayOfMonth}",
                                    style = UpType.caption.copy(fontWeight = FontWeight.SemiBold),
                                    color = when {
                                        isSel -> Color.White
                                        inMonth -> UpColors.Text
                                        else -> UpColors.TextFaint
                                    },
                                )
                                if (day == today && !isSel) {
                                    Box(Modifier.align(Alignment.BottomCenter).padding(bottom = 2.dp).size(3.dp).clip(CircleShape).background(UpColors.OnPrimarySoft))
                                }
                            }
                        }
                    }
                }
            }
            if (onClear != null) {
                Spacer(Modifier.height(8.dp))
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        "Clear date",
                        style = UpType.bodySm,
                        color = UpColors.Error,
                        modifier = Modifier.clip(ShapePill).clickable(onClick = onClear).padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun MonthHeader(month: YearMonth, onPrev: () -> Unit, onNext: () -> Unit, modifier: Modifier = Modifier, onTitleClick: (() -> Unit)? = null) {
    Row(modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(36.dp).clip(ShapeCard).clickable(onClick = onPrev), contentAlignment = Alignment.Center) {
            UpIcon(R.drawable.ic_outline_arrow_left, size = 18.dp, tint = UpColors.OnPrimarySoft)
        }
        Column(
            Modifier.weight(1f).let { if (onTitleClick != null) it.plainClickable(onClick = onTitleClick) else it },
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(month.month.getDisplayName(JTextStyle.FULL, Locale.ENGLISH), style = UpType.label)
            Text("${month.year}", style = UpType.caption.copy(fontSize = 10.sp, lineHeight = 15.sp), color = UpColors.TextMuted)
        }
        Box(Modifier.size(36.dp).clip(ShapeCard).clickable(onClick = onNext), contentAlignment = Alignment.Center) {
            UpIcon(R.drawable.ic_outline_arrow_right, size = 18.dp, tint = UpColors.OnPrimarySoft)
        }
    }
}

/** Snapping wheel showing the selected value large in a 64dp tile, neighbours faint above/below. */
@Composable
private fun Wheel(items: List<String>, initialIndex: Int, onSelected: (Int) -> Unit, looping: Boolean, modifier: Modifier = Modifier) {
    val itemHeight = 26.dp
    val repeatCount = if (looping) 400 else 1
    val total = items.size * repeatCount
    val startIndex = if (looping) items.size * (repeatCount / 2) + initialIndex else initialIndex
    val state = rememberLazyListState(initialFirstVisibleItemIndex = startIndex)
    val px = with(LocalDensity.current) { itemHeight.toPx() }
    val centered by remember {
        derivedStateOf { state.firstVisibleItemIndex + if (state.firstVisibleItemScrollOffset > px / 2) 1 else 0 }
    }
    LaunchedEffect(centered) { onSelected(centered % items.size) }
    Box(modifier.size(width = 64.dp, height = 64.dp + 14.dp), contentAlignment = Alignment.Center) {
        Box(Modifier.size(64.dp).clip(ShapeCard).background(UpColors.PrimarySoft))
        LazyColumn(
            state = state,
            flingBehavior = rememberSnapFlingBehavior(state),
            contentPadding = PaddingValues(vertical = itemHeight),
            modifier = Modifier.height(itemHeight * 3),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            items(total) { i ->
                val isCenter = i == centered
                Box(Modifier.height(itemHeight).width(64.dp), contentAlignment = Alignment.Center) {
                    Text(
                        items[i % items.size],
                        style = UpType.body.copy(fontWeight = FontWeight.SemiBold, fontSize = if (isCenter) 24.sp else 16.sp),
                        color = if (isCenter) UpColors.Text else UpColors.TextFaint.copy(alpha = 0.6f),
                    )
                }
            }
        }
    }
}

/** "Choose Time" modal: hour, minute and AM/PM wheels. */
@Composable
fun TimeDialog(initial: LocalTime, confirmText: String, onDismiss: () -> Unit, onConfirm: (LocalTime) -> Unit) {
    var hour12 by remember { mutableStateOf(((initial.hour + 11) % 12) + 1) }
    var minute by remember { mutableStateOf(initial.minute) }
    var pm by remember { mutableStateOf(initial.hour >= 12) }
    UpDialog("Choose Time", onDismiss, confirmText, onConfirm = {
        val h24 = (hour12 % 12) + if (pm) 12 else 0
        onConfirm(LocalTime.of(h24, minute))
    }) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Wheel((1..12).map { "%02d".format(it) }, hour12 - 1, { hour12 = it + 1 }, looping = true)
            Text(":", style = UpType.header.copy(fontWeight = FontWeight.SemiBold), modifier = Modifier.padding(horizontal = 13.dp))
            Wheel((0..59).map { "%02d".format(it) }, minute, { minute = it }, looping = true)
            Spacer(Modifier.width(16.dp))
            Wheel(listOf("AM", "PM"), if (pm) 1 else 0, { pm = it == 1 }, looping = false)
        }
    }
}

/** Date then time, as in the design: Calendar → "Choose Time" → time wheels → Save. */
@Composable
fun DateTimeFlow(
    initial: Long?,
    onDismiss: () -> Unit,
    onPicked: (Long) -> Unit,
    finalText: String = "Save",
    onClear: (() -> Unit)? = null,
) {
    val zone = java.time.ZoneId.systemDefault()
    val start = initial?.let { java.time.Instant.ofEpochMilli(it).atZone(zone).toLocalDateTime() }
        ?: java.time.LocalDateTime.now().plusHours(1).withMinute(0)
    var date by remember { mutableStateOf<LocalDate?>(null) }
    if (date == null) {
        CalendarDialog(start.toLocalDate(), "Choose Time", onDismiss, onClear = if (initial != null) onClear else null) { date = it }
    } else {
        TimeDialog(start.toLocalTime(), finalText, onDismiss = { date = null }) { t ->
            onPicked(date!!.atTime(t).atZone(zone).toInstant().toEpochMilli())
        }
    }
}
