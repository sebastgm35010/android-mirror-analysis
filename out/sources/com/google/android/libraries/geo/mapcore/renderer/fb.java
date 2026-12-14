package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class fb {
    private final int A;
    private final int B;
    private boolean C;
    private boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f5054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private br f5056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private bm f5057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f5059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f5060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f5061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f5062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f5063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f5064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f5065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f5066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private fa f5067p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private short[] f5068q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private bs f5069r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private bs f5070s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5071t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5072u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f5073v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f5074w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f5075x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f5076y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f5077z;

    public fb(String str, fa faVar, int i7, int i8, short[] sArr, int i9, bm bmVar) {
        int i10 = 0;
        this.f5058g = 0;
        bs bsVar = bs.f4679a;
        this.f5071t = -1;
        this.f5072u = -1;
        this.C = false;
        this.D = false;
        this.f5052a = str;
        this.f5067p = faVar;
        int i11 = faVar.f5050b;
        this.f5053b = i11;
        this.f5054c = i7;
        this.f5066o = i8;
        int i12 = faVar.f5051c;
        this.f5073v = i12;
        this.f5069r = bsVar;
        this.f5068q = sArr;
        this.f5059h = i9;
        this.f5070s = bsVar;
        int i13 = i9 + i9;
        this.f5055d = (i11 * i12) + i13;
        boolean z6 = (i7 & 2) != 0;
        this.f5061j = z6;
        int i14 = i7 & 1;
        this.f5060i = 1 == i14;
        boolean z7 = (i7 & 8) != 0;
        this.f5063l = z7;
        boolean z8 = (i7 & 32) != 0;
        this.f5064m = z8;
        boolean z9 = (i7 & 16) != 0;
        this.f5062k = z9;
        int i15 = i7 & 64;
        this.f5065n = i15 != 0;
        if (i14 != 0) {
            i10 = (i15 == 0 ? 3 : 2) * 4;
        } else if (z6) {
            int i16 = i15 != 0 ? 2 : 4;
            i10 = i16 + i16;
        }
        if (z7) {
            this.f5075x = i10;
            i10 += 16;
        } else if (z8) {
            this.f5075x = i10;
            i10 += 4;
        } else {
            this.f5075x = -1;
        }
        if (z9) {
            this.f5074w = i10;
            i10 += 8;
        } else {
            this.f5074w = -1;
        }
        if ((i7 & 2176) != 0) {
            this.f5076y = i10;
            i10 += 4;
        } else {
            this.f5076y = -1;
        }
        if ((i7 & com.umeng.analytics.pro.q.a.f46507k) != 0) {
            this.f5077z = i10;
            i10 += 4;
        } else {
            this.f5077z = -1;
        }
        if ((i7 & 8704) != 0) {
            this.A = i10;
            i10 += 4;
        } else {
            this.A = -1;
        }
        if ((i7 & 17408) != 0) {
            this.B = i10;
            i10 += 4;
        } else {
            this.B = -1;
        }
        if (i10 != i12) {
            throw new IllegalArgumentException("Mismatched vertex format and vertex size bytes");
        }
        if (bmVar != null) {
            this.f5057f = bmVar;
            this.f5071t = bmVar.g(bl.f4634a, i12 * i11);
            if (sArr != null) {
                this.f5072u = bmVar.g(bl.f4635b, i13);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000c  */
    private static int f(int i7) {
        int i8;
        int i9 = i7 & 64;
        if ((i7 & 1) != 0) {
            if (i9 != 0) {
                i8 = 8;
            } else {
                i8 = 12;
            }
        } else if ((i7 & 2) == 0) {
            i8 = 0;
        } else if (i9 != 0) {
            i8 = 4;
        } else {
            i8 = 8;
        }
        int i10 = (i7 & 8) != 0 ? 16 : 0;
        int i11 = (i7 & 32) != 0 ? 4 : 0;
        int i12 = (i7 & 16) == 0 ? 0 : 8;
        int i13 = (i7 & 2176) != 0 ? 4 : 0;
        return i8 + i10 + i11 + i12 + i13 + ((i7 & com.umeng.analytics.pro.q.a.f46507k) != 0 ? 4 : 0) + ((i7 & 8704) != 0 ? 4 : 0) + ((i7 & 17408) == 0 ? 0 : 4);
    }

    public final void a() {
        br brVar = this.f5056e;
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        if (this.f5069r.b()) {
            bs bsVar = brVar.f4659e;
            bs bsVar2 = this.f5069r;
            if (bsVar == bsVar2 && brVar.f4660f == this.f5070s) {
                return;
            }
            brVar.k(bsVar2);
            int i7 = this.f5069r.f4684f;
            if (this.f5070s.b()) {
                brVar.i(this.f5070s);
            }
            brVar.o(0);
            brVar.n(1);
            if (this.f5063l || this.f5064m) {
                brVar.o(2);
            } else {
                brVar.n(2);
            }
            if (this.f5062k) {
                brVar.o(3);
            } else {
                brVar.n(3);
            }
            if (this.f5060i) {
                GLES20.glVertexAttribPointer(0, true != this.f5065n ? 3 : 2, 5126, false, this.f5073v, i7);
            } else if (this.f5061j) {
                GLES20.glVertexAttribPointer(0, true != this.f5065n ? 3 : 2, 5122, false, this.f5073v, i7);
            }
            if (this.f5063l) {
                GLES20.glVertexAttribPointer(2, 4, 5126, false, this.f5073v, i7 + this.f5075x);
            }
            if (this.f5064m) {
                GLES20.glVertexAttribPointer(2, 4, 5121, true, this.f5073v, i7 + this.f5075x);
            }
            if (this.f5062k) {
                GLES20.glVertexAttribPointer(3, 2, 5126, true, this.f5073v, i7 + this.f5074w);
            }
            int i8 = this.f5054c;
            if ((i8 & 2176) == 0) {
                brVar.n(4);
            } else if ((i8 & 128) != 0) {
                brVar.o(4);
                GLES20.glVertexAttribPointer(4, 4, 5121, false, this.f5073v, i7 + this.f5076y);
            } else {
                brVar.o(4);
                GLES20.glVertexAttribPointer(4, 1, 5126, false, this.f5073v, i7 + this.f5076y);
            }
            int i9 = this.f5054c;
            if ((i9 & com.umeng.analytics.pro.q.a.f46507k) == 0) {
                brVar.n(5);
            } else if ((i9 & 256) != 0) {
                brVar.o(5);
                GLES20.glVertexAttribPointer(5, 4, 5121, false, this.f5073v, i7 + this.f5077z);
            } else {
                brVar.o(5);
                GLES20.glVertexAttribPointer(5, 1, 5126, false, this.f5073v, i7 + this.f5077z);
            }
            int i10 = this.f5054c;
            if ((i10 & 8704) == 0) {
                brVar.n(6);
            } else if ((i10 & 512) != 0) {
                brVar.o(6);
                GLES20.glVertexAttribPointer(6, 4, 5121, false, this.f5073v, i7 + this.A);
            } else {
                brVar.o(6);
                GLES20.glVertexAttribPointer(6, 1, 5126, false, this.f5073v, i7 + this.A);
            }
            int i11 = this.f5054c;
            if ((i11 & 17408) == 0) {
                brVar.n(7);
            } else if ((i11 & 1024) != 0) {
                brVar.o(7);
                GLES20.glVertexAttribPointer(7, 4, 5121, false, this.f5073v, i7 + this.B);
            } else {
                brVar.o(7);
                GLES20.glVertexAttribPointer(7, 1, 5126, false, this.f5073v, i7 + this.B);
            }
        }
    }

    public final void b() {
        br brVar = this.f5056e;
        com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
        if (this.f5070s.b()) {
            brVar.Q(this.f5066o, this.f5059h, this.f5070s.f4684f);
        } else {
            brVar.P(this.f5066o, this.f5053b);
        }
    }

    public final void c(br brVar) {
        int i7 = this.f5058g + 1;
        this.f5058g = i7;
        if (i7 == 1) {
            this.f5056e = brVar;
            if (this.D && this.C) {
                return;
            }
            this.D = true;
            bm bmVar = this.f5057f;
            if (bmVar == null) {
                fa faVar = this.f5067p;
                short[] sArr = this.f5068q;
                if (faVar != null) {
                    this.f5069r = faVar.a(brVar, this.f5052a);
                }
                if (sArr != null) {
                    bs bsVarD = brVar.d(this.f5052a);
                    this.f5070s = bsVarD;
                    brVar.i(bsVarD);
                    brVar.N(sArr, sArr.length, 35044);
                }
            } else {
                fa faVar2 = this.f5067p;
                short[] sArr2 = this.f5068q;
                if (faVar2 != null) {
                    this.f5069r = faVar2.b(brVar, this.f5052a, bmVar, this.f5071t);
                }
                if (sArr2 != null) {
                    this.f5070s = bmVar.f(this.f5072u, brVar, this.f5052a, sArr2, sArr2.length);
                }
            }
            if (this.C) {
                this.f5067p = null;
                this.f5068q = null;
            }
        }
    }

    public final void d(boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f5058g > 0);
        int i7 = this.f5058g - 1;
        this.f5058g = i7;
        if (i7 == 0) {
            bm bmVar = this.f5057f;
            if (bmVar == null) {
                if (!z6) {
                    br brVar = this.f5056e;
                    com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
                    if (this.f5069r.b()) {
                        brVar.l(this.f5069r);
                    }
                    if (this.f5070s.b()) {
                        brVar.l(this.f5070s);
                    }
                }
            } else if (z6) {
                bmVar.b();
            } else {
                br brVar2 = this.f5056e;
                com.google.android.libraries.navigation.internal.ya.ar.q(brVar2);
                if (this.f5069r.b()) {
                    bmVar.a(brVar2, this.f5069r);
                }
                if (this.f5070s.b()) {
                    bmVar.a(brVar2, this.f5070s);
                }
            }
            bs bsVar = bs.f4679a;
            this.f5069r = bsVar;
            this.f5070s = bsVar;
            this.f5056e = null;
        }
    }

    public final void e(boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.k(!this.D);
        this.C = z6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fb)) {
            return false;
        }
        fb fbVar = (fb) obj;
        return this.f5069r == fbVar.f5069r && this.f5070s == fbVar.f5070s;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5069r, this.f5070s});
    }

    public fb(String str, float[] fArr, int i7, int i8, bm bmVar) {
        this(str, new ey(fArr, (fArr.length * 4) / f(i7), f(i7)), i7, i8, (short[]) null, 0, bmVar);
    }

    public fb(String str, int[] iArr, int i7, int i8, int i9, int i10, bm bmVar) {
        this(str, new ez(iArr, i7, i10), i8, i9, (short[]) null, 0, bmVar);
    }
}
