package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.components.AddEmployeeDialog
import com.davoos.icloudmobiles.components.dashboard.DashboardCard
import com.davoos.icloudmobiles.components.dashboard.EmployeeCard
import com.davoos.icloudmobiles.database.UserEntity
import com.davoos.icloudmobiles.viewmodel.UserViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeesScreen(

    userViewModel: UserViewModel,

    onBackClick: () -> Unit

) {

    // PHONE BACK BUTTON

    BackHandler {

        onBackClick()
    }

    // EMPLOYEE LIST

    var employees by remember {

        mutableStateOf<List<UserEntity>>(

            emptyList()
        )
    }

    // DIALOG STATE

    var showDialog by remember {

        mutableStateOf(false)
    }

    val scope =
        rememberCoroutineScope()

    // LOAD EMPLOYEES

    LaunchedEffect(Unit) {

        scope.launch {

            employees =

                userViewModel
                    .getAllEmployees()
        }
    }

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(

                onClick = {

                    showDialog = true
                }
            ) {

                Icon(

                    imageVector =
                        Icons.Default.Add,

                    contentDescription =
                        "Add Employee"
                )
            }
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // TITLE

            Text(

                text = "Employees",

                style =
                    MaterialTheme
                        .typography
                        .headlineMedium,

                fontWeight =
                    FontWeight.Bold
            )

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )

            // DASHBOARD CARDS

            Row(

                modifier =
                    Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                // TOTAL EMPLOYEES

                DashboardCard(

                    title = "Total",

                    value =
                        employees
                            .size
                            .toString()
                )

                // ACTIVE EMPLOYEES

                DashboardCard(

                    title = "Active",

                    value =
                        employees.count {

                            it.isActive

                        }.toString()
                )

                // TOTAL SALES

                DashboardCard(

                    title = "Sales",

                    value =
                        "₹${employees.sumOf { it.todaySales }.toInt()}"
                )
            }

            Spacer(
                modifier =
                    Modifier.height(20.dp)
            )

            // EMPLOYEE LIST

            LazyColumn {

                items(employees) { employee ->

                    EmployeeCard(

                        employee = employee,

                        // STOP ACCESS

                        onDelete = {

                            scope.launch {

                                // IF ACTIVE
                                // STOP ACCESS

                                if (employee.isActive) {

                                    userViewModel
                                        .stopEmployeeAccess(

                                            employee.name
                                        )

                                } else {

                                    // ENABLE AGAIN

                                    userViewModel
                                        .enableEmployeeAccess(

                                            employee.name
                                        )
                                }

                                // RELOAD EMPLOYEES

                                employees =

                                    userViewModel
                                        .getAllEmployees()
                            }
                        }
                    )
                }
            }
        }

        // ADD EMPLOYEE DIALOG

        if (showDialog) {

            AddEmployeeDialog(

                onDismiss = {

                    showDialog = false
                },

                onSave = {
                        name,
                        phone,
                        employeeType ->

                    scope.launch {

                        userViewModel
                            .createEmployee(

                                name = name,

                                phone = phone,

                                employeeType =
                                    employeeType
                            )

                        // REFRESH LIST

                        employees =

                            userViewModel
                                .getAllEmployees()

                        showDialog = false
                    }
                }
            )
        }
    }
}