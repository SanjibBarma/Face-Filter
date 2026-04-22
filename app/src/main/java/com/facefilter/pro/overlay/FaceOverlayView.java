package com.facefilter.pro.overlay;

import android.content.Context;
import android.graphics.*;
import android.util.AttributeSet;
import android.view.View;

import com.facefilter.pro.filters.FilterType;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceContour;
import com.google.mlkit.vision.face.FaceLandmark;

import java.util.ArrayList;
import java.util.List;

public class FaceOverlayView extends View {

    private List<Face> faces = new ArrayList<>();
    private FilterType currentFilter = FilterType.NONE;
    private int previewWidth = 0;
    private int previewHeight = 0;
    private boolean isFrontCamera = true;

    // Paints
    private final Paint whitePaint = new Paint();
    private final Paint blackPaint = new Paint();
    private final Paint greenPaint = new Paint();
    private final Paint redPaint = new Paint();
    private final Paint pinkPaint = new Paint();
    private final Paint goldPaint = new Paint();
    private final Paint yellowPaint = new Paint();
    private final Paint orangePaint = new Paint();
    private final Paint skinPaint = new Paint();
    private final Paint glowPaint = new Paint();
    private final Paint shadowPaint = new Paint();
    private final Paint outlinePaint = new Paint();
    private final Paint beautyPaint = new Paint();

    public FaceOverlayView(Context context) {
        super(context);
        init();
    }

    public FaceOverlayView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public FaceOverlayView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        setLayerType(LAYER_TYPE_SOFTWARE, null);

        whitePaint.setColor(Color.WHITE);
        whitePaint.setStyle(Paint.Style.FILL);
        whitePaint.setAntiAlias(true);

        blackPaint.setColor(Color.BLACK);
        blackPaint.setStyle(Paint.Style.FILL);
        blackPaint.setAntiAlias(true);

        greenPaint.setColor(Color.parseColor("#4CAF50"));
        greenPaint.setStyle(Paint.Style.FILL);
        greenPaint.setAntiAlias(true);

        redPaint.setColor(Color.parseColor("#F44336"));
        redPaint.setStyle(Paint.Style.FILL);
        redPaint.setAntiAlias(true);

        pinkPaint.setColor(Color.parseColor("#FF69B4"));
        pinkPaint.setStyle(Paint.Style.FILL);
        pinkPaint.setAntiAlias(true);

        goldPaint.setColor(Color.parseColor("#FFD700"));
        goldPaint.setStyle(Paint.Style.FILL);
        goldPaint.setAntiAlias(true);

        yellowPaint.setColor(Color.parseColor("#FFEB3B"));
        yellowPaint.setStyle(Paint.Style.FILL);
        yellowPaint.setAntiAlias(true);

        orangePaint.setColor(Color.parseColor("#FF9800"));
        orangePaint.setStyle(Paint.Style.FILL);
        orangePaint.setAntiAlias(true);

        skinPaint.setColor(Color.parseColor("#FFDAB9"));
        skinPaint.setStyle(Paint.Style.FILL);
        skinPaint.setAntiAlias(true);

        glowPaint.setColor(Color.parseColor("#6C63FF"));
        glowPaint.setStyle(Paint.Style.STROKE);
        glowPaint.setStrokeWidth(4f);
        glowPaint.setAntiAlias(true);
        glowPaint.setMaskFilter(new BlurMaskFilter(15, BlurMaskFilter.Blur.OUTER));

        shadowPaint.setColor(Color.parseColor("#40000000"));
        shadowPaint.setStyle(Paint.Style.FILL);
        shadowPaint.setAntiAlias(true);
        shadowPaint.setMaskFilter(new BlurMaskFilter(20, BlurMaskFilter.Blur.NORMAL));

        outlinePaint.setColor(Color.parseColor("#80FFFFFF"));
        outlinePaint.setStyle(Paint.Style.STROKE);
        outlinePaint.setStrokeWidth(2f);
        outlinePaint.setAntiAlias(true);

        beautyPaint.setColor(Color.parseColor("#30FFDAB9"));
        beautyPaint.setStyle(Paint.Style.FILL);
        beautyPaint.setAntiAlias(true);
        beautyPaint.setMaskFilter(new BlurMaskFilter(30, BlurMaskFilter.Blur.NORMAL));
    }

    public void setPreviewSize(int width, int height) {
        previewWidth = width;
        previewHeight = height;
    }

    public void setFaces(List<Face> detectedFaces) {
        faces = detectedFaces;
        postInvalidate();
    }

    public void setFilter(FilterType filter) {
        currentFilter = filter;
        postInvalidate();
    }

    public void setFrontCamera(boolean frontCamera) {
        isFrontCamera = frontCamera;
    }

    public FilterType getCurrentFilter() {
        return currentFilter;
    }

    public boolean hasFaces() {
        return !faces.isEmpty();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (currentFilter == FilterType.NONE) return;

        for (Face face : faces) {
            switch (currentFilter) {
                case BIG_EYES:
                    drawBigEyes(canvas, face);
                    break;
                case BIG_MOUTH:
                    drawBigMouth(canvas, face);
                    break;
                case BIG_TEETH:
                    drawBigTeeth(canvas, face);
                    break;
                case FROG_FACE:
                    drawFrogFace(canvas, face);
                    break;
                case DOG_FACE:
                    drawDogFace(canvas, face);
                    break;
                case CAT_FACE:
                    drawCatFace(canvas, face);
                    break;
                case CROWN:
                    drawCrown(canvas, face);
                    break;
                case SUNGLASSES:
                    drawSunglasses(canvas, face);
                    break;
                case HEART_EYES:
                    drawHeartEyes(canvas, face);
                    break;
                case ALIEN_FACE:
                    drawAlienFace(canvas, face);
                    break;
                case CLOWN_NOSE:
                    drawClownNose(canvas, face);
                    break;
                case DEVIL_HORNS:
                    drawDevilHorns(canvas, face);
                    break;
                case ANGEL_HALO:
                    drawAngelHalo(canvas, face);
                    break;
                case BEAUTY_FACE:
                    drawBeautyFace(canvas, face);
                    break;
                case SLIM_FACE:
                    drawSlimFace(canvas, face);
                    break;
            }
        }
    }

    // =======================================================
    // 👀 BIG EYES
    // =======================================================
    private void drawBigEyes(Canvas canvas, Face face) {
        FaceLandmark leftEye = face.getLandmark(FaceLandmark.LEFT_EYE);
        FaceLandmark rightEye = face.getLandmark(FaceLandmark.RIGHT_EYE);

        if (leftEye == null || rightEye == null) return;

        PointF leftPos = translatePoint(leftEye.getPosition());
        PointF rightPos = translatePoint(rightEye.getPosition());
        float faceWidth = getFaceWidth(face);
        float eyeRadius = faceWidth * 0.18f;

        // Draw for each eye
        drawCartoonEye(canvas, leftPos, eyeRadius, face.getHeadEulerAngleZ());
        drawCartoonEye(canvas, rightPos, eyeRadius, face.getHeadEulerAngleZ());
    }

    private void drawCartoonEye(Canvas canvas, PointF center, float radius, float angle) {
        canvas.save();
        canvas.rotate(angle, center.x, center.y);

        // Shadow
        canvas.drawCircle(center.x + 3, center.y + 3, radius, shadowPaint);

        // White sclera
        canvas.drawCircle(center.x, center.y, radius, whitePaint);

        // Iris
        Paint irisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        irisPaint.setColor(Color.parseColor("#4A90D9"));
        irisPaint.setStyle(Paint.Style.FILL);
        float irisRadius = radius * 0.55f;
        canvas.drawCircle(center.x, center.y, irisRadius, irisPaint);

        // Pupil
        float pupilRadius = radius * 0.3f;
        canvas.drawCircle(center.x, center.y, pupilRadius, blackPaint);

        // Shine effect
        float shineRadius = radius * 0.15f;
        canvas.drawCircle(center.x - radius * 0.2f,
                center.y - radius * 0.2f, shineRadius, whitePaint);

        // Second small shine
        Paint smallShine = new Paint(whitePaint);
        smallShine.setAlpha(180);
        canvas.drawCircle(center.x + radius * 0.15f,
                center.y + radius * 0.1f, shineRadius * 0.5f, smallShine);

        // Outline
        canvas.drawCircle(center.x, center.y, radius, outlinePaint);

        canvas.restore();
    }

    // =======================================================
    // 👄 BIG MOUTH
    // =======================================================
    private void drawBigMouth(Canvas canvas, Face face) {
        FaceLandmark mouthLeft = face.getLandmark(FaceLandmark.MOUTH_LEFT);
        FaceLandmark mouthRight = face.getLandmark(FaceLandmark.MOUTH_RIGHT);
        FaceLandmark mouthBottom = face.getLandmark(FaceLandmark.MOUTH_BOTTOM);

        if (mouthLeft == null || mouthRight == null || mouthBottom == null) return;

        PointF left = translatePoint(mouthLeft.getPosition());
        PointF right = translatePoint(mouthRight.getPosition());
        PointF bottom = translatePoint(mouthBottom.getPosition());
        float faceWidth = getFaceWidth(face);

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                (left.x + right.x) / 2, (left.y + right.y) / 2);

        float mouthWidth = Math.abs(right.x - left.x) * 1.6f;
        float mouthHeight = mouthWidth * 0.55f;
        float centerX = (left.x + right.x) / 2;
        float centerY = (left.y + right.y) / 2;

        // Lips
        Paint lipPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        lipPaint.setColor(Color.parseColor("#E91E63"));
        lipPaint.setStyle(Paint.Style.FILL);

        RectF mouthRect = new RectF(
                centerX - mouthWidth / 2, centerY - mouthHeight / 3,
                centerX + mouthWidth / 2, centerY + mouthHeight * 2 / 3
        );

        // Upper lip
        Path upperLip = new Path();
        upperLip.moveTo(mouthRect.left, centerY);
        upperLip.quadTo(centerX - mouthWidth * 0.15f, mouthRect.top,
                centerX, mouthRect.top + mouthHeight * 0.1f);
        upperLip.quadTo(centerX + mouthWidth * 0.15f, mouthRect.top,
                mouthRect.right, centerY);
        upperLip.close();
        canvas.drawPath(upperLip, lipPaint);

        // Lower lip
        Path lowerLip = new Path();
        lowerLip.moveTo(mouthRect.left, centerY);
        lowerLip.quadTo(centerX, mouthRect.bottom, mouthRect.right, centerY);
        lowerLip.close();
        canvas.drawPath(lowerLip, lipPaint);

        // Dark inside mouth
        Paint darkPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        darkPaint.setColor(Color.parseColor("#880E4F"));
        RectF innerMouth = new RectF(
                centerX - mouthWidth * 0.35f, centerY - mouthHeight * 0.1f,
                centerX + mouthWidth * 0.35f, centerY + mouthHeight * 0.3f
        );
        canvas.drawOval(innerMouth, darkPaint);

        // Teeth
        float teethWidth = mouthWidth * 0.6f;
        float toothW = teethWidth / 6;
        float teethStartX = centerX - teethWidth / 2;
        for (int i = 0; i < 6; i++) {
            RectF tooth = new RectF(
                    teethStartX + i * toothW + 1, centerY - mouthHeight * 0.05f,
                    teethStartX + (i + 1) * toothW - 1, centerY + mouthHeight * 0.12f
            );
            canvas.drawRoundRect(tooth, 3, 3, whitePaint);
        }

        // Lip shine
        Paint shinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        shinePaint.setColor(Color.parseColor("#40FFFFFF"));
        RectF shineRect = new RectF(
                centerX - mouthWidth * 0.15f, mouthRect.top + 2,
                centerX + mouthWidth * 0.1f, mouthRect.top + mouthHeight * 0.15f
        );
        canvas.drawOval(shineRect, shinePaint);

        canvas.restore();
    }

    // =======================================================
    // 🦷 BIG TEETH
    // =======================================================
    private void drawBigTeeth(Canvas canvas, Face face) {
        FaceLandmark mouthLeft = face.getLandmark(FaceLandmark.MOUTH_LEFT);
        FaceLandmark mouthRight = face.getLandmark(FaceLandmark.MOUTH_RIGHT);
        FaceLandmark mouthBottom = face.getLandmark(FaceLandmark.MOUTH_BOTTOM);

        if (mouthLeft == null || mouthRight == null) return;

        PointF left = translatePoint(mouthLeft.getPosition());
        PointF right = translatePoint(mouthRight.getPosition());
        float faceWidth = getFaceWidth(face);
        float centerX = (left.x + right.x) / 2;
        float mouthY = (left.y + right.y) / 2;

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(), centerX, mouthY);

        float mouthWidth = Math.abs(right.x - left.x);

        // Mouth background
        Paint mouthBgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        mouthBgPaint.setColor(Color.parseColor("#D32F2F"));
        RectF mouthBg = new RectF(
                left.x - mouthWidth * 0.05f, mouthY - faceWidth * 0.02f,
                right.x + mouthWidth * 0.05f, mouthY + faceWidth * 0.25f
        );
        canvas.drawRoundRect(mouthBg, 15, 15, mouthBgPaint);

        // Big teeth - upper row
        int teethCount = 8;
        float teethAreaWidth = mouthWidth * 1.0f;
        float toothWidth = teethAreaWidth / teethCount;
        float toothHeight = faceWidth * 0.15f;
        float startX = centerX - teethAreaWidth / 2;

        Paint toothOutline = new Paint(Paint.ANTI_ALIAS_FLAG);
        toothOutline.setColor(Color.parseColor("#E0E0E0"));
        toothOutline.setStyle(Paint.Style.STROKE);
        toothOutline.setStrokeWidth(1.5f);

        // Upper teeth
        for (int i = 0; i < teethCount; i++) {
            float tw = toothWidth;
            float th = toothHeight;

            // Middle teeth slightly bigger
            if (i == 3 || i == 4) {
                tw *= 1.15f;
                th *= 1.2f;
            }

            RectF tooth = new RectF(
                    startX + i * toothWidth + 1.5f,
                    mouthY,
                    startX + i * toothWidth + tw - 1.5f,
                    mouthY + th
            );
            canvas.drawRoundRect(tooth, 4, 4, whitePaint);
            canvas.drawRoundRect(tooth, 4, 4, toothOutline);
        }

        // Lower teeth (smaller)
        float lowerToothHeight = toothHeight * 0.7f;
        float lowerY = mouthY + toothHeight + 3;
        for (int i = 0; i < teethCount; i++) {
            RectF tooth = new RectF(
                    startX + i * toothWidth + 2f,
                    lowerY,
                    startX + (i + 1) * toothWidth - 2f,
                    lowerY + lowerToothHeight
            );
            canvas.drawRoundRect(tooth, 3, 3, whitePaint);
            canvas.drawRoundRect(tooth, 3, 3, toothOutline);
        }

        canvas.restore();
    }

    // =======================================================
    // 🐸 FROG FACE
    // =======================================================
    private void drawFrogFace(Canvas canvas, Face face) {
        FaceLandmark leftEye = face.getLandmark(FaceLandmark.LEFT_EYE);
        FaceLandmark rightEye = face.getLandmark(FaceLandmark.RIGHT_EYE);
        FaceLandmark mouthLeft = face.getLandmark(FaceLandmark.MOUTH_LEFT);
        FaceLandmark mouthRight = face.getLandmark(FaceLandmark.MOUTH_RIGHT);

        if (leftEye == null || rightEye == null) return;

        PointF leftPos = translatePoint(leftEye.getPosition());
        PointF rightPos = translatePoint(rightEye.getPosition());
        float faceWidth = getFaceWidth(face);

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                (leftPos.x + rightPos.x) / 2,
                (leftPos.y + rightPos.y) / 2);

        float eyeRadius = faceWidth * 0.2f;
        float bulgeOffset = -eyeRadius * 1.3f;

        // Bulging eyes - left
        drawFrogEye(canvas, leftPos.x, leftPos.y + bulgeOffset, eyeRadius);
        // Bulging eyes - right
        drawFrogEye(canvas, rightPos.x, rightPos.y + bulgeOffset, eyeRadius);

        // Wide frog mouth
        if (mouthLeft != null && mouthRight != null) {
            PointF ml = translatePoint(mouthLeft.getPosition());
            PointF mr = translatePoint(mouthRight.getPosition());

            float extraWidth = faceWidth * 0.2f;

            Paint frogMouthPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            frogMouthPaint.setColor(Color.parseColor("#2E7D32"));
            frogMouthPaint.setStyle(Paint.Style.STROKE);
            frogMouthPaint.setStrokeWidth(faceWidth * 0.025f);
            frogMouthPaint.setStrokeCap(Paint.Cap.ROUND);

            Path mouthPath = new Path();
            mouthPath.moveTo(ml.x - extraWidth, ml.y);
            mouthPath.quadTo(
                    (ml.x + mr.x) / 2, ml.y + faceWidth * 0.08f,
                    mr.x + extraWidth, mr.y
            );
            canvas.drawPath(mouthPath, frogMouthPaint);

            // Frog spots on cheeks
            Paint spotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            spotPaint.setColor(Color.parseColor("#1B5E20"));
            spotPaint.setAlpha(80);
            canvas.drawCircle(ml.x - extraWidth * 0.5f,
                    ml.y - faceWidth * 0.05f, faceWidth * 0.04f, spotPaint);
            canvas.drawCircle(mr.x + extraWidth * 0.5f,
                    mr.y - faceWidth * 0.05f, faceWidth * 0.04f, spotPaint);
        }

        canvas.restore();
    }

    private void drawFrogEye(Canvas canvas, float cx, float cy, float radius) {
        // Shadow
        canvas.drawCircle(cx + 3, cy + 3, radius, shadowPaint);

        // Green outer
        Paint darkGreen = new Paint(Paint.ANTI_ALIAS_FLAG);
        darkGreen.setColor(Color.parseColor("#388E3C"));
        canvas.drawCircle(cx, cy, radius, darkGreen);

        // Lighter green ring
        Paint lightGreen = new Paint(Paint.ANTI_ALIAS_FLAG);
        lightGreen.setColor(Color.parseColor("#66BB6A"));
        canvas.drawCircle(cx, cy, radius * 0.85f, lightGreen);

        // White sclera
        canvas.drawCircle(cx, cy, radius * 0.7f, whitePaint);

        // Yellow-green iris
        Paint irisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        irisPaint.setColor(Color.parseColor("#827717"));
        canvas.drawCircle(cx, cy, radius * 0.45f, irisPaint);

        // Vertical slit pupil (frog-like)
        Paint slitPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        slitPaint.setColor(Color.BLACK);
        RectF slit = new RectF(
                cx - radius * 0.08f, cy - radius * 0.4f,
                cx + radius * 0.08f, cy + radius * 0.4f
        );
        canvas.drawRoundRect(slit, 5, 5, slitPaint);

        // Shine
        canvas.drawCircle(cx - radius * 0.2f, cy - radius * 0.2f,
                radius * 0.12f, whitePaint);
    }

    // =======================================================
    // 🐶 DOG FACE
    // =======================================================
    private void drawDogFace(Canvas canvas, Face face) {
        FaceLandmark leftEye = face.getLandmark(FaceLandmark.LEFT_EYE);
        FaceLandmark rightEye = face.getLandmark(FaceLandmark.RIGHT_EYE);
        FaceLandmark nose = face.getLandmark(FaceLandmark.NOSE_BASE);
        FaceLandmark mouthBottom = face.getLandmark(FaceLandmark.MOUTH_BOTTOM);

        float faceWidth = getFaceWidth(face);
        RectF faceRect = translateRect(face.getBoundingBox());

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                faceRect.centerX(), faceRect.centerY());

        // Dog ears
        drawDogEar(canvas, faceRect.left - faceWidth * 0.05f,
                faceRect.top, faceWidth * 0.35f, faceWidth * 0.55f, true);
        drawDogEar(canvas, faceRect.right + faceWidth * 0.05f,
                faceRect.top, faceWidth * 0.35f, faceWidth * 0.55f, false);

        // Dog nose
        if (nose != null) {
            PointF nosePos = translatePoint(nose.getPosition());
            drawDogNose(canvas, nosePos.x, nosePos.y, faceWidth * 0.15f);
        }

        // Dog tongue
        if (mouthBottom != null) {
            PointF mouthPos = translatePoint(mouthBottom.getPosition());
            drawDogTongue(canvas, mouthPos.x, mouthPos.y + faceWidth * 0.02f,
                    faceWidth * 0.12f, faceWidth * 0.25f);
        }

        // Eye sparkles
        if (leftEye != null && rightEye != null) {
            PointF lEye = translatePoint(leftEye.getPosition());
            PointF rEye = translatePoint(rightEye.getPosition());
            drawSparkle(canvas, lEye.x - faceWidth * 0.08f,
                    lEye.y - faceWidth * 0.08f, faceWidth * 0.04f);
            drawSparkle(canvas, rEye.x + faceWidth * 0.08f,
                    rEye.y - faceWidth * 0.08f, faceWidth * 0.04f);
        }

        canvas.restore();
    }

    private void drawDogEar(Canvas canvas, float x, float y,
                            float width, float height, boolean isLeft) {
        Path ear = new Path();
        Paint earPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        earPaint.setColor(Color.parseColor("#8D6E63"));

        Paint innerEarPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        innerEarPaint.setColor(Color.parseColor("#BCAAA4"));

        if (isLeft) {
            ear.moveTo(x + width, y);
            ear.quadTo(x - width * 0.3f, y - height * 0.3f,
                    x, y - height);
            ear.quadTo(x + width * 0.5f, y - height * 0.5f,
                    x + width, y);
        } else {
            ear.moveTo(x - width, y);
            ear.quadTo(x + width * 0.3f, y - height * 0.3f,
                    x, y - height);
            ear.quadTo(x - width * 0.5f, y - height * 0.5f,
                    x - width, y);
        }
        ear.close();

        // Shadow
        canvas.save();
        canvas.translate(3, 3);
        canvas.drawPath(ear, shadowPaint);
        canvas.restore();

        canvas.drawPath(ear, earPaint);

        // Inner ear
        canvas.save();
        canvas.scale(0.6f, 0.6f, x, y - height * 0.3f);
        canvas.drawPath(ear, innerEarPaint);
        canvas.restore();
    }

    private void drawDogNose(Canvas canvas, float cx, float cy, float radius) {
        // Shadow
        canvas.drawOval(new RectF(cx - radius + 3, cy - radius * 0.7f + 3,
                cx + radius + 3, cy + radius * 0.7f + 3), shadowPaint);

        // Nose shape
        Paint nosePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        nosePaint.setColor(Color.parseColor("#212121"));
        RectF noseRect = new RectF(cx - radius, cy - radius * 0.7f,
                cx + radius, cy + radius * 0.7f);
        canvas.drawRoundRect(noseRect, radius * 0.5f, radius * 0.4f, nosePaint);

        // Nostrils
        float nostrilRadius = radius * 0.2f;
        canvas.drawCircle(cx - radius * 0.3f, cy, nostrilRadius, blackPaint);
        canvas.drawCircle(cx + radius * 0.3f, cy, nostrilRadius, blackPaint);

        // Shine
        Paint noseShine = new Paint(Paint.ANTI_ALIAS_FLAG);
        noseShine.setColor(Color.parseColor("#60FFFFFF"));
        canvas.drawOval(new RectF(cx - radius * 0.4f, cy - radius * 0.5f,
                cx + radius * 0.1f, cy - radius * 0.1f), noseShine);
    }

    private void drawDogTongue(Canvas canvas, float cx, float cy,
                               float width, float height) {
        Paint tonguePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        tonguePaint.setColor(Color.parseColor("#EF5350"));

        Paint tongueLinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        tongueLinePaint.setColor(Color.parseColor("#C62828"));
        tongueLinePaint.setStyle(Paint.Style.STROKE);
        tongueLinePaint.setStrokeWidth(2.5f);

        // Tongue shape
        Path tongue = new Path();
        tongue.moveTo(cx - width, cy);
        tongue.lineTo(cx - width, cy + height * 0.7f);
        tongue.quadTo(cx, cy + height, cx + width, cy + height * 0.7f);
        tongue.lineTo(cx + width, cy);
        tongue.close();

        canvas.drawPath(tongue, tonguePaint);

        // Center line
        canvas.drawLine(cx, cy, cx, cy + height * 0.85f, tongueLinePaint);

        // Tongue shine
        Paint tongueShine = new Paint(Paint.ANTI_ALIAS_FLAG);
        tongueShine.setColor(Color.parseColor("#30FFFFFF"));
        RectF shineRect = new RectF(cx - width * 0.6f, cy,
                cx - width * 0.1f, cy + height * 0.3f);
        canvas.drawOval(shineRect, tongueShine);
    }

    // =======================================================
    // 🐱 CAT FACE
    // =======================================================
    private void drawCatFace(Canvas canvas, Face face) {
        float faceWidth = getFaceWidth(face);
        RectF faceRect = translateRect(face.getBoundingBox());
        FaceLandmark nose = face.getLandmark(FaceLandmark.NOSE_BASE);
        FaceLandmark leftEye = face.getLandmark(FaceLandmark.LEFT_EYE);
        FaceLandmark rightEye = face.getLandmark(FaceLandmark.RIGHT_EYE);

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                faceRect.centerX(), faceRect.centerY());

        // Cat ears (triangular)
        drawCatEar(canvas, faceRect.left + faceWidth * 0.05f,
                faceRect.top, faceWidth * 0.25f, faceWidth * 0.35f, true);
        drawCatEar(canvas, faceRect.right - faceWidth * 0.05f,
                faceRect.top, faceWidth * 0.25f, faceWidth * 0.35f, false);

        // Cat nose (tiny pink triangle)
        if (nose != null) {
            PointF nosePos = translatePoint(nose.getPosition());
            Path noseTriangle = new Path();
            float ns = faceWidth * 0.05f;
            noseTriangle.moveTo(nosePos.x, nosePos.y - ns);
            noseTriangle.lineTo(nosePos.x - ns, nosePos.y + ns * 0.5f);
            noseTriangle.lineTo(nosePos.x + ns, nosePos.y + ns * 0.5f);
            noseTriangle.close();
            canvas.drawPath(noseTriangle, pinkPaint);
        }

        // Whiskers
        if (nose != null) {
            PointF nosePos = translatePoint(nose.getPosition());
            Paint whiskerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            whiskerPaint.setColor(Color.parseColor("#424242"));
            whiskerPaint.setStyle(Paint.Style.STROKE);
            whiskerPaint.setStrokeWidth(2.5f);
            whiskerPaint.setStrokeCap(Paint.Cap.ROUND);

            float whiskerLen = faceWidth * 0.3f;
            float whiskerStartX = faceWidth * 0.12f;
            float whiskerY = nosePos.y + faceWidth * 0.03f;

            // Left whiskers
            canvas.drawLine(nosePos.x - whiskerStartX, whiskerY - faceWidth * 0.03f,
                    nosePos.x - whiskerStartX - whiskerLen, whiskerY - faceWidth * 0.06f,
                    whiskerPaint);
            canvas.drawLine(nosePos.x - whiskerStartX, whiskerY,
                    nosePos.x - whiskerStartX - whiskerLen, whiskerY, whiskerPaint);
            canvas.drawLine(nosePos.x - whiskerStartX, whiskerY + faceWidth * 0.03f,
                    nosePos.x - whiskerStartX - whiskerLen, whiskerY + faceWidth * 0.06f,
                    whiskerPaint);

            // Right whiskers
            canvas.drawLine(nosePos.x + whiskerStartX, whiskerY - faceWidth * 0.03f,
                    nosePos.x + whiskerStartX + whiskerLen, whiskerY - faceWidth * 0.06f,
                    whiskerPaint);
            canvas.drawLine(nosePos.x + whiskerStartX, whiskerY,
                    nosePos.x + whiskerStartX + whiskerLen, whiskerY, whiskerPaint);
            canvas.drawLine(nosePos.x + whiskerStartX, whiskerY + faceWidth * 0.03f,
                    nosePos.x + whiskerStartX + whiskerLen, whiskerY + faceWidth * 0.06f,
                    whiskerPaint);
        }

        canvas.restore();
    }

    private void drawCatEar(Canvas canvas, float x, float y,
                            float width, float height, boolean isLeft) {
        Paint earPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        earPaint.setColor(Color.parseColor("#757575"));

        Paint innerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        innerPaint.setColor(Color.parseColor("#F48FB1"));

        Path ear = new Path();
        if (isLeft) {
            ear.moveTo(x, y);
            ear.lineTo(x - width * 0.5f, y - height);
            ear.lineTo(x + width * 0.5f, y - height * 0.2f);
            ear.close();
        } else {
            ear.moveTo(x, y);
            ear.lineTo(x + width * 0.5f, y - height);
            ear.lineTo(x - width * 0.5f, y - height * 0.2f);
            ear.close();
        }

        canvas.drawPath(ear, earPaint);

        // Inner pink
        canvas.save();
        float scale = 0.55f;
        canvas.scale(scale, scale, x, y - height * 0.4f);
        canvas.drawPath(ear, innerPaint);
        canvas.restore();
    }

    // =======================================================
    // 👑 CROWN
    // =======================================================
    private void drawCrown(Canvas canvas, Face face) {
        RectF faceRect = translateRect(face.getBoundingBox());
        float faceWidth = faceRect.width();

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                faceRect.centerX(), faceRect.centerY());

        float crownWidth = faceWidth * 1.2f;
        float crownHeight = faceWidth * 0.5f;
        float crownCenterX = faceRect.centerX();
        float crownBottom = faceRect.top - faceWidth * 0.05f;
        float crownTop = crownBottom - crownHeight;

        // Shadow
        Paint crownShadow = new Paint(shadowPaint);
        Path shadowPath = new Path();
        shadowPath.moveTo(crownCenterX - crownWidth / 2 + 4, crownBottom + 4);
        shadowPath.lineTo(crownCenterX - crownWidth / 2 + 4, crownTop + crownHeight * 0.4f + 4);
        shadowPath.lineTo(crownCenterX + crownWidth / 2 + 4, crownTop + crownHeight * 0.4f + 4);
        shadowPath.lineTo(crownCenterX + crownWidth / 2 + 4, crownBottom + 4);
        shadowPath.close();
        canvas.drawPath(shadowPath, crownShadow);

        // Crown base
        Path crown = new Path();
        float left = crownCenterX - crownWidth / 2;
        float right = crownCenterX + crownWidth / 2;

        crown.moveTo(left, crownBottom);
        crown.lineTo(left, crownTop + crownHeight * 0.4f);
        crown.lineTo(left + crownWidth * 0.15f, crownTop + crownHeight * 0.25f);
        crown.lineTo(left + crownWidth * 0.3f, crownTop);
        crown.lineTo(left + crownWidth * 0.4f, crownTop + crownHeight * 0.2f);
        crown.lineTo(crownCenterX, crownTop - crownHeight * 0.05f);
        crown.lineTo(right - crownWidth * 0.4f, crownTop + crownHeight * 0.2f);
        crown.lineTo(right - crownWidth * 0.3f, crownTop);
        crown.lineTo(right - crownWidth * 0.15f, crownTop + crownHeight * 0.25f);
        crown.lineTo(right, crownTop + crownHeight * 0.4f);
        crown.lineTo(right, crownBottom);
        crown.close();

        canvas.drawPath(crown, goldPaint);

        // Crown gradient overlay
        Paint crownGradient = new Paint(Paint.ANTI_ALIAS_FLAG);
        crownGradient.setShader(new LinearGradient(
                crownCenterX, crownTop, crownCenterX, crownBottom,
                Color.parseColor("#FFF176"), Color.parseColor("#FFD700"),
                Shader.TileMode.CLAMP));
        canvas.drawPath(crown, crownGradient);

        // Crown outline
        Paint crownOutline = new Paint(Paint.ANTI_ALIAS_FLAG);
        crownOutline.setColor(Color.parseColor("#F9A825"));
        crownOutline.setStyle(Paint.Style.STROKE);
        crownOutline.setStrokeWidth(3f);
        canvas.drawPath(crown, crownOutline);

        // Jewels
        float jewelRadius = crownWidth * 0.035f;
        // Center jewel (red)
        drawJewel(canvas, crownCenterX,
                crownTop + crownHeight * 0.15f, jewelRadius, Color.RED);
        // Side jewels (blue)
        drawJewel(canvas, left + crownWidth * 0.3f,
                crownTop + crownHeight * 0.15f, jewelRadius * 0.8f,
                Color.parseColor("#2196F3"));
        drawJewel(canvas, right - crownWidth * 0.3f,
                crownTop + crownHeight * 0.15f, jewelRadius * 0.8f,
                Color.parseColor("#2196F3"));

        // Bottom band
        Paint bandPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        bandPaint.setColor(Color.parseColor("#F9A825"));
        RectF band = new RectF(left, crownBottom - crownHeight * 0.12f,
                right, crownBottom);
        canvas.drawRect(band, bandPaint);

        // Band jewels
        int bandJewels = 5;
        for (int i = 0; i < bandJewels; i++) {
            float jx = left + (crownWidth / (bandJewels + 1)) * (i + 1);
            drawJewel(canvas, jx, crownBottom - crownHeight * 0.06f,
                    jewelRadius * 0.6f, Color.parseColor("#E91E63"));
        }

        canvas.restore();
    }

    private void drawJewel(Canvas canvas, float cx, float cy, float radius, int color) {
        Paint jewelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        jewelPaint.setColor(color);
        canvas.drawCircle(cx, cy, radius, jewelPaint);

        // Shine
        Paint jewelShine = new Paint(Paint.ANTI_ALIAS_FLAG);
        jewelShine.setColor(Color.parseColor("#60FFFFFF"));
        canvas.drawCircle(cx - radius * 0.3f, cy - radius * 0.3f,
                radius * 0.4f, jewelShine);
    }

    // =======================================================
    // 😎 SUNGLASSES
    // =======================================================
    private void drawSunglasses(Canvas canvas, Face face) {
        FaceLandmark leftEye = face.getLandmark(FaceLandmark.LEFT_EYE);
        FaceLandmark rightEye = face.getLandmark(FaceLandmark.RIGHT_EYE);

        if (leftEye == null || rightEye == null) return;

        PointF leftPos = translatePoint(leftEye.getPosition());
        PointF rightPos = translatePoint(rightEye.getPosition());

        float eyeDistance = Math.abs(rightPos.x - leftPos.x);
        float centerX = (leftPos.x + rightPos.x) / 2;
        float centerY = (leftPos.y + rightPos.y) / 2;

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(), centerX, centerY);

        float lensWidth = eyeDistance * 0.65f;
        float lensHeight = lensWidth * 0.75f;

        // Frame
        Paint framePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        framePaint.setColor(Color.parseColor("#212121"));
        framePaint.setStyle(Paint.Style.STROKE);
        framePaint.setStrokeWidth(eyeDistance * 0.04f);

        // Left lens
        RectF leftLens = new RectF(
                leftPos.x - lensWidth / 2, centerY - lensHeight / 2,
                leftPos.x + lensWidth / 2, centerY + lensHeight / 2);

        // Right lens
        RectF rightLens = new RectF(
                rightPos.x - lensWidth / 2, centerY - lensHeight / 2,
                rightPos.x + lensWidth / 2, centerY + lensHeight / 2);

        // Shadow
        canvas.save();
        canvas.translate(4, 4);
        canvas.drawRoundRect(leftLens, 15, 15, shadowPaint);
        canvas.drawRoundRect(rightLens, 15, 15, shadowPaint);
        canvas.restore();

        // Lens tint
        Paint lensPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        lensPaint.setColor(Color.parseColor("#CC1A1A2E"));
        lensPaint.setStyle(Paint.Style.FILL);

        canvas.drawRoundRect(leftLens, 15, 15, lensPaint);
        canvas.drawRoundRect(rightLens, 15, 15, lensPaint);

        // Lens gradient reflection
        Paint reflectionPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        reflectionPaint.setShader(new LinearGradient(
                leftLens.left, leftLens.top, leftLens.right, leftLens.bottom,
                Color.parseColor("#30FFFFFF"), Color.parseColor("#00FFFFFF"),
                Shader.TileMode.CLAMP));
        canvas.drawRoundRect(leftLens, 15, 15, reflectionPaint);
        canvas.drawRoundRect(rightLens, 15, 15, reflectionPaint);

        // Frame
        canvas.drawRoundRect(leftLens, 15, 15, framePaint);
        canvas.drawRoundRect(rightLens, 15, 15, framePaint);

        // Bridge
        canvas.drawLine(leftLens.right, centerY,
                rightLens.left, centerY, framePaint);

        // Temple arms
        float armLength = eyeDistance * 0.3f;
        canvas.drawLine(leftLens.left, centerY,
                leftLens.left - armLength, centerY - eyeDistance * 0.05f, framePaint);
        canvas.drawLine(rightLens.right, centerY,
                rightLens.right + armLength, centerY - eyeDistance * 0.05f, framePaint);

        canvas.restore();
    }

    // =======================================================
    // 😍 HEART EYES
    // =======================================================
    private void drawHeartEyes(Canvas canvas, Face face) {
        FaceLandmark leftEye = face.getLandmark(FaceLandmark.LEFT_EYE);
        FaceLandmark rightEye = face.getLandmark(FaceLandmark.RIGHT_EYE);

        if (leftEye == null || rightEye == null) return;

        PointF leftPos = translatePoint(leftEye.getPosition());
        PointF rightPos = translatePoint(rightEye.getPosition());
        float faceWidth = getFaceWidth(face);
        float heartSize = faceWidth * 0.14f;

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                (leftPos.x + rightPos.x) / 2,
                (leftPos.y + rightPos.y) / 2);

        drawHeart(canvas, leftPos.x, leftPos.y, heartSize);
        drawHeart(canvas, rightPos.x, rightPos.y, heartSize);

        canvas.restore();
    }

    private void drawHeart(Canvas canvas, float cx, float cy, float size) {
        Path heart = new Path();
        heart.moveTo(cx, cy + size * 0.3f);

        // Left curve
        heart.cubicTo(cx - size, cy - size * 0.3f,
                cx - size * 0.5f, cy - size,
                cx, cy - size * 0.4f);

        // Right curve
        heart.cubicTo(cx + size * 0.5f, cy - size,
                cx + size, cy - size * 0.3f,
                cx, cy + size * 0.3f);

        heart.close();

        // Shadow
        canvas.save();
        canvas.translate(3, 3);
        canvas.drawPath(heart, shadowPaint);
        canvas.restore();

        // Red fill
        canvas.drawPath(heart, redPaint);

        // Gradient
        Paint heartGradient = new Paint(Paint.ANTI_ALIAS_FLAG);
        heartGradient.setShader(new LinearGradient(
                cx, cy - size, cx, cy + size * 0.3f,
                Color.parseColor("#FF5252"), Color.parseColor("#D32F2F"),
                Shader.TileMode.CLAMP));
        canvas.drawPath(heart, heartGradient);

        // Shine
        Paint shine = new Paint(Paint.ANTI_ALIAS_FLAG);
        shine.setColor(Color.parseColor("#50FFFFFF"));
        canvas.drawCircle(cx - size * 0.25f, cy - size * 0.35f,
                size * 0.15f, shine);
    }

    // =======================================================
    // 👽 ALIEN FACE
    // =======================================================
    private void drawAlienFace(Canvas canvas, Face face) {
        FaceLandmark leftEye = face.getLandmark(FaceLandmark.LEFT_EYE);
        FaceLandmark rightEye = face.getLandmark(FaceLandmark.RIGHT_EYE);

        if (leftEye == null || rightEye == null) return;

        PointF leftPos = translatePoint(leftEye.getPosition());
        PointF rightPos = translatePoint(rightEye.getPosition());
        float faceWidth = getFaceWidth(face);

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                (leftPos.x + rightPos.x) / 2,
                (leftPos.y + rightPos.y) / 2);

        // Large alien eyes
        float eyeWidth = faceWidth * 0.22f;
        float eyeHeight = faceWidth * 0.13f;

        drawAlienEye(canvas, leftPos.x, leftPos.y, eyeWidth, eyeHeight, true);
        drawAlienEye(canvas, rightPos.x, rightPos.y, eyeWidth, eyeHeight, false);

        // Green tint on forehead
        RectF faceRect = translateRect(face.getBoundingBox());
        Paint alienTint = new Paint(Paint.ANTI_ALIAS_FLAG);
        alienTint.setColor(Color.parseColor("#1A4CAF50"));
        canvas.drawOval(new RectF(faceRect.left, faceRect.top,
                faceRect.right, faceRect.top + faceRect.height() * 0.4f), alienTint);

        canvas.restore();
    }

    private void drawAlienEye(Canvas canvas, float cx, float cy,
                              float width, float height, boolean isLeft) {
        // Shadow
        canvas.drawOval(new RectF(cx - width + 3, cy - height + 3,
                cx + width + 3, cy + height + 3), shadowPaint);

        // Black outer
        canvas.drawOval(new RectF(cx - width, cy - height,
                cx + width, cy + height), blackPaint);

        // Dark green iris
        Paint alienIris = new Paint(Paint.ANTI_ALIAS_FLAG);
        alienIris.setColor(Color.parseColor("#1B5E20"));
        canvas.drawOval(new RectF(cx - width * 0.85f, cy - height * 0.85f,
                cx + width * 0.85f, cy + height * 0.85f), alienIris);

        // Green glow
        Paint glow = new Paint(Paint.ANTI_ALIAS_FLAG);
        glow.setColor(Color.parseColor("#4CAF50"));
        glow.setMaskFilter(new BlurMaskFilter(10, BlurMaskFilter.Blur.OUTER));
        canvas.drawOval(new RectF(cx - width, cy - height,
                cx + width, cy + height), glow);

        // Reflection
        Paint reflection = new Paint(Paint.ANTI_ALIAS_FLAG);
        reflection.setColor(Color.parseColor("#40FFFFFF"));
        float rx = isLeft ? cx - width * 0.3f : cx + width * 0.3f;
        canvas.drawOval(new RectF(rx - width * 0.2f, cy - height * 0.5f,
                rx + width * 0.2f, cy - height * 0.1f), reflection);
    }

    // =======================================================
    // 🤡 CLOWN NOSE
    // =======================================================
    private void drawClownNose(Canvas canvas, Face face) {
        FaceLandmark nose = face.getLandmark(FaceLandmark.NOSE_BASE);
        if (nose == null) return;

        PointF nosePos = translatePoint(nose.getPosition());
        float faceWidth = getFaceWidth(face);
        float noseRadius = faceWidth * 0.12f;

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(), nosePos.x, nosePos.y);

        // Shadow
        canvas.drawCircle(nosePos.x + 4, nosePos.y + 4, noseRadius, shadowPaint);

        // Red nose
        canvas.drawCircle(nosePos.x, nosePos.y, noseRadius, redPaint);

        // Gradient
        Paint noseGradient = new Paint(Paint.ANTI_ALIAS_FLAG);
        noseGradient.setShader(new RadialGradient(
                nosePos.x - noseRadius * 0.3f, nosePos.y - noseRadius * 0.3f,
                noseRadius,
                Color.parseColor("#FF5252"), Color.parseColor("#B71C1C"),
                Shader.TileMode.CLAMP));
        canvas.drawCircle(nosePos.x, nosePos.y, noseRadius, noseGradient);

        // Shine
        Paint shineP = new Paint(Paint.ANTI_ALIAS_FLAG);
        shineP.setColor(Color.parseColor("#60FFFFFF"));
        canvas.drawCircle(nosePos.x - noseRadius * 0.3f,
                nosePos.y - noseRadius * 0.3f,
                noseRadius * 0.3f, shineP);

        canvas.restore();
    }

    // =======================================================
    // 😈 DEVIL HORNS
    // =======================================================
    private void drawDevilHorns(Canvas canvas, Face face) {
        RectF faceRect = translateRect(face.getBoundingBox());
        float faceWidth = faceRect.width();

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                faceRect.centerX(), faceRect.centerY());

        float hornWidth = faceWidth * 0.12f;
        float hornHeight = faceWidth * 0.45f;

        // Left horn
        drawDevilHorn(canvas, faceRect.left + faceWidth * 0.2f,
                faceRect.top, hornWidth, hornHeight, true);

        // Right horn
        drawDevilHorn(canvas, faceRect.right - faceWidth * 0.2f,
                faceRect.top, hornWidth, hornHeight, false);

        // Devil tail beard (small)
        FaceLandmark mouthBottom = face.getLandmark(FaceLandmark.MOUTH_BOTTOM);
        if (mouthBottom != null) {
            PointF mp = translatePoint(mouthBottom.getPosition());
            Paint tailPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            tailPaint.setColor(Color.parseColor("#B71C1C"));
            tailPaint.setStyle(Paint.Style.STROKE);
            tailPaint.setStrokeWidth(faceWidth * 0.02f);
            tailPaint.setStrokeCap(Paint.Cap.ROUND);

            Path beard = new Path();
            beard.moveTo(mp.x, mp.y + faceWidth * 0.05f);
            beard.quadTo(mp.x + faceWidth * 0.05f, mp.y + faceWidth * 0.15f,
                    mp.x, mp.y + faceWidth * 0.2f);
            canvas.drawPath(beard, tailPaint);
        }

        canvas.restore();
    }

    private void drawDevilHorn(Canvas canvas, float x, float y,
                               float width, float height, boolean isLeft) {
        Path horn = new Path();

        Paint hornPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        hornPaint.setStyle(Paint.Style.FILL);

        if (isLeft) {
            horn.moveTo(x - width, y);
            horn.quadTo(x - width * 1.5f, y - height * 0.6f,
                    x - width * 0.3f, y - height);
            horn.quadTo(x + width * 0.5f, y - height * 0.4f,
                    x + width, y);
            horn.close();

            hornPaint.setShader(new LinearGradient(
                    x, y, x, y - height,
                    Color.parseColor("#B71C1C"), Color.parseColor("#F44336"),
                    Shader.TileMode.CLAMP));
        } else {
            horn.moveTo(x - width, y);
            horn.quadTo(x - width * 0.5f, y - height * 0.4f,
                    x + width * 0.3f, y - height);
            horn.quadTo(x + width * 1.5f, y - height * 0.6f,
                    x + width, y);
            horn.close();

            hornPaint.setShader(new LinearGradient(
                    x, y, x, y - height,
                    Color.parseColor("#B71C1C"), Color.parseColor("#F44336"),
                    Shader.TileMode.CLAMP));
        }

        // Shadow
        canvas.save();
        canvas.translate(3, 3);
        canvas.drawPath(horn, shadowPaint);
        canvas.restore();

        canvas.drawPath(horn, hornPaint);
    }

    // =======================================================
    // 😇 ANGEL HALO
    // =======================================================
    private void drawAngelHalo(Canvas canvas, Face face) {
        RectF faceRect = translateRect(face.getBoundingBox());
        float faceWidth = faceRect.width();

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                faceRect.centerX(), faceRect.centerY());

        float haloCenterX = faceRect.centerX();
        float haloCenterY = faceRect.top - faceWidth * 0.15f;
        float haloRadiusX = faceWidth * 0.4f;
        float haloRadiusY = faceWidth * 0.1f;

        // Outer glow
        Paint haloGlow = new Paint(Paint.ANTI_ALIAS_FLAG);
        haloGlow.setColor(Color.parseColor("#FFD700"));
        haloGlow.setStyle(Paint.Style.STROKE);
        haloGlow.setStrokeWidth(faceWidth * 0.06f);
        haloGlow.setMaskFilter(new BlurMaskFilter(25, BlurMaskFilter.Blur.NORMAL));

        RectF haloOval = new RectF(
                haloCenterX - haloRadiusX, haloCenterY - haloRadiusY,
                haloCenterX + haloRadiusX, haloCenterY + haloRadiusY);
        canvas.drawOval(haloOval, haloGlow);

        // Solid halo
        Paint haloSolid = new Paint(Paint.ANTI_ALIAS_FLAG);
        haloSolid.setColor(Color.parseColor("#FFD700"));
        haloSolid.setStyle(Paint.Style.STROKE);
        haloSolid.setStrokeWidth(faceWidth * 0.035f);
        canvas.drawOval(haloOval, haloSolid);

        // Inner lighter ring
        Paint innerRing = new Paint(Paint.ANTI_ALIAS_FLAG);
        innerRing.setColor(Color.parseColor("#80FFF176"));
        innerRing.setStyle(Paint.Style.STROKE);
        innerRing.setStrokeWidth(faceWidth * 0.015f);
        RectF innerOval = new RectF(
                haloCenterX - haloRadiusX * 0.9f, haloCenterY - haloRadiusY * 0.8f,
                haloCenterX + haloRadiusX * 0.9f, haloCenterY + haloRadiusY * 0.8f);
        canvas.drawOval(innerOval, innerRing);

        // Sparkles around halo
        float sparkleOffset = faceWidth * 0.05f;
        drawSparkle(canvas, haloCenterX - haloRadiusX,
                haloCenterY, sparkleOffset);
        drawSparkle(canvas, haloCenterX + haloRadiusX,
                haloCenterY, sparkleOffset);
        drawSparkle(canvas, haloCenterX,
                haloCenterY - haloRadiusY - sparkleOffset, sparkleOffset);

        canvas.restore();
    }

    // =======================================================
    // ✨ BEAUTY FACE
    // =======================================================
    private void drawBeautyFace(Canvas canvas, Face face) {
        RectF faceRect = translateRect(face.getBoundingBox());
        float faceWidth = faceRect.width();

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                faceRect.centerX(), faceRect.centerY());

        // Soft skin overlay
        RectF skinRect = new RectF(
                faceRect.left + faceWidth * 0.05f,
                faceRect.top + faceRect.height() * 0.1f,
                faceRect.right - faceWidth * 0.05f,
                faceRect.bottom - faceRect.height() * 0.05f);
        canvas.drawOval(skinRect, beautyPaint);

        // Rosy cheeks
        FaceLandmark leftCheek = face.getLandmark(FaceLandmark.LEFT_CHEEK);
        FaceLandmark rightCheek = face.getLandmark(FaceLandmark.RIGHT_CHEEK);

        Paint blushPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        blushPaint.setColor(Color.parseColor("#20FF69B4"));
        blushPaint.setMaskFilter(new BlurMaskFilter(25, BlurMaskFilter.Blur.NORMAL));

        if (leftCheek != null) {
            PointF lc = translatePoint(leftCheek.getPosition());
            canvas.drawCircle(lc.x, lc.y, faceWidth * 0.1f, blushPaint);
        }
        if (rightCheek != null) {
            PointF rc = translatePoint(rightCheek.getPosition());
            canvas.drawCircle(rc.x, rc.y, faceWidth * 0.1f, blushPaint);
        }

        // Sparkle effects
        drawSparkle(canvas, faceRect.left - faceWidth * 0.05f,
                faceRect.top + faceRect.height() * 0.3f, faceWidth * 0.03f);
        drawSparkle(canvas, faceRect.right + faceWidth * 0.05f,
                faceRect.top + faceRect.height() * 0.25f, faceWidth * 0.025f);
        drawSparkle(canvas, faceRect.centerX() - faceWidth * 0.2f,
                faceRect.top - faceWidth * 0.05f, faceWidth * 0.02f);
        drawSparkle(canvas, faceRect.centerX() + faceWidth * 0.25f,
                faceRect.top, faceWidth * 0.035f);

        // Butterfly or small decorations
        drawSmallStar(canvas, faceRect.right + faceWidth * 0.1f,
                faceRect.centerY(), faceWidth * 0.04f);
        drawSmallStar(canvas, faceRect.left - faceWidth * 0.08f,
                faceRect.centerY() - faceWidth * 0.1f, faceWidth * 0.03f);

        canvas.restore();
    }

    // =======================================================
    // 💎 SLIM FACE
    // =======================================================
    private void drawSlimFace(Canvas canvas, Face face) {
        RectF faceRect = translateRect(face.getBoundingBox());
        float faceWidth = faceRect.width();

        canvas.save();
        canvas.rotate(face.getHeadEulerAngleZ(),
                faceRect.centerX(), faceRect.centerY());

        // Slim face guide lines
        Paint guideLinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        guideLinePaint.setColor(Color.parseColor("#806C63FF"));
        guideLinePaint.setStyle(Paint.Style.STROKE);
        guideLinePaint.setStrokeWidth(2.5f);
        guideLinePaint.setPathEffect(new DashPathEffect(
                new float[]{15, 8}, 0));

        RectF slimOval = new RectF(
                faceRect.left + faceWidth * 0.12f,
                faceRect.top,
                faceRect.right - faceWidth * 0.12f,
                faceRect.bottom);
        canvas.drawOval(slimOval, guideLinePaint);

        // Glow effect on slim line
        Paint slimGlow = new Paint(Paint.ANTI_ALIAS_FLAG);
        slimGlow.setColor(Color.parseColor("#306C63FF"));
        slimGlow.setStyle(Paint.Style.STROKE);
        slimGlow.setStrokeWidth(8f);
        slimGlow.setMaskFilter(new BlurMaskFilter(12, BlurMaskFilter.Blur.NORMAL));
        canvas.drawOval(slimOval, slimGlow);

        // Arrow indicators
        Paint arrowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        arrowPaint.setColor(Color.parseColor("#6C63FF"));
        arrowPaint.setStyle(Paint.Style.FILL);

        // Left arrow
        float arrowY = faceRect.centerY();
        Path leftArrow = new Path();
        leftArrow.moveTo(faceRect.left, arrowY);
        leftArrow.lineTo(faceRect.left + faceWidth * 0.08f, arrowY - faceWidth * 0.04f);
        leftArrow.lineTo(faceRect.left + faceWidth * 0.08f, arrowY + faceWidth * 0.04f);
        leftArrow.close();
        canvas.drawPath(leftArrow, arrowPaint);

        // Right arrow
        Path rightArrow = new Path();
        rightArrow.moveTo(faceRect.right, arrowY);
        rightArrow.lineTo(faceRect.right - faceWidth * 0.08f, arrowY - faceWidth * 0.04f);
        rightArrow.lineTo(faceRect.right - faceWidth * 0.08f, arrowY + faceWidth * 0.04f);
        rightArrow.close();
        canvas.drawPath(rightArrow, arrowPaint);

        canvas.restore();
    }

    // =======================================================
    // HELPER METHODS
    // =======================================================
    private void drawSparkle(Canvas canvas, float cx, float cy, float size) {
        Paint sparklePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        sparklePaint.setColor(Color.WHITE);
        sparklePaint.setStyle(Paint.Style.FILL);

        // Vertical line
        canvas.drawLine(cx, cy - size, cx, cy + size, sparklePaint);
        // Horizontal line
        canvas.drawLine(cx - size, cy, cx + size, cy, sparklePaint);
        // Diagonal lines (shorter)
        float diag = size * 0.7f;
        canvas.drawLine(cx - diag, cy - diag, cx + diag, cy + diag, sparklePaint);
        canvas.drawLine(cx + diag, cy - diag, cx - diag, cy + diag, sparklePaint);

        // Center dot
        canvas.drawCircle(cx, cy, size * 0.25f, sparklePaint);
    }

    private void drawSmallStar(Canvas canvas, float cx, float cy, float size) {
        Paint starPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        starPaint.setColor(Color.parseColor("#FFD700"));

        Path star = new Path();
        for (int i = 0; i < 5; i++) {
            double outerAngle = Math.toRadians(-90 + i * 72);
            double innerAngle = Math.toRadians(-90 + i * 72 + 36);

            float ox = cx + (float) Math.cos(outerAngle) * size;
            float oy = cy + (float) Math.sin(outerAngle) * size;
            float ix = cx + (float) Math.cos(innerAngle) * size * 0.4f;
            float iy = cy + (float) Math.sin(innerAngle) * size * 0.4f;

            if (i == 0) {
                star.moveTo(ox, oy);
            } else {
                star.lineTo(ox, oy);
            }
            star.lineTo(ix, iy);
        }
        star.close();
        canvas.drawPath(star, starPaint);
    }

    private float scaleX() {
        return previewWidth > 0 ? (float) getWidth() / previewWidth : 1f;
    }

    private float scaleY() {
        return previewHeight > 0 ? (float) getHeight() / previewHeight : 1f;
    }

    private float getFaceWidth(Face face) {
        return face.getBoundingBox().width() * scaleX();
    }

    private PointF translatePoint(PointF point) {
        if (isFrontCamera) {
            return new PointF(getWidth() - point.x * scaleX(), point.y * scaleY());
        } else {
            return new PointF(point.x * scaleX(), point.y * scaleY());
        }
    }

    private RectF translateRect(Rect rect) {
        if (isFrontCamera) {
            return new RectF(
                    getWidth() - rect.right * scaleX(),
                    rect.top * scaleY(),
                    getWidth() - rect.left * scaleX(),
                    rect.bottom * scaleY());
        } else {
            return new RectF(
                    rect.left * scaleX(),
                    rect.top * scaleY(),
                    rect.right * scaleX(),
                    rect.bottom * scaleY());
        }
    }
}