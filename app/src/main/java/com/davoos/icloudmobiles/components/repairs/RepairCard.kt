package com.davoos.icloudmobiles.components.repairs

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.database.Repair

@Composable
fun RepairCard(

    repair: Repair,

    onStatusUpdate: (
        String
    ) -> Unit

) {

    val context = LocalContext.current

    // STATUS COLORS

    val statusColor = when (repair.status) {

        "Pending" ->
            Color(0xFFFF9800)

        "Working" ->
            Color(0xFF2196F3)

        "Completed" ->
            Color(0xFF4CAF50)

        "Delivered" ->
            Color(0xFF9E9E9E)

        else ->
            Color.Gray
    }

    // BUTTON TEXT

    val buttonText = when (repair.status) {

        "Pending" ->
            "Start Work"

        "Working" ->
            "Complete Repair"

        "Completed" ->
            "Deliver Phone"

        else ->
            "Done"
    }

    // NEXT STATUS

    val nextStatus = when (repair.status) {

        "Pending" ->
            "Working"

        "Working" ->
            "Completed"

        "Completed" ->
            "Delivered"

        else ->
            "Delivered"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 16.dp,
                vertical = 8.dp
            ),

        shape = RoundedCornerShape(24.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            // TOP ROW

            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = repair.customerName,

                        fontWeight =
                            FontWeight.Bold,

                        fontSize = 19.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(4.dp)
                    )

                    Text(
                        text = repair.phoneModel,

                        color = Color.Gray,

                        fontSize = 13.sp
                    )
                }

                // STATUS CHIP

                Surface(
                    shape =
                        RoundedCornerShape(50.dp),

                    color =
                        statusColor.copy(
                            alpha = 0.15f
                        )
                ) {

                    Text(
                        text = repair.status,

                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 7.dp
                        ),

                        color = statusColor,

                        fontWeight = FontWeight.Bold,

                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ISSUE SECTION

            Text(
                text = "Issue",

                style =
                    MaterialTheme.typography
                        .labelMedium,

                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = repair.issue,

                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // DETAILS BOX

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFF8FAFC),
                        shape = RoundedCornerShape(18.dp)
                    )
                    .padding(14.dp)
            ) {

                DetailRow(
                    title = "Customer Number",
                    value = repair.mobileNumber
                )

                Spacer(modifier = Modifier.height(10.dp))

                DetailRow(
                    title = "Technician",
                    value =
                        repair.assignedTechnician
                )

                Spacer(modifier = Modifier.height(10.dp))

                DetailRow(
                    title = "Amount",
                    value = "₹${repair.amount}"
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // CUSTOMER CONTACT ACTIONS

            if (repair.status == "Completed") {

                Row(
                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {

                    // WHATSAPP

                    OutlinedButton(

                        onClick = {

                            val message =

                                "Hello ${repair.customerName}, your ${repair.phoneModel} repair is completed. Please collect your device from iCloud Mobiles."

                            val url =

                                "https://wa.me/91${repair.mobileNumber}?text=${Uri.encode(message)}"

                            val intent = Intent(

                                Intent.ACTION_VIEW,

                                Uri.parse(url)
                            )

                            context.startActivity(intent)
                        },

                        modifier = Modifier.weight(1f)

                    ) {

                        Text("WhatsApp")
                    }

                    // CALL

                    OutlinedButton(

                        onClick = {

                            val intent = Intent(

                                Intent.ACTION_DIAL,

                                Uri.parse(
                                    "tel:${repair.mobileNumber}"
                                )
                            )

                            context.startActivity(intent)
                        },

                        modifier = Modifier.weight(1f)

                    ) {

                        Text("Call")
                    }

                    // SMS

                    OutlinedButton(

                        onClick = {

                            val intent = Intent(

                                Intent.ACTION_VIEW,

                                Uri.parse(
                                    "sms:${repair.mobileNumber}"
                                )
                            )

                            intent.putExtra(

                                "sms_body",

                                "Hello ${repair.customerName}, your ${repair.phoneModel} repair is completed. Please collect your device from iCloud Mobiles."
                            )

                            context.startActivity(intent)
                        },

                        modifier = Modifier.weight(1f)

                    ) {

                        Text("SMS")
                    }
                }

                Spacer(
                    modifier = Modifier.height(16.dp)
                )
            }

            // ACTION BUTTON

            if (repair.status != "Delivered") {

                Button(
                    onClick = {

                        onStatusUpdate(
                            nextStatus
                        )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),

                    shape =
                        RoundedCornerShape(18.dp),

                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                statusColor
                        )
                ) {

                    Text(
                        text = buttonText,

                        fontSize = 15.sp,

                        fontWeight =
                            FontWeight.Bold
                    )
                }

            } else {

                Surface(
                    modifier = Modifier
                        .fillMaxWidth(),

                    shape =
                        RoundedCornerShape(18.dp),

                    color =
                        Color(0xFFE8F5E9)
                ) {

                    Text(
                        text =
                            "✅ Phone Delivered Successfully",

                        modifier = Modifier.padding(
                            vertical = 16.dp
                        ),

                        color =
                            Color(0xFF2E7D32),

                        fontWeight =
                            FontWeight.Bold,

                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun DetailRow(

    title: String,

    value: String

) {

    Row(
        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {

        Text(
            text = title,

            color = Color.Gray,

            fontSize = 13.sp
        )

        Text(
            text = value,

            fontWeight = FontWeight.SemiBold,

            fontSize = 13.sp
        )
    }
}