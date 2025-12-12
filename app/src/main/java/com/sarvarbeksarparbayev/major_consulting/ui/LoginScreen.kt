package com.sarvarbeksarparbayev.major_consulting.ui

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sarvarbeksarparbayev.major_consulting.R
import com.sarvarbeksarparbayev.major_consulting.viewmodel.LoginViewModel

@Composable
fun LoginScreen(vm: LoginViewModel = viewModel()) {
    var phone by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

//    var phoneError by remember { mutableStateOf(false) }
//    var passError by remember { mutableStateOf(false) }

    // Focuslarni kuzatish
    val phoneInteraction = remember { MutableInteractionSource() }
    val phoneFocused by phoneInteraction.collectIsFocusedAsState()

    val passInteraction = remember { MutableInteractionSource() }
    val passFocused by passInteraction.collectIsFocusedAsState()

    val focusedColor = Color(0xFFFFB300)
    val unfocusedColor = Color.Black
    val myContext =LocalContext.current

    Column(
        Modifier
            .padding(24.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.app_logo),
            contentDescription = null,
            modifier = Modifier
                .size(180.dp)
                .padding(bottom = 32.dp)
        )

        Text(
            "Welcome to\nMajor Consulting",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = {
                phone = it

            },
            interactionSource = phoneInteraction,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = focusedColor,
                unfocusedBorderColor = unfocusedColor,
                focusedLabelColor = focusedColor,
                unfocusedLabelColor = unfocusedColor
            ),
            maxLines = 1,
            textStyle = TextStyle(color = Color.Black),
            leadingIcon = {
                Image(
                    painter = painterResource(id = R.drawable.ic_person),
                    contentDescription = null,
                    modifier = Modifier.size(22.dp),
                    colorFilter = ColorFilter.tint(
                        when {
                            phoneFocused -> focusedColor
                            else -> unfocusedColor
                        }
                    )
                )
            },
            label = { Text("Username", fontSize = 16.sp) },
            shape = MaterialTheme.shapes.large,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = pass,
            onValueChange = {
                pass = it

            },
            interactionSource = passInteraction,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = focusedColor,
                unfocusedBorderColor = unfocusedColor,
                focusedLabelColor = focusedColor,
                unfocusedLabelColor = unfocusedColor
            ),
            leadingIcon = {
                Image(
                    painter = painterResource(id = R.drawable.ic_lock),
                    contentDescription = null,
                    modifier = Modifier.size(22.dp),
                    colorFilter = ColorFilter.tint(
                        when {
                            passFocused -> focusedColor
                            else -> unfocusedColor
                        }
                    )
                )
            },
            maxLines = 1,
            textStyle = TextStyle(color = Color.Black),
            label = { Text("Password", fontSize = 16.sp) },
            shape = MaterialTheme.shapes.large,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        // ---------------- LOGIN BUTTON ----------------
        Button(
            onClick = {
                if (phone.isBlank() || pass.isBlank()) {
                    Toast.makeText(
                        myContext,
                        "Iltimos, barcha maydonlarni to‘ldiring",
                        Toast.LENGTH_SHORT
                    )
                        .show()
                } else {
                    vm.login(phone, pass)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = focusedColor,
                contentColor = Color.White
            ),
            shape = MaterialTheme.shapes.large
        ) {
            Text("Login", fontSize = 16.sp)
        }
    }
}
