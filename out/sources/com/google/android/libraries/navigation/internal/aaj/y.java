package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.libraries.navigation.internal.aaf.as;
import com.google.android.libraries.navigation.internal.aaf.gb;
import com.google.android.libraries.navigation.internal.aaf.gc;
import com.google.android.libraries.navigation.internal.aaf.hp;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements gb, ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    List f7228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final List f7229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final gc f7230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final s f7231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final w f7232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final List f7233f;

    public y(@NonNull gc gcVar, @NonNull s sVar) {
        w wVar = w.f7214a;
        this.f7230c = gcVar;
        this.f7231d = sVar;
        sVar.j(this);
        this.f7228a = new ArrayList();
        this.f7233f = new ArrayList();
        this.f7229b = new ArrayList();
        com.google.android.libraries.navigation.internal.aad.s.k(wVar, "polyUtils");
        this.f7232e = wVar;
    }

    private final void g(Canvas canvas, Path path, PatternItem[] patternItemArr, int i7, hp hpVar) {
        w wVar = this.f7232e;
        if (patternItemArr == null) {
            wVar.c(canvas, path, hpVar.b(), hpVar.a(), i7);
        } else {
            wVar.b(canvas, path, patternItemArr, hpVar.b(), i7, hpVar.a());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaj.ab
    public final float a() {
        return this.f7230c.E();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gb
    public final void b(int i7) {
        this.f7231d.m();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gb
    public final void c() {
        this.f7231d.n(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aaj.ab
    public final void d(Canvas canvas, aa aaVar) {
        hp hpVarJ = this.f7230c.J();
        if (hpVarJ.e()) {
            Path path = new Path();
            this.f7228a = new ArrayList();
            this.f7230c.L(this.f7233f, this.f7229b);
            this.f7232e.a(this.f7233f, aaVar, this.f7228a, path);
            if (this.f7229b.isEmpty()) {
                gc gcVar = this.f7230c;
                g(canvas, path, gcVar.O(), gcVar.F(), hpVarJ);
            } else {
                List listK = this.f7230c.K();
                int i7 = 0;
                while (i7 < listK.size()) {
                    hp hpVar = (hp) listK.get(i7);
                    if (hpVar.e()) {
                        Path path2 = new Path();
                        this.f7232e.a(this.f7233f.subList(i7 == 0 ? 0 : ((Integer) this.f7229b.get(i7 - 1)).intValue(), (i7 == listK.size() + (-1) ? this.f7233f.size() - 1 : ((Integer) this.f7229b.get(i7)).intValue()) + 1), aaVar, new ArrayList(), path2);
                        gc gcVar2 = this.f7230c;
                        g(canvas, path2, gcVar2.O(), gcVar2.F(), hpVar);
                    }
                    i7++;
                }
            }
            f(canvas, true);
            f(canvas, false);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaj.ab
    public final boolean e(float f7, float f8) {
        if (!this.f7230c.N() || !this.f7232e.f(f7, f8, this.f7228a)) {
            return false;
        }
        this.f7230c.M();
        return true;
    }

    @VisibleForTesting
    final void f(@NonNull Canvas canvas, boolean z6) {
        com.google.android.libraries.navigation.internal.aah.c cVarE;
        com.google.android.libraries.navigation.internal.aah.c cVarE2;
        if (this.f7228a.isEmpty()) {
            return;
        }
        for (com.google.android.libraries.navigation.internal.aah.d dVar : this.f7228a) {
            as asVarI = z6 ? this.f7230c.I() : this.f7230c.H();
            gc gcVar = this.f7230c;
            int iA = asVarI.a();
            float fA = gcVar.J().a();
            boolean z7 = false;
            if (iA == 3) {
                Bitmap bitmap = asVarI.f6259b;
                float fFloatValue = asVarI.c().floatValue();
                Paint paint = (Paint) w.f7217d.get();
                com.google.android.libraries.navigation.internal.aad.s.k(canvas, "canvas");
                com.google.android.libraries.navigation.internal.aad.s.k(bitmap, "bitmap");
                com.google.android.libraries.navigation.internal.aad.s.a(fFloatValue > 0.0f, "bitmapRefWidthPx=" + fFloatValue);
                com.google.android.libraries.navigation.internal.aad.s.k(dVar, "line");
                com.google.android.libraries.navigation.internal.aad.s.k(paint, "paint");
                if (fA > 0.0f && !dVar.i() && dVar.d() != 0 && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                    if (z6) {
                        cVarE = dVar.f(0);
                        z7 = true;
                    } else {
                        cVarE = dVar.e();
                    }
                    int i7 = cVarE.f7098a;
                    int i8 = cVarE.f7099b;
                    float f7 = fA / fFloatValue;
                    float degrees = ((float) Math.toDegrees(z7 ? dVar.a() : dVar.b())) + (z7 ? -90.0f : 90.0f);
                    paint.reset();
                    paint.setAntiAlias(true);
                    float f8 = i7;
                    float f9 = i8;
                    canvas.rotate(degrees, f8, f9);
                    canvas.scale(f7, f7, f8, f9);
                    canvas.drawBitmap(bitmap, ((long) i7) - Math.round(((double) bitmap.getWidth()) * 0.5d), ((long) i8) - Math.round(((double) bitmap.getHeight()) * 0.5d), paint);
                    float f10 = 1.0f / f7;
                    canvas.scale(f10, f10, f8, f9);
                    canvas.rotate(-degrees, f8, f9);
                }
            } else {
                int iB = this.f7229b.isEmpty() ? this.f7230c.J().b() : ((hp) this.f7230c.K().get(z6 ? 0 : this.f7230c.K().size() - 1)).b();
                Paint paint2 = (Paint) w.f7216c.get();
                com.google.android.libraries.navigation.internal.aad.s.k(canvas, "canvas");
                com.google.android.libraries.navigation.internal.aad.s.k(dVar, "line");
                com.google.android.libraries.navigation.internal.aad.s.k(paint2, "paint");
                com.google.android.libraries.navigation.internal.aad.s.a(iA != 3, com.google.android.libraries.navigation.internal.b.b.b(iA, "Not a standard cap type: "));
                if (iA != 0 && fA > 0.0f && !dVar.i() && dVar.d() != 0 && Color.alpha(iB) != 0) {
                    if (z6) {
                        cVarE2 = dVar.f(0);
                        z7 = true;
                    } else {
                        cVarE2 = dVar.e();
                    }
                    int i9 = cVarE2.f7098a;
                    int i10 = cVarE2.f7099b;
                    float fA2 = z7 ? dVar.a() : dVar.b();
                    paint2.reset();
                    paint2.setAntiAlias(true);
                    paint2.setPathEffect(null);
                    paint2.setColor(iB);
                    float f11 = 0.5f * fA;
                    if (iA == 1) {
                        float f12 = i10;
                        float f13 = i9;
                        if (z7) {
                            fA2 += 3.1415927f;
                        }
                        paint2.setStyle(Paint.Style.STROKE);
                        paint2.setStrokeWidth(fA);
                        double d7 = fA2;
                        canvas.drawLine(f13, f12, f13 + (((float) Math.cos(d7)) * f11), f12 + (f11 * ((float) Math.sin(d7))), paint2);
                    } else if (iA == 2) {
                        float f14 = i10;
                        float f15 = i9;
                        float f16 = fA2 + (z7 ? 1.5707964f : -1.5707964f);
                        paint2.setStyle(Paint.Style.FILL);
                        canvas.drawArc(new RectF(f15 - f11, f14 - f11, f15 + f11, f14 + f11), (float) Math.toDegrees(f16), 180.0f, true, paint2);
                    }
                }
            }
        }
    }
}
