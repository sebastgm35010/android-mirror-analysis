package t4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import net.easyconn.carman.speech.view.animation.ListeningAnimation;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected RectF f60221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f60223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ListeningAnimation f60224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f60225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f60226f;

    public a(RectF rectF, int i7, float f7, ListeningAnimation listeningAnimation) {
        this.f60221a = rectF;
        this.f60222b = i7;
        this.f60223c = f7;
        this.f60224d = listeningAnimation;
        this.f60226f = (rectF.right - rectF.left) / 2.0f;
        b();
    }

    private void b() {
        this.f60225e = this.f60224d.a() * this.f60223c;
    }

    public void a(Canvas canvas, Paint paint) {
        b();
        paint.setColor(this.f60222b);
        RectF rectF = this.f60221a;
        float f7 = rectF.left;
        float f8 = rectF.top;
        float f9 = this.f60225e;
        float f10 = rectF.right;
        float f11 = rectF.bottom + f9;
        float f12 = this.f60226f;
        canvas.drawRoundRect(f7, f8 - f9, f10, f11, f12, f12, paint);
    }
}
