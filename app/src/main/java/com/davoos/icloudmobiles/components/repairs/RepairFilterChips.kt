package com.davoos.icloudmobiles.components.repairs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun RepairFilterChips(

    selectedFilter: String,

    onFilterSelected: (
        String
    ) -> Unit

) {

    val filters = listOf(

        "All",

        "Pending",

        "Working",

        "Completed",

        "Delivered"
    )

    LazyRow(

        horizontalArrangement =
            Arrangement.spacedBy(10.dp),

        contentPadding =
            PaddingValues(
                horizontal = 2.dp
            )
    ) {

        items(filters) { filter ->

            RepairFilterChip(

                title = filter,

                selected =
                    selectedFilter == filter,

                onClick = {

                    onFilterSelected(
                        filter
                    )
                }
            )
        }
    }
}

@Composable
fun RepairFilterChip(

    title: String,

    selected: Boolean,

    onClick: () -> Unit

) {

    Surface(

        onClick = {
            onClick()
        },

        shape =
            RoundedCornerShape(50.dp),

        color =
            if (selected)
                Color(0xFFFF9800)
            else
                Color.White,

        shadowElevation =
            if (selected)
                2.dp
            else
                0.dp
    ) {

        Text(
            text = title,

            modifier = Modifier.padding(
                horizontal = 18.dp,
                vertical = 10.dp
            ),

            color =
                if (selected)
                    Color.White
                else
                    Color.Black,

            fontWeight =
                FontWeight.SemiBold
        )
    }
}