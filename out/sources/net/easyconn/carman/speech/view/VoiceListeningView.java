package net.easyconn.carman.speech.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.speech.view.animation.ListeningAnimation;
import t4.a;

/* JADX INFO: loaded from: classes8.dex */
public class VoiceListeningView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f57291b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f57292f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f57293g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f57294h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Paint f57295i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f57296j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f57297k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private ListeningAnimation f57298l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final int[] f57299m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final float[] f57300n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private List f57301o0;

    public VoiceListeningView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Canvas canvas) {
        Iterator it = this.f57301o0.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(canvas, this.f57295i0);
        }
    }

    private void b() {
        for (int i7 = 0; i7 < 4; i7++) {
            RectF rectF = new RectF();
            float f7 = this.f57292f0;
            float f8 = this.f57291b;
            float f9 = (int) (i7 * (f7 + f8));
            rectF.left = f9;
            rectF.right = (int) (f9 + f8);
            float f10 = (int) this.f57293g0;
            rectF.top = f10;
            rectF.bottom = (int) (f10 + f8);
            this.f57301o0.add(new a(rectF, this.f57299m0[i7], this.f57300n0[i7], this.f57298l0));
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        a(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        if (this.f57295i0 == null) {
            super.onMeasure(i7, i8);
            return;
        }
        float f7 = this.f57291b;
        int i9 = (int) ((4.0f * f7) + (this.f57292f0 * 3.0f));
        int i10 = (int) ((this.f57293g0 * 2.0f) + f7);
        this.f57296j0 = i10;
        setMeasuredDimension(i9, i10);
    }

    public void setVolume(int i7) {
        float f7 = this.f57293g0;
        float f8 = ((i7 * 1.0f) * f7) / 2000.0f;
        if (f8 <= f7) {
            f7 = f8;
        }
        this.f57298l0.b(f7);
        postInvalidate();
    }

    public VoiceListeningView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57299m0 = new int[]{Color.argb(255, 0, 177, 241), Color.argb(255, 255, 175, 40), Color.argb(255, 60, 191, 181), Color.argb(255, 251, 70, 84)};
        this.f57300n0 = new float[]{0.51f, 1.0f, 0.8f, 0.29f};
        this.f57301o0 = new ArrayList();
        this.f57293g0 = TypedValue.applyDimension(1, 18.0f, getResources().getDisplayMetrics());
        this.f57294h0 = TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        this.f57297k0 = 1;
        Paint paint = new Paint(1);
        this.f57295i0 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f57291b = TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics());
        this.f57292f0 = TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics());
        this.f57298l0 = new ListeningAnimation(this.f57293g0 / 20.0f, 0.0f, this.f57294h0 / this.f57297k0, 0.0f);
        b();
    }
}
