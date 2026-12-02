package com.riramzy.pillfllow.ui.components.custom

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.riramzy.pillfllow.ui.theme.PillFlowTheme

@Composable
fun PillFlowCustomAlertDialog(
    modifier: Modifier = Modifier,
    title: String = "Dialog Title",
    body: @Composable () -> Unit = {},
    confirmButton: @Composable () -> Unit = {},
    dismissButton: @Composable () -> Unit = {},
    onDismissRequest: () -> Unit = {}
) {
    AlertDialog(
        onDismissRequest = { onDismissRequest() },
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.primary
            )
        },
        text = {
            body()
        },
        confirmButton = {
            confirmButton()
        },
        dismissButton = {
            dismissButton()
        },
        modifier = modifier
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PillFlowCustomAlertDialogPreview() {
    PillFlowTheme {
        PillFlowCustomAlertDialog(
            title = "Dialog Title",
            body = {
                Text(
                    text = "Dialog Body",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            confirmButton = {
                PillFlowButton(text = "Confirm")
            },
            dismissButton = {
                PillFlowButton(text = "Dismiss")
            }
        )
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES, showBackground = true, showSystemUi = true)
@Composable
fun PillFlowCustomAlertDialogPreviewDark() {
    PillFlowTheme {
        PillFlowCustomAlertDialog(
            title = "Dialog Title",
            body = {
                Text(
                    text = "Dialog Body",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            confirmButton = {
                PillFlowButton(text = "Confirm")
            },
            dismissButton = {
                PillFlowButton(text = "Dismiss")
            }
        )
    }
}