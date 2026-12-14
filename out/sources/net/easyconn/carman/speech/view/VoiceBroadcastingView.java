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
import net.easyconn.carman.speech.view.animation.BroadcastAnimation;
import s4.a;

/* JADX INFO: loaded from: classes8.dex */
public class VoiceBroadcastingView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f57284b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int[] f57285f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f57286g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final float f57287h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f57288i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private BroadcastAnimation f57289j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private List f57290k0;

    public VoiceBroadcastingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Canvas canvas) {
        Iterator it = this.f57290k0.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(canvas, this.f57284b);
        }
    }

    private void b() {
        Iterator it = this.f57290k0.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b();
        }
    }

    private void c() {
        for (int i7 = 0; i7 < 4; i7++) {
            RectF rectF = new RectF();
            float f7 = i7;
            float f8 = this.f57288i0;
            float f9 = this.f57286g0;
            float f10 = (int) ((f8 + f9) * f7);
            rectF.left = f10;
            rectF.right = (int) (f10 + f9);
            rectF.top = 0.0f;
            rectF.bottom = (int) (0.0f + f9);
            this.f57290k0.add(new a(rectF, this.f57285f0[i7], ((f9 - this.f57287h0) * f7) / 6.0f, this.f57289j0));
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b();
        a(canvas);
        postInvalidateDelayed(45L);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        if (this.f57284b == null) {
            super.onMeasure(i7, i8);
        } else {
            float f7 = this.f57286g0;
            setMeasuredDimension((int) ((4.0f * f7) + (this.f57288i0 * 3.0f)), (int) f7);
        }
    }

    public VoiceBroadcastingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57285f0 = new int[]{Color.argb(255, 0, 177, 241), Color.argb(255, 255, 175, 40), Color.argb(255, 60, 191, 181), Color.argb(255, 251, 70, 84)};
        this.f57290k0 = new ArrayList();
        float fApplyDimension = TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        this.f57287h0 = fApplyDimension;
        Paint paint = new Paint(1);
        this.f57284b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f57286g0 = TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics());
        this.f57288i0 = TypedValue.applyDimension(1, 6.0f, getResources().getDisplayMetrics());
        float f7 = this.f57286g0;
        this.f57289j0 = new BroadcastAnimation((f7 - fApplyDimension) / 20.0f, f7 / 2.0f, fApplyDimension / 2.0f);
        c();
    }
}
