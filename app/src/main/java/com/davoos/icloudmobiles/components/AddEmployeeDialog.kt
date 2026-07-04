package com.davoos.icloudmobiles.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.components.common.RoleChip

@Composable
fun AddEmployeeDialog(

    onDismiss: () -> Unit,

    onSave: (
        String,
        String,
        String
    ) -> Unit

) {

    var name by remember {
        mutableStateOf("")
    }

    var phone by remember {
        mutableStateOf("")
    }

    // EMPLOYEE TYPE

    var selectedEmployeeType by remember {
        mutableStateOf("Sales")
    }

    AlertDialog(

        onDismissRequest = {
            onDismiss()
        },

        title = {
            Text("Add Employee")
        },

        text = {

            Column {

                // NAME

                OutlinedTextField(

                    value = name,

                    onValueChange = {
                        name = it
                    },

                    label = {
                        Text("Name")
                    },

                    modifier =
                        Modifier.fillMaxWidth()
                )

                Spacer(
                    modifier =
                        Modifier.height(8.dp)
                )

                // PHONE

                OutlinedTextField(

                    value = phone,

                    onValueChange = {
                        phone = it
                    },

                    label = {
                        Text("Phone")
                    },

                    modifier =
                        Modifier.fillMaxWidth()
                )

                Spacer(
                    modifier =
                        Modifier.height(16.dp)
                )

                // EMPLOYEE TYPE TITLE

                Text(
                    text = "Select Employee Type",

                    style =
                        MaterialTheme
                            .typography
                            .titleSmall,

                    fontWeight =
                        FontWeight.SemiBold
                )

                Spacer(
                    modifier =
                        Modifier.height(10.dp)
                )

                // TYPE CHIPS

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(8.dp)
                ) {

                    RoleChip(
                        title = "Sales",

                        selected =
                            selectedEmployeeType ==
                                    "Sales"
                    ) {

                        selectedEmployeeType =
                            "Sales"
                    }

                    RoleChip(
                        title = "Technician",

                        selected =
                            selectedEmployeeType ==
                                    "Technician"
                    ) {

                        selectedEmployeeType =
                            "Technician"
                    }

                    RoleChip(
                        title = "Others",

                        selected =
                            selectedEmployeeType ==
                                    "Others"
                    ) {

                        selectedEmployeeType =
                            "Others"
                    }
                }
            }
        },

        confirmButton = {

            Button(

                onClick = {

                    if (
                        name.isNotBlank() &&
                        phone.isNotBlank()
                    ) {

                        onSave(
                            name,
                            phone,
                            selectedEmployeeType
                        )
                    }
                }
            ) {

                Text("Save")
            }
        },

        dismissButton = {

            TextButton(

                onClick = {
                    onDismiss()
                }
            ) {

                Text("Cancel")
            }
        }
    )
}