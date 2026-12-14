package com.google.android.libraries.geo.mapcore.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.afc.jd;
import com.google.android.libraries.navigation.internal.afc.jh;
import com.google.android.libraries.navigation.internal.afc.jn;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class em {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final en f4984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afa.ci f4985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ek f4986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ep f4987e;

    public em(String str, int i7, int i8, int i9, int i10, int i11, boolean z6) {
        en enVar = new en(i7, i8, i10, i11);
        ep epVar = new ep(str, i7, 2, z6);
        this.f4983a = new Object();
        this.f4985c = new com.google.android.libraries.navigation.internal.afa.cy();
        this.f4984b = enVar;
        this.f4987e = epVar;
        this.f4986d = new ek(epVar.f5015k);
    }

    public final int a() {
        int iC;
        synchronized (this.f4983a) {
            iC = this.f4984b.c();
        }
        return iC;
    }

    public final int b() {
        int i7;
        synchronized (this.f4983a) {
            en enVar = this.f4984b;
            i7 = enVar.f4988a.f4702a * enVar.f4989b;
        }
        return i7;
    }

    public final int c() {
        int i7;
        synchronized (this.f4987e) {
            i7 = this.f4987e.f5011g;
        }
        return i7;
    }

    public final int d() {
        int i7;
        synchronized (this.f4987e) {
            i7 = this.f4987e.f5010f;
        }
        return i7;
    }

    public final bs e() {
        bs bsVarA;
        synchronized (this.f4987e) {
            bsVarA = this.f4987e.a();
        }
        return bsVarA;
    }

    public final eo f(Bitmap bitmap, int i7, int i8, int i9, int i10, float f7) throws Throwable {
        synchronized (this.f4983a) {
            try {
                ei eiVar = (ei) this.f4985c.h(i7);
                if (eiVar != null) {
                    com.google.android.libraries.navigation.internal.ya.ar.k(eiVar.f4972a.f5004l != -1);
                    com.google.android.libraries.navigation.internal.ya.ar.k(eiVar.f4973b > 0);
                    eiVar.f4973b++;
                    return eiVar.f4972a;
                }
                int iA = i8 < 0 ? this.f4984b.a(bitmap.getWidth() + i9, bitmap.getHeight() + i9) : i8;
                if (iA == -1) {
                    return null;
                }
                int iD = this.f4984b.d(iA);
                int iE = this.f4984b.e(iA);
                int i11 = i10 + i10;
                int width = bitmap.getWidth() - i11;
                int height = bitmap.getHeight() - i11;
                en enVar = this.f4984b;
                boolean z6 = iA >= 0;
                com.google.android.libraries.navigation.internal.ya.ar.k(z6);
                int iD2 = enVar.f4988a.d(iA) * enVar.f4989b;
                en enVar2 = this.f4984b;
                com.google.android.libraries.navigation.internal.ya.ar.k(z6);
                try {
                    ei eiVar2 = new ei(new eo(this, i7, iA, iD2, enVar2.f4988a.b(iA) * enVar2.f4990c, iD, iE, width, height, i9, i10, f7));
                    eiVar2.f4973b++;
                    try {
                        this.f4985c.a(i7, eiVar2);
                        synchronized (this.f4986d) {
                            try {
                                ek ekVar = this.f4986d;
                                eo eoVar = eiVar2.f4972a;
                                en enVar3 = this.f4984b;
                                boolean z7 = enVar3.b() == 0;
                                int iF = enVar3.f();
                                ekVar.f4978b = z7;
                                ekVar.f4979c = iF;
                                for (int i12 = 0; i12 < ekVar.f4977a.size(); i12++) {
                                    ((jn) ekVar.f4977a.get(i12)).put(eoVar, bitmap);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return eiVar2.f4972a;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public final eo g(int i7) {
        synchronized (this.f4983a) {
            try {
                ei eiVar = (ei) this.f4985c.h(i7);
                if (eiVar == null) {
                    return null;
                }
                com.google.android.libraries.navigation.internal.ya.ar.k(eiVar.f4972a.f5004l != -1);
                com.google.android.libraries.navigation.internal.ya.ar.k(eiVar.f4973b > 0);
                eiVar.f4973b++;
                return eiVar.f4972a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(br brVar) {
        int i7;
        synchronized (this.f4987e) {
            try {
                ep epVar = this.f4987e;
                epVar.f5006b = null;
                int i8 = 0;
                while (true) {
                    bs[] bsVarArr = epVar.f5009e;
                    if (i8 < bsVarArr.length) {
                        bsVarArr[i8] = bs.f4679a;
                        epVar.f5012h[i8] = 0;
                        i8++;
                    } else {
                        ep epVar2 = this.f4987e;
                        epVar2.f5006b = brVar;
                        epVar2.f5007c = bp.a().f4644b;
                        i7 = this.f4987e.f5007c;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f4983a) {
            this.f4984b.f4991d = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:207:0x02fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b A[Catch: all -> 0x0064, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0064, blocks: (B:9:0x0038, B:11:0x003d, B:23:0x006a, B:15:0x0045, B:17:0x004a, B:19:0x0052, B:22:0x0067, B:27:0x0071, B:32:0x008b, B:85:0x01a3, B:86:0x01a7, B:88:0x01ad, B:156:0x02fa, B:157:0x02fc, B:163:0x0307, B:91:0x01e7, B:93:0x01eb, B:95:0x01f1, B:97:0x01f7, B:99:0x01ff, B:101:0x0207, B:116:0x022a, B:147:0x02e9, B:155:0x02f9, B:154:0x02f6, B:164:0x0308, B:173:0x031d, B:167:0x030f, B:171:0x0316, B:172:0x031b, B:186:0x0337, B:185:0x0334, B:181:0x032e, B:150:0x02f0, B:158:0x02fd, B:159:0x0302, B:112:0x021e, B:118:0x022f, B:124:0x023e, B:126:0x025c, B:129:0x0264, B:131:0x026b, B:133:0x0275, B:137:0x028f, B:139:0x029f, B:140:0x02ad, B:141:0x02bc, B:143:0x02c4, B:145:0x02e1, B:144:0x02de, B:28:0x0084, B:34:0x0090, B:36:0x0094, B:41:0x009e, B:43:0x00aa, B:46:0x00b0, B:48:0x00bc, B:82:0x0197, B:50:0x00c6, B:52:0x00eb, B:54:0x0104, B:65:0x016c, B:78:0x0182, B:80:0x0188, B:81:0x018b, B:75:0x017d, B:74:0x017a, B:45:0x00ae), top: B:206:0x0038, outer: #8, inners: #1, #3, #5, #6, #9 }] */
    public final void i() {
        ej ejVar;
        bs bsVar;
        int i7;
        boolean z6;
        int i8;
        int i9;
        byte[] bArr;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TextureAtlas2.uploadPendingBlocks");
        try {
            dx dxVar = dx.INVALID;
            synchronized (this.f4986d) {
                ek ekVar = this.f4986d;
                ejVar = new ej(ekVar.f4978b, ekVar.f4979c, (jn) ekVar.f4977a.set(ekVar.f4980d, new jn()));
                ekVar.f4980d = (ekVar.f4980d + 1) % ekVar.f4977a.size();
            }
            synchronized (this.f4987e) {
                try {
                    if (ejVar.f4974a) {
                        ep epVar = this.f4987e;
                        br brVar = epVar.f5006b;
                        if (brVar != null) {
                            int i10 = 0;
                            while (true) {
                                bs[] bsVarArr = epVar.f5009e;
                                if (i10 >= bsVarArr.length) {
                                    break;
                                }
                                if (bsVarArr[i10].b()) {
                                    brVar.m(epVar.f5009e[i10]);
                                    epVar.f5009e[i10] = bs.f4679a;
                                    epVar.f5012h[i10] = 0;
                                }
                                i10++;
                            }
                        }
                        if (dVarB != null) {
                            Trace.endSection();
                            return;
                        }
                        return;
                    }
                    ep epVar2 = this.f4987e;
                    int i11 = ejVar.f4975b;
                    epVar2.f5008d = (epVar2.f5008d + 1) % epVar2.f5009e.length;
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("TextureAtlasUploadManager.bindForUpload");
                    try {
                        br brVar2 = epVar2.f5006b;
                        if (brVar2 != null) {
                            int i12 = epVar2.f5013i;
                            if (i12 != 0) {
                                epVar2.f5013i = i12 + 1;
                                if (dVarB2 != null) {
                                    Trace.endSection();
                                }
                            } else {
                                epVar2.f5013i = 1;
                                if (!epVar2.f5009e[0].b() || i11 > epVar2.f5011g) {
                                    epVar2.f5011g = i11;
                                }
                                if (!epVar2.f5009e[epVar2.f5008d].b() || epVar2.f5012h[epVar2.f5008d] != epVar2.f5011g) {
                                    bs[] bsVarArr2 = epVar2.f5009e;
                                    int i13 = epVar2.f5008d;
                                    bs bsVar2 = bsVarArr2[i13];
                                    int i14 = epVar2.f5012h[i13];
                                    bs bsVarE = brVar2.e(epVar2.f5005a + i13);
                                    if (bsVarE.b()) {
                                        brVar2.E(bsVarE, epVar2.f5010f, epVar2.f5011g, 2, 1);
                                        if (bsVar2.b()) {
                                            int i15 = epVar2.f5010f;
                                            com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("TextureAtlasUploadManager.copyTexture");
                                            try {
                                                com.google.android.libraries.navigation.internal.ya.ar.k(bsVar2.b());
                                                com.google.android.libraries.navigation.internal.ya.ar.k(bsVarE.b());
                                                GLES20.glGenFramebuffers(1, brVar2.f4664j, 0);
                                                int i16 = brVar2.f4664j[0];
                                                com.google.android.libraries.navigation.internal.ya.ar.k(i16 != -1);
                                                GLES20.glBindFramebuffer(36160, i16);
                                                GLES20.glFramebufferTexture2D(36160, 36064, 3553, bsVar2.f4682d, 0);
                                                brVar2.f4668n = i16;
                                                bsVar = bsVarE;
                                                brVar2.C(1, bsVar);
                                                GLES20.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, i15, i14);
                                                GLES20.glBindFramebuffer(36160, 0);
                                                brVar2.f4668n = 0;
                                                com.google.android.libraries.navigation.internal.ya.ar.k(i16 != 0);
                                                int[] iArr = brVar2.f4664j;
                                                iArr[0] = i16;
                                                GLES20.glDeleteFramebuffers(1, iArr, 0);
                                                if (dVarB3 != null) {
                                                    Trace.endSection();
                                                }
                                            } catch (Throwable th) {
                                                if (dVarB3 == null) {
                                                    throw th;
                                                }
                                                try {
                                                    Trace.endSection();
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            bsVar = bsVarE;
                                        }
                                    } else {
                                        bsVar = bsVarE;
                                    }
                                    if (bsVar2.b()) {
                                        brVar2.m(bsVar2);
                                    }
                                    bs[] bsVarArr3 = epVar2.f5009e;
                                    int i17 = epVar2.f5008d;
                                    bsVarArr3[i17] = bsVar;
                                    epVar2.f5012h[i17] = epVar2.f5011g;
                                }
                                brVar2.C(1, epVar2.a());
                                if (dVarB2 != null) {
                                    Trace.endSection();
                                }
                            }
                        } else if (dVarB2 != null) {
                            Trace.endSection();
                        }
                        Iterator it = ejVar.iterator();
                        while (it.hasNext()) {
                            jh jhVarB = ((jd) it).next();
                            eo eoVar = (eo) jhVarB.getKey();
                            Bitmap bitmap = (Bitmap) jhVarB.getValue();
                            bitmap.isRecycled();
                            Trace.setCounter("texelBytes", bitmap.getWidth() * bitmap.getHeight() * 4);
                            ep epVar3 = this.f4987e;
                            int i18 = eoVar.f4994b;
                            int i19 = eoVar.f4995c;
                            int i20 = eoVar.f4998f;
                            int i21 = eoVar.f4999g;
                            int i22 = eoVar.f5002j;
                            int i23 = eoVar.f5003k;
                            br brVar3 = epVar3.f5006b;
                            if (brVar3 != null && epVar3.f5013i > 0 && bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && (bitmap.getWidth() + i22) - i23 <= i20 && (bitmap.getHeight() + i22) - i23 <= i21) {
                                com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("TextureAtlasUploadManager.upload");
                                if (i18 >= i23) {
                                    z6 = dVarB4 == null;
                                    i18 -= i23;
                                } else {
                                    z6 = dVarB4 == null;
                                }
                                if (i19 >= i23) {
                                    i19 -= i23;
                                }
                                try {
                                    if (bitmap.getWidth() + i18 > epVar3.f5010f) {
                                        if (true != z6) {
                                            Trace.endSection();
                                        }
                                        synchronized (this.f4986d) {
                                            this.f4986d.a(eoVar);
                                        }
                                    } else if (bitmap.getHeight() + i19 > epVar3.f5011g) {
                                        if (true != z6) {
                                            Trace.endSection();
                                        }
                                        synchronized (this.f4986d) {
                                            this.f4986d.a(eoVar);
                                        }
                                    } else {
                                        if (i22 > 0) {
                                            int width = bitmap.getWidth();
                                            int i24 = width + 2;
                                            int height = bitmap.getHeight();
                                            int i25 = height + 2;
                                            int i26 = i18 - 1;
                                            int i27 = i19 - 1;
                                            int width2 = i18 + bitmap.getWidth();
                                            int height2 = i19 + bitmap.getHeight();
                                            if (i18 <= 0) {
                                                i24 = width + 1;
                                                i8 = i18;
                                            } else {
                                                i8 = i26;
                                            }
                                            if (i19 <= 0) {
                                                i25 = height + 1;
                                                i9 = i19;
                                            } else {
                                                i9 = i27;
                                            }
                                            byte[] bArr2 = new byte[Math.max(i24, i25) * 4];
                                            if (i19 > 0) {
                                                bArr = bArr2;
                                                brVar3.W(i8, i9, i24, 1, bArr);
                                            } else {
                                                bArr = bArr2;
                                            }
                                            brVar3.W(i8, height2, i24, 1, bArr);
                                            if (i18 > 0) {
                                                brVar3.W(i8, i9, 1, i25, bArr);
                                            }
                                            brVar3.W(width2, i9, 1, i25, bArr);
                                        }
                                        Bitmap.Config config = bitmap.getConfig();
                                        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                                        if (config != config2) {
                                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config2);
                                            new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                            br.X(i18, i19, bitmapCreateBitmap);
                                        } else {
                                            br.X(i18, i19, bitmap);
                                        }
                                        epVar3.f5014j++;
                                        if (true != z6) {
                                            Trace.endSection();
                                        }
                                    }
                                } catch (Throwable th3) {
                                    if (true == z6) {
                                        throw th3;
                                    }
                                    try {
                                        Trace.endSection();
                                        throw th3;
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                        throw th3;
                                    }
                                }
                            } else {
                                synchronized (this.f4986d) {
                                    this.f4986d.a(eoVar);
                                }
                            }
                        }
                        ep epVar4 = this.f4987e;
                        if (epVar4.f5006b != null && (i7 = epVar4.f5013i) != 0) {
                            if (i7 > 1) {
                                epVar4.f5013i = i7 - 1;
                            } else {
                                epVar4.f5013i = 0;
                            }
                        }
                        Trace.setCounter("texelBytes", 0);
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    } catch (Throwable th5) {
                        if (dVarB2 == null) {
                            throw th5;
                        }
                        try {
                            Trace.endSection();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            if (dVarB == null) {
                throw th8;
            }
            try {
                Trace.endSection();
                throw th8;
            } catch (Throwable th9) {
                th8.addSuppressed(th9);
                throw th8;
            }
        }
    }

    public final el j(int i7, int i8, int i9) {
        int iA;
        synchronized (this.f4983a) {
            try {
                ei eiVar = (ei) this.f4985c.h(i7);
                boolean z6 = false;
                if (eiVar != null) {
                    com.google.android.libraries.navigation.internal.ya.ar.k(eiVar.f4972a.f5004l != -1);
                    com.google.android.libraries.navigation.internal.ya.ar.k(eiVar.f4973b > 0);
                    iA = eiVar.f4972a.f5004l;
                } else {
                    iA = this.f4984b.a(i8 + 1, i9 + 1);
                }
                if (iA < 0) {
                    return new el(iA, false);
                }
                int iD = this.f4984b.d(iA);
                int iE = this.f4984b.e(iA);
                if (iD > 0 && iE > 0) {
                    z6 = true;
                }
                return new el(iA, z6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
