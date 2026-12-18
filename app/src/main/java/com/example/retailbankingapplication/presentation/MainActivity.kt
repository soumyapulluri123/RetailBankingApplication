package com.example.retailbankingapplication.presentation

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.animation.doOnEnd
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.example.retailbankingapplication.presentation.navigation.AppNavGraph
import com.example.retailbankingapplication.ui.theme.RetailBankingApplicationTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private var isAppReady = false
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        splashScreen.setKeepOnScreenCondition { !isAppReady }

        splashScreen.setOnExitAnimationListener { splashScreenViewProvider ->

            val fadeOut = ObjectAnimator.ofFloat(
                splashScreenViewProvider.view,
                View.ALPHA,
                1f,
                0f
            ).apply {
                interpolator = AccelerateInterpolator()
                duration = 1000L
                doOnEnd { splashScreenViewProvider.remove() }
            }
            fadeOut.start()
        }
        lifecycleScope.launch {
            isAppReady = true
        }

        enableEdgeToEdge()
        setContent {
            RetailBankingApplicationTheme {
                  AppNavGraph()

            }
        }
    }
}
