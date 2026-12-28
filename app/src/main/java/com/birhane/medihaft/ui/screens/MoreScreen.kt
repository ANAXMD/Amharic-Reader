package com.birhane.medihaft.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.birhane.medihaft.R
import com.birhane.medihaft.ui.MainViewModel
import com.birhane.medihaft.ui.components.AppTopBar
import com.birhane.medihaft.ui.theme.AbyssinicaSIL

private val Crimson = Color(0xFFC6154F)

/**
 * More / Settings screen — ተጨማሪ
 */
@Composable
fun MoreScreen(
    selectedLocaleIndex: Int,
    onLocaleChange: (Int) -> Unit,
    onDownloadsClick: () -> Unit,
    viewModel: MainViewModel,
    modifier: Modifier = Modifier,
) {
    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val textSizeMultiplier by viewModel.textSizeMultiplier.collectAsState()

    var isTeamExpanded by remember { mutableStateOf(false) }
    var showClearConfirm by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()) {

        // ── Top Bar ─────────────────────────────────────────────────────
        AppTopBar(
            title = stringResource(R.string.title_more),
            showSearchIcon = false // Redundant in settings
        )

        // ── Scrollable Content ──────────────────────────────────────────
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                horizontal = 16.dp,
                vertical = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {

            // ═══════════════════════════════════════════════════════════
            // Section 1 — የቡድን አባላት (Group Details)
            // ═══════════════════════════════════════════════════════════
            item {
                SectionHeader(text = stringResource(R.string.section_group_members))
                Spacer(Modifier.height(8.dp))
                
                // ── Group Leader (Ana) ──────────────────────────────────
                MemberItem(leader)
                
                Spacer(Modifier.height(8.dp))

                // ── Team Accordion ──────────────────────────────────────
                AboutTeamAccordion(
                    isExpanded = isTeamExpanded,
                    onToggle = { isTeamExpanded = !isTeamExpanded }
                )
            }

            item {
                Spacer(Modifier.height(16.dp))
            }

            // ═══════════════════════════════════════════════════════════
            // Section 2 — ምርጫዎች (Preferences)
            // ═══════════════════════════════════════════════════════════
            item {
                SectionHeader(text = stringResource(R.string.section_preferences))
                Spacer(Modifier.height(8.dp))
            }

            // Language selector
            item {
                SettingsCard {
                    LanguageRow(
                        selectedIndex = selectedLocaleIndex,
                        onSelect = onLocaleChange,
                    )

                    SettingsDivider()

                    // Theme toggle
                    SettingsRow(
                        icon = Icons.Outlined.DarkMode,
                        label = stringResource(R.string.label_theme),
                    ) {
                        Switch(
                            checked = isDarkMode == true,
                            onCheckedChange = { viewModel.setDarkMode(if (it) true else false) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = Crimson,
                                uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant,
                            ),
                        )
                    }

                    SettingsDivider()

                    // Text size slider
                    TextSizeRow(
                        multiplier = textSizeMultiplier,
                        onMultiplierChange = { viewModel.setTextSizeMultiplier(it) },
                    )
                }
                Spacer(Modifier.height(24.dp))
            }

            // ═══════════════════════════════════════════════════════════
            // Section 3 — ማከማቻ (Storage)
            // ═══════════════════════════════════════════════════════════
            item {
                SectionHeader(text = stringResource(R.string.section_storage))
                Spacer(Modifier.height(8.dp))
            }

            item {
                SettingsCard {
                    // Downloads
                    SettingsRow(
                        icon = Icons.Outlined.Download,
                        label = stringResource(R.string.label_downloads),
                        onClick = onDownloadsClick,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(24.dp),
                        )
                    }

                    SettingsDivider()

                    // Clear history (Trigger Room Wipe)
                    SettingsRow(
                        icon = Icons.Outlined.Delete,
                        iconTint = Crimson,
                        label = stringResource(R.string.label_clear_history_item),
                        labelColor = Crimson,
                        onClick = { showClearConfirm = true },
                    ) {}
                }
                Spacer(Modifier.height(24.dp))
            }

            // ═══════════════════════════════════════════════════════════
            // Section 4 — መረጃ (Information)
            // ═══════════════════════════════════════════════════════════
            item {
                SectionHeader(text = stringResource(R.string.section_info))
                Spacer(Modifier.height(8.dp))
            }

            item {
                SettingsCard {
                    SettingsRow(
                        icon = Icons.Outlined.Info,
                        label = stringResource(R.string.label_about_app),
                        onClick = { /* TODO */ },
                    ) {
                        VersionBadge(version = stringResource(R.string.label_version))
                    }
                }
            }
        }
    }
}

