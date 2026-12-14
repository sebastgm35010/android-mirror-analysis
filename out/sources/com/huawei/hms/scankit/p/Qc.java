package com.huawei.hms.scankit.p;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Qc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f44167a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f44168b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f44172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Rect f44173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Rc f44174h;

    public Qc(Rc rc, Rect rect, int i7, float f7, int[] iArr) {
        this.f44169c = 0;
        this.f44170d = 0;
        this.f44174h = rc;
        this.f44173g = rect;
        this.f44171e = i7;
        if (iArr != null && iArr.length >= 2) {
            this.f44169c = iArr[0];
            this.f44170d = iArr[1];
        }
        this.f44172f = f7;
        c();
    }

    private void a() {
        Rc rc = this.f44174h;
        if (rc != null) {
            rc.a();
        }
    }

    private int b() {
        float fA = Yc.a(1.0f);
        int iRed = Color.red(this.f44169c);
        int iBlue = Color.blue(this.f44169c);
        int iGreen = Color.green(this.f44169c);
        return Color.rgb((int) (iRed + ((Color.red(this.f44170d) - iRed) * fA) + 0.5f), (int) (iGreen + ((Color.green(this.f44170d) - iGreen) * fA) + 0.5f), (int) (iBlue + ((Color.blue(this.f44170d) - iBlue) * fA) + 0.5f));
    }

    private void c() {
        Rect rect;
        a();
        this.f44168b = 0L;
        this.f44167a = System.currentTimeMillis();
        Rc rc = this.f44174h;
        if (rc == null || (rect = this.f44173g) == null) {
            return;
        }
        rc.a(rect, this.f44171e);
    }

    public void a(Canvas canvas, Rect rect) {
        if (this.f44174h == null || canvas == null || rect == null) {
            return;
        }
        long jCurrentTimeMillis = this.f44168b + (System.currentTimeMillis() - this.f44167a);
        this.f44168b = jCurrentTimeMillis;
        this.f44174h.a(jCurrentTimeMillis);
        List<Pc> listB = this.f44174h.b();
        if (listB == null || listB.isEmpty()) {
            return;
        }
        a(canvas, rect, listB);
        this.f44167a = System.currentTimeMillis();
    }

    private void a(Canvas canvas, Rect rect, List<Pc> list) {
        for (Pc pc : list) {
            Paint paint = new Paint();
            if (pc.b() == 0) {
                pc.b(b());
            }
            paint.setColor(pc.b());
            boolean z6 = pc.d() > ((float) Math.max(rect.top, rect.bottom)) || pc.d() < ((float) Math.min(rect.top, rect.bottom));
            float fD = 0.0f;
            if (rect.height() != 0 && rect.width() != 0 && !z6) {
                fD = (rect.bottom - pc.d()) / rect.height();
            }
            int iA = (int) (pc.a() * Math.abs(fD));
            if (iA > 0) {
                paint.setAlpha(iA);
                canvas.drawCircle(pc.c(), pc.d(), pc.f() * this.f44172f, paint);
            }
        }
    }
}
