package com.davoos.icloudmobiles.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.viewmodel.UserViewModel
import com.davoos.icloudmobiles.database.UserEntity
import kotlinx.coroutines.launch

@Composable
fun SelectEmployeeScreen(

    userViewModel: UserViewModel,

    onEmployeeSelected: (
        String
    ) -> Unit

) {

    var employees by remember {

        mutableStateOf<List<UserEntity>>(
            emptyList()
        )
    }

    val scope = rememberCoroutineScope()

    // LOAD EMPLOYEES

    LaunchedEffect(Unit) {

        scope.launch {

            employees =
                userViewModel.getAllEmployees()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Select Employee",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color.Black
        )

        Spacer(modifier = Modifier.height(30.dp))

        // EMPTY STATE

        if (employees.isEmpty()) {

            Spacer(modifier = Modifier.height(80.dp))

            Text(
                text = "No Employees Found",

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold,

                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Ask owner to create employees",

                fontSize = 16.sp,

                color = Color.LightGray
            )
        }

        // EMPLOYEE LIST

        else {

            LazyColumn(

                verticalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                items(employees) { employee ->

                    EmployeeCard(
                        name = employee.name
                    ) {

                        onEmployeeSelected(
                            employee.name
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EmployeeCard(

    name: String,

    onClick: () -> Unit

) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .clickable {

                onClick()
            },

        shape = RoundedCornerShape(20.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(20.dp),

            verticalArrangement =
                Arrangement.Center
        ) {

            Text(
                text = name,

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold,

                color = Color.Black
            )
        }
    }
}