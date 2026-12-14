package com.google.android.libraries.navigation.internal.bu;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import androidx.annotation.ColorInt;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.aco.ah;
import com.google.android.libraries.navigation.internal.aco.aj;
import com.google.android.libraries.navigation.internal.aco.gl;
import com.google.android.libraries.navigation.internal.ya.aq;

/* JADX INFO: loaded from: classes4.dex */
public class v extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21278b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bu.v");
    private final ah A;
    private final boolean B;
    private final int C;
    private final Resources D;
    private final String E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f21279a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f21280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f21281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f21282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f21283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @ColorInt
    private final int f21284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ColorInt
    private final int f21285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f21286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f21287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f21288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f21289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f21290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f21291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f21292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f21293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f21294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f21295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f21296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Paint.FontMetrics f21297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final RectF f21298u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f21299v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21300w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f21301x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f21302y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bq.d f21303z;

    public v(gl glVar, boolean z6, boolean z7, Resources resources, com.google.android.libraries.navigation.internal.bq.d dVar, int i7) {
        int color = resources.getColor(com.google.android.libraries.navigation.internal.ca.b.f21492c);
        Paint paint = new Paint();
        this.f21286i = paint;
        Paint paint2 = new Paint();
        this.f21287j = paint2;
        this.f21288k = new Path();
        this.f21297t = new Paint.FontMetrics();
        this.f21298u = new RectF();
        this.f21302y = true;
        boolean z8 = false;
        this.C = 0;
        this.f21303z = dVar;
        this.D = resources;
        this.B = false;
        this.f21290m = z6;
        this.f21291n = z7;
        this.A = null;
        aj ajVar = glVar.f13981d;
        this.E = com.google.android.libraries.navigation.internal.cq.d.b((ajVar == null ? aj.f13356a : ajVar).f13359c, aq.b(null));
        float dimension = resources.getDimension(com.google.android.libraries.navigation.internal.ca.c.f21500f);
        this.f21296s = dimension;
        float f7 = dimension / 2.0f;
        float dimension2 = resources.getDimension(com.google.android.libraries.navigation.internal.ca.c.f21497c);
        float dimension3 = resources.getDimension(com.google.android.libraries.navigation.internal.ca.c.f21499e);
        this.f21282e = resources.getDimension(com.google.android.libraries.navigation.internal.ca.c.f21498d) + dimension2;
        this.f21294q = resources.getDimension(com.google.android.libraries.navigation.internal.ca.c.f21495a) + dimension3;
        this.f21280c = dimension2 - f7;
        this.f21281d = dimension3 - f7;
        this.f21295r = resources.getDimension(com.google.android.libraries.navigation.internal.ca.c.f21496b);
        boolean z9 = resources.getBoolean(com.google.android.libraries.navigation.internal.ca.a.f21489a);
        this.f21289l = z9;
        int color2 = resources.getColor(com.google.android.libraries.navigation.internal.ca.b.f21493d);
        aj ajVar2 = glVar.f13981d;
        if (((ajVar2 == null ? aj.f13356a : ajVar2).f13358b & 8) != 0) {
            if (com.google.android.libraries.navigation.internal.hp.c.b((ajVar2 == null ? aj.f13356a : ajVar2).f13362f)) {
                aj ajVar3 = glVar.f13981d;
                color2 = Color.parseColor((ajVar3 == null ? aj.f13356a : ajVar3).f13362f);
            }
        }
        this.f21284g = color2;
        int color3 = resources.getColor(com.google.android.libraries.navigation.internal.ca.b.f21494e);
        this.f21285h = color3;
        boolean zC = com.google.android.libraries.navigation.internal.hp.s.c(resources);
        this.f21283f = zC;
        this.f21292o = !(zC || z6) || (zC && !z7);
        if ((!zC && !z7) || (zC && !z6)) {
            z8 = true;
        }
        this.f21293p = z8;
        int color4 = resources.getColor(com.google.android.libraries.navigation.internal.w.a.f38132b);
        aj ajVar4 = glVar.f13981d;
        if (((ajVar4 == null ? aj.f13356a : ajVar4).f13358b & 4) != 0) {
            if (com.google.android.libraries.navigation.internal.hp.c.b((ajVar4 == null ? aj.f13356a : ajVar4).f13361e)) {
                aj ajVar5 = glVar.f13981d;
                color = Color.parseColor((ajVar5 == null ? aj.f13356a : ajVar5).f13361e);
                int iAlpha = Color.alpha(color);
                if (iAlpha != 255) {
                    color = ColorUtils.setAlphaComponent(ColorUtils.blendARGB(-1, color, iAlpha / 255.0f), 255);
                }
            }
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        double dCalculateContrast = ColorUtils.calculateContrast(color4, color);
        if (!z9 ? (color & ViewCompat.MEASURED_SIZE_MASK) == 16777215 : dCalculateContrast < 3.0d) {
            paint2.setColor(color);
        } else {
            int iCompositeColors = ColorUtils.compositeColors(color3, color);
            paint2.setColor(ColorUtils.calculateContrast(color4, iCompositeColors) > dCalculateContrast ? iCompositeColors : color3);
        }
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dimension);
        paint2.setStrokeJoin(Paint.Join.ROUND);
    }

    private final int a() {
        float f7 = 0.0f;
        float f8 = (this.f21290m ? this.f21282e : this.f21294q) + 0.0f;
        if (!c()) {
            f7 = this.f21291n ? this.f21282e : this.f21294q - this.f21295r;
        }
        return (int) (f8 + f7);
    }

    private final void b(float f7, float f8, float f9, float f10, float f11) {
        this.f21298u.set(f7 - f9, f8 - f9, f7 + f9, f8 + f9);
        this.f21288k.arcTo(this.f21298u, f10, f11);
    }

    private final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i7, int i8, float f7, int i9, int i10, int i11, Paint paint) {
        float f8;
        float f9;
        if (this.f21302y) {
            paint.getFontMetrics(this.f21297t);
            if (this.f21283f) {
                if (c()) {
                    f8 = 0.0f;
                } else if (this.f21292o) {
                    f8 = this.f21294q - this.f21295r;
                } else {
                    f8 = this.f21282e;
                }
            } else if (this.f21292o) {
                f8 = this.f21294q;
            } else {
                f8 = this.f21282e;
            }
            float f10 = i10;
            Paint.FontMetrics fontMetrics = this.f21297t;
            float f11 = fontMetrics.ascent + f10;
            float f12 = fontMetrics.descent + f10;
            float f13 = this.f21296s;
            float f14 = f13 / 2.0f;
            float f15 = f7 + f8 + f14;
            float f16 = f12 - f14;
            float f17 = f14 + f11;
            float f18 = f16 - f17;
            if (this.f21283f) {
                float f19 = f13 * 1.5f;
                float f20 = this.f21299v + f15;
                if (!c() || this.f21291n) {
                    f9 = f15;
                } else {
                    f9 = f15 - ((-this.f21294q) + this.f21295r);
                }
                float f21 = this.f21294q;
                float f22 = this.f21281d;
                double dAtan = ((float) Math.atan(f18 / (f21 - f22))) / 2.0f;
                double d7 = f22;
                double dTan = d7 / Math.tan(dAtan);
                double dTan2 = d7 * Math.tan(dAtan);
                float degrees = (float) Math.toDegrees(dAtan);
                this.f21288k.reset();
                float f23 = (f20 + 0.0f) - f19;
                float f24 = (float) dTan2;
                float f25 = (float) dTan;
                if (this.f21293p) {
                    float f26 = degrees + degrees;
                    float f27 = this.f21281d;
                    b((f23 + f27) - f24, f17 + f27, f27, 270.0f, f26);
                    float f28 = (f23 + this.f21294q) - f25;
                    float f29 = this.f21281d;
                    b(f28, f16 - f29, f29, f26 + 270.0f, 180.0f - f26);
                } else {
                    float f30 = this.f21282e + f23;
                    float f31 = this.f21280c;
                    b(f30 - f31, f17 + f31, f31, 270.0f, 90.0f);
                    float f32 = f23 + this.f21282e;
                    float f33 = this.f21280c;
                    b(f32 - f33, f16 - f33, f33, 0.0f, 90.0f);
                }
                if (this.f21292o) {
                    float f34 = degrees + degrees;
                    float f35 = this.f21281d;
                    b((f9 - f35) + f24, f16 - f35, f35, 90.0f, f34);
                    float f36 = (f9 - this.f21294q) + f25;
                    float f37 = this.f21281d;
                    b(f36, f17 + f37, f37, f34 + 90.0f, 180.0f - f34);
                } else {
                    float f38 = f9 - this.f21282e;
                    float f39 = this.f21280c;
                    b(f38 + f39, f16 - f39, f39, 90.0f, 90.0f);
                    float f40 = f9 - this.f21282e;
                    float f41 = this.f21280c;
                    b(f40 + f41, f17 + f41, f41, 180.0f, 90.0f);
                }
                this.f21288k.close();
                canvas.drawPath(this.f21288k, this.f21286i);
                canvas.drawPath(this.f21288k, this.f21287j);
            } else {
                float f42 = ((this.f21299v + f15) + 0.0f) - (f13 * 1.5f);
                if (c() && !this.f21291n) {
                    f42 += (-this.f21294q) + this.f21295r;
                }
                float f43 = f42;
                float f44 = this.f21294q;
                float f45 = this.f21281d;
                double dAtan2 = ((float) Math.atan(f18 / (f44 - f45))) / 2.0f;
                double d8 = f45;
                double dTan3 = d8 / Math.tan(dAtan2);
                double dTan4 = d8 * Math.tan(dAtan2);
                float degrees2 = (float) Math.toDegrees(dAtan2);
                this.f21288k.reset();
                float f46 = (float) dTan4;
                float f47 = (float) dTan3;
                if (this.f21292o) {
                    float f48 = degrees2 + degrees2;
                    float f49 = (f15 - this.f21294q) + f47;
                    float f50 = this.f21281d;
                    b(f49, f16 - f50, f50, 90.0f, 180.0f - f48);
                    float f51 = this.f21281d;
                    b((f15 - f51) + f46, f17 + f51, f51, 270.0f - f48, f48);
                } else {
                    float f52 = f15 - this.f21282e;
                    float f53 = this.f21280c;
                    b(f52 + f53, f16 - f53, f53, 90.0f, 90.0f);
                    float f54 = f15 - this.f21282e;
                    float f55 = this.f21280c;
                    b(f54 + f55, f17 + f55, f55, 180.0f, 90.0f);
                }
                if (this.f21293p) {
                    float f56 = degrees2 + degrees2;
                    float f57 = (this.f21294q + f43) - f47;
                    float f58 = this.f21281d;
                    b(f57, f17 + f58, f58, 270.0f, 180.0f - f56);
                    float f59 = this.f21281d;
                    b((f43 + f59) - f46, f16 - f59, f59, 90.0f - f56, f56);
                } else {
                    float f60 = this.f21282e + f43;
                    float f61 = this.f21280c;
                    b(f60 - f61, f17 + f61, f61, 270.0f, 90.0f);
                    float f62 = f43 + this.f21282e;
                    float f63 = this.f21280c;
                    b(f62 - f63, f16 - f63, f63, 0.0f, 90.0f);
                }
                this.f21288k.close();
                canvas.drawPath(this.f21288k, this.f21286i);
                canvas.drawPath(this.f21288k, this.f21287j);
            }
            int color = paint.getColor();
            paint.setColor(this.f21284g);
            float f64 = f15 + 0.0f;
            CharSequence charSequence2 = this.f21301x;
            if (charSequence2 != null) {
                canvas.drawText(charSequence2, 0, charSequence2.length(), f64, f10, paint);
            } else {
                canvas.drawText(charSequence, i7, i8, f64, f10, paint);
            }
            paint.setColor(color);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final CharSequence getContentDescription() {
        return this.E;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i7, int i8, Paint.FontMetricsInt fontMetricsInt) {
        if (!this.f21302y) {
            return 0;
        }
        int iA = a();
        paint.measureText("…", 0, 1);
        int iMeasureText = (int) paint.measureText(charSequence, i7, i8);
        this.f21299v = iMeasureText;
        this.f21301x = null;
        this.f21300w = 0;
        return iMeasureText + iA;
    }
}
