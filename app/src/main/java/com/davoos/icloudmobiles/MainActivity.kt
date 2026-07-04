package com.davoos.icloudmobiles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.room.Room
import com.davoos.icloudmobiles.database.AppDatabase
import com.davoos.icloudmobiles.navigation.AppNavigation
import com.davoos.icloudmobiles.viewmodel.ProductViewModel
import com.davoos.icloudmobiles.viewmodel.RepairViewModel
import com.davoos.icloudmobiles.viewmodel.SaleViewModel
import com.davoos.icloudmobiles.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(

        savedInstanceState: Bundle?

    ) {

        super.onCreate(
            savedInstanceState
        )

        enableEdgeToEdge()

        // DATABASE

        val database = Room.databaseBuilder(

            applicationContext,

            AppDatabase::class.java,

            "icloudmobiles_database"

        )

            // TEMPORARY FOR DEVELOPMENT
            // CLEARS DATABASE ON VERSION CHANGE

            .fallbackToDestructiveMigration()

            .build()

        // DAOs

        val productDao =
            database.productDao()

        val repairDao =
            database.repairDao()

        val saleDao =
            database.saleDao()

        val userDao =
            database.userDao()

        // VIEW MODELS

        val productViewModel =

            ProductViewModel(
                productDao
            )

        val repairViewModel =

            RepairViewModel(
                repairDao
            )

        val saleViewModel =

            SaleViewModel(
                saleDao
            )

        val userViewModel =

            UserViewModel(
                userDao
            )

        // APP UI

        setContent {

            MaterialTheme {

                Surface(

                    modifier =
                        Modifier.fillMaxSize(),

                    color =
                        Color(0xFFF5F7FA)

                ) {

                    AppNavigation(

                        viewModel =
                            productViewModel,

                        repairViewModel =
                            repairViewModel,

                        saleViewModel =
                            saleViewModel,

                        userViewModel =
                            userViewModel
                    )
                }
            }
        }
    }
}