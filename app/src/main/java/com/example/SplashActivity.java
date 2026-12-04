package com.example;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

// Ecran d-accueil anime elli yebda biha l-application (LAUNCHER)
public class SplashActivity extends AppCompatActivity {

    private final Handler splashHandler = new Handler(Looper.getMainLooper());
    private AnimatorSet pulseAnimator = null;

    private final Runnable navigateRunnable = new Runnable() {
        @Override
        public void run() {
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView ivLogo = findViewById(R.id.ivSplashLogo);
        TextView tvTitle = findViewById(R.id.tvSplashTitle);
        TextView tvSlogan = findViewById(R.id.tvSplashSlogan);

        ivLogo.setAlpha(0f);
        ivLogo.setScaleX(0.4f);
        ivLogo.setScaleY(0.4f);

        tvTitle.setAlpha(0f);
        tvTitle.setTranslationY(24f);

        tvSlogan.setAlpha(0f);
        tvSlogan.setTranslationY(48f);

        ivLogo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(700L)
            .setInterpolator(new AccelerateDecelerateInterpolator())
            .withEndAction(new Runnable() {
                @Override
                public void run() {
                    demarrerPulsation(ivLogo);
                }
            })
            .start();

        tvTitle.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(300L)
            .setDuration(600L)
            .start();

        tvSlogan.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(550L)
            .setDuration(700L)
            .setInterpolator(new AccelerateDecelerateInterpolator())
            .start();

        splashHandler.postDelayed(navigateRunnable, 2500L);
    }

    private void demarrerPulsation(View target) {
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(target, View.SCALE_X, 1f, 1.08f, 1f);
        scaleX.setDuration(900L);
        scaleX.setRepeatCount(ObjectAnimator.INFINITE);

        ObjectAnimator scaleY = ObjectAnimator.ofFloat(target, View.SCALE_Y, 1f, 1.08f, 1f);
        scaleY.setDuration(900L);
        scaleY.setRepeatCount(ObjectAnimator.INFINITE);

        pulseAnimator = new AnimatorSet();
        pulseAnimator.playTogether(scaleX, scaleY);
        pulseAnimator.start();
    }

    @Override
    protected void onDestroy() {
        splashHandler.removeCallbacks(navigateRunnable);
        if (pulseAnimator != null) {
            pulseAnimator.cancel();
        }
        super.onDestroy();
    }
}
