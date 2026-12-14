package com.google.android.libraries.geo.mapcore.internal.vector.gl;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.bm;
import com.google.android.libraries.geo.mapcore.renderer.ex;
import com.google.android.libraries.geo.mapcore.renderer.fb;
import com.google.android.libraries.navigation.internal.afa.de;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ByteBuffer f4412j = ByteBuffer.allocate(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.gb.o f4413k = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f4416c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4418e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4420g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.afd.o f4423l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private bm f4425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f4426o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f4427p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f4428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f4429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f4430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f4431t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f4432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4433v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f4435x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f4436y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4424m = 0;
    private int A = 1;
    private int B = 1;
    private int C = 1;
    private int D = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f4417d = new byte[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4419f = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f4434w = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4421h = 1.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final de f4437z = new de();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ByteBuffer f4422i = f4412j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4414a = "unused";

    public static v b(String str, int i7, int i8, boolean z6, int i9, boolean z7, bm bmVar) {
        v vVar;
        int i10;
        com.google.android.libraries.navigation.internal.gb.o oVar = f4413k;
        synchronized (oVar) {
            try {
                vVar = (v) oVar.c();
                vVar.f4414a = str;
                vVar.f4420g = i8;
                vVar.f4431t = z6;
                vVar.f4415b = z7;
                vVar.f4425n = bmVar;
                if ((i8 & 2) != 0) {
                    i10 = 1;
                } else {
                    i10 = (i8 & 1) != 0 ? 2 : 0;
                }
                vVar.f4424m = i10;
                vVar.f4435x = i9;
                vVar.f4421h = 1.0f;
                vVar.f4436y = i9 < 0 ? 1 << (-i9) : 1.0f / (1 << i9);
                if (i9 > 0) {
                    vVar.f4421h = 1.0f / (1 << i9);
                }
                boolean z8 = (i8 & 16) != 0;
                vVar.f4426o = z8;
                boolean z9 = (i8 & 8) != 0;
                vVar.f4428q = z9;
                boolean z10 = (i8 & 32) != 0;
                vVar.f4427p = z10;
                if ((i8 & 2176) == 0) {
                    vVar.A = 1;
                } else if ((i8 & 128) != 0) {
                    vVar.A = 2;
                }
                if ((i8 & com.umeng.analytics.pro.q.a.f46507k) == 0) {
                    vVar.B = 1;
                } else if ((i8 & 256) != 0) {
                    vVar.B = 2;
                }
                if ((i8 & 8704) == 0) {
                    vVar.C = 1;
                } else if ((i8 & 512) != 0) {
                    vVar.C = 2;
                }
                if ((i8 & 17408) == 0) {
                    vVar.D = 1;
                } else if ((i8 & 1024) != 0) {
                    vVar.D = 2;
                }
                vVar.f4429r = (32768 & i8) != 0;
                int i11 = i8 & 64;
                vVar.f4430s = i11 != 0;
                if (i10 == 1) {
                    int i12 = i11 != 0 ? 2 : 4;
                    vVar.f4416c = i12 + i12;
                } else if (i10 == 2) {
                    vVar.f4416c = (i11 != 0 ? 2 : 3) * 4;
                }
                if (z9) {
                    vVar.f4416c += 16;
                } else if (z10) {
                    vVar.f4416c += 4;
                }
                if (z8) {
                    vVar.f4416c += 8;
                }
                int i13 = vVar.f4416c;
                vVar.f4433v = i13;
                if (vVar.A == 2) {
                    vVar.f4416c = i13 + 4;
                }
                if (vVar.B == 2) {
                    vVar.f4416c += 4;
                }
                int i14 = vVar.f4416c;
                vVar.f4418e = i14;
                if (vVar.C == 2) {
                    i14 += 4;
                    vVar.f4416c = i14;
                }
                if (vVar.D == 2) {
                    i14 += 4;
                    vVar.f4416c = i14;
                }
                vVar.f4432u = new byte[i14];
                if (z6 && vVar.f4423l == null) {
                    vVar.f4423l = new com.google.android.libraries.navigation.internal.afd.o(i7 / 2);
                }
                vVar.n(i7);
            } catch (Throwable th) {
                throw th;
            }
        }
        return vVar;
    }

    private final float p(float f7) {
        return f7 * this.f4436y;
    }

    private final int q(int i7) {
        int i8 = this.f4435x;
        return i8 <= 0 ? i7 << (-i8) : i7 >> i8;
    }

    private final short r(int i7) {
        int i8 = this.f4435x;
        return (short) (i8 <= 0 ? i7 << (-i8) : i7 >> i8);
    }

    public final int a() {
        return this.f4437z.f19180b;
    }

    public final fb c(int i7) {
        short[] sArr;
        j();
        byte[] bArrArray = this.f4422i.array();
        String str = this.f4414a;
        int i8 = this.f4419f;
        int i9 = this.f4420g;
        int i10 = this.f4416c;
        if (this.f4431t) {
            com.google.android.libraries.navigation.internal.afd.o oVar = this.f4423l;
            ar.q(oVar);
            int i11 = oVar.f20154b;
            short[] sArr2 = new short[i11];
            System.arraycopy(oVar.f20153a, 0, sArr2, 0, i11);
            sArr = sArr2;
        } else {
            sArr = null;
        }
        fb fbVar = new fb(str, new ex(bArrArray, i8, i10), i9, i7, sArr, this.f4434w, this.f4425n);
        h();
        return fbVar;
    }

    public final void d(ByteBuffer byteBuffer, float f7, float f8, float f9) {
        if (this.f4424m != 1) {
            byteBuffer.putFloat(p(f7));
            byteBuffer.putFloat(p(f8));
            if (this.f4430s) {
                return;
            }
            byteBuffer.putFloat(p(f9));
            return;
        }
        byteBuffer.putShort(r((int) f7));
        byteBuffer.putShort(r((int) f8));
        if (this.f4430s) {
            return;
        }
        byteBuffer.putShort(r((int) f9));
        byteBuffer.putShort((short) 0);
    }

    public final void e(int i7, int i8, int i9) {
        com.google.android.libraries.navigation.internal.afd.o oVar = this.f4423l;
        ar.q(oVar);
        oVar.i((short) i7);
        oVar.i((short) i8);
        oVar.i((short) i9);
        this.f4434w += 3;
    }

    public final void f(float f7, float f8, float f9, int i7, int i8) {
        this.f4422i.putFloat(f7);
        this.f4422i.putFloat(f8);
        this.f4422i.putFloat(f9);
        this.f4422i.putFloat(i7);
        this.f4422i.putFloat(i8);
        this.f4419f++;
    }

    public final void g(z zVar, float f7, float f8) {
        if (this.f4424m == 1) {
            this.f4422i.putShort(r(zVar.f3783a));
            this.f4422i.putShort(r(zVar.f3784b));
            if (!this.f4430s) {
                this.f4422i.putShort(this.f4429r ? r(zVar.f3785c) : (short) zVar.f3785c);
                this.f4422i.putShort((short) 0);
            }
        } else {
            this.f4422i.putFloat(q(zVar.f3783a));
            this.f4422i.putFloat(q(zVar.f3784b));
            if (!this.f4430s) {
                this.f4422i.putFloat(zVar.f3785c);
            }
        }
        this.f4422i.putFloat(f7);
        this.f4422i.putFloat(f8);
        this.f4419f++;
    }

    public final void h() {
        com.google.android.libraries.navigation.internal.afd.o oVar = this.f4423l;
        if (oVar != null) {
            oVar.clear();
        }
        this.f4434w = 0;
        this.f4419f = 0;
        this.f4437z.clear();
        this.f4422i = f4412j;
    }

    public final void i(byte[] bArr) {
        this.f4422i.put(bArr);
        this.f4419f += bArr.length / this.f4416c;
        j();
    }

    public final void j() {
        this.f4437z.c(this.f4419f);
    }

    public final void k() {
        this.f4422i.position(this.f4422i.position() - this.f4416c);
        this.f4422i.get(this.f4432u);
        this.f4422i.put(this.f4432u);
        this.f4419f++;
    }

    public final void l() {
        h();
        com.google.android.libraries.navigation.internal.gb.o oVar = f4413k;
        synchronized (oVar) {
            oVar.g(this);
        }
    }

    public final void m(int i7, byte[] bArr) {
        int i8 = this.f4433v + 2;
        while (i8 < bArr.length) {
            bArr[i8] = (byte) i7;
            i8 += this.f4416c;
        }
    }

    public final boolean n(int i7) {
        ByteBuffer byteBuffer = this.f4422i;
        ar.q(byteBuffer);
        if (byteBuffer.capacity() == 0) {
            this.f4422i = ByteBuffer.allocate(this.f4416c * i7).order(ByteOrder.nativeOrder());
            return true;
        }
        if (this.f4416c * i7 <= byteBuffer.capacity()) {
            return true;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(this.f4416c * i7).order(ByteOrder.nativeOrder());
        if (byteBuffer.position() != 0) {
            byteBuffer.rewind();
            byteBufferOrder.put(byteBuffer);
        }
        this.f4422i = byteBufferOrder;
        return false;
    }

    public final byte[] o(int i7) {
        int iN = i7 == 0 ? 0 : this.f4437z.n(i7 - 1);
        int iN2 = this.f4437z.n(i7);
        int i8 = this.f4416c;
        int i9 = i8 * iN;
        byte[] bArr = new byte[i8 * (iN2 - iN)];
        int iPosition = this.f4422i.position();
        this.f4422i.position(i9);
        this.f4422i.get(bArr);
        this.f4422i.position(iPosition);
        return bArr;
    }
}
