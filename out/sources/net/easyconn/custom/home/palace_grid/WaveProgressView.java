package net.easyconn.custom.home.palace_grid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.custom.home.R;

/* JADX INFO: loaded from: classes8.dex */
public class WaveProgressView extends View {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final long f58525o0 = AnimationUtils.currentAnimationTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f58526b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f58527f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Path f58528g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Paint f58529h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f58530i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f58531j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f58532k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f58533l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f58534m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f58535n0;

    public WaveProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private int getTargetOffsetY() {
        return (int) (this.f58532k0 * (1.0f - (this.f58535n0 * 0.01f)));
    }

    public boolean a() {
        return this.f58530i0;
    }

    public void b() {
        this.f58530i0 = false;
        int targetOffsetY = getTargetOffsetY();
        this.f58533l0 = targetOffsetY;
        this.f58534m0 = targetOffsetY;
    }

    public void c() {
        this.f58530i0 = true;
        invalidate();
    }

    public int getProgress() {
        return this.f58535n0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float fCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - f58525o0;
        this.f58528g0.reset();
        float f7 = 0;
        this.f58528g0.moveTo(-this.f58531j0, f7);
        Path path = this.f58528g0;
        float f8 = this.f58526b;
        path.quadTo((-3.0f) * f8, this.f58527f0, f8 * (-2.0f), f7);
        this.f58528g0.quadTo(this.f58526b * (-1.0f), -this.f58527f0, 0.0f, f7);
        Path path2 = this.f58528g0;
        float f9 = this.f58526b;
        path2.quadTo(f9, this.f58527f0, 2.0f * f9, f7);
        Path path3 = this.f58528g0;
        float f10 = this.f58526b;
        path3.quadTo(3.0f * f10, -this.f58527f0, f10 * 4.0f, f7);
        this.f58528g0.lineTo(this.f58531j0, -this.f58532k0);
        this.f58528g0.lineTo(-this.f58531j0, -this.f58532k0);
        this.f58528g0.close();
        float f11 = fCurrentAnimationTimeMillis % 1500.0f;
        int i7 = this.f58533l0;
        if (i7 > this.f58534m0) {
            this.f58533l0 = i7 - 1;
        }
        this.f58528g0.offset((this.f58531j0 * f11) / 1500.0f, this.f58533l0);
        canvas.drawPath(this.f58528g0, this.f58529h0);
        if (this.f58530i0) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f58531j0 = i7;
        this.f58532k0 = i8;
        int targetOffsetY = getTargetOffsetY();
        this.f58533l0 = targetOffsetY;
        this.f58534m0 = targetOffsetY;
        this.f58526b = this.f58531j0 / 4.0f;
    }

    public void setProgress(int i7) {
        if (this.f58535n0 == i7) {
            return;
        }
        Log.d("WaveView", "setProgress=" + i7);
        this.f58535n0 = i7;
        this.f58534m0 = getTargetOffsetY();
    }

    public WaveProgressView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, -1);
    }

    public WaveProgressView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f58527f0 = 15;
        this.f58528g0 = new Path();
        Paint paint = new Paint(1);
        this.f58529h0 = paint;
        this.f58530i0 = false;
        this.f58531j0 = 0;
        this.f58532k0 = 0;
        this.f58533l0 = 0;
        this.f58534m0 = 0;
        this.f58535n0 = 0;
        paint.setColor(getResources().getColor(R.color.ripple_disable));
        paint.setStyle(Paint.Style.FILL);
        if (getBackground() == null) {
            setBackgroundColor(0);
        }
    }
}
