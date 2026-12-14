package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;
import android.os.Process;

/* JADX INFO: loaded from: classes4.dex */
public final class bv implements bm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f4691c = bl.values$ar$edu$a124e666_0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private br f4693b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bu[] f4692a = new bu[f4691c.length];

    public bv() {
        int i7 = 0;
        while (true) {
            int[] iArr = f4691c;
            if (i7 >= iArr.length) {
                return;
            }
            this.f4692a[i7] = new bu(iArr[i7]);
            i7++;
        }
    }

    public static bs h(int i7, br brVar, String str, int i8) {
        if (i7 == 0) {
            throw null;
        }
        switch (i7) {
            case 34962:
                bs bsVarF = brVar.f(str);
                brVar.k(bsVarF);
                if (i7 == 0) {
                    throw null;
                }
                brVar.s(i7, i8, null, 35044);
                return bsVarF;
            case 34963:
                bs bsVarD = brVar.d(str);
                brVar.i(bsVarD);
                if (i7 == 0) {
                    throw null;
                }
                brVar.s(i7, i8, null, 35044);
                return bsVarD;
            default:
                throw new IllegalArgumentException("Unexpected type ".concat(String.valueOf(bl.a(i7))));
        }
    }

    private final bs i(int i7, br brVar, String str, int i8) {
        bs bsVar;
        j(brVar);
        if (i7 == -2 || i7 == -3) {
            return h(l(i7), brVar, str, i8);
        }
        synchronized (this) {
            try {
                bu buVar = this.f4692a[k(i7)];
                if (buVar.f4689c == 0) {
                    buVar.f4688b = h(buVar.f4690d, brVar, "arena", buVar.f4687a);
                }
                buVar.f4689c++;
                bs bsVar2 = buVar.f4688b;
                int i9 = i7 & 1073741823;
                com.google.android.libraries.navigation.internal.ya.ar.a(i8 > 0);
                com.google.android.libraries.navigation.internal.ya.ar.a(i8 + i9 <= bsVar2.f4683e);
                bsVar = new bs(bsVar2.f4682d);
                bsVar.f4683e = i8;
                bsVar.f4684f = i9;
                bsVar.f4686h = true;
                bsVar.a(bsVar2, bsVar2.f4681c);
                int i10 = buVar.f4690d;
                if (i10 == 0) {
                    throw null;
                }
                switch (i10) {
                    case 34962:
                        brVar.k(bsVar);
                        break;
                    case 34963:
                        brVar.i(bsVar);
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected type ".concat(String.valueOf(bl.a(i10))));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bsVar;
    }

    private final void j(br brVar) {
        if (this.f4693b == null) {
            this.f4693b = brVar;
        }
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4693b == brVar);
        com.google.android.libraries.navigation.internal.ya.ar.k(Process.myTid() == brVar.f4656b);
    }

    private static final int k(int i7) {
        return i7 >> 30;
    }

    private final int l(int i7) {
        if (i7 == -3) {
            return bl.f4635b;
        }
        if (i7 == -2) {
            return bl.f4634a;
        }
        return f4691c[k(i7)];
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bm
    public final void a(br brVar, bs bsVar) {
        j(brVar);
        if (!bsVar.f4686h) {
            brVar.l(bsVar);
            return;
        }
        synchronized (this) {
            try {
                for (bu buVar : this.f4692a) {
                    if (buVar.f4688b.f4682d == bsVar.f4682d) {
                        com.google.android.libraries.navigation.internal.ya.ar.k(buVar.f4689c > 0);
                        int i7 = buVar.f4689c - 1;
                        buVar.f4689c = i7;
                        if (i7 == 0) {
                            brVar.l(buVar.f4688b);
                            buVar.f4688b = bs.f4679a;
                        }
                        brVar.y(bsVar);
                        return;
                    }
                }
                throw new IllegalArgumentException("Tried to release a handle from the wrong arena");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bm
    public final synchronized void b() {
        this.f4693b = null;
        int i7 = 0;
        while (true) {
            bu[] buVarArr = this.f4692a;
            if (i7 < buVarArr.length) {
                bu buVar = buVarArr[i7];
                buVar.f4689c = 0;
                buVar.f4688b = bs.f4679a;
                i7++;
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bm
    public final bs c(int i7, br brVar, String str, byte[] bArr, int i8) {
        bs bsVarI = i(i7, brVar, str, i8);
        int iL = l(i7);
        if (iL == 0) {
            throw null;
        }
        GLES20.glBufferSubData(iL, bsVarI.f4684f, i8, brVar.G(bArr, i8));
        return bsVarI;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bm
    public final bs d(int i7, br brVar, String str, float[] fArr, int i8) {
        bs bsVarI = i(i7, brVar, str, i8 * 4);
        int iL = l(i7);
        if (iL == 0) {
            throw null;
        }
        brVar.O(iL, bsVarI.f4684f, fArr, i8);
        return bsVarI;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bm
    public final bs e(int i7, br brVar, String str, int[] iArr, int i8) {
        int i9 = i8 * 4;
        bs bsVarI = i(i7, brVar, str, i9);
        int iL = l(i7);
        if (iL == 0) {
            throw null;
        }
        GLES20.glBufferSubData(iL, bsVarI.f4684f, i9, brVar.H(iArr, i8));
        return bsVarI;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bm
    public final bs f(int i7, br brVar, String str, short[] sArr, int i8) {
        int i9 = i8 + i8;
        bs bsVarI = i(i7, brVar, str, i9);
        int iL = l(i7);
        if (iL == 0) {
            throw null;
        }
        GLES20.glBufferSubData(iL, bsVarI.f4684f, i9, brVar.I(sArr, i8));
        return bsVarI;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bm
    public final synchronized int g(int i7, int i8) {
        int i9;
        int i10 = 0;
        while (true) {
            int[] iArr = f4691c;
            if (i10 >= iArr.length) {
                throw new IllegalArgumentException("Unexpected type ".concat(String.valueOf(bl.a(i7))));
            }
            if (iArr[i10] == i7) {
                bu buVar = this.f4692a[i10];
                if (buVar.f4688b != bs.f4679a) {
                    throw new IllegalStateException("Tried to reserve more arena space after the arena was already made live");
                }
                if (i8 > 2097152) {
                    i9 = -1;
                } else {
                    int i11 = buVar.f4687a;
                    buVar.f4687a = ((i8 + 3) & (-4)) + i11;
                    i9 = i11;
                }
                if (i9 >= 0) {
                    return (1073741823 & i9) | (i10 << 30);
                }
                if (i7 == 0) {
                    throw null;
                }
                switch (i7) {
                    case 34962:
                        return -2;
                    case 34963:
                        return -3;
                    default:
                        throw new IllegalArgumentException("Unexpected type ".concat(String.valueOf(bl.a(i7))));
                }
            }
            i10++;
        }
    }
}
