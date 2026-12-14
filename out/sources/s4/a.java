package s4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import net.easyconn.carman.speech.view.animation.BroadcastAnimation;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected RectF f60155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f60156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f60157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BroadcastAnimation f60158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f60159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f60160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f60161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f60162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f60163i = -1;

    public a(RectF rectF, int i7, float f7, BroadcastAnimation broadcastAnimation) {
        this.f60155a = rectF;
        this.f60156b = i7;
        this.f60157c = f7;
        this.f60158d = broadcastAnimation;
        this.f60162h = (rectF.right - rectF.left) / 2.0f;
        this.f60159e = broadcastAnimation.a() - broadcastAnimation.b();
        this.f60160f = (rectF.right + rectF.left) / 2.0f;
        this.f60161g = (rectF.bottom + rectF.top) / 2.0f;
        c();
    }

    private void c() {
        float f7 = this.f60157c;
        if (f7 >= this.f60159e) {
            this.f60163i = 1;
        } else if (f7 <= 0.0f) {
            this.f60163i = -1;
        }
    }

    public void a(Canvas canvas, Paint paint) {
        paint.setColor(this.f60156b);
        canvas.drawCircle(this.f60160f, this.f60161g, this.f60162h - this.f60157c, paint);
    }

    public void b() {
        float fC = this.f60158d.c();
        int i7 = this.f60163i;
        if (i7 != -1) {
            if (i7 != 1) {
                return;
            }
            float f7 = this.f60157c;
            if (f7 - fC >= 0.0f) {
                this.f60157c = f7 - fC;
                return;
            } else {
                this.f60163i = -1;
                this.f60157c = 0.0f;
                return;
            }
        }
        float f8 = this.f60157c;
        float f9 = f8 + fC;
        float f10 = this.f60159e;
        if (f9 <= f10) {
            this.f60157c = f8 + fC;
        } else {
            this.f60157c = f10;
            this.f60163i = 1;
        }
    }
}
