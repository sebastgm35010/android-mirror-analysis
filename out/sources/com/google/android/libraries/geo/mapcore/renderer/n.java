package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;
import androidx.mediarouter.media.MediaRouter;
import androidx.tracing.Trace;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.libraries.geo.mapcore.renderer.jni.RendererJni;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import net.easyconn.carman.common.httpapi.HttpUrlConnectionApi;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f5122m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f5123n = {0.0f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float[] f5124o = {1.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float[] f5125p = {0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public br f5126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f5127b = new q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5137l;

    public static void b(int[] iArr, int i7, int i8, int i9, int i10, boolean z6, com.google.android.libraries.navigation.internal.afa.de deVar, com.google.android.libraries.navigation.internal.afd.o oVar) {
        int i11 = i7 * 3;
        float f7 = iArr[i11];
        float f8 = iArr[i11 + 1];
        float f9 = iArr[i11 + 2];
        int i12 = i8 * 3;
        float f10 = iArr[i12];
        float f11 = iArr[i12 + 1];
        float f12 = iArr[i12 + 2];
        int i13 = i9 * 3;
        float f13 = iArr[i13];
        float f14 = iArr[i13 + 1];
        float f15 = iArr[i13 + 2];
        float f16 = f13 - f10;
        float f17 = f14 - f11;
        float f18 = f15 - f12;
        float f19 = f8 - f11;
        float f20 = f7 - f10;
        float f21 = (f16 * f19) - (f17 * f20);
        float f22 = f9 - f12;
        float f23 = (f20 * f18) - (f16 * f22);
        float f24 = (f17 * f22) - (f18 * f19);
        float fSqrt = (float) Math.sqrt((f24 * f24) + (f23 * f23) + (f21 * f21));
        float[] fArr = f5123n;
        float[] fArr2 = f5124o;
        float[] fArr3 = f5125p;
        float f25 = f24 / fSqrt;
        float f26 = f23 / fSqrt;
        float f27 = f21 / fSqrt;
        int iMin = i10 | (((int) (Math.min((((Math.abs(((fArr[0] * f25) + (fArr[1] * f26)) + (fArr[2] * f27)) + (Math.abs(((fArr2[0] * f25) + (fArr2[1] * f26)) + (fArr2[2] * f27)) * 0.8f)) + (Math.abs(((fArr3[0] * f25) + (fArr3[1] * f26)) + (fArr3[2] * f27)) * 0.5f)) * 0.65f) + 0.35f, 1.0f) * 255.0f)) << 8);
        int i14 = deVar.f19180b / (true != z6 ? 3 : 4);
        if (z6) {
            deVar.c(Float.floatToIntBits(f7));
            deVar.c(Float.floatToIntBits(f8));
            deVar.c(Float.floatToIntBits(f9));
            deVar.c(iMin);
            deVar.c(Float.floatToIntBits(f10));
            deVar.c(Float.floatToIntBits(f11));
            deVar.c(Float.floatToIntBits(f12));
            deVar.c(iMin);
            deVar.c(Float.floatToIntBits(f13));
            deVar.c(Float.floatToIntBits(f14));
            deVar.c(Float.floatToIntBits(f15));
            deVar.c(iMin);
        } else {
            deVar.c((((int) f8) << 16) | ((char) f7));
            deVar.c((char) f9);
            deVar.c(iMin);
            deVar.c((((int) f11) << 16) | ((char) f10));
            deVar.c((char) f12);
            deVar.c(iMin);
            deVar.c((((int) f14) << 16) | ((char) f13));
            deVar.c((char) f15);
            deVar.c(iMin);
        }
        oVar.i((short) i14);
        oVar.i((short) (i14 + 1));
        oVar.i((short) (i14 + 2));
    }

    public static final void c(ee eeVar, long j7) {
        ArrayList arrayList = eeVar.f4954a;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((ak) arrayList.get(i7)).b(j7);
        }
        int size2 = eeVar.f4954a.size();
        String[] strArr = com.google.android.libraries.navigation.internal.nk.e.f29327a;
        Trace.setCounter("updatedEntities", size2);
    }

    private final void d(ArrayList arrayList, w wVar) {
        int i7;
        float f7;
        n nVar = this;
        br brVar = nVar.f5126a;
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        AtomicReference atomicReference = wVar.f5171g;
        int iN = wVar.n();
        int iO = wVar.o();
        int i8 = ((x) atomicReference.get()).f5184j;
        float fM = wVar.m();
        float fJ = wVar.j();
        int i9 = nVar.f5130e;
        int i10 = nVar.f5131f;
        int i11 = nVar.f5133h;
        int i12 = nVar.f5132g;
        int i13 = nVar.f5134i;
        int i14 = 2884;
        GLES20.glEnable(2884);
        GLES20.glCullFace(AnalyticsListener.EVENT_AUDIO_CODEC_ERROR);
        int size = arrayList.size();
        int i15 = 0;
        while (i15 < size) {
            m mVar = (m) ((ak) arrayList.get(i15));
            if (mVar.f5116l) {
                int i16 = mVar.f5107c % 2;
                i7 = size;
                float f8 = i16 + i16 + (mVar.f5106b % 2);
                brVar.w(f8, f8);
                r rVar = mVar.f5113i;
                if (rVar.f5159g && (rVar.f5160h || rVar.f5161i)) {
                    GLES20.glUniform1f(nVar.f5136k, rVar.f5157e);
                    GLES20.glUniform1f(nVar.f5137l, rVar.f5158f);
                    GLES20.glUniform4f(i9, ((((mVar.f5110f - iN) + 536870912) & 1073741823) - 536870912) * fJ, (mVar.f5111g - iO) * fJ, (-i8) * fJ, mVar.f5109e * fJ * 2.4414062E-4f * mVar.f5112h);
                    float f9 = rVar.f5164l;
                    float f10 = 1.0f;
                    if (mVar.f5114j) {
                        float f11 = (19.0f - fM) / 2.0f;
                        if (f11 < 0.1f) {
                            f11 = 0.1f;
                        }
                        f10 = f11 <= 1.0f ? f11 : 1.0f;
                        f7 = 0.001f;
                    } else {
                        f7 = 0.0f;
                    }
                    GLES20.glUniform1f(i10, f10);
                    GLES20.glUniform1f(i11, f7);
                    GLES20.glUniform1f(i12, f9);
                    if (mVar.f5114j) {
                        RendererJni.a(i13, rVar.f5156d, rVar.f5155c);
                    } else {
                        RendererJni.a(i13, rVar.f5154b, rVar.f5153a);
                    }
                    for (int i17 = 0; i17 < mVar.f5119o.size(); i17++) {
                        bs bsVar = (bs) mVar.f5119o.get(i17);
                        bs bsVar2 = (bs) mVar.f5120p.get(i17);
                        int iN2 = mVar.f5121q.n(i17);
                        if (bsVar.f4685g && bsVar2.f4685g) {
                            GLES20.glBindBuffer(34962, bsVar.f4682d);
                            if (mVar.f5115k) {
                                GLES20.glVertexAttribPointer(0, 3, 5126, false, 16, 0);
                                GLES20.glVertexAttribPointer(1, 4, 5121, false, 16, 12);
                            } else {
                                GLES20.glVertexAttribPointer(0, 3, 5122, false, 12, 0);
                                GLES20.glVertexAttribPointer(1, 4, 5121, false, 12, 8);
                            }
                            GLES20.glBindBuffer(34963, bsVar2.f4682d);
                            GLES20.glDrawElements(4, iN2, 5123, 0);
                        }
                    }
                }
            } else {
                i7 = size;
            }
            i15++;
            nVar = this;
            size = i7;
            brVar = brVar;
            i8 = i8;
            fJ = fJ;
            i14 = 2884;
        }
        GLES20.glDisable(i14);
    }

    public final void a(ee eeVar, w wVar) {
        br brVar = this.f5126a;
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        brVar.x(false, 0, 0, 0);
        brVar.j(this.f5128c);
        br.U(this.f5129d, wVar.E());
        GLES20.glUniform1f(this.f5135j, wVar.m());
        brVar.o(0);
        brVar.o(1);
        int i7 = bp.a().f4648f;
        for (int i8 = 2; i8 < i7; i8++) {
            brVar.n(i8);
        }
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("depthPass");
        try {
            brVar.r(0, 1);
            brVar.t(513);
            ArrayList arrayList = eeVar.f4954a;
            d(arrayList, wVar);
            if (dVarB != null) {
                Trace.endSection();
            }
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("colorPass");
            try {
                com.google.android.libraries.navigation.internal.ya.ar.k(brVar.f4662h);
                if (brVar.f4657c != 770 || brVar.f4658d != 771) {
                    GLES20.glEnable(HttpUrlConnectionApi.NOT_CONFIG_PROJECT);
                    GLES20.glBlendFuncSeparate(770, 771, 1, 771);
                    brVar.f4657c = 770;
                    brVar.f4658d = 771;
                }
                brVar.t(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_CHANGED);
                d(arrayList, wVar);
                if (dVarB2 != null) {
                    Trace.endSection();
                }
                com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("cleanUpGL");
                try {
                    brVar.A();
                    brVar.z();
                    for (int i9 = 0; i9 < i7; i9++) {
                        brVar.n(i9);
                    }
                    if (dVarB3 != null) {
                    }
                } catch (Throwable th) {
                    if (dVarB3 != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } finally {
                if (dVarB2 != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }
}
