package com.davoos.icloudmobiles.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.viewmodel.UserViewModel
import kotlinx.coroutines.launch

@Composable
fun EmployeePatternScreen(

    employeeName: String,

    userViewModel: UserViewModel,

    onSuccess: () -> Unit

) {

    var pattern by remember {

        mutableStateOf("")
    }

    var firstPattern by remember {

        mutableStateOf("")
    }

    var message by remember {

        mutableStateOf("Loading...")
    }

    var setupMode by remember {

        mutableStateOf(false)
    }

    var confirmMode by remember {

        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()

    // LOAD EMPLOYEE

    LaunchedEffect(Unit) {

        scope.launch {

            val employee =
                userViewModel.getEmployeeByName(
                    employeeName
                )

            if (
                employee?.pattern.isNullOrBlank()
            ) {

                setupMode = true

                message =
                    "Create Your Pattern"
            }

            else {

                setupMode = false

                message =
                    "Enter Your Pattern"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),

        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ) {

        Text(
            text = employeeName,

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color.Black
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = message,

            fontSize = 16.sp,

            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        // ROW 1

        Row(
            horizontalArrangement =
                Arrangement.spacedBy(24.dp)
        ) {

            PatternDot("1", pattern) {
                pattern += "1"
            }

            PatternDot("2", pattern) {
                pattern += "2"
            }

            PatternDot("3", pattern) {
                pattern += "3"
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ROW 2

        Row(
            horizontalArrangement =
                Arrangement.spacedBy(24.dp)
        ) {

            PatternDot("4", pattern) {
                pattern += "4"
            }

            PatternDot("5", pattern) {
                pattern += "5"
            }

            PatternDot("6", pattern) {
                pattern += "6"
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ROW 3

        Row(
            horizontalArrangement =
                Arrangement.spacedBy(24.dp)
        ) {

            PatternDot("7", pattern) {
                pattern += "7"
            }

            PatternDot("8", pattern) {
                pattern += "8"
            }

            PatternDot("9", pattern) {
                pattern += "9"
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = pattern,

            fontSize = 22.sp,

            fontWeight = FontWeight.Bold,

            color = Color(0xFFFF9800)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // CONTINUE BUTTON

        Box(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(56.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF9800))
                .clickable {

                    if (pattern.length >= 4) {

                        scope.launch {

                            // SETUP MODE

                            if (setupMode) {

                                // FIRST ENTRY

                                if (!confirmMode) {

                                    firstPattern =
                                        pattern

                                    pattern = ""

                                    confirmMode = true

                                    message =
                                        "Confirm Your Pattern"
                                }

                                // CONFIRM ENTRY

                                else {

                                    if (
                                        pattern ==
                                        firstPattern
                                    ) {

                                        userViewModel
                                            .updateEmployeePattern(

                                                name =
                                                    employeeName,

                                                pattern =
                                                    pattern
                                            )

                                        onSuccess()
                                    }

                                    else {

                                        message =
                                            "Patterns Do Not Match"

                                        pattern = ""

                                        firstPattern = ""

                                        confirmMode =
                                            false
                                    }
                                }
                            }

                            // LOGIN MODE

                            else {

                                val success =
                                    userViewModel
                                        .loginEmployee(

                                            name =
                                                employeeName,

                                            pattern =
                                                pattern
                                        )

                                if (success) {

                                    onSuccess()
                                }

                                else {

                                    message =
                                        "Wrong Pattern"

                                    pattern = ""
                                }
                            }
                        }
                    }
                },

            contentAlignment =
                Alignment.Center
        ) {

            Text(
                text = "Continue",

                fontSize = 18.sp,

                fontWeight = FontWeight.Bold,

                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Clear Pattern",

            fontSize = 16.sp,

            color = Color.Red,

            modifier = Modifier.clickable {

                pattern = ""
            }
        )
    }
}