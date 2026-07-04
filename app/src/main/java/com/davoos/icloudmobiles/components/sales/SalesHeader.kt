package com.davoos.icloudmobiles.components.sales

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SalesHeader(

    totalProducts: Int,

    searchText: String,

    selectedCategory: String,

    onSearchChange: (String) -> Unit,

    onCategorySelected: (String) -> Unit

) {

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFFF7F8FA)
            )
            .padding(18.dp)

    ) {

        // HEADER BOX

        Card(

            modifier = Modifier
                .fillMaxWidth(),

            shape =
                RoundedCornerShape(24.dp),

            colors =
                CardDefaults.cardColors(

                    containerColor =
                        Color.White
                ),

            elevation =
                CardDefaults.cardElevation(

                    defaultElevation = 4.dp
                )

        ) {

            Column(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally

            ) {

                Text(

                    text = "New Sale",

                    fontSize = 30.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color.Black
                )

                Spacer(

                    modifier = Modifier
                        .height(6.dp)
                )

                Text(

                    text =
                        "$totalProducts Products Available",

                    fontSize = 14.sp,

                    color = Color.Gray
                )
            }
        }

        Spacer(

            modifier = Modifier
                .height(18.dp)
        )

        // SEARCH BAR

        Card(

            shape =
                RoundedCornerShape(18.dp),

            elevation =
                CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                ),

            colors =
                CardDefaults.cardColors(
                    containerColor = Color.White
                )

        ) {

            OutlinedTextField(

                value =
                    searchText,

                onValueChange =
                    onSearchChange,

                modifier = Modifier
                    .fillMaxWidth(),

                placeholder = {

                    Text(
                        "Search products..."
                    )
                },

                shape =
                    RoundedCornerShape(18.dp),

                singleLine = true
            )
        }

        Spacer(

            modifier = Modifier
                .height(18.dp)
        )

        // CATEGORY FILTERS

        Row(

            modifier = Modifier
                .horizontalScroll(

                    rememberScrollState()
                ),

            horizontalArrangement =
                Arrangement.spacedBy(10.dp)

        ) {

            CategoryChip(

                text = "All",

                selected =
                    selectedCategory == "All",

                onClick = {

                    onCategorySelected("All")
                }
            )

            CategoryChip(

                text = "New",

                selected =
                    selectedCategory == "New",

                onClick = {

                    onCategorySelected("New")
                }
            )

            CategoryChip(

                text = "Used",

                selected =
                    selectedCategory == "Used",

                onClick = {

                    onCategorySelected("Used")
                }
            )

            CategoryChip(

                text = "Accessories",

                selected =
                    selectedCategory == "Accessories",

                onClick = {

                    onCategorySelected("Accessories")
                }
            )

            CategoryChip(

                text = "Others",

                selected =
                    selectedCategory == "Others",

                onClick = {

                    onCategorySelected("Others")
                }
            )
        }
    }
}

@Composable
fun CategoryChip(

    text: String,

    selected: Boolean,

    onClick: () -> Unit

) {

    Card(

        modifier = Modifier
            .clickable {

                onClick()
            },

        shape =
            RoundedCornerShape(14.dp),

        colors =
            CardDefaults.cardColors(

                containerColor =

                    if (selected)

                        Color(0xFF2962FF)

                    else

                        Color.White
            ),

        elevation =
            CardDefaults.cardElevation(

                defaultElevation = 2.dp
            )

    ) {

        Text(

            text = text,

            modifier = Modifier
                .padding(

                    horizontal = 16.dp,
                    vertical = 10.dp
                ),

            fontSize = 13.sp,

            fontWeight =
                FontWeight.Medium,

            color =

                if (selected)

                    Color.White

                else

                    Color.Black
        )
    }

    Spacer(

        modifier = Modifier
            .width(4.dp)
    )
}