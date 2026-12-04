package com.riramzy.pillfllow.ui.components.dashboard.patient

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.riramzy.pillfllow.ui.components.custom.PillFlowStatusCard
import com.riramzy.pillfllow.ui.theme.PillFlowTheme
import com.riramzy.pillfllow.utils.medication.ComplianceStatus
import com.riramzy.pillfllow.utils.medication.IndicatorColor
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.vectorResource
import pillfllow.shared.generated.resources.Res
import pillfllow.shared.generated.resources.compliance_late
import pillfllow.shared.generated.resources.compliance_missed
import pillfllow.shared.generated.resources.compliance_ontime
import pillfllow.shared.generated.resources.next
import pillfllow.shared.generated.resources.pills
import pillfllow.shared.generated.resources.skip

@Composable
fun PillFlowComplianceCard(
    modifier: Modifier = Modifier,
    status: ComplianceStatus = ComplianceStatus.ON_TIME,
    title: String = "Take Medication",
    subtitle: String = "Take",
    badgeText: String = "100% On-Time"
) {
    var icon: DrawableResource
    var color: Color
    var backgroundColor: Color

    when (status) {
        ComplianceStatus.DEFAULT -> {
            if (badgeText == "No Schedule") {
                icon = Res.drawable.pills
                color = MaterialTheme.colorScheme.onPrimary
                backgroundColor = MaterialTheme.colorScheme.primary
            } else {
                icon = Res.drawable.next
                color = MaterialTheme.colorScheme.onPrimary
                backgroundColor = MaterialTheme.colorScheme.primary
            }
        }

        ComplianceStatus.ON_TIME -> {
            icon = Res.drawable.compliance_ontime
            color = IndicatorColor.GREEN.color
            backgroundColor = IndicatorColor.GREEN_CONTAINER.color
        }

        ComplianceStatus.LATE -> {
            icon = Res.drawable.compliance_late
            color = IndicatorColor.YELLOW.color
            backgroundColor = IndicatorColor.YELLOW_CONTAINER.color
        }

        ComplianceStatus.MISSED -> {
            icon = Res.drawable.compliance_missed
            color = IndicatorColor.RED.color
            backgroundColor = IndicatorColor.RED_CONTAINER.color
        }

        ComplianceStatus.SKIPPED -> {
            icon = Res.drawable.skip
            color = IndicatorColor.BLUE.color
            backgroundColor = IndicatorColor.BLUE_CONTAINER.color
        }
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
                .padding(15.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(
                            color = backgroundColor,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = vectorResource(icon),
                        contentDescription = "null",
                        modifier = Modifier.size(10.dp),
                        tint = color
                    )
                }

                Text(
                    text = title,
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }


            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                shape = RoundedCornerShape(25.dp)
            ) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }


            PillFlowStatusCard(
                status = status,
                customText = badgeText,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PilFlowComplianceCardPreview() {
    PillFlowTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(10.dp)
        ) {
            PillFlowComplianceCard(
                title = "All Set For Today!",
                subtitle = "All 3 scheduled doses completed",
                badgeText = "100% On-Time",
                status = ComplianceStatus.DEFAULT
            )

            PillFlowComplianceCard(
                title = "All Set For Today!",
                subtitle = "All 3 scheduled doses completed",
                badgeText = "100% On-Time",
                status = ComplianceStatus.ON_TIME
            )

            PillFlowComplianceCard(
                title = "Next: Aspirin 500mg",
                subtitle = "Scheduled for 8:00 PM (In 2 hours)",
                badgeText = "2 Doses Left",
                status = ComplianceStatus.LATE
            )

            PillFlowComplianceCard(
                title = "Overdue: Vitamin C",
                subtitle = "Was due at 2:00 PM (35 mins ago)",
                badgeText = "Grace Expired",
                status = ComplianceStatus.MISSED
            )

            PillFlowComplianceCard(
                title = "Skipped: Vitamin D",
                subtitle = "1 scheduled doses skipped today",
                badgeText = "Skipped",
                status = ComplianceStatus.SKIPPED
            )
        }
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES, showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun PilFlowComplianceCardPreviewDark() {
    PillFlowTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(10.dp)
        ) {
            PillFlowComplianceCard(
                title = "All Set For Today!",
                subtitle = "All 3 scheduled doses completed",
                badgeText = "No Schedule",
                status = ComplianceStatus.DEFAULT
            )

            PillFlowComplianceCard(
                title = "All Set For Today!",
                subtitle = "All 3 scheduled doses completed",
                badgeText = "100% On-Time",
                status = ComplianceStatus.ON_TIME
            )

            PillFlowComplianceCard(
                title = "Next: Aspirin 500mg",
                subtitle = "Scheduled for 8:00 PM (In 2 hours)",
                badgeText = "2 Doses Left",
                status = ComplianceStatus.LATE
            )

            PillFlowComplianceCard(
                title = "Overdue: Vitamin C",
                subtitle = "Was due at 2:00 PM (35 mins ago)",
                badgeText = "Grace Expired",
                status = ComplianceStatus.MISSED
            )

            PillFlowComplianceCard(
                title = "Skipped: Vitamin D",
                subtitle = "1 scheduled doses skipped today",
                badgeText = "Skipped",
                status = ComplianceStatus.SKIPPED
            )
        }
    }
}
