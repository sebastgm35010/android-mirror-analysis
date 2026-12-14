package net.easyconn.carman.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes8.dex */
public class CustomOvalBitmapDisplayer {
    static ImageView.ScaleType mScaleType;
    protected final int cornerRadius;
    protected final int margin;
    protected final int stroke;

    public static class RoundedDrawable extends Drawable {
        protected final BitmapShader bitmapShader;
        protected final float cornerRadius;
        protected final RectF mBitmapRect;
        protected final RectF mRect = new RectF();
        protected final int margin;
        protected final Paint paint;
        protected final int stroke;
        protected final Paint strokePaint;

        static class ScaleState {
            float widthSaleMultiple = 1.0f;
            float heightSaleMultiple = 1.0f;

            ScaleState() {
            }
        }

        public RoundedDrawable(Bitmap bitmap, int i7, int i8, int i9) {
            this.cornerRadius = i7;
            this.margin = i8;
            this.stroke = i9;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.bitmapShader = bitmapShader;
            float f7 = i8 + i9;
            this.mBitmapRect = new RectF(f7, f7, (bitmap.getWidth() - i8) - i9, (bitmap.getHeight() - i8) - i9);
            Paint paint = new Paint();
            this.paint = paint;
            paint.setAntiAlias(true);
            paint.setShader(bitmapShader);
            paint.setFilterBitmap(true);
            paint.setDither(true);
            Paint paint2 = new Paint();
            this.strokePaint = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(i9);
            paint2.setColor(1728053247);
        }

        private static ScaleState getScaleMultiple(RectF rectF, RectF rectF2) {
            ScaleState scaleState = new ScaleState();
            scaleState.widthSaleMultiple = rectF2.width() / rectF.width();
            scaleState.heightSaleMultiple = rectF2.height() / rectF.height();
            return scaleState;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.stroke > 0) {
                canvas.drawCircle(this.mRect.centerX(), this.mRect.centerY(), (this.mRect.width() + this.stroke) / 2.0f, this.strokePaint);
            }
            canvas.drawOval(this.mRect, this.paint);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            RectF rectF = this.mRect;
            int i7 = this.margin;
            int i8 = this.stroke;
            rectF.set(i7 + i8, i7 + i8, (rect.width() - this.margin) - this.stroke, (rect.height() - this.margin) - this.stroke);
            Matrix matrix = new Matrix();
            matrix.setRectToRect(this.mBitmapRect, this.mRect, Matrix.ScaleToFit.FILL);
            this.bitmapShader.setLocalMatrix(matrix);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i7) {
            this.paint.setAlpha(i7);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
        }
    }

    public CustomOvalBitmapDisplayer(int i7) {
        this(i7, 0);
    }

    public void display(Bitmap bitmap, ImageView imageView) {
        mScaleType = imageView.getScaleType();
        imageView.setBackground(new RoundedDrawable(bitmap, this.cornerRadius, this.margin, this.stroke));
    }

    public CustomOvalBitmapDisplayer(int i7, int i8) {
        this(i7, i8, 0);
    }

    public CustomOvalBitmapDisplayer(int i7, int i8, int i9) {
        this.cornerRadius = i7;
        this.margin = i8;
        this.stroke = i9;
    }
}
