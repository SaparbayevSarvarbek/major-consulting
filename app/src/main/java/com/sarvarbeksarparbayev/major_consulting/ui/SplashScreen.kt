package com.sarvarbeksarparbayev.major_consulting.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sarvarbeksarparbayev.major_consulting.R
import com.sarvarbeksarparbayev.major_consulting.navigation.Routes
import com.sarvarbeksarparbayev.major_consulting.viewmodel.SplashViewModel

@Composable
fun SplashScreen(navController: NavController, vm: SplashViewModel = viewModel()) {

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.app_logo), // res/drawable/app_logo.png
            contentDescription = "Major consulting",
            modifier = Modifier.size(150.dp)
        )
    }

    vm.navigateToLogin {
        navController.navigate(Routes.LOGIN) {
            popUpTo(Routes.SPLASH) { inclusive = true }
        }
    }
}