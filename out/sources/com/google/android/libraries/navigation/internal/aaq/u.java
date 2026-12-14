package com.google.android.libraries.navigation.internal.aaq;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.aad.af;
import com.google.android.libraries.navigation.internal.aad.z;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8146a = "u";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadLocal f8147j = new af();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[][] f8148k = {new int[]{0, 0}, new int[]{1, 0}, new int[]{0, 1}, new int[]{1, 1}};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[][] f8149l = {new float[]{0.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{0.0f, 1.0f}, new float[]{1.0f, 1.0f}};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[][] f8150m = {new float[]{0.0f, 1.0f, 0.0f, 1.0f}, new float[]{2.0f, 1.0f, 0.0f, 1.0f}, new float[]{0.0f, -1.0f, 0.0f, 1.0f}, new float[]{2.0f, -1.0f, 0.0f, 1.0f}};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final y f8151n = new y(Bitmap.Config.ARGB_8888);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final er f8152o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aau.h f8153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final z f8154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    boolean f8156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public com.google.android.libraries.navigation.internal.aar.c f8157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final Map f8158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    public com.google.android.libraries.navigation.internal.aar.c f8160i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final double f8161p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final CharSequence[] f8162q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final y f8163r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final e f8164s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    private final b f8165t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    private final t f8166u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8167v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8168w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private g f8169x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.aar.i f8170y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final List f8171z;

    static {
        int i7 = er.f39868d;
        f8152o = lr.f40142a;
    }

    public u(double d7, @NonNull com.google.android.libraries.navigation.internal.aau.h hVar, @NonNull CharSequence[] charSequenceArr) {
        z zVar = z.f6127a;
        y yVar = f8151n;
        e eVar = e.f8045a;
        b bVar = b.f8036a;
        t tVar = t.f8145a;
        com.google.android.libraries.navigation.internal.aad.s.h(d7, "displayDensityRatio");
        this.f8161p = d7;
        com.google.android.libraries.navigation.internal.aad.s.k(hVar, "frameRequestor");
        this.f8153b = hVar;
        com.google.android.libraries.navigation.internal.aad.s.k(charSequenceArr, "compassDirectionSuffixes");
        this.f8162q = charSequenceArr;
        int length = charSequenceArr.length;
        com.google.android.libraries.navigation.internal.aad.s.a(length == 8, String.format("compassDirectionSuffixes#%s != 8", Integer.valueOf(length)));
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f8154c = zVar;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "textRenderer");
        this.f8163r = yVar;
        com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
        this.f8164s = eVar;
        this.f8165t = bVar;
        this.f8166u = tVar;
        synchronized (this) {
            this.f8155d = false;
            this.f8156e = false;
            this.f8167v = 0;
            this.f8168w = 0;
            this.f8169x = null;
            com.google.android.libraries.navigation.internal.aar.c cVar = com.google.android.libraries.navigation.internal.aar.c.f8195a;
            this.f8157f = cVar;
            this.f8158g = new HashMap();
            this.f8159h = true;
            this.f8160i = cVar;
            this.f8170y = null;
            this.f8171z = new ArrayList(11);
        }
    }

    public final void a() {
        this.f8154c.b();
        if (this.f8158g.isEmpty()) {
            return;
        }
        int size = this.f8158g.size();
        int[] iArr = new int[size];
        Iterator it = this.f8158g.values().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            iArr[i7] = ((s) it.next()).f8142a;
            i7++;
        }
        Arrays.sort(iArr);
        this.f8165t.d(size, iArr);
        this.f8158g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@NonNull com.google.android.libraries.navigation.internal.aar.i iVar) {
        boolean z6;
        com.google.android.libraries.navigation.internal.aar.c cVar;
        int i7;
        er erVar;
        boolean z7;
        int i8;
        er erVar2;
        int i9;
        boolean z8;
        int i10;
        int i11;
        s sVar;
        this.f8154c.b();
        com.google.android.libraries.navigation.internal.aad.s.k(iVar, "rendererRaycaster");
        if (this.f8155d || !this.f8156e) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
            return;
        }
        synchronized (this) {
            try {
                z6 = this.f8159h;
                cVar = this.f8160i;
                i7 = 1;
                if (cVar.i()) {
                    erVar = f8152o;
                } else {
                    com.google.android.libraries.navigation.internal.aar.c cVar2 = this.f8160i;
                    com.google.android.libraries.navigation.internal.aad.s.d(!cVar2.i(), "NULL_TARGET");
                    erVar = cVar2.f8208n;
                }
                z7 = !com.google.android.libraries.navigation.internal.aad.r.a(this.f8170y, iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        String str = f8146a;
        int i12 = 2;
        if (com.google.android.libraries.navigation.internal.aad.p.f(str, 2)) {
            String str2 = this.f8157f.f8196b;
        }
        if (!com.google.android.libraries.navigation.internal.aad.r.a(cVar, this.f8157f)) {
            a();
        }
        this.f8157f = cVar;
        if (!z6 || cVar.i() || cVar.h() || erVar.isEmpty()) {
            return;
        }
        this.f8164s.j(String.format("%s.onDrawFrameStart()", str));
        GLES20.glDisable(2929);
        this.f8165t.e();
        GLES20.glDisable(2884);
        GLES20.glUseProgram(this.f8168w);
        this.f8169x.c(this.f8168w);
        int iMin = Math.min(((lr) erVar).f40144c, 10);
        List list = (List) f8147j.get();
        list.clear();
        char c7 = 0;
        int i13 = 0;
        while (i13 < iMin) {
            com.google.android.libraries.navigation.internal.aar.j jVar = (com.google.android.libraries.navigation.internal.aar.j) erVar.get(i13);
            if (com.google.android.libraries.navigation.internal.aad.x.a(jVar.f8258a)) {
                i8 = iMin;
                erVar2 = erVar;
                i9 = i7;
                z8 = z7;
                i10 = i13;
            } else {
                e eVar = this.f8164s;
                String str3 = f8146a;
                eVar.j(String.format("%s.beforeDrawLabel(%s)", str3, jVar));
                try {
                    if (this.f8158g.containsKey(jVar)) {
                        sVar = (s) this.f8158g.get(jVar);
                        i8 = iMin;
                        erVar2 = erVar;
                        i9 = i7;
                        z8 = z7;
                        i10 = i13;
                    } else {
                        com.google.android.libraries.navigation.internal.aad.p.f(str3, 3);
                        CharSequence charSequence = this.f8162q[com.google.android.libraries.navigation.internal.aau.k.n(jVar.f8259b)];
                        Object[] objArr = new Object[i12];
                        objArr[c7] = jVar.f8258a;
                        objArr[i7] = charSequence;
                        String str4 = String.format("%s (%s)", objArr);
                        y yVar = this.f8163r;
                        float f7 = (float) this.f8161p;
                        int i14 = this.f8167v;
                        com.google.android.libraries.navigation.internal.aad.s.k(str4, "textStr");
                        com.google.android.libraries.navigation.internal.aad.s.i(f7, "displayDensityRatio == NaN");
                        boolean z9 = f7 > 0.0f ? i7 : c7;
                        i8 = iMin;
                        try {
                            Object[] objArr2 = new Object[i7];
                            objArr2[0] = Float.valueOf(f7);
                            com.google.android.libraries.navigation.internal.aad.s.b(z9, "illegal displayDensityRatio: %s", objArr2);
                            boolean z10 = i14 > 0 ? i7 : 0;
                            Object[] objArr3 = new Object[i7];
                            objArr3[0] = Integer.valueOf(i14);
                            com.google.android.libraries.navigation.internal.aad.s.b(z10, "illegal maxSize: %s", objArr3);
                            String[] strArrSplit = str4.split("\\s*\\n+\\s*");
                            TextPaint textPaint = new TextPaint(65);
                            textPaint.setTextAlign(Paint.Align.LEFT);
                            try {
                                textPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
                                textPaint.setTypeface(Typeface.DEFAULT);
                                textPaint.setTextSize(50.0f * f7);
                                textPaint.setStrokeWidth(f7 * 1.5f);
                                int length = strArrSplit.length;
                                int i15 = 0;
                                float fMax = 1.0f;
                                while (i15 < length) {
                                    erVar2 = erVar;
                                    try {
                                        fMax = Math.max(fMax, textPaint.measureText(strArrSplit[i15]));
                                        i15++;
                                        erVar = erVar2;
                                    } catch (Error | RuntimeException unused) {
                                        z8 = z7;
                                        i10 = i13;
                                        i9 = 1;
                                        com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
                                        this.f8164s.j(String.format("%s.afterDrawLabel(%s)", f8146a, jVar));
                                        i13 = i10 + 1;
                                        i7 = i9;
                                        iMin = i8;
                                        erVar = erVar2;
                                        z7 = z8;
                                        i12 = 2;
                                        c7 = 0;
                                    }
                                }
                                erVar2 = erVar;
                                int iCeil = (int) Math.ceil(fMax);
                                z8 = z7;
                                try {
                                    int iCeil2 = (int) Math.ceil(1.5d);
                                    int i16 = iCeil + iCeil2 + iCeil2;
                                    int iCeil3 = ((int) Math.ceil(textPaint.descent())) + ((int) Math.ceil(Math.abs(textPaint.ascent())));
                                    int iCeil4 = (int) Math.ceil(1.5d);
                                    int i17 = iCeil3 + iCeil4 + iCeil4;
                                    int length2 = strArrSplit.length * i17;
                                    com.google.android.libraries.navigation.internal.aad.p.f(y.f8185a, 4);
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i16, length2, yVar.f8186b);
                                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                                    canvas.drawColor(0);
                                    int i18 = 0;
                                    while (i18 < strArrSplit.length) {
                                        float fAbs = (i18 * i17) + 1.5f + Math.abs(textPaint.ascent());
                                        int i19 = i17;
                                        textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
                                        textPaint.setStyle(Paint.Style.STROKE);
                                        i10 = i13;
                                        try {
                                            canvas.drawText(strArrSplit[i18], 1.5f, fAbs, textPaint);
                                            textPaint.setColor(-1);
                                            textPaint.setStyle(Paint.Style.FILL);
                                            canvas.drawText(strArrSplit[i18], 1.5f, fAbs, textPaint);
                                            i18++;
                                            i17 = i19;
                                            i13 = i10;
                                        } catch (Error | RuntimeException unused2) {
                                            i9 = 1;
                                            com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
                                            this.f8164s.j(String.format("%s.afterDrawLabel(%s)", f8146a, jVar));
                                            i13 = i10 + 1;
                                            i7 = i9;
                                            iMin = i8;
                                            erVar = erVar2;
                                            z7 = z8;
                                            i12 = 2;
                                            c7 = 0;
                                        }
                                    }
                                    i10 = i13;
                                    canvas.setBitmap(null);
                                    if (i16 > i14 || length2 > i14) {
                                        int iCeil5 = (int) Math.ceil(Math.max(i16, length2) / i14);
                                        try {
                                            bitmapCreateBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, Math.max(i16 / iCeil5, 1), Math.max(length2 / iCeil5, 1), true);
                                        } catch (Error | RuntimeException unused3) {
                                            i9 = 1;
                                            com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
                                        }
                                    }
                                    float height = bitmapCreateBitmap.getHeight() / 100.0f;
                                    float width = bitmapCreateBitmap.getWidth() / 100.0f;
                                    e eVar2 = this.f8164s;
                                    com.google.android.libraries.navigation.internal.aad.s.k(bitmapCreateBitmap, "bitmap");
                                    int[] iArr = (int[]) e.f8047c.get();
                                    iArr[0] = 0;
                                    i9 = 1;
                                    eVar2.f8052d.g(1, iArr);
                                    int i20 = iArr[0];
                                    if (i20 == 0) {
                                        i11 = 0;
                                    } else {
                                        eVar2.i(i20, bitmapCreateBitmap);
                                        i11 = iArr[0];
                                    }
                                    if (i11 == 0) {
                                        throw new IllegalStateException(String.format("Unable to acquire glTextureHandle for %s/%s", jVar, str4));
                                    }
                                    float[] fArr = (float[]) cVar.f().f8264e.clone();
                                    Matrix.rotateM(fArr, 0, -jVar.f8259b, 0.0f, 1.0f, 0.0f);
                                    Matrix.translateM(fArr, 0, 0.0f, -5.0f, -5.0f);
                                    Matrix.scaleM(fArr, 0, height, 1.0f, width);
                                    Matrix.rotateM(fArr, 0, 90.0f, 0.0f, 1.0f, 0.0f);
                                    Matrix.rotateM(fArr, 0, -90.0f, 1.0f, 0.0f, 0.0f);
                                    s sVar2 = new s(jVar, str4, i11, fArr);
                                    this.f8158g.put(jVar, sVar2);
                                    if (!z8) {
                                        Matrix.multiplyMM(sVar2.f8144c, 0, iVar.g(), 0, sVar2.f8143b, 0);
                                    }
                                    sVar = sVar2;
                                } catch (Error | RuntimeException unused4) {
                                    i10 = i13;
                                    i9 = 1;
                                    com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
                                    this.f8164s.j(String.format("%s.afterDrawLabel(%s)", f8146a, jVar));
                                    i13 = i10 + 1;
                                    i7 = i9;
                                    iMin = i8;
                                    erVar = erVar2;
                                    z7 = z8;
                                    i12 = 2;
                                    c7 = 0;
                                }
                            } catch (Error | RuntimeException unused5) {
                                erVar2 = erVar;
                            }
                        } catch (Error | RuntimeException unused6) {
                            erVar2 = erVar;
                            i9 = i7;
                            z8 = z7;
                            i10 = i13;
                        }
                        com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
                        this.f8164s.j(String.format("%s.afterDrawLabel(%s)", f8146a, jVar));
                    }
                    if (sVar != null) {
                        try {
                            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f8168w, "u_Texture");
                            this.f8165t.a();
                            this.f8165t.b(sVar.f8142a);
                            this.f8165t.i(iGlGetUniformLocation);
                            GLES20.glUniform1f(GLES20.glGetUniformLocation(this.f8168w, "alpha"), 1.0f);
                            if (z8) {
                                Matrix.multiplyMM(sVar.f8144c, 0, iVar.g(), 0, sVar.f8143b, 0);
                            }
                            this.f8165t.j(GLES20.glGetUniformLocation(this.f8168w, "uMVPMatrix"), sVar.f8144c);
                            this.f8169x.d();
                            list.add(sVar);
                        } catch (Error | RuntimeException unused7) {
                            com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
                        }
                    }
                } catch (Error | RuntimeException unused8) {
                    i8 = iMin;
                }
                this.f8164s.j(String.format("%s.afterDrawLabel(%s)", f8146a, jVar));
            }
            i13 = i10 + 1;
            i7 = i9;
            iMin = i8;
            erVar = erVar2;
            z7 = z8;
            i12 = 2;
            c7 = 0;
        }
        GLES20.glBindBuffer(34962, 0);
        GLES20.glBindBuffer(34963, 0);
        this.f8164s.j(String.format("%s.onDrawFrameEnd()", f8146a));
        synchronized (this) {
            this.f8170y = iVar;
            this.f8171z.clear();
            this.f8171z.addAll(list);
        }
    }

    public final synchronized boolean c() {
        this.f8154c.a();
        return this.f8159h;
    }

    public final void d() {
        if (this.f8155d) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
            return;
        }
        String str = f8146a;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
        this.f8156e = false;
        try {
            this.f8158g.clear();
            this.f8157f = com.google.android.libraries.navigation.internal.aar.c.f8195a;
            int[] iArr = (int[]) e.f8046b.get();
            iArr[0] = 0;
            GLES20.glGetIntegerv(3379, iArr, 0);
            int i7 = iArr[0];
            this.f8167v = i7;
            if (i7 == 0) {
                throw new IllegalStateException("Failed to load maximum texture size.");
            }
            int iA = g.a(str, this.f8164s);
            this.f8168w = iA;
            if (iA == 0) {
                throw new IllegalStateException("Failed to register GridMesh shader program!");
            }
            this.f8169x = new g("RoadLabels", 1, 1);
            int i8 = 0;
            while (true) {
                int[][] iArr2 = f8148k;
                int length = iArr2.length;
                if (i8 >= 4) {
                    this.f8169x.b();
                    com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 4);
                    this.f8156e = true;
                    return;
                }
                g gVar = this.f8169x;
                int[] iArr3 = iArr2[i8];
                int i9 = iArr3[0];
                int i10 = iArr3[1];
                float[] fArr = f8150m[i8];
                float f7 = fArr[0];
                float f8 = fArr[1];
                float f9 = fArr[2];
                float[] fArr2 = f8149l[i8];
                gVar.e(i9, i10, f7, f8, f9, fArr2[0], fArr2[1]);
                i8++;
            }
        } catch (RuntimeException unused) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8146a, 6);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaq.q
    public final void s(@NonNull com.google.android.libraries.navigation.internal.aar.i iVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaq.q
    public final void t() {
        throw null;
    }
}
