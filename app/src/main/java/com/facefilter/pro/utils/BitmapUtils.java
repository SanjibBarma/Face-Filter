package com.facefilter.pro.utils;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BitmapUtils {

    public static Bitmap captureView(View previewView, View overlayView) {
        Bitmap previewBitmap = Bitmap.createBitmap(
                previewView.getWidth(), previewView.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas previewCanvas = new Canvas(previewBitmap);
        previewView.draw(previewCanvas);

        Bitmap overlayBitmap = Bitmap.createBitmap(
                overlayView.getWidth(), overlayView.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas overlayCanvas = new Canvas(overlayBitmap);
        overlayView.draw(overlayCanvas);

        // Merge both
        Canvas mergedCanvas = new Canvas(previewBitmap);
        mergedCanvas.drawBitmap(overlayBitmap, 0, 0, null);

        overlayBitmap.recycle();
        return previewBitmap;
    }

    public static Uri saveBitmap(Context context, Bitmap bitmap) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss",
                Locale.getDefault()).format(new Date());
        String fileName = Constants.PHOTO_PREFIX + timestamp + Constants.PHOTO_EXTENSION;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            return saveWithMediaStore(context, bitmap, fileName);
        } else {
            return saveToExternalStorage(context, bitmap, fileName);
        }
    }

    private static Uri saveWithMediaStore(Context context, Bitmap bitmap,
                                          String fileName) throws IOException {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
        values.put(MediaStore.Images.Media.RELATIVE_PATH,
                Environment.DIRECTORY_PICTURES + "/" + Constants.PHOTO_DIRECTORY);

        Uri uri = context.getContentResolver().insert(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        if (uri != null) {
            OutputStream outputStream = context.getContentResolver().openOutputStream(uri);
            if (outputStream != null) {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 95, outputStream);
                outputStream.flush();
                outputStream.close();
            }
        }
        return uri;
    }

    private static Uri saveToExternalStorage(Context context, Bitmap bitmap,
                                             String fileName) throws IOException {
        File directory = new File(
                Environment.getExternalStoragePublicDirectory(
                        Environment.DIRECTORY_PICTURES),
                Constants.PHOTO_DIRECTORY);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        File file = new File(directory, fileName);
        FileOutputStream fos = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fos);
        fos.flush();
        fos.close();

        return Uri.fromFile(file);
    }

    public static Bitmap flipHorizontally(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.preScale(-1.0f, 1.0f);
        return Bitmap.createBitmap(bitmap, 0, 0,
                bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
}