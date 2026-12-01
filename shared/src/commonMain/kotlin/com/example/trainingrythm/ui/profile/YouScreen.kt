package com.example.trainingrythm.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.trainingrythm.model.Sex
import com.example.trainingrythm.ui.components.AppCard
import com.example.trainingrythm.ui.components.LabeledField
import kotlinx.datetime.format.Padding

@Composable
fun YouScreen(
    viewModel: ProfileViewModel,
    onSaved: () -> Unit
) {
    val form by viewModel.form.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "You",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            AppCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Your details",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Used for your weight goal.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Sex",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Sex.entries.forEach { sex ->
                        FilterChip(
                            selected = form.sex == sex,
                            onClick = {
                                viewModel.onSexChange(sex)
                            },
                            label = {
                                Text(
                                    text = sex.label()
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    LabeledField(
                        modifier = Modifier.weight(1f),
                        label = "Age",
                        value = form.age,
                        onValueChange = viewModel::onAgeChange,
                        keyboardType = KeyboardType.Number
                    )
                    LabeledField(
                        modifier = Modifier.weight(1f),
                        label = "Height (cm)",
                        value = form.heightCm,
                        onValueChange = viewModel::onHeightChange,
                        keyboardType = KeyboardType.Number
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    LabeledField(
                        modifier = Modifier.weight(1f),
                        label = "Weight (kg)",
                        value = form.weightKg,
                        onValueChange = viewModel::onWeightChange,
                        keyboardType = KeyboardType.Decimal
                    )
                    LabeledField(
                        modifier = Modifier.weight(1f),
                        label = "Target weight (kg)",
                        value = form.targetWeightKg,
                        onValueChange = viewModel::onTargetWeightChange,
                        keyboardType = KeyboardType.Decimal
                    )
                }

                form.error?.let { error ->
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        viewModel.save(onSaved)
                    },
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(
                        horizontal = 24.dp,
                        vertical = 14.dp
                    )
                ) {
                    Text(
                        text = "Save",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

private fun Sex.label(): String = when (this) {
    Sex.FEMALE -> "Female"
    Sex.MALE -> "Male"
}