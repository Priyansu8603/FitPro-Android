package com.example.fitpro.ui.profile

import android.app.DatePickerDialog
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.fitpro.ui.theme.Primary

@Composable
fun UpdateProfileScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    onSaveClick: (UpdateProfileUiState) -> Unit
) {
    var uiState by remember { mutableStateOf(UpdateProfileUiState()) }
    val context = LocalContext.current

    val imagePicker =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uiState = uiState.copy(profileImageUri = uri)
        }

    var showDatePicker by remember { mutableStateOf(false) }

    LaunchedEffect(showDatePicker) {
        if (showDatePicker) {
            DatePickerDialog(
                context,
                { _, y, m, d ->
                    uiState = uiState.copy(dob = "$d/${m + 1}/$y")
                    showDatePicker = false
                },
                2000, 0, 1
            ).show()
        }
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF6F7FB))
            .imePadding()
            .verticalScroll(rememberScrollState())
    ) {

        UpdateProfileHeader(
            imageUri = uiState.profileImageUri,
            onBackClick = onBackClick,
            onCameraClick = { imagePicker.launch("image/*") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProfileForm(
            uiState = uiState,
            onStateChange = { uiState = it },
            onDobClick = { showDatePicker = true }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { onSaveClick(uiState) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Primary,
                contentColor = Color.White
            )
        ) {
            Text("Save Profile")
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}



@Composable
fun UpdateProfileHeader(
    imageUri: Uri?,
    onBackClick: () -> Unit,
    onCameraClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .background(
                Primary,
                RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
            )
    ) {

        IconButton(
            onClick = onBackClick,
            modifier = Modifier.padding(12.dp)
        ) {
            Icon(Icons.Default.ArrowBack, null, tint = Color.White)
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                "Set up your Profile",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(6.dp))

            Text(
                "Update your profile with better impression",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 13.sp
            )

            Spacer(Modifier.height(16.dp))

            Box {
                ProfileImage(imageUri)
                CameraButton(
                    modifier = Modifier.align(Alignment.BottomEnd),
                    onClick = onCameraClick
                )
            }
        }
    }
}

@Composable
fun ProfileImage(imageUri: Uri?) {
    Box(
        modifier = Modifier
            .size(100.dp)
            .clip(CircleShape)
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        if (imageUri != null) {
            Image(
                painter = rememberAsyncImagePainter(imageUri),
                contentDescription = "Profile",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Fit
            )
        } else {
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "Profile",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Fit
            )
        }
    }
}

@Composable
fun CameraButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(Color.LightGray)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.CameraAlt,
            contentDescription = "Pick Image",
            tint = Color.DarkGray,
            modifier = Modifier.size(18.dp)
        )
    }
}


@Composable
fun ProfileForm(
    uiState: UpdateProfileUiState,
    onStateChange: (UpdateProfileUiState) -> Unit,
    onDobClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .background(Color.White)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text("Personal Information", fontWeight = FontWeight.Bold)

            OutlinedTextField(
                value = uiState.fullName,
                onValueChange = {
                    onStateChange(uiState.copy(fullName = it))
                },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = uiState.dob,
                onValueChange = {},
                label = { Text("Date of Birth") },
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = onDobClick) {
                        Icon(Icons.Default.DateRange, null)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(5.dp))
            GenderSelector(
                selectedGender = uiState.gender,
                onGenderSelected = {
                    onStateChange(uiState.copy(gender = it))
                }
            )

            LanguageDropdown(
                selected = uiState.preferredLanguage,
                onSelected = {
                    onStateChange(uiState.copy(preferredLanguage = it))
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageDropdown(
    selected: String,
    onSelected: (String) -> Unit
) {
    val languages = listOf("English", "Hindi")
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text("Preferred Language") },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded)
            },
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            languages.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onSelected(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun GenderSelector(
    selectedGender: Gender,
    onGenderSelected: (Gender) -> Unit
) {
    Column {
        Text(
            text = "Gender",
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(0.5.dp)
        ) {
            Gender.entries.forEach { gender ->
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) {
                            onGenderSelected(gender)
                        },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    RadioButton(
                        selected = selectedGender == gender,
                        onClick = { onGenderSelected(gender) }
                    )
                    Text(
                        text = gender.name.lowercase()
                            .replaceFirstChar { it.uppercase() },
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

