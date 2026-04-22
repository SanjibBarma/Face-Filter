package com.facefilter.pro.camera;

import android.media.Image;

import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.camera.core.ExperimentalGetImage;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;

import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import com.facefilter.pro.utils.Constants;

import java.util.List;

public class FaceAnalyzer implements ImageAnalysis.Analyzer {

    private final FaceDetector faceDetector;
    private final OnFaceDetectedListener listener;
    private boolean isProcessing = false;

    public interface OnFaceDetectedListener {
        void onFacesDetected(List<Face> faces, int imageWidth, int imageHeight);
        void onNoFaceDetected();
        void onError(Exception e);
    }

    public FaceAnalyzer(OnFaceDetectedListener listener) {
        this.listener = listener;

        FaceDetectorOptions options = new FaceDetectorOptions.Builder()
                .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_FAST)
                .setLandmarkMode(FaceDetectorOptions.LANDMARK_MODE_ALL)
                .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_ALL)
                .setContourMode(FaceDetectorOptions.CONTOUR_MODE_ALL)
                .setMinFaceSize(Constants.MIN_FACE_SIZE)
                .enableTracking()
                .build();

        faceDetector = FaceDetection.getClient(options);
    }

    @OptIn(markerClass = ExperimentalGetImage.class)
    @Override
    public void analyze(@NonNull ImageProxy imageProxy) {
        if (isProcessing) {
            imageProxy.close();
            return;
        }

        Image mediaImage = imageProxy.getImage();
        if (mediaImage == null) {
            imageProxy.close();
            return;
        }

        isProcessing = true;

        InputImage inputImage = InputImage.fromMediaImage(
                mediaImage, imageProxy.getImageInfo().getRotationDegrees());

        int imageWidth = imageProxy.getWidth();
        int imageHeight = imageProxy.getHeight();

        faceDetector.process(inputImage)
                .addOnSuccessListener(faces -> {
                    if (faces != null && !faces.isEmpty()) {
                        if (listener != null) {
                            listener.onFacesDetected(faces, imageWidth, imageHeight);
                        }
                    } else {
                        if (listener != null) {
                            listener.onNoFaceDetected();
                        }
                    }
                })
                .addOnFailureListener(e -> {
                    if (listener != null) {
                        listener.onError(e);
                    }
                })
                .addOnCompleteListener(task -> {
                    isProcessing = false;
                    imageProxy.close();
                });
    }

    public void close() {
        faceDetector.close();
    }
}