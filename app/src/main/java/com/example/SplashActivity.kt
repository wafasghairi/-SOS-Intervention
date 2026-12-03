package com.example

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Ecran d-accueil anime elli yebda biha l-application (LAUNCHER)
class SplashActivity : AppCompatActivity() {

    // Handler 3al MainLooper bech n3adiw l MainActivity ba3d 2.5 secondes
    private val splashHandler = Handler(Looper.getMainLooper())
    private var pulseAnimator: AnimatorSet? = null

    private val navigateRunnable = Runnable {
        // Intent explicite men SplashActivity l MainActivity bla rjou3 (finish)
        val intent = Intent(this@SplashActivity, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val ivLogo = findViewById<ImageView>(R.id.ivSplashLogo)
        val tvTitle = findViewById<TextView>(R.id.tvSplashTitle)
        val tvSlogan = findViewById<TextView>(R.id.tvSplashSlogan)

        // N7adhrou l-etat l-awalani 9bal l-animation (invisible + sghir)
        ivLogo.alpha = 0f
        ivLogo.scaleX = 0.4f
        ivLogo.scaleY = 0.4f

        tvTitle.alpha = 0f
        tvTitle.translationY = 24f

        tvSlogan.alpha = 0f
        tvSlogan.translationY = 48f

        // Animation mta3 l-logo: apparition b scale + fade
        ivLogo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(700L)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .withEndAction {
                // Effet de pulsation khfif ba3d ma yodhhir l-logo
                demarrerPulsation(ivLogo)
            }
            .start()

        // Animation mta3 l-titre: fade + tal3a sghira
        tvTitle.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(300L)
            .setDuration(600L)
            .start()

        // Animation mta3 l-slogan b jaune securite: yetla3 mel louta b fade
        tvSlogan.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(550L)
            .setDuration(700L)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        // Ba3d 2.5 secondes n7ellou MainActivity w nsakkrou SplashActivity
        splashHandler.postDelayed(navigateRunnable, 2500L)
    }

    // Fonction ta3mel pulsation khfifa 3al logo b ObjectAnimator
    private fun demarrerPulsation(target: View) {
        val scaleX = ObjectAnimator.ofFloat(target, View.SCALE_X, 1f, 1.08f, 1f).apply {
            duration = 900L
            repeatCount = ObjectAnimator.INFINITE
        }
        val scaleY = ObjectAnimator.ofFloat(target, View.SCALE_Y, 1f, 1.08f, 1f).apply {
            duration = 900L
            repeatCount = ObjectAnimator.INFINITE
        }
        pulseAnimator = AnimatorSet().apply {
            playTogether(scaleX, scaleY)
            start()
        }
    }

    override fun onDestroy() {
        // Nna7iw les callbacks w l-animation ken tskaret l-activity 9bal l-wa9t
        splashHandler.removeCallbacks(navigateRunnable)
        pulseAnimator?.cancel()
        super.onDestroy()
    }
}