// ── Private Composables ──────────────────────────────────────────────────

@Composable
private fun SectionHeader(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(start = 4.dp, top = 8.dp),
        fontFamily = AbyssinicaSIL,
    )
}

@Composable
private fun SettingsCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(0.dp),
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            content()
        }
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(
        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
        thickness = 0.5.dp,
        modifier = Modifier.padding(vertical = 4.dp),
    )
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    label: String,
    iconTint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    labelColor: Color = MaterialTheme.colorScheme.onSurface,
    onClick: (() -> Unit)? = null,
    trailing: @Composable () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(16.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = labelColor,
            modifier = Modifier.weight(1f),
            fontFamily = AbyssinicaSIL,
        )
        trailing()
    }
}

@Composable
private fun AboutTeamAccordion(isExpanded: Boolean, onToggle: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onToggle() },
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = androidx.compose.foundation.BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Outlined.People, null, tint = Crimson.copy(0.6f))
                Spacer(Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.label_about_team), // "ስለ ቡድኑ"
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f),
                    fontFamily = AbyssinicaSIL,
                )
                Icon(if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null)
            }
            
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    otherMembers.forEach { MemberItem(it) }
                }
            }
        }
    }
}

@Composable
private fun MemberItem(member: Member) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(36.dp).background(Crimson.copy(0.1f), CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.Person, null, tint = Crimson, modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(member.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold, fontFamily = AbyssinicaSIL)
                Text(member.id, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (member.isLeader) {
                Box(Modifier.clip(RoundedCornerShape(4.dp)).background(Crimson.copy(0.1f)).padding(horizontal = 8.dp, vertical = 2.dp)) {
                    Text(stringResource(R.string.label_group_leader), style = MaterialTheme.typography.labelSmall, color = Crimson, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun LanguageRow(selectedIndex: Int, onSelect: (Int) -> Unit) {
    SettingsRow(icon = Icons.Outlined.Language, label = stringResource(R.string.label_language)) {
        SegmentedToggle(options = listOf("አማርኛ", "English"), selectedIndex = selectedIndex, onSelect = onSelect)
    }
}

@Composable
private fun SegmentedToggle(options: List<String>, selectedIndex: Int, onSelect: (Int) -> Unit) {
    Row(Modifier.clip(RoundedCornerShape(4.dp)).border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(4.dp))) {
        options.forEachIndexed { index, label ->
            val isSelected = index == selectedIndex
            Box(
                Modifier.clickable { onSelect(index) }.background(if (isSelected) Crimson else Color.Transparent).padding(horizontal = 12.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(label, style = MaterialTheme.typography.labelMedium, color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun TextSizeRow(multiplier: Float, onMultiplierChange: (Float) -> Unit) {
    Column {
        SettingsRow(icon = Icons.Outlined.TextFields, label = stringResource(R.string.label_text_size)) {}
        Row(Modifier.fillMaxWidth().padding(horizontal = 40.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("A", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Slider(
                value = multiplier,
                onValueChange = onMultiplierChange,
                valueRange = 0.8f..1.5f,
                modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                colors = SliderDefaults.colors(thumbColor = Crimson, activeTrackColor = Crimson)
            )
            Text("A", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun VersionBadge(version: String) {
    Box(Modifier.border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(4.dp)).padding(horizontal = 8.dp, vertical = 2.dp)) {
        Text(version, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

private data class Member(val name: String, val id: String, val isLeader: Boolean = false)
private val leader = Member("Ana Mohammed Mahmud", "0707/16", isLeader = true)
private val otherMembers = listOf(
    Member("Ebrahim Sied Yesuf", "1089/16"),
    Member("Kerim Reshid", "1752/16"),
    Member("Abubeker Mohammed", "0563/16"),
    Member("Remedam Towfik", "2296/16")
)
