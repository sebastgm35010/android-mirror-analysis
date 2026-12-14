package j1;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class a extends b {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float[] f48411l0 = {1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: j1.a$a, reason: collision with other inner class name */
    class C0225a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f48412b;

        C0225a(int i7) {
            this.f48412b = i7;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.f48411l0[this.f48412b] = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.h();
        }
    }

    @Override // j1.b
    public void b(Canvas canvas, Paint paint) {
        float fMin = (Math.min(e(), d()) - 12.0f) / 6.0f;
        float f7 = 2.0f * fMin;
        float fE = (e() / 2) - (f7 + 6.0f);
        float fD = d() / 2;
        for (int i7 = 0; i7 < 3; i7++) {
            canvas.save();
            float f8 = i7;
            canvas.translate((f7 * f8) + fE + (f8 * 6.0f), fD);
            float f9 = this.f48411l0[i7];
            canvas.scale(f9, f9);
            canvas.drawCircle(0.0f, 0.0f, fMin, paint);
            canvas.restore();
        }
    }

    @Override // j1.b
    public ArrayList g() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {120, PsExtractor.VIDEO_STREAM_MASK, 360};
        for (int i7 = 0; i7 < 3; i7++) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.3f, 1.0f);
            valueAnimatorOfFloat.setDuration(750L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setStartDelay(iArr[i7]);
            a(valueAnimatorOfFloat, new C0225a(i7));
            arrayList.add(valueAnimatorOfFloat);
        }
        return arrayList;
    }
}
