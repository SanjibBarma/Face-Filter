package com.facefilter.pro.camera;

import android.content.Context;
import android.util.Size;

import androidx.annotation.NonNull;
import androidx.camera.core.*;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;

import com.facefilter.pro.utils.Constants;
import com.google.common.util.concurrent.ListenableFuture;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CameraManager {

    private final Context context;
    private final LifecycleOwner lifecycleOwner;
    private final PreviewView previewView;

    private ProcessCameraProvider cameraProvider;
    private Camera camera;
    private Preview preview;
    private ImageAnalysis imageAnalysis;
    private ImageCapture imageCapture;

    private boolean isFrontCamera = true;
    private boolean isFlashOn = false;
    private final ExecutorService cameraExecutor;

    private OnCameraReadyListener cameraReadyListener;
    private ImageAnalysis.Analyzer analyzer;

    public interface OnCameraReadyListener {
        void onCameraReady();
        void onCameraError(String error);
    }

    public CameraManager(Context context, LifecycleOwner lifecycleOwner,
                         PreviewView previewView) {
        this.context = context;
        this.lifecycleOwner = lifecycleOwner;
        this.previewView = previewView;
        this.cameraExecutor = Executors.newSingleThreadExecutor();
    }

    public void setOnCameraReadyListener(OnCameraReadyListener listener) {
        this.cameraReadyListener = listener;
    }

    public void setAnalyzer(ImageAnalysis.Analyzer analyzer) {
        this.analyzer = analyzer;
    }

    public void startCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture =
                ProcessCameraProvider.getInstance(context);

        cameraProviderFuture.addListener(() -> {
            try {
                cameraProvider = cameraProviderFuture.get();
                bindCameraUseCases();

                if (cameraReadyListener != null) {
                    cameraReadyListener.onCameraReady();
                }
            } catch (ExecutionException | InterruptedException e) {
                if (cameraReadyListener != null) {
                    cameraReadyListener.onCameraError(e.getMessage());
                }
            }
        }, ContextCompat.getMainExecutor(context));
    }

    private void bindCameraUseCases() {
        if (cameraProvider == null) return;

        // Unbind all
        cameraProvider.unbindAll();

        // Camera selector
        CameraSelector cameraSelector = isFrontCamera ?
                CameraSelector.DEFAULT_FRONT_CAMERA :
                CameraSelector.DEFAULT_BACK_CAMERA;

        // Preview
        preview = new Preview.Builder()
                .build();
        preview.setSurfaceProvider(previewView.getSurfaceProvider());

        // Image Analysis
        imageAnalysis = new ImageAnalysis.Builder()
                .setTargetResolution(new Size(
                        Constants.IMAGE_ANALYSIS_WIDTH,
                        Constants.IMAGE_ANALYSIS_HEIGHT))
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build();

        if (analyzer != null) {
            imageAnalysis.setAnalyzer(cameraExecutor, analyzer);
        }

        // Image Capture
        imageCapture = new ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MAXIMIZE_QUALITY)
                .setFlashMode(isFlashOn ?
                        ImageCapture.FLASH_MODE_ON : ImageCapture.FLASH_MODE_OFF)
                .build();

        // Bind
        try {
            camera = cameraProvider.bindToLifecycle(
                    lifecycleOwner,
                    cameraSelector,
                    preview,
                    imageAnalysis,
                    imageCapture
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void switchCamera() {
        isFrontCamera = !isFrontCamera;
        bindCameraUseCases();
    }

    public void toggleFlash() {
        if (camera == null) return;

        if (camera.getCameraInfo().hasFlashUnit()) {
            isFlashOn = !isFlashOn;
            camera.getCameraControl().enableTorch(isFlashOn);
        }
    }

    public boolean isFrontCamera() {
        return isFrontCamera;
    }

    public boolean isFlashOn() {
        return isFlashOn;
    }

    public ImageCapture getImageCapture() {
        return imageCapture;
    }

    public void shutdown() {
        cameraExecutor.shutdown();
    }
}