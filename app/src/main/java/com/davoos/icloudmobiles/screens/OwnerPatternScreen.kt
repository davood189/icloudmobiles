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
import androidx.compose.foundation.layout.size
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
fun OwnerPatternScreen(

    userViewModel: UserViewModel,

    onSuccess: () -> Unit

) {

    var pattern by remember {

        mutableStateOf("")
    }

    var message by remember {

        mutableStateOf("Tap your pattern")
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center
    ) {

        // TITLE

        Text(
            text = "Owner Pattern",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color.Black
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = message,

            fontSize = 16.sp,

            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        // ROW 1

        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp)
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
            horizontalArrangement = Arrangement.spacedBy(24.dp)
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
            horizontalArrangement = Arrangement.spacedBy(24.dp)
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

        // CURRENT PATTERN

        Text(
            text = pattern,

            fontSize = 22.sp,

            fontWeight = FontWeight.Bold,

            color = Color(0xFFFF6B00)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // CONTINUE BUTTON

        Box(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .height(56.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF6B00))
                .clickable {

                    if (pattern.length >= 4) {

                        scope.launch {

                            val ownerExists =
                                userViewModel.ownerExists()

                            // FIRST TIME SETUP

                            if (!ownerExists) {

                                userViewModel.createOwner(
                                    pattern
                                )

                                onSuccess()
                            }

                            // LOGIN

                            else {

                                val success =
                                    userViewModel.loginOwner(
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

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "Continue",

                fontSize = 18.sp,

                fontWeight = FontWeight.Bold,

                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // CLEAR BUTTON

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

@Composable
fun PatternDot(

    number: String,

    pattern: String,

    onClick: () -> Unit

) {

    val selected = pattern.contains(number)

    Box(
        modifier = Modifier
            .size(74.dp)
            .clip(CircleShape)
            .background(

                if (selected)
                    Color(0xFFFF6B00)

                else
                    Color(0xFFF1F1F1)
            )
            .clickable {

                if (!selected) {

                    onClick()
                }
            },

        contentAlignment = Alignment.Center
    ) {

        Text(
            text = number,

            fontSize = 24.sp,

            fontWeight = FontWeight.Bold,

            color =

                if (selected)
                    Color.White

                else
                    Color.Black
        )
    }
}