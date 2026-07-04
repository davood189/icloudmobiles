package com.davoos.icloudmobiles.components.sales

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.components.inventory.CompactProductCard
import com.davoos.icloudmobiles.database.ProductEntity

@Composable
fun SalesProductList(

    products: List<ProductEntity>,

    selectedProduct: ProductEntity?,

    onProductSelected: (ProductEntity) -> Unit

) {

    LazyColumn(

        modifier = Modifier,

        contentPadding = PaddingValues(

            start = 16.dp,

            end = 16.dp,

            top = 8.dp,

            bottom = 120.dp
        )

    ) {

        items(

            items = products,

            key = {

                it.id
            }

        ) { product ->

            CompactProductCard(

                product = product,

                selected =

                    selectedProduct?.id ==
                            product.id,

                onClick = {

                    onProductSelected(
                        product
                    )
                }
            )
        }
    }
}