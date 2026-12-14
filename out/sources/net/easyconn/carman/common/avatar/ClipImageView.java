package net.easyconn.carman.common.avatar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseProjectableActivity;

/* JADX INFO: loaded from: classes7.dex */
public class ClipImageView extends ImageView implements View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener {
    public static final float DEFAULT_MAX_SCALE = 4.0f;
    public static final float DEFAULT_MID_SCALE = 2.0f;
    public static final float DEFAULT_MIN_SCALE = 1.0f;
    private int BORDERDISTANCE;
    private final Matrix baseMatrix;
    private int borderlength;
    private final RectF displayRect;
    private final Matrix drawMatrix;
    private final float[] matrixValues;
    private float maxScale;
    private float midScale;
    private float minScale;
    private b multiGestureDetector;
    private final Matrix suppMatrix;

    private class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f54094b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final float f54095f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final float f54096g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final float f54097h0;

        public a(float f7, float f8, float f9, float f10) {
            this.f54096g0 = f8;
            this.f54094b = f9;
            this.f54095f0 = f10;
            if (f7 < f8) {
                this.f54097h0 = 1.07f;
            } else {
                this.f54097h0 = 0.93f;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Matrix matrix = ClipImageView.this.suppMatrix;
            float f7 = this.f54097h0;
            matrix.postScale(f7, f7, this.f54094b, this.f54095f0);
            ClipImageView.this.checkAndDisplayMatrix();
            float scale = ClipImageView.this.getScale();
            float f8 = this.f54097h0;
            if ((f8 > 1.0f && scale < this.f54096g0) || (f8 < 1.0f && this.f54096g0 < scale)) {
                ClipImageView clipImageView = ClipImageView.this;
                clipImageView.postOnAnimation(clipImageView, this);
            } else {
                float f9 = this.f54096g0 / scale;
                ClipImageView.this.suppMatrix.postScale(f9, f9, this.f54094b, this.f54095f0);
                ClipImageView.this.checkAndDisplayMatrix();
            }
        }
    }

    private class b extends GestureDetector.SimpleOnGestureListener implements ScaleGestureDetector.OnScaleGestureListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScaleGestureDetector f54099b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final GestureDetector f54100f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final float f54101g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private VelocityTracker f54102h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private boolean f54103i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private float f54104j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private float f54105k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private float f54106l0;

        public b(Context context) {
            this.f54099b = new ScaleGestureDetector(context, this);
            GestureDetector gestureDetector = new GestureDetector(context, this);
            this.f54100f0 = gestureDetector;
            gestureDetector.setOnDoubleTapListener(this);
            this.f54101g0 = ViewConfiguration.get(context).getScaledTouchSlop();
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0094  */
        /* JADX WARN: Code duplicated, block: B:38:0x009a  */
        public boolean a(MotionEvent motionEvent) {
            VelocityTracker velocityTracker;
            if (this.f54100f0.onTouchEvent(motionEvent)) {
                return true;
            }
            this.f54099b.onTouchEvent(motionEvent);
            int pointerCount = motionEvent.getPointerCount();
            float x6 = 0.0f;
            float y6 = 0.0f;
            for (int i7 = 0; i7 < pointerCount; i7++) {
                x6 += motionEvent.getX(i7);
                y6 += motionEvent.getY(i7);
            }
            float f7 = pointerCount;
            float f8 = x6 / f7;
            float f9 = y6 / f7;
            if (f7 != this.f54106l0) {
                this.f54103i0 = false;
                VelocityTracker velocityTracker2 = this.f54102h0;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
                this.f54104j0 = f8;
                this.f54105k0 = f9;
            }
            this.f54106l0 = f7;
            int action = motionEvent.getAction();
            if (action == 0) {
                VelocityTracker velocityTracker3 = this.f54102h0;
                if (velocityTracker3 == null) {
                    this.f54102h0 = VelocityTracker.obtain();
                } else {
                    velocityTracker3.clear();
                }
                this.f54102h0.addMovement(motionEvent);
                this.f54104j0 = f8;
                this.f54105k0 = f9;
                this.f54103i0 = false;
            } else if (action == 1) {
                this.f54106l0 = 0.0f;
                velocityTracker = this.f54102h0;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f54102h0 = null;
                }
            } else if (action == 2) {
                float f10 = f8 - this.f54104j0;
                float f11 = f9 - this.f54105k0;
                if (!this.f54103i0) {
                    this.f54103i0 = Math.sqrt((double) ((f10 * f10) + (f11 * f11))) >= ((double) this.f54101g0);
                }
                if (this.f54103i0) {
                    if (ClipImageView.this.getDrawable() != null) {
                        ClipImageView.this.suppMatrix.postTranslate(f10, f11);
                        ClipImageView.this.checkAndDisplayMatrix();
                    }
                    this.f54104j0 = f8;
                    this.f54105k0 = f9;
                    VelocityTracker velocityTracker4 = this.f54102h0;
                    if (velocityTracker4 != null) {
                        velocityTracker4.addMovement(motionEvent);
                    }
                }
            } else if (action == 3) {
                this.f54106l0 = 0.0f;
                velocityTracker = this.f54102h0;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f54102h0 = null;
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float scale = ClipImageView.this.getScale();
                float width = ClipImageView.this.getWidth() / 2;
                float height = ClipImageView.this.getHeight() / 2;
                if (scale < ClipImageView.this.midScale) {
                    ClipImageView clipImageView = ClipImageView.this;
                    clipImageView.post(clipImageView.new a(scale, clipImageView.midScale, width, height));
                } else if (scale < ClipImageView.this.midScale || scale >= ClipImageView.this.maxScale) {
                    ClipImageView clipImageView2 = ClipImageView.this;
                    clipImageView2.post(clipImageView2.new a(scale, clipImageView2.minScale, width, height));
                } else {
                    ClipImageView clipImageView3 = ClipImageView.this;
                    clipImageView3.post(clipImageView3.new a(scale, clipImageView3.maxScale, width, height));
                }
                return true;
            } catch (Exception unused) {
                return true;
            }
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scale = ClipImageView.this.getScale();
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (ClipImageView.this.getDrawable() == null) {
                return true;
            }
            if ((scale >= ClipImageView.this.maxScale || scaleFactor <= 1.0f) && (scale <= ClipImageView.this.minScale || scaleFactor >= 1.0f)) {
                return true;
            }
            if (scaleFactor * scale < ClipImageView.this.minScale) {
                scaleFactor = ClipImageView.this.minScale / scale;
            }
            if (scaleFactor * scale > ClipImageView.this.maxScale) {
                scaleFactor = ClipImageView.this.maxScale / scale;
            }
            ClipImageView.this.suppMatrix.postScale(scaleFactor, scaleFactor, ClipImageView.this.getWidth() / 2, ClipImageView.this.getHeight() / 2);
            ClipImageView.this.checkAndDisplayMatrix();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }

    public ClipImageView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndDisplayMatrix() {
        checkMatrixBounds();
        setImageMatrix(getDisplayMatrix());
    }

    private void checkMatrixBounds() {
        RectF displayRect = getDisplayRect(getDisplayMatrix());
        if (displayRect == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float f7 = displayRect.top;
        int i7 = this.borderlength;
        float f8 = f7 > (height - ((float) i7)) / 2.0f ? ((height - i7) / 2.0f) - f7 : 0.0f;
        float f9 = displayRect.bottom;
        if (f9 < (i7 + height) / 2.0f) {
            f8 = ((height + i7) / 2.0f) - f9;
        }
        float f10 = displayRect.left;
        float f11 = f10 > (width - ((float) i7)) / 2.0f ? ((width - i7) / 2.0f) - f10 : 0.0f;
        float f12 = displayRect.right;
        if (f12 < (i7 + width) / 2.0f) {
            f11 = ((width + i7) / 2.0f) - f12;
        }
        this.suppMatrix.postTranslate(f11, f8);
    }

    private void configPosition() {
        float f7;
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.BORDERDISTANCE = (int) getResources().getDimension(R.dimen.x150);
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int i7 = (int) (width - (this.BORDERDISTANCE * 2));
        this.borderlength = i7;
        if (i7 > width) {
            this.borderlength = (int) (width - getResources().getDimension(R.dimen.x200));
        }
        if (intrinsicWidth <= intrinsicHeight) {
            this.baseMatrix.reset();
            f7 = this.borderlength / intrinsicWidth;
            this.baseMatrix.postScale(f7, f7);
        } else {
            this.baseMatrix.reset();
            f7 = this.borderlength / intrinsicHeight;
            this.baseMatrix.postScale(f7, f7);
        }
        this.baseMatrix.postTranslate((width - (intrinsicWidth * f7)) / 2.0f, (height - (intrinsicHeight * f7)) / 2.0f);
        resetMatrix();
    }

    @Nullable
    private RectF getDisplayRect(@NonNull Matrix matrix) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        this.displayRect.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.displayRect);
        return this.displayRect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postOnAnimation(@NonNull View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    private void resetMatrix() {
        Matrix matrix = this.suppMatrix;
        if (matrix == null) {
            return;
        }
        matrix.reset();
        setImageMatrix(getDisplayMatrix());
    }

    public Bitmap clip() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        draw(new Canvas(bitmapCreateBitmap));
        int width = (getWidth() - this.borderlength) / 2;
        if (width <= 0) {
            width = 1;
        }
        int height = getHeight();
        int i7 = this.borderlength;
        int i8 = (height - i7) / 2;
        if (i8 <= 0) {
            i8 = 1;
        }
        int i9 = i7 > 0 ? i7 : 1;
        this.borderlength = i9;
        if (i9 + i8 > getHeight()) {
            this.borderlength = (getHeight() - i8) - 10;
        }
        int i10 = this.borderlength;
        return Bitmap.createBitmap(bitmapCreateBitmap, width, i8, i10, i10);
    }

    @NonNull
    protected Matrix getDisplayMatrix() {
        this.drawMatrix.set(this.baseMatrix);
        this.drawMatrix.postConcat(this.suppMatrix);
        return this.drawMatrix;
    }

    public final float getScale() {
        this.suppMatrix.getValues(this.matrixValues);
        return this.matrixValues[0];
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        if (BaseProjectableActivity.B0.get()) {
            return;
        }
        super.onDetachedFromWindow();
        getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        configPosition();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, @NonNull MotionEvent motionEvent) {
        return this.multiGestureDetector.a(motionEvent);
    }

    public ClipImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClipImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.minScale = 1.0f;
        this.midScale = 2.0f;
        this.maxScale = 4.0f;
        this.baseMatrix = new Matrix();
        this.drawMatrix = new Matrix();
        this.suppMatrix = new Matrix();
        this.displayRect = new RectF();
        this.matrixValues = new float[9];
        super.setScaleType(ImageView.ScaleType.MATRIX);
        setOnTouchListener(this);
        this.multiGestureDetector = new b(context);
    }
}
