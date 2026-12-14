package com.google.android.libraries.navigation.internal.pm;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.geo.mapcore.renderer.el;
import com.google.android.libraries.geo.mapcore.renderer.em;
import com.google.android.libraries.geo.mapcore.renderer.eo;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.bv;
import com.google.android.libraries.navigation.internal.ps.m;
import com.google.android.libraries.navigation.internal.ps.o;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f32108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f32110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f32111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final em f32112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f32113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f32114g;

    public b(em emVar, float f7, Paint paint, Paint paint2, boolean z6) {
        this.f32112e = emVar;
        this.f32108a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.f32110c = paint2;
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.f32111d = new Path();
        this.f32109b = f7;
        this.f32113f = f7 < 1.001f ? 1.03f : 1.0f;
        this.f32114g = z6;
    }

    private final float g(ai aiVar) {
        if (!aiVar.p()) {
            return 0.0f;
        }
        m mVar = (m) aiVar.f32391s;
        if (Color.alpha(mVar.f32732b.f32541b) != 0) {
            return mVar.f32732b.f32543d * this.f32109b;
        }
        return 0.0f;
    }

    final eo a(int i7) {
        return this.f32112e.g(i7);
    }

    public final eo b(String str, ai aiVar, float f7) {
        int i7;
        int i8;
        float f8;
        float f9;
        int i9;
        int i10;
        int i11;
        int i12;
        int iD = com.google.android.libraries.navigation.internal.ph.b.d(aiVar);
        int iC = com.google.android.libraries.navigation.internal.ph.b.c(aiVar);
        float fA = com.google.android.libraries.navigation.internal.ph.b.a(aiVar);
        float fG = g(aiVar);
        if (aiVar.p()) {
            m mVar = (m) aiVar.f32391s;
            i7 = mVar.f32731a;
            i8 = mVar.f32732b.f32541b;
            float f10 = mVar.f32737g;
            float f11 = this.f32109b;
            f9 = f10 * f11;
            f8 = mVar.f32738h * f11;
            if (Color.alpha(i8) != 0) {
                i7 |= ViewCompat.MEASURED_STATE_MASK;
            }
        } else {
            i7 = 0;
            i8 = 0;
            f8 = 0.0f;
            f9 = 0.0f;
        }
        int iHashCode = Arrays.hashCode(new Object[]{str, Float.valueOf(f7), aiVar.f32390r, aiVar.f32391s});
        eo eoVarA = a(iHashCode);
        if (eoVarA != null) {
            return eoVarA;
        }
        if (iC == 0) {
            if (i7 != 0) {
                iC = 0;
            } else {
                iC = 0;
                i7 = 0;
                fA = 0.0f;
            }
        }
        float f12 = this.f32109b;
        float[] fArrF = f(str, aiVar, f7);
        int i13 = i7;
        int iCeil = (int) Math.ceil(fArrF[0]);
        int iCeil2 = (int) Math.ceil(fArrF[1]);
        if (iCeil <= 0 || iCeil2 <= 0) {
            return null;
        }
        el elVarJ = this.f32112e.j(iHashCode, iCeil, iCeil2);
        int i14 = elVarJ.f4981a;
        if (elVarJ.f4982b) {
            i9 = iCeil + 2;
            i10 = iCeil2 + 2;
            i11 = 1;
            i12 = 0;
        } else {
            i9 = iCeil;
            i10 = iCeil2;
            i11 = 0;
            i12 = 1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i9, i10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        c(aiVar.f32390r);
        this.f32108a.setTextSize(f7);
        d(aiVar.f32390r);
        if (i13 != 0) {
            int i15 = iCeil + i11;
            int i16 = iCeil2 + i11;
            float f13 = i11;
            if (i8 != 0) {
                this.f32108a.setColor(i8);
                canvas.drawRect(f13, f13, i15, i16, this.f32108a);
            }
            this.f32108a.setColor(i13);
            float f14 = f13 + fG;
            canvas.drawRect(f14, f14, i15 - fG, i16 - fG, this.f32108a);
        }
        float f15 = fA * f12;
        Paint paint = this.f32108a;
        Paint paint2 = this.f32110c;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        paint2.setColor(iC);
        this.f32110c.setStrokeWidth(f15);
        this.f32108a.setColor(iD);
        boolean z6 = iC != 0 && f15 > 0.0f;
        float f16 = f15 / 2.0f;
        this.f32108a.getTextPath(str, 0, str.length(), ((int) Math.ceil(f16 + fG + f9)) + i11, ((int) Math.ceil(Math.max(-fontMetrics.top, (-fontMetrics.ascent) + f8) + f16 + fG)) + i11, this.f32111d);
        if (z6) {
            canvas.drawPath(this.f32111d, this.f32110c);
        }
        if (iD != 0) {
            canvas.drawPath(this.f32111d, this.f32108a);
        }
        return this.f32112e.f(bitmapCreateBitmap, iHashCode, i14, i12, i11, 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void c(bv bvVar) {
        ?? r6;
        Typeface typefaceDefaultFromStyle = null;
        if (bvVar != null) {
            boolean zK = bv.k(bvVar.d());
            r6 = zK;
            if (bv.l(bvVar.d())) {
                r6 = (zK ? 1 : 0) | 2;
            }
            if (bv.m(bvVar.d())) {
                typefaceDefaultFromStyle = Typeface.create(true != this.f32114g ? "sans-serif-light" : "google-sans-light", r6 == true ? 1 : 0);
            } else if (bv.n(bvVar.d())) {
                try {
                    typefaceDefaultFromStyle = Typeface.create(this.f32114g ? "google-sans-medium" : "sans-serif-medium", r6 == true ? 1 : 0);
                } catch (Exception unused) {
                }
            }
        } else {
            r6 = 0;
        }
        if (typefaceDefaultFromStyle == null && this.f32114g) {
            typefaceDefaultFromStyle = Typeface.create("google-sans", (int) r6);
        }
        if (typefaceDefaultFromStyle == null) {
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(r6);
        }
        this.f32108a.setTypeface(typefaceDefaultFromStyle);
    }

    public final void d(bv bvVar) {
        if (bvVar != null) {
            this.f32108a.setLetterSpacing(((o) bvVar).f32761f);
        }
    }

    public final float[] e(String str, ai aiVar, float f7) {
        int length = str.length();
        int i7 = length + 1;
        float[] fArr = new float[i7];
        c(aiVar.f32390r);
        this.f32108a.setTextSize(f7);
        d(aiVar.f32390r);
        this.f32108a.getTextWidths(str, fArr);
        float fCeil = (int) Math.ceil((com.google.android.libraries.navigation.internal.ph.b.a(aiVar) * this.f32109b) / 2.0f);
        float f8 = fCeil;
        int i8 = 0;
        while (i8 < i7) {
            float f9 = fArr[i8] + f8;
            fArr[i8] = f8;
            i8++;
            f8 = f9;
        }
        fArr[0] = fArr[0] - fCeil;
        float f10 = fArr[length] + fCeil;
        fArr[length] = f10;
        fArr[length] = f10 * this.f32113f;
        return fArr;
    }

    public final float[] f(String str, ai aiVar, float f7) {
        float f8;
        float f9;
        float f10;
        bv bvVar = aiVar.f32390r;
        c(bvVar);
        this.f32108a.setTextSize(f7);
        d(bvVar);
        float fMeasureText = this.f32108a.measureText(str);
        float fA = com.google.android.libraries.navigation.internal.ph.b.a(aiVar);
        float f11 = aiVar.q() ? ((o) aiVar.f32390r).f32760e : 1.0f;
        float fG = g(aiVar);
        float f12 = 0.0f;
        if (aiVar.p()) {
            m mVar = (m) aiVar.f32391s;
            float f13 = mVar.f32737g;
            float f14 = this.f32109b;
            f9 = f13 * f14;
            f8 = mVar.f32738h * f14;
        } else {
            f8 = 0.0f;
            f9 = 0.0f;
        }
        Paint.FontMetrics fontMetrics = this.f32108a.getFontMetrics();
        float fCeil = (float) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
        float f15 = fontMetrics.ascent - fontMetrics.top;
        float f16 = fontMetrics.bottom - fontMetrics.descent;
        float f17 = f11 - 1.0f;
        if (fA > 0.0f && fMeasureText > 0.0f) {
            int iCeil = (int) Math.ceil((fA * this.f32109b) / 2.0f);
            fMeasureText += iCeil + iCeil;
            float f18 = iCeil;
            f15 += f18;
            f16 += f18;
        }
        float f19 = this.f32113f;
        float f20 = (f17 * fCeil) / 2.0f;
        float fMax = fCeil + f15 + f16 + Math.max(0.0f, f8 - (fontMetrics.ascent - fontMetrics.top)) + Math.max(0.0f, f8 - (fontMetrics.bottom - fontMetrics.descent));
        float f21 = (fMeasureText * f19) + f9 + f9;
        if (fG > 0.0f) {
            float f22 = fG + fG;
            f21 += f22;
            fMax += f22;
            f10 = 0.0f;
        } else {
            f12 = f15 - f20;
            f10 = f16 - f20;
        }
        return new float[]{f21, fMax, f12, f10};
    }
}
