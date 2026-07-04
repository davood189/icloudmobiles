package com.davoos.icloudmobiles.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.viewmodel.SaleViewModel
import kotlinx.coroutines.launch

@Composable
fun AnalyticsScreen(

    saleViewModel: SaleViewModel

) {

    var totalSales by remember {

        mutableStateOf(0.0)
    }

    var totalOrders by remember {

        mutableStateOf(0)
    }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {

        scope.launch {

            totalSales =

                saleViewModel
                    .getTotalSalesAmount()

            totalOrders =

                saleViewModel
                    .getSalesCount()
        }
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement.spacedBy(16.dp)

    ) {

        Text(

            text = "Sales Analytics",

            style =
                MaterialTheme.typography
                    .headlineMedium
        )

        // TOTAL SALES CARD

        Card(

            modifier = Modifier
                .fillMaxWidth()

        ) {

            Column(

                modifier = Modifier
                    .padding(16.dp)

            ) {

                Text(

                    text = "Total Sales"
                )

                Text(

                    text = "₹$totalSales",

                    style =
                        MaterialTheme.typography
                            .headlineSmall
                )
            }
        }

        // TOTAL ORDERS CARD

        Card(

            modifier = Modifier
                .fillMaxWidth()

        ) {

            Column(

                modifier = Modifier
                    .padding(16.dp)

            ) {

                Text(

                    text = "Total Orders"
                )

                Text(

                    text = totalOrders.toString(),

                    style =
                        MaterialTheme.typography
                            .headlineSmall
                )
            }
        }
    }
}