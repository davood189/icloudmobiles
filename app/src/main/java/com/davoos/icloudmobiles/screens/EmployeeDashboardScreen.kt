package com.davoos.icloudmobiles.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.components.common.AccessBlockedBanner
import com.davoos.icloudmobiles.components.dashboard.HeaderSection
import com.davoos.icloudmobiles.components.dashboard.ModernInfoCard
import com.davoos.icloudmobiles.components.sales.SalesCard
import com.davoos.icloudmobiles.database.UserEntity
import com.davoos.icloudmobiles.utils.AccessUtils

@Composable
fun EmployeeDashboardScreen(

    currentEmployee: UserEntity?,

    onBackClick: () -> Unit,

    onAddStockClick: () -> Unit,

    onInventoryClick: () -> Unit,

    onSalesClick: () -> Unit,

    onSalesHistoryClick: () -> Unit,

    onRepairClick: () -> Unit

) {

    // PHONE BACK BUTTON

    BackHandler {

        onBackClick()
    }

    // SEARCH

    var searchText by remember {

        mutableStateOf("")
    }

    // ACCESS CONTROL

    val hasFullAccess =

        AccessUtils.hasFullAccess(

            employee =
                currentEmployee,

            isOwner = false
        )

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(
                Color(0xFFF5F7FA)
            )
    ) {

        // HEADER

        HeaderSection()

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(18.dp)
        ) {

            // TITLE

            Text(

                text = "Employee Dashboard",

                fontSize = 28.sp,

                fontWeight =
                    FontWeight.ExtraBold,

                color =
                    Color(0xFF111111)
            )

            Spacer(
                modifier =
                    Modifier.height(4.dp)
            )

            Text(

                text =
                    "Quick access tools",

                fontSize = 14.sp,

                color = Color.Gray
            )

            Spacer(
                modifier =
                    Modifier.height(20.dp)
            )

            // REUSABLE ACCESS BANNER

            if (!hasFullAccess) {

                AccessBlockedBanner(

                    message =
                        "Your work access has been disabled by owner. You can still view your history and performance data."
                )

                Spacer(
                    modifier =
                        Modifier.height(18.dp)
                )
            }

            // SEARCH

            OutlinedTextField(

                value = searchText,

                onValueChange = {

                    searchText = it
                },

                modifier =
                    Modifier.fillMaxWidth(),

                placeholder = {

                    Text(
                        "Search products..."
                    )
                },

                leadingIcon = {

                    Icon(

                        imageVector =
                            Icons.Default.Search,

                        contentDescription =
                            "Search"
                    )
                },

                shape =
                    RoundedCornerShape(18.dp),

                colors =
                    TextFieldDefaults.colors(

                        focusedContainerColor =
                            Color.White,

                        unfocusedContainerColor =
                            Color.White,

                        focusedIndicatorColor =
                            Color(0xFF1FA2FF),

                        unfocusedIndicatorColor =
                            Color.LightGray
                    )
            )

            Spacer(
                modifier =
                    Modifier.height(22.dp)
            )

            // SALES CARD

            SalesCard()

            Spacer(
                modifier =
                    Modifier.height(16.dp)
            )

            // INFO CARDS

            Row(

                modifier =
                    Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                ModernInfoCard(

                    title = "Tasks",

                    value = "12"
                )

                ModernInfoCard(

                    title = "Sales",

                    value = "8"
                )
            }

            Spacer(
                modifier =
                    Modifier.height(24.dp)
            )

            // FIRST ROW

            Row(

                modifier =
                    Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                // ADD STOCK

                Button(

                    onClick = {

                        if (hasFullAccess) {

                            onAddStockClick()
                        }
                    },

                    enabled =
                        hasFullAccess,

                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp),

                    shape =
                        RoundedCornerShape(18.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                Color(0xFF1FA2FF),

                            disabledContainerColor =
                                Color.LightGray
                        )
                ) {

                    Text(

                        text = "Add Stock",

                        fontSize = 16.sp,

                        color = Color.White
                    )
                }

                // NEW SALE

                Button(

                    onClick = {

                        if (hasFullAccess) {

                            onSalesClick()
                        }
                    },

                    enabled =
                        hasFullAccess,

                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp),

                    shape =
                        RoundedCornerShape(18.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                Color.Black,

                            disabledContainerColor =
                                Color.LightGray
                        )
                ) {

                    Text(

                        text = "New Sale",

                        fontSize = 16.sp,

                        color = Color.White
                    )
                }
            }

            Spacer(
                modifier =
                    Modifier.height(14.dp)
            )

            // SECOND ROW

            Row(

                modifier =
                    Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                // INVENTORY

                Button(

                    onClick = {

                        onInventoryClick()
                    },

                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp),

                    shape =
                        RoundedCornerShape(18.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                Color(0xFF1BCE6F)
                        )
                ) {

                    Text(

                        text = "Inventory",

                        fontSize = 16.sp,

                        color = Color.White
                    )
                }

                // REPAIR

                Button(

                    onClick = {

                        if (hasFullAccess) {

                            onRepairClick()
                        }
                    },

                    enabled =
                        hasFullAccess,

                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp),

                    shape =
                        RoundedCornerShape(18.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                Color(0xFFFF9800),

                            disabledContainerColor =
                                Color.LightGray
                        )
                ) {

                    Text(

                        text = "Repair Jobs",

                        fontSize = 16.sp,

                        color = Color.White
                    )
                }
            }

            Spacer(
                modifier =
                    Modifier.height(14.dp)
            )

            // THIRD ROW

            Row(

                modifier =
                    Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                // SALES HISTORY

                Button(

                    onClick = {

                        onSalesHistoryClick()
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),

                    shape =
                        RoundedCornerShape(18.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                Color(0xFF7C4DFF)
                        )
                ) {

                    Text(

                        text = "Sales History",

                        fontSize = 15.sp,

                        color = Color.White
                    )
                }
            }

            Spacer(
                modifier =
                    Modifier.height(26.dp)
            )

            // ACCESS NOTICE

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .background(

                        color =
                            Color(0xFFFFF3E0),

                        shape =
                            RoundedCornerShape(18.dp)
                    )
                    .padding(18.dp)
            ) {

                Column {

                    Text(

                        text = "Employee Access",

                        fontWeight =
                            FontWeight.Bold,

                        fontSize = 18.sp,

                        color =
                            Color(0xFFE65100)
                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    Text(

                        text =
                            "Analytics and employee management are available only for owners.",

                        color =
                            Color(0xFF6D4C41),

                        fontSize = 13.sp
                    )
                }
            }

            Spacer(
                modifier =
                    Modifier.height(20.dp)
            )
        }
    }
}