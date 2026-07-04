package com.davoos.icloudmobiles.components.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.davoos.icloudmobiles.database.UserEntity

@Composable
fun EmployeeCard(

    employee: UserEntity,

    onDelete: () -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),

        shape =
            RoundedCornerShape(20.dp)
    ) {

        Column(

            modifier = Modifier
                .padding(16.dp)
        ) {

            // TOP ROW

            Row(

                modifier =
                    Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                // EMPLOYEE NAME

                Text(

                    text = employee.name,

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium,

                    fontWeight =
                        FontWeight.Bold
                )

                // ACCESS STATUS

                Box(

                    modifier = Modifier
                        .background(

                            color =

                                if (employee.isActive)
                                    Color(0xFFE8F5E9)
                                else
                                    Color(0xFFFFEBEE),

                            shape =
                                RoundedCornerShape(50.dp)
                        )
                        .padding(

                            horizontal = 12.dp,

                            vertical = 6.dp
                        )
                ) {

                    Text(

                        text =

                            if (employee.isActive)
                                "Active"
                            else
                                "Blocked",

                        color =

                            if (employee.isActive)
                                Color(0xFF2E7D32)
                            else
                                Color(0xFFC62828),

                        fontWeight =
                            FontWeight.Bold
                    )
                }
            }

            Spacer(
                modifier =
                    Modifier.height(10.dp)
            )

            // EMPLOYEE TYPE CHIP

            Surface(

                shape =
                    RoundedCornerShape(50.dp),

                color =

                    when (employee.employeeType) {

                        "Sales" ->

                            Color(0xFFE3F2FD)

                        "Technician" ->

                            Color(0xFFE8F5E9)

                        else ->

                            Color(0xFFF3E5F5)
                    }
            ) {

                Text(

                    text =
                        employee.employeeType,

                    modifier =
                        Modifier.padding(

                            horizontal = 12.dp,

                            vertical = 6.dp
                        ),

                    color =

                        when (employee.employeeType) {

                            "Sales" ->

                                Color(0xFF1565C0)

                            "Technician" ->

                                Color(0xFF2E7D32)

                            else ->

                                Color(0xFF7B1FA2)
                        },

                    fontWeight =
                        FontWeight.Bold
                )
            }

            Spacer(
                modifier =
                    Modifier.height(12.dp)
            )

            // PHONE

            Text(
                text =
                    "Phone: ${employee.phone}"
            )

            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )

            // SALES

            Text(
                text =
                    "Sales: ₹${employee.todaySales}"
            )

            // REPAIRS

            Text(
                text =
                    "Repairs: ${employee.repairsDone}"
            )

            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )

            // ATTENDANCE

            Text(

                text =

                    if (employee.isPresent)
                        "Present"
                    else
                        "Absent",

                color =

                    if (employee.isPresent)
                        Color(0xFF2E7D32)
                    else
                        Color.Red
            )

            Spacer(
                modifier =
                    Modifier.height(14.dp)
            )

            // ACCESS BUTTON

            Button(

                onClick = {

                    onDelete()
                },

                modifier =
                    Modifier.fillMaxWidth(),

                shape =
                    RoundedCornerShape(14.dp),

                colors =
                    ButtonDefaults.buttonColors(

                        containerColor =

                            if (employee.isActive)
                                Color(0xFFD32F2F)
                            else
                                Color(0xFF2E7D32)
                    )
            ) {

                Text(

                    text =

                        if (employee.isActive)
                            "Stop Access"
                        else
                            "Enable Access"
                )
            }
        }
    }
}