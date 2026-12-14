package com.google.android.libraries.navigation.internal.aaq;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.z;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8100a = "m";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aau.h f8103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CharSequence[] f8104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final z f8105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public com.google.android.libraries.navigation.internal.aar.c f8107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    public List f8108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    public RectF[] f8110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aar.i f8111k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    private final e f8112m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8113n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f8114o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private f f8115p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private f f8116q;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ThreadLocal f8102l = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    static final Rect f8101b = new Rect(-2, -2, -1, -1);

    public m(@NonNull com.google.android.libraries.navigation.internal.aau.h hVar, @NonNull CharSequence[] charSequenceArr) {
        z zVar = z.f6127a;
        e eVar = e.f8045a;
        com.google.android.libraries.navigation.internal.aad.s.k(hVar, "frameRequestor");
        this.f8103c = hVar;
        com.google.android.libraries.navigation.internal.aad.s.k(charSequenceArr, "compassDirectionFullStrings");
        this.f8104d = charSequenceArr;
        int length = charSequenceArr.length;
        com.google.android.libraries.navigation.internal.aad.s.a(length == 8, String.format("compassDirectionFullStrings#%s != 8", Integer.valueOf(length)));
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f8105e = zVar;
        com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
        this.f8112m = eVar;
        synchronized (this) {
            this.f8113n = false;
            this.f8106f = true;
            this.f8107g = com.google.android.libraries.navigation.internal.aar.c.f8195a;
            this.f8108h = null;
            this.f8109i = -1;
            this.f8110j = null;
            this.f8111k = null;
            this.f8114o = -1;
            this.f8115p = null;
            this.f8116q = null;
        }
    }

    private final synchronized void e(@NonNull l lVar, @NonNull com.google.android.libraries.navigation.internal.aar.i iVar, float f7, float f8) {
        try {
            this.f8105e.b();
            Matrix.setIdentityM(lVar.f8098d, 0);
            com.google.android.libraries.navigation.internal.aar.n nVarF = this.f8107g.f();
            double radians = Math.toRadians(nVarF.f8262c);
            Matrix.rotateM(lVar.f8098d, 0, -nVarF.f8263d, (float) (-Math.cos(radians)), 0.0f, (float) (-Math.sin(radians)));
            Matrix.rotateM(lVar.f8098d, 0, 180.0f - f7, 0.0f, 1.0f, 0.0f);
            float fCos = (float) Math.cos(Math.toRadians(iVar.f8241f - f7));
            Matrix.translateM(lVar.f8098d, 0, 0.0f, 0.0f, (((((0.355f * fCos) + 0.68f) - ((((fCos + fCos) * fCos) - 1.0f) * 0.32f)) - ((fCos * (((4.0f * fCos) * fCos) - 3.0f)) * 0.215f)) * 0.25f) + 0.2f);
            Matrix.translateM(lVar.f8098d, 0, 0.0f, f8, 0.0f);
            if (!this.f8107g.h() || iVar.f8243h > iVar.f8244i) {
                Matrix.translateM(lVar.f8098d, 0, 0.0f, 0.05f, 0.0f);
            }
            Matrix.multiplyMM(lVar.f8096b, 0, lVar.f8095a, 0, lVar.f8098d, 0);
            Matrix.multiplyMM(lVar.f8097c, 0, iVar.h(), 0, lVar.f8096b, 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int a(float f7, float f8) {
        RectF[] rectFArr;
        this.f8105e.a();
        String str = f8100a;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 2);
        if (this.f8106f && (rectFArr = this.f8110j) != null) {
            for (int length = rectFArr.length - 1; length >= 0; length--) {
                if (this.f8110j[length].contains(f7, f8)) {
                    return length;
                }
            }
            return -1;
        }
        com.google.android.libraries.navigation.internal.aad.p.f(str, 2);
        return -1;
    }

    public final void b(int i7) {
        this.f8105e.a();
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.aad.p.f(f8100a, 2);
                if (this.f8109i == i7) {
                    return;
                }
                this.f8109i = i7;
                this.f8111k = null;
                this.f8103c.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void c(@NonNull com.google.android.libraries.navigation.internal.aar.i iVar) {
        List list;
        try {
            this.f8105e.b();
            com.google.android.libraries.navigation.internal.aad.s.k(iVar, "raycaster");
            if (this.f8113n && this.f8106f && !this.f8107g.i() && (list = this.f8108h) != null && !list.isEmpty()) {
                com.google.android.libraries.navigation.internal.aad.r.a(this.f8111k, iVar);
                if (com.google.android.libraries.navigation.internal.aad.p.f(f8100a, 2)) {
                    String str = this.f8107g.f8196b;
                }
                l lVar = (l) f8102l.get();
                this.f8111k = iVar;
                int i7 = 0;
                Matrix.setIdentityM(lVar.f8095a, 0);
                Matrix.translateM(lVar.f8095a, 0, 0.0f, 0.0f, -2.0f);
                Matrix.rotateM(lVar.f8095a, 0, -iVar.f8240e, 1.0f, 0.0f, 0.0f);
                Matrix.rotateM(lVar.f8095a, 0, iVar.f8241f, 0.0f, 1.0f, 0.0f);
                Matrix.translateM(lVar.f8095a, 0, 0.0f, -0.35f, 0.0f);
                GLES20.glDisable(2929);
                GLES20.glDepthMask(false);
                GLES20.glDisable(2884);
                this.f8110j = new RectF[((lr) this.f8108h).f40144c];
                int i8 = 0;
                while (true) {
                    List list2 = this.f8108h;
                    if (i8 >= ((lr) list2).f40144c) {
                        return;
                    }
                    float f7 = i8 == this.f8109i ? 0.0f : -0.1f;
                    float f8 = ((com.google.android.libraries.navigation.internal.aar.b) list2.get(i8)).bearing;
                    e(lVar, iVar, f8, (-0.04f) + f7);
                    this.f8116q.a(lVar.f8097c, "shadow#" + i8 + "@" + f8);
                    e(lVar, iVar, f8, f7);
                    this.f8115p.a(lVar.f8097c, "solid#" + i8 + "@" + f8);
                    RectF[] rectFArr = this.f8110j;
                    float[] fArr = lVar.f8097c;
                    float[] fArr2 = lVar.f8099e;
                    int i9 = iVar.f8243h;
                    int i10 = iVar.f8244i;
                    float f9 = Float.MAX_VALUE;
                    int i11 = i7;
                    float fMax = -3.4028235E38f;
                    float fMax2 = -3.4028235E38f;
                    float f10 = Float.MAX_VALUE;
                    while (i11 < 4) {
                        float f11 = f10;
                        float f12 = f9;
                        float f13 = fMax;
                        float f14 = fMax2;
                        int i12 = i10;
                        int i13 = i9;
                        Matrix.multiplyMV(fArr2, 0, fArr, 0, i.f8093e[i11], 0);
                        com.google.android.libraries.navigation.internal.aad.s.a(true, com.google.android.libraries.navigation.internal.b.b.b(4, "vector4.length == "));
                        float f15 = fArr2[3];
                        if (f15 == 0.0f) {
                            throw new IllegalArgumentException("vector4[3] cannot be zero");
                        }
                        com.google.android.libraries.navigation.internal.aad.s.i(f15, "vector4[3] cannot be NaN");
                        float f16 = fArr2[0];
                        float f17 = fArr2[3];
                        float f18 = f16 / f17;
                        fArr2[0] = f18;
                        fArr2[1] = fArr2[1] / f17;
                        fArr2[2] = fArr2[2] / f17;
                        fArr2[3] = 1.0f;
                        float fMin = Math.min(f12, f18);
                        fMax = Math.max(f13, f18);
                        float f19 = fArr2[1];
                        float fMin2 = Math.min(f11, f19);
                        i11++;
                        f9 = fMin;
                        i10 = i12;
                        i9 = i13;
                        fMax2 = Math.max(f14, f19);
                        f10 = fMin2;
                    }
                    int i14 = i9;
                    float f20 = f10;
                    float f21 = fMax2;
                    float f22 = fMax;
                    float f23 = i14;
                    float f24 = i10;
                    rectFArr[i8] = new RectF((f9 + 1.0f) * f23 * 0.5f, (1.0f - f21) * f24 * 0.5f, (f22 + 1.0f) * f23 * 0.5f, 0.5f * (1.0f - f20) * f24);
                    i8++;
                    i7 = 0;
                }
            }
            this.f8110j = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    public final void d() {
        this.f8105e.b();
        String str = f8100a;
        com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
        synchronized (this) {
            this.f8113n = false;
        }
        try {
            e eVar = e.f8045a;
            com.google.android.libraries.navigation.internal.aad.s.k(str, "tag");
            com.google.android.libraries.navigation.internal.aad.s.k(eVar, "glUtils2");
            this.f8114o = eVar.b(str, "uniform   mat4 uMVPMatrix; attribute vec4 vPosition; attribute vec4 vColor; varying   vec4 fColor; void main() {   gl_Position = uMVPMatrix * vPosition;   fColor = vColor; }", "precision mediump float; varying vec4 fColor; void main() {   gl_FragColor = fColor; }");
            if (this.f8112m.d() != null) {
                com.google.android.libraries.navigation.internal.aad.p.f(str, 6);
                return;
            }
            float[] fArr = i.f8089a;
            short[] sArr = i.f8090b;
            this.f8115p = new f(fArr, sArr, i.f8091c, this.f8114o);
            this.f8116q = new f(fArr, sArr, i.f8092d, this.f8114o);
            if (this.f8112m.d() != null) {
                com.google.android.libraries.navigation.internal.aad.p.f(str, 6);
                return;
            }
            com.google.android.libraries.navigation.internal.aad.p.f(str, 4);
            synchronized (this) {
                this.f8113n = true;
            }
        } catch (RuntimeException unused) {
            com.google.android.libraries.navigation.internal.aad.p.f(f8100a, 6);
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
