package com.facefilter.pro;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.facefilter.pro.camera.CameraManager;
import com.facefilter.pro.camera.FaceAnalyzer;
import com.facefilter.pro.filters.FilterAdapter;
import com.facefilter.pro.filters.FilterManager;
import com.facefilter.pro.filters.FilterType;
import com.facefilter.pro.model.FilterItem;
import com.facefilter.pro.overlay.FaceOverlayView;
import com.facefilter.pro.utils.BitmapUtils;
import com.facefilter.pro.utils.Constants;
import com.facefilter.pro.utils.PermissionHelper;
import com.google.mlkit.vision.face.Face;

import java.io.IOException;
import java.util.List;

public class MainActivity extends AppCompatActivity implements
        CameraManager.OnCameraReadyListener,
        FaceAnalyzer.OnFaceDetectedListener,
        FilterAdapter.OnFilterSelectedListener {

    // Views
    private androidx.camera.view.PreviewView previewView;
    private FaceOverlayView faceOverlay;
    private RecyclerView rvFilters;
    private ImageButton btnCapture, btnSwitchCamera, btnFlash, btnGallery, btnTimer;
    private LinearLayout faceStatusContainer;
    private TextView tvFaceStatus, tvTimerCountdown;
    private View faceStatusDot, flashOverlay;

    // Managers
    private CameraManager cameraManager;
    private FilterManager filterManager;
    private FaceAnalyzer faceAnalyzer;
    private FilterAdapter filterAdapter;

    // State
    private int timerDuration = Constants.TIMER_NONE;
    private boolean isFaceDetected = false;
    private final Handler uiHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        initFilters();
        setupClickListeners();
        checkPermissionsAndStart();
    }

    private void initViews() {
        previewView = findViewById(R.id.previewView);
        faceOverlay = findViewById(R.id.faceOverlay);
        rvFilters = findViewById(R.id.rvFilters);
        btnCapture = findViewById(R.id.btnCapture);
        btnSwitchCamera = findViewById(R.id.btnSwitchCamera);
        btnFlash = findViewById(R.id.btnFlash);
        btnGallery = findViewById(R.id.btnGallery);
        btnTimer = findViewById(R.id.btnTimer);
        faceStatusContainer = findViewById(R.id.faceStatusContainer);
        tvFaceStatus = findViewById(R.id.tvFaceStatus);
        faceStatusDot = findViewById(R.id.faceStatusDot);
        tvTimerCountdown = findViewById(R.id.tvTimerCountdown);
        flashOverlay = findViewById(R.id.flashOverlay);

        // Animate bottom container
        View bottomContainer = findViewById(R.id.bottomContainer);
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);
        bottomContainer.startAnimation(slideUp);
    }

    private void initFilters() {
        filterManager = FilterManager.getInstance();
        filterAdapter = new FilterAdapter(filterManager.getFilters());
        filterAdapter.setOnFilterSelectedListener(this);

        LinearLayoutManager layoutManager = new LinearLayoutManager(
                this, LinearLayoutManager.HORIZONTAL, false);
        rvFilters.setLayoutManager(layoutManager);
        rvFilters.setAdapter(filterAdapter);
        rvFilters.setHasFixedSize(true);
    }

    private void setupClickListeners() {
        // Capture
        btnCapture.setOnClickListener(v -> {
            animateButton(v);
            vibrateLight();

            if (timerDuration > 0) {
                startTimerCapture();
            } else {
                capturePhoto();
            }
        });

        // Switch Camera
        btnSwitchCamera.setOnClickListener(v -> {
            animateButton(v);
            if (cameraManager != null) {
                cameraManager.switchCamera();
                faceOverlay.setFrontCamera(cameraManager.isFrontCamera());

                // Rotate animation
                ObjectAnimator rotate = ObjectAnimator.ofFloat(v,
                        "rotation", 0f, 360f);
                rotate.setDuration(500);
                rotate.start();
            }
        });

        // Flash
        btnFlash.setOnClickListener(v -> {
            animateButton(v);
            if (cameraManager != null) {
                cameraManager.toggleFlash();
                btnFlash.setAlpha(cameraManager.isFlashOn() ? 1.0f : 0.5f);

                // Flash icon tint
                btnFlash.setColorFilter(cameraManager.isFlashOn() ?
                        getColor(R.color.warning) : getColor(R.color.text_primary));
            }
        });

        // Timer
        btnTimer.setOnClickListener(v -> {
            animateButton(v);
            cycleTimer();
        });

        // Gallery
        btnGallery.setOnClickListener(v -> {
            animateButton(v);
            // Open gallery intent
            Toast.makeText(this, "Gallery feature coming soon!",
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void checkPermissionsAndStart() {
        if (PermissionHelper.hasCameraPermission(this)) {
            startCameraWithAnalysis();
        } else {
            PermissionHelper.requestCameraPermission(this);
        }
    }

    private void startCameraWithAnalysis() {
        faceAnalyzer = new FaceAnalyzer(this);

        cameraManager = new CameraManager(this, this, previewView);
        cameraManager.setAnalyzer(faceAnalyzer);
        cameraManager.setOnCameraReadyListener(this);
        cameraManager.startCamera();
    }

    // =======================================================
    // Camera Callbacks
    // =======================================================
    @Override
    public void onCameraReady() {
        faceOverlay.setFrontCamera(cameraManager.isFrontCamera());
    }

    @Override
    public void onCameraError(String error) {
        Toast.makeText(this, "Camera error: " + error,
                Toast.LENGTH_LONG).show();
    }

    // =======================================================
    // Face Detection Callbacks
    // =======================================================
    @Override
    public void onFacesDetected(List<Face> faces, int imageWidth, int imageHeight) {
        uiHandler.post(() -> {
            faceOverlay.setPreviewSize(imageWidth, imageHeight);
            faceOverlay.setFaces(faces);

            if (!isFaceDetected) {
                isFaceDetected = true;
                showFaceStatus(true);
            }
        });
    }

    @Override
    public void onNoFaceDetected() {
        uiHandler.post(() -> {
            faceOverlay.setFaces(java.util.Collections.emptyList());

            if (isFaceDetected) {
                isFaceDetected = false;
                showFaceStatus(false);
            }
        });
    }

    @Override
    public void onError(Exception e) {
        // Silent error handling
    }

    // =======================================================
    // Filter Selection
    // =======================================================
    @Override
    public void onFilterSelected(FilterItem filterItem, int position) {
        vibrateLight();
        filterManager.setCurrentFilter(filterItem.getFilterType());
        faceOverlay.setFilter(filterItem.getFilterType());

        // Smooth scroll to selected position
        rvFilters.smoothScrollToPosition(position);

        // Show filter name toast
        if (filterItem.getFilterType() != FilterType.NONE) {
            showFilterToast(filterItem.getEmoji() + " " + filterItem.getName());
        }
    }

    // =======================================================
    // Capture
    // =======================================================
    private void capturePhoto() {
        // Flash effect
        flashOverlay.setAlpha(0.8f);
        flashOverlay.animate()
                .alpha(0f)
                .setDuration(300)
                .start();

        vibrateCapture();

        // Capture the view
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            try {
                Bitmap bitmap = BitmapUtils.captureView(previewView, faceOverlay);
                Uri savedUri = BitmapUtils.saveBitmap(this, bitmap);

                if (savedUri != null) {
                    showSaveSuccess();
                } else {
                    showSaveError();
                }

                bitmap.recycle();
            } catch (IOException e) {
                showSaveError();
                e.printStackTrace();
            }
        }, 100);
    }

    // =======================================================
    // Timer
    // =======================================================
    private void cycleTimer() {
        switch (timerDuration) {
            case Constants.TIMER_NONE:
                timerDuration = Constants.TIMER_3S;
                showFilterToast("⏱ Timer: 3s");
                break;
            case Constants.TIMER_3S:
                timerDuration = Constants.TIMER_5S;
                showFilterToast("⏱ Timer: 5s");
                break;
            case Constants.TIMER_5S:
                timerDuration = Constants.TIMER_10S;
                showFilterToast("⏱ Timer: 10s");
                break;
            case Constants.TIMER_10S:
                timerDuration = Constants.TIMER_NONE;
                showFilterToast("⏱ Timer: Off");
                break;
        }

        // Update timer button appearance
        btnTimer.setAlpha(timerDuration > 0 ? 1.0f : 0.5f);
        btnTimer.setColorFilter(timerDuration > 0 ?
                getColor(R.color.warning) : getColor(R.color.text_primary));
    }

    private void startTimerCapture() {
        tvTimerCountdown.setVisibility(View.VISIBLE);
        btnCapture.setEnabled(false);

        new CountDownTimer(timerDuration * 1000L, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                int secondsLeft = (int) (millisUntilFinished / 1000) + 1;
                tvTimerCountdown.setText(String.valueOf(secondsLeft));

                // Pulse animation
                tvTimerCountdown.setScaleX(1.5f);
                tvTimerCountdown.setScaleY(1.5f);
                tvTimerCountdown.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .setDuration(500)
                        .start();

                vibrateLight();
            }

            @Override
            public void onFinish() {
                tvTimerCountdown.setVisibility(View.GONE);
                btnCapture.setEnabled(true);
                capturePhoto();
            }
        }.start();
    }

    // =======================================================
    // UI Helpers
    // =======================================================
    private void showFaceStatus(boolean detected) {
        faceStatusContainer.setVisibility(View.VISIBLE);

        if (detected) {
            tvFaceStatus.setText(getString(R.string.face_detected));
            tvFaceStatus.setTextColor(getColor(R.color.success));
        } else {
            tvFaceStatus.setText(getString(R.string.no_face_detected));
            tvFaceStatus.setTextColor(getColor(R.color.text_secondary));
        }

        // Auto hide after 2 seconds
        uiHandler.removeCallbacksAndMessages(null);
        uiHandler.postDelayed(() -> {
            faceStatusContainer.animate()
                    .alpha(0f)
                    .setDuration(300)
                    .withEndAction(() -> {
                        faceStatusContainer.setVisibility(View.GONE);
                        faceStatusContainer.setAlpha(1f);
                    })
                    .start();
        }, 2000);
    }

    private void showFilterToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void showSaveSuccess() {
        Toast.makeText(this, "📸 " + getString(R.string.photo_saved),
                Toast.LENGTH_SHORT).show();
    }

    private void showSaveError() {
        Toast.makeText(this, getString(R.string.photo_save_failed),
                Toast.LENGTH_SHORT).show();
    }

    private void animateButton(View view) {
        view.animate()
                .scaleX(0.85f)
                .scaleY(0.85f)
                .setDuration(100)
                .withEndAction(() -> view.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .setDuration(100)
                        .start())
                .start();
    }

    private void vibrateLight() {
        try {
            Vibrator vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);
            if (vibrator != null && vibrator.hasVibrator()) {
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    vibrator.vibrate(VibrationEffect.createOneShot(
                            30, VibrationEffect.DEFAULT_AMPLITUDE));
                }
            }
        } catch (Exception ignored) {}
    }

    private void vibrateCapture() {
        try {
            Vibrator vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);
            if (vibrator != null && vibrator.hasVibrator()) {
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    vibrator.vibrate(VibrationEffect.createOneShot(
                            100, VibrationEffect.DEFAULT_AMPLITUDE));
                }
            }
        } catch (Exception ignored) {}
    }

    // =======================================================
    // Permissions
    // =======================================================
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == Constants.CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startCameraWithAnalysis();
            } else {
                PermissionHelper.showPermissionDeniedDialog(this);
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (cameraManager != null) {
            cameraManager.shutdown();
        }
        if (faceAnalyzer != null) {
            faceAnalyzer.close();
        }
        uiHandler.removeCallbacksAndMessages(null);
    }
}