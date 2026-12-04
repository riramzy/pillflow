package com.riramzy.pillfllow.ui.components.dashboard.patient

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.riramzy.pillfllow.ui.components.custom.PillFlowPillColor
import com.riramzy.pillfllow.ui.components.custom.PillFlowPillShape
import com.riramzy.pillfllow.ui.components.custom.PillFlowStatusCard
import com.riramzy.pillfllow.ui.theme.PillFlowTheme
import com.riramzy.pillfllow.utils.medication.ComplianceStatus
import com.riramzy.pillfllow.utils.pill.PillColor
import com.riramzy.pillfllow.utils.pill.PillShape

@Composable
fun PillFlowScheduledDoseCard(
    modifier: Modifier = Modifier,
    name: String = "Aspirin",
    dose: String = "500mg",
    time: String = "8:00 PM",
    color: PillColor = PillColor.CORAL_RED,
    shape: PillShape = PillShape.CAPSULE,
    status: ComplianceStatus = ComplianceStatus.DEFAULT,
    badgeText: String = "100% On-Time",
) {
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
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(2f)
                ) {
                    PillFlowPillColor(
                        color = color
                    )

                    PillFlowPillShape(
                        shape = shape
                    )

                    Text(
                        text = "$name, $dose",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )
                }

                Text(
                    text = time,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(0.5f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            PillFlowStatusCard(
                modifier = Modifier.fillMaxWidth(),
                status = status,
                customText = badgeText
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PillFlowScheduledDoseCardPreview() {
    PillFlowTheme {
        PillFlowScheduledDoseCard(
            name = "Aspirin",
            dose = "500mg",
            time = "8:00 PM",
            color = PillColor.CORAL_RED,
            modifier = Modifier.padding(15.dp)
        )
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES, showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun PillFlowScheduledDoseCardPreviewDark() {
    PillFlowTheme {
        PillFlowScheduledDoseCard(
            name = "Aspirin",
            dose = "500mg",
            time = "8:00 PM",
            color = PillColor.CORAL_RED,
            modifier = Modifier.padding(15.dp)
        )
    }
}