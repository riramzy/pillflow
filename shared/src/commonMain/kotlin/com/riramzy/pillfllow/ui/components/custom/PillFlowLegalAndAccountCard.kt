package com.riramzy.pillfllow.ui.components.custom

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.riramzy.pillfllow.getPlatform
import com.riramzy.pillfllow.ui.theme.PillFlowTheme
import com.riramzy.pillfllow.utils.platform.canScheduleExactAlarms
import com.riramzy.pillfllow.utils.platform.openExactAlarmSettings
import com.riramzy.pillfllow.utils.platform.openUrl

private const val PRIVACY_POLICY_URL = "https://riramzy.github.io/pillflow-legal/privacy.html"

@Composable
fun PillFlowLegalAndAccountCard(
    modifier: Modifier = Modifier
) {
    var exactAlarmsEnabled by remember {
        mutableStateOf(
            runCatching { canScheduleExactAlarms() }.getOrDefault(false)
        )
    }

    val isAndroid = remember {
        runCatching { getPlatform().name.startsWith("Android", ignoreCase = true) }.getOrDefault(true)
    }

    LifecycleResumeEffect(Unit) {
        exactAlarmsEnabled = runCatching { canScheduleExactAlarms() }.getOrDefault(false)
        onPauseOrDispose {}
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(0.5f),
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        shape = RoundedCornerShape(25.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(20.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
            ) {
                Text(
                    text = "Privacy & Legal",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "Privacy policy, reminder permissions & medical notice",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            if (isAndroid) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight(),
                        shape = RoundedCornerShape(25.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Enable Exact Reminders",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(start = 6.dp)
                            )

                            Switch(
                                checked = exactAlarmsEnabled,
                                onCheckedChange = { openExactAlarmSettings() },
                            )
                        }
                    }

                    Text(
                        text = "Enabling this will allow dose reminders to arrive right on time.",
                        fontSize = 10.sp,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }

            PillFlowButton(
                modifier = Modifier.fillMaxWidth(),
                text = "Privacy Policy",
                customColor = MaterialTheme.colorScheme.secondaryContainer,
                customTextColor = MaterialTheme.colorScheme.onSecondaryContainer,
                onClick = { openUrl(PRIVACY_POLICY_URL) }
            )

            Text(
                text = "PillFlow is a medication reminder and adherence tracker. It does not provide medical advice, diagnosis, or treatment. Always consult a qualified healthcare professional for medical decisions.",
                fontSize = 10.sp,
                fontWeight = FontWeight.Light,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PillFlowLegalAndAccountCardPreview() {
    PillFlowTheme {
        PillFlowLegalAndAccountCard(modifier = Modifier.padding(15.dp))
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES, showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun PillFlowLegalAndAccountCardPreviewDark() {
    PillFlowTheme {
        PillFlowLegalAndAccountCard(modifier = Modifier.padding(15.dp))
    }
}