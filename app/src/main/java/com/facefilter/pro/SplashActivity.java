package com.facefilter.pro;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.facefilter.pro.utils.Constants;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View bgGlow = findViewById(R.id.bgGlow);
        FrameLayout logoContainer = findViewById(R.id.logoContainer);
        TextView tvAppName = findViewById(R.id.tvAppName);
        TextView tvTagline = findViewById(R.id.tvTagline);
        LinearLayout loadingContainer = findViewById(R.id.loadingContainer);

        // Animate logo
        logoContainer.setScaleX(0f);
        logoContainer.setScaleY(0f);
        logoContainer.setAlpha(0f);

        AnimatorSet logoAnim = new AnimatorSet();
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(logoContainer, "scaleX", 0f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(logoContainer, "scaleY", 0f, 1f);
        ObjectAnimator alpha = ObjectAnimator.ofFloat(logoContainer, "alpha", 0f, 1f);
        logoAnim.playTogether(scaleX, scaleY, alpha);
        logoAnim.setDuration(800);
        logoAnim.setInterpolator(new OvershootInterpolator(1.5f));
        logoAnim.setStartDelay(200);
        logoAnim.start();

        // Animate app name
        tvAppName.setTranslationY(50);
        tvAppName.setAlpha(0f);
        tvAppName.animate()
                .translationY(0)
                .alpha(1f)
                .setDuration(600)
                .setStartDelay(600)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        // Animate tagline
        tvTagline.animate()
                .alpha(1f)
                .setDuration(500)
                .setStartDelay(900)
                .start();

        // Animate loading
        loadingContainer.animate()
                .alpha(1f)
                .setDuration(400)
                .setStartDelay(1200)
                .start();

        // Background glow animation
        bgGlow.animate()
                .scaleX(1.3f)
                .scaleY(1.3f)
                .alpha(0.25f)
                .setDuration(2000)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        // Navigate to main activity
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, Constants.SPLASH_DURATION);
    }
}