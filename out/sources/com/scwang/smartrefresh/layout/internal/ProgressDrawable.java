package com.scwang.smartrefresh.layout.internal;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import com.blankj.utilcode.constant.CacheConstants;

/* JADX INFO: loaded from: classes7.dex */
public class ProgressDrawable extends PaintDrawable implements Animatable, ValueAnimator.AnimatorUpdateListener {
    protected ValueAnimator mValueAnimator;
    protected int mWidth = 0;
    protected int mHeight = 0;
    protected int mProgressDegree = 0;
    protected Path mPath = new Path();

    public ProgressDrawable() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, CacheConstants.HOUR);
        this.mValueAnimator = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(WorkRequest.MIN_BACKOFF_MILLIS);
        this.mValueAnimator.setInterpolator(null);
        this.mValueAnimator.setRepeatCount(-1);
        this.mValueAnimator.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f7 = iWidth;
        float fMax = Math.max(1.0f, f7 / 22.0f);
        if (this.mWidth != iWidth || this.mHeight != iHeight) {
            this.mPath.reset();
            Path path = this.mPath;
            float f8 = f7 - fMax;
            float f9 = iHeight / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f8, f9, fMax, direction);
            float f10 = f7 - (5.0f * fMax);
            this.mPath.addRect(f10, f9 - fMax, f8, f9 + fMax, direction);
            this.mPath.addCircle(f10, f9, fMax, direction);
            this.mWidth = iWidth;
            this.mHeight = iHeight;
        }
        canvas.save();
        float f11 = f7 / 2.0f;
        float f12 = iHeight / 2.0f;
        canvas.rotate(this.mProgressDegree, f11, f12);
        for (int i7 = 0; i7 < 12; i7++) {
            this.mPaint.setAlpha((i7 + 5) * 17);
            canvas.rotate(30.0f, f11, f12);
            canvas.drawPath(this.mPath, this.mPaint);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mValueAnimator.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.mProgressDegree = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.mValueAnimator.isRunning()) {
            return;
        }
        this.mValueAnimator.addUpdateListener(this);
        this.mValueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.mValueAnimator.isRunning()) {
            this.mValueAnimator.removeAllListeners();
            this.mValueAnimator.removeAllUpdateListeners();
            this.mValueAnimator.cancel();
        }
    }
}
