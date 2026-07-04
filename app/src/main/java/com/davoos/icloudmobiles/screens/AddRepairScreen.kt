package com.davoos.icloudmobiles.screens

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.davoos.icloudmobiles.components.common.AccessBlockedBanner
import com.davoos.icloudmobiles.database.UserEntity
import com.davoos.icloudmobiles.utils.AccessUtils
import com.davoos.icloudmobiles.viewmodel.RepairViewModel
import com.davoos.icloudmobiles.viewmodel.UserViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRepairScreen(

    repairViewModel: RepairViewModel,

    userViewModel: UserViewModel,

    currentEmployee: UserEntity?,

    onBackClick: () -> Unit

) {

    BackHandler {

        onBackClick()
    }

    val scope =
        rememberCoroutineScope()

    // CENTRALIZED ACCESS SYSTEM

    val hasFullAccess =

        AccessUtils.hasFullAccess(

            employee =
                currentEmployee,

            isOwner =
                currentEmployee == null
        )

    // TECHNICIANS

    var technicians by remember {

        mutableStateOf<List<UserEntity>>(

            emptyList()
        )
    }

    // LOAD TECHNICIANS

    LaunchedEffect(Unit) {

        scope.launch {

            technicians =

                userViewModel
                    .getAllEmployees()
                    .filter {

                        it.employeeType ==
                                "Technician"
                    }
        }
    }

    // FORM STATES

    var customerName by remember {

        mutableStateOf("")
    }

    var mobileNumber by remember {

        mutableStateOf("")
    }

    var phoneModel by remember {

        mutableStateOf("")
    }

    var issue by remember {

        mutableStateOf("")
    }

    var amount by remember {

        mutableStateOf("")
    }

    // TECHNICIAN

    var assignedTechnician by remember {

        mutableStateOf("")
    }

    var expanded by remember {

        mutableStateOf(false)
    }

    // IMAGE

    var capturedImage by remember {

        mutableStateOf<Bitmap?>(
            null
        )
    }

    // CAMERA

    val cameraLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts
                    .TakePicturePreview()

        ) { bitmap ->

            if (bitmap != null) {

                capturedImage = bitmap
            }
        }

    // CAMERA PERMISSION

    val permissionLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts
                    .RequestPermission()

        ) { isGranted ->

            if (

                isGranted &&
                hasFullAccess

            ) {

                try {

                    cameraLauncher.launch(null)

                } catch (e: Exception) {

                    e.printStackTrace()
                }
            }
        }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(
                Color(0xFFF6F7FB)
            )
            .verticalScroll(
                rememberScrollState()
            )
            .navigationBarsPadding()
    ) {

        // HEADER

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(

                    horizontal = 16.dp,

                    vertical = 14.dp
                )
        ) {

            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )

            Text(

                text = "Add Repair",

                fontSize = 30.sp,

                fontWeight =
                    FontWeight.Bold,

                color = Color.Black
            )

            Spacer(
                modifier =
                    Modifier.height(4.dp)
            )

            Text(

                text =
                    "Create a new repair job",

                color = Color.Gray,

                fontSize = 13.sp
            )

            // REUSABLE ACCESS BANNER

            if (!hasFullAccess) {

                Spacer(
                    modifier =
                        Modifier.height(16.dp)
                )

                AccessBlockedBanner(

                    message =
                        "Repair access disabled by owner. You can still view repair history."
                )
            }
        }

        // FORM CARD

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            shape =
                RoundedCornerShape(28.dp),

            colors =
                CardDefaults.cardColors(

                    containerColor =
                        Color.White
                )
        ) {

            Column(

                modifier = Modifier
                    .padding(18.dp)
            ) {

                // CUSTOMER DETAILS

                Text(

                    text = "Customer Details",

                    fontWeight =
                        FontWeight.SemiBold,

                    fontSize = 15.sp
                )

                Spacer(
                    modifier =
                        Modifier.height(14.dp)
                )

                // CUSTOMER NAME

                OutlinedTextField(

                    value = customerName,

                    onValueChange = {

                        customerName = it
                    },

                    enabled =
                        hasFullAccess,

                    label = {

                        Text("Customer Name")
                    },

                    modifier =
                        Modifier.fillMaxWidth(),

                    singleLine = true,

                    shape =
                        RoundedCornerShape(18.dp)
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                // MOBILE NUMBER

                OutlinedTextField(

                    value = mobileNumber,

                    onValueChange = {

                        mobileNumber = it
                    },

                    enabled =
                        hasFullAccess,

                    label = {

                        Text("Mobile Number")
                    },

                    modifier =
                        Modifier.fillMaxWidth(),

                    singleLine = true,

                    shape =
                        RoundedCornerShape(18.dp)
                )

                Spacer(
                    modifier =
                        Modifier.height(18.dp)
                )

                // DEVICE DETAILS

                Text(

                    text = "Device Details",

                    fontWeight =
                        FontWeight.SemiBold,

                    fontSize = 15.sp
                )

                Spacer(
                    modifier =
                        Modifier.height(14.dp)
                )

                // PHONE MODEL

                OutlinedTextField(

                    value = phoneModel,

                    onValueChange = {

                        phoneModel = it
                    },

                    enabled =
                        hasFullAccess,

                    label = {

                        Text("Phone Model")
                    },

                    modifier =
                        Modifier.fillMaxWidth(),

                    singleLine = true,

                    shape =
                        RoundedCornerShape(18.dp)
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                // ISSUE

                OutlinedTextField(

                    value = issue,

                    onValueChange = {

                        issue = it
                    },

                    enabled =
                        hasFullAccess,

                    label = {

                        Text("Issue Description")
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp),

                    shape =
                        RoundedCornerShape(18.dp)
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                // REPAIR AMOUNT

                OutlinedTextField(

                    value = amount,

                    onValueChange = {

                        amount = it
                    },

                    enabled =
                        hasFullAccess,

                    label = {

                        Text("Repair Amount ₹")
                    },

                    modifier =
                        Modifier.fillMaxWidth(),

                    singleLine = true,

                    shape =
                        RoundedCornerShape(18.dp)
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                // TECHNICIAN DROPDOWN

                ExposedDropdownMenuBox(

                    expanded = expanded,

                    onExpandedChange = {

                        if (hasFullAccess) {

                            expanded = !expanded
                        }
                    }
                ) {

                    OutlinedTextField(

                        value =
                            assignedTechnician,

                        onValueChange = {},

                        enabled =
                            hasFullAccess,

                        readOnly = true,

                        label = {

                            Text(
                                "Assign Technician"
                            )
                        },

                        trailingIcon = {

                            ExposedDropdownMenuDefaults
                                .TrailingIcon(
                                    expanded = expanded
                                )
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),

                        shape =
                            RoundedCornerShape(18.dp)
                    )

                    ExposedDropdownMenu(

                        expanded = expanded,

                        onDismissRequest = {

                            expanded = false
                        }
                    ) {

                        technicians.forEach {
                                technician ->

                            DropdownMenuItem(

                                text = {

                                    Text(
                                        technician.name
                                    )
                                },

                                onClick = {

                                    assignedTechnician =
                                        technician.name

                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(
                    modifier =
                        Modifier.height(18.dp)
                )

                // CAMERA BUTTON

                OutlinedButton(

                    onClick = {

                        if (hasFullAccess) {

                            permissionLauncher.launch(

                                Manifest.permission.CAMERA
                            )
                        }
                    },

                    enabled =
                        hasFullAccess,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),

                    shape =
                        RoundedCornerShape(18.dp)
                ) {

                    Text(

                        text =

                            if (
                                capturedImage == null
                            )

                                "📷 Take Damage Photo"

                            else

                                "📷 Retake Photo",

                        fontSize = 14.sp
                    )
                }

                // IMAGE PREVIEW

                if (capturedImage != null) {

                    Spacer(
                        modifier =
                            Modifier.height(18.dp)
                    )

                    Image(

                        bitmap =
                            capturedImage!!
                                .asImageBitmap(),

                        contentDescription =
                            "Captured Damage Photo",

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                    )
                }

                Spacer(
                    modifier =
                        Modifier.height(24.dp)
                )

                // SAVE BUTTON

                Button(

                    onClick = {

                        // ACCESS BLOCK

                        if (!hasFullAccess) {

                            return@Button
                        }

                        // VALIDATION

                        if (

                            customerName.isBlank()
                            ||
                            mobileNumber.isBlank()
                            ||
                            phoneModel.isBlank()
                            ||
                            issue.isBlank()
                        ) {

                            return@Button
                        }

                        // SAVE REPAIR

                        repairViewModel.addRepair(

                            customerName =
                                customerName,

                            mobileNumber =
                                mobileNumber,

                            phoneModel =
                                phoneModel,

                            issue =
                                issue,

                            amount =
                                amount,

                            assignedTechnician =
                                assignedTechnician
                        )

                        // GO BACK

                        onBackClick()
                    },

                    enabled =
                        hasFullAccess,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),

                    shape =
                        RoundedCornerShape(20.dp),

                    colors =
                        ButtonDefaults.buttonColors(

                            containerColor =
                                Color(0xFFFF9800),

                            disabledContainerColor =
                                Color.LightGray
                        )
                ) {

                    Text(

                        text =
                            "Save Repair Job",

                        fontSize = 16.sp,

                        color = Color.White,

                        fontWeight =
                            FontWeight.Bold
                    )
                }
            }
        }

        Spacer(
            modifier =
                Modifier.height(30.dp)
        )
    }
}