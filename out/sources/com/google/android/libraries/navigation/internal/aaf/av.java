package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends ImageView implements Animation.AnimationListener, com.google.android.libraries.navigation.internal.lq.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting(otherwise = 2)
    Matrix f6284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    public final Animation f6285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public final Animation f6286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Matrix f6288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6291h;

    public av(be beVar) {
        super(beVar.f6308a);
        this.f6291h = false;
        setScaleType(ImageView.ScaleType.MATRIX);
        setImageDrawable(beVar.l(com.google.android.gms.maps.al.f3358q));
        setBackground(beVar.l(com.google.android.gms.maps.al.f3353l));
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f6285b = alphaAnimation;
        alphaAnimation.setDuration(100L);
        alphaAnimation.setAnimationListener(this);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.f6286c = alphaAnimation2;
        alphaAnimation2.setDuration(500L);
        alphaAnimation2.setStartOffset(1600L);
        alphaAnimation2.setAnimationListener(this);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.u
    public final void a(CameraPosition cameraPosition) {
        if (this.f6287d) {
            this.f6289f = cameraPosition.bearing;
            this.f6290g = cameraPosition.tilt;
            b();
        }
    }

    protected final void b() {
        Matrix matrix;
        Matrix matrix2 = this.f6288e;
        if (matrix2 != null && (matrix = this.f6284a) != null) {
            matrix.set(matrix2);
            this.f6284a.postRotate(-this.f6289f, getWidth() / 2.0f, getHeight() / 2.0f);
            float f7 = (this.f6290g / 90.0f) * 0.7f;
            this.f6284a.postScale(1.0f, 1.0f - f7);
            this.f6284a.postTranslate(0.0f, (f7 / 2.0f) * getHeight());
            setImageMatrix(this.f6284a);
        }
        float f8 = this.f6290g;
        float f9 = this.f6289f;
        if (f8 <= 0.5f && (f9 < 0.5f || f9 > 359.5f)) {
            if (getVisibility() == 0) {
                Animation animation = getAnimation();
                Animation animation2 = this.f6286c;
                if (animation != animation2) {
                    this.f6291h = false;
                    startAnimation(animation2);
                    return;
                }
                return;
            }
            return;
        }
        if (getVisibility() == 0 && getAnimation() == this.f6286c) {
            this.f6291h = true;
            clearAnimation();
        } else if (getVisibility() == 4) {
            Animation animation3 = getAnimation();
            Animation animation4 = this.f6285b;
            if (animation3 != animation4) {
                startAnimation(animation4);
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        if (animation == this.f6286c && this.f6287d && !this.f6291h) {
            setVisibility(4);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        if (animation == this.f6285b && this.f6287d) {
            setVisibility(0);
        }
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6288e = new Matrix();
        this.f6284a = new Matrix();
        this.f6288e.setRectToRect(new RectF(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight()), new RectF(0.0f, 0.0f, i7, i8), Matrix.ScaleToFit.CENTER);
        b();
    }
}
