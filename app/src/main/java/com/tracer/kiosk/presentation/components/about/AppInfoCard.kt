
package com.tracer.kiosk.presentation.components.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.tracer.kiosk.R

@Composable
fun AppInfoCard(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(12.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(
                R.string.about_version,
                "1.0.0"
            ),
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(32.dp))

        val description = stringResource(
            R.string.about_app_description
        )

        Text(
            text = buildAnnotatedString {
                val productName = "Tracer"
                val start = description.indexOf(productName)

                if (start >= 0) {
                    append(description.substring(0, start))

                    withStyle(
                        SpanStyle(
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append(productName)
                    }

                    append(description.substring(start + productName.length))
                } else {
                    append(description)
                }
            },
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
