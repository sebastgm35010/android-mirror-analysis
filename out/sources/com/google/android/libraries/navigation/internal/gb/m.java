package com.google.android.libraries.navigation.internal.gb;

import com.google.android.libraries.navigation.internal.afb.bu;
import com.google.android.libraries.navigation.internal.afb.dn;
import com.google.android.libraries.navigation.internal.afb.dq;
import com.google.android.libraries.navigation.internal.afb.dr;
import com.google.android.libraries.navigation.internal.afb.du;
import com.google.android.libraries.navigation.internal.afc.gw;

/* JADX INFO: loaded from: classes4.dex */
public class m implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24696b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gb.m");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f24698c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wo.b f24702g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private du f24699d = new du();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bu f24700e = new bu();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f24697a = 96;

    public m(l lVar, f fVar) {
        this.f24698c = fVar;
        com.google.android.libraries.navigation.internal.wo.b bVarE = com.google.android.libraries.navigation.internal.wo.b.e(lVar);
        this.f24702g = bVarE;
        if (fVar != null) {
            fVar.c(this, bVarE);
        }
    }

    private final synchronized Object j(long j7) {
        Object objB;
        objB = this.f24699d.b(j7);
        if (objB != null) {
            this.f24701f -= this.f24700e.b(j7);
            g(objB);
        }
        return objB;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final String a() {
        return "numItems: " + c() + " measuredSize: " + b();
    }

    public final synchronized int b() {
        return this.f24701f;
    }

    public final synchronized int c() {
        return this.f24699d.f19445k;
    }

    public final synchronized Object d(long j7) {
        long j8;
        du duVar = this.f24699d;
        Object obj = null;
        if (j7 != 0) {
            long[] jArr = duVar.f19435a;
            int iG = duVar.f19437c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
            long j9 = jArr[iG];
            if (j9 != 0) {
                if (j7 == j9) {
                    duVar.z(iG);
                    obj = duVar.f19436b[iG];
                } else {
                    do {
                        iG = (iG + 1) & duVar.f19437c;
                        j8 = jArr[iG];
                        if (j8 == 0) {
                        }
                    } while (j7 != j8);
                    duVar.z(iG);
                    obj = duVar.f19436b[iG];
                }
            }
        } else if (duVar.f19438d) {
            duVar.z(duVar.f19442h);
            return duVar.f19436b[duVar.f19442h];
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:30:0x009c, B:32:0x00a9, B:34:0x00b2, B:33:0x00ad, B:10:0x001e, B:22:0x0056, B:24:0x0062, B:26:0x0089, B:28:0x0092, B:25:0x006d, B:11:0x0023, B:15:0x0037, B:16:0x003f, B:20:0x004d), top: B:39:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:30:0x009c, B:32:0x00a9, B:34:0x00b2, B:33:0x00ad, B:10:0x001e, B:22:0x0056, B:24:0x0062, B:26:0x0089, B:28:0x0092, B:25:0x006d, B:11:0x0023, B:15:0x0037, B:16:0x003f, B:20:0x004d), top: B:39:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0092 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x000e, B:30:0x009c, B:32:0x00a9, B:34:0x00b2, B:33:0x00ad, B:10:0x001e, B:22:0x0056, B:24:0x0062, B:26:0x0089, B:28:0x0092, B:25:0x006d, B:11:0x0023, B:15:0x0037, B:16:0x003f, B:20:0x004d), top: B:39:0x0001 }] */
    public final synchronized void e(long j7, Object obj) {
        int i7;
        Object objW;
        int i8;
        int i9;
        try {
            du duVar = this.f24699d;
            if (j7 != 0) {
                long[] jArr = duVar.f19435a;
                int iG = duVar.f19437c & ((int) com.google.android.libraries.navigation.internal.aew.e.g(j7));
                long j8 = jArr[iG];
                if (j8 != 0) {
                    if (j8 == j7) {
                        duVar.z(iG);
                        objW = duVar.w(iG, obj);
                    } else {
                        while (true) {
                            iG = (iG + 1) & duVar.f19437c;
                            long j9 = jArr[iG];
                            if (j9 != 0) {
                                if (j9 == j7) {
                                    duVar.z(iG);
                                    objW = duVar.w(iG, obj);
                                }
                            }
                        }
                    }
                }
                i7 = iG;
                duVar.f19435a[i7] = j7;
                duVar.f19436b[i7] = obj;
                i8 = duVar.f19445k;
                if (i8 == 0) {
                    duVar.f19440f = i7;
                    duVar.f19439e = i7;
                    duVar.f19441g[i7] = -1;
                } else {
                    long[] jArr2 = duVar.f19441g;
                    int i10 = duVar.f19440f;
                    long j10 = jArr2[i10];
                    jArr2[i10] = j10 ^ (((((long) i7) & 4294967295L) ^ j10) & 4294967295L);
                    jArr2[i7] = ((((long) i10) & 4294967295L) << 32) | 4294967295L;
                    duVar.f19440f = i7;
                }
                i9 = i8 + 1;
                duVar.f19445k = i9;
                if (i8 >= duVar.f19443i) {
                    duVar.A(com.google.android.libraries.navigation.internal.aew.e.a(i9, 0.75f));
                }
                objW = null;
            } else if (duVar.f19438d) {
                duVar.z(duVar.f19442h);
                objW = duVar.w(duVar.f19442h, obj);
            } else {
                duVar.f19438d = true;
                i7 = duVar.f19442h;
                duVar.f19435a[i7] = j7;
                duVar.f19436b[i7] = obj;
                i8 = duVar.f19445k;
                if (i8 == 0) {
                    duVar.f19440f = i7;
                    duVar.f19439e = i7;
                    duVar.f19441g[i7] = -1;
                } else {
                    long[] jArr3 = duVar.f19441g;
                    int i11 = duVar.f19440f;
                    long j11 = jArr3[i11];
                    jArr3[i11] = j11 ^ (((((long) i7) & 4294967295L) ^ j11) & 4294967295L);
                    jArr3[i7] = ((((long) i11) & 4294967295L) << 32) | 4294967295L;
                    duVar.f19440f = i7;
                }
                i9 = i8 + 1;
                duVar.f19445k = i9;
                if (i8 >= duVar.f19443i) {
                    duVar.A(com.google.android.libraries.navigation.internal.aew.e.a(i9, 0.75f));
                }
                objW = null;
            }
            this.f24701f -= this.f24700e.a(j7, 1);
            if (objW != null) {
                g(objW);
            } else {
                f(95);
            }
            this.f24701f++;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(int i7) {
        try {
            if (i7 != 0) {
                while (!this.f24699d.isEmpty() && this.f24701f > i7) {
                    i(this.f24699d.p());
                }
                return;
            }
            this.f24700e = new bu();
            if (!this.f24699d.isEmpty()) {
                gw gwVarAQ = ((dr) this.f24699d.l()).aQ();
                while (gwVarAQ.hasNext()) {
                    dq next = ((dn) gwVarAQ).next();
                    next.getKey();
                    g(next.getValue());
                    next.getKey();
                    next.getValue();
                }
            }
            this.f24699d = new du();
            this.f24701f = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void g(Object obj) {
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final synchronized void h(float f7) {
        float f8 = 0.5f;
        if (f7 < 0.0f) {
            try {
                ((com.google.android.libraries.navigation.internal.ye.h) f24696b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(472)).s("fraction %f < 0", Float.valueOf(f7));
                f7 = 0.5f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f7 > 1.0f) {
            ((com.google.android.libraries.navigation.internal.ye.h) f24696b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(471)).s("fraction %f > 1", Float.valueOf(f7));
        } else {
            f8 = f7;
        }
        f((int) (b() * f8));
        du duVar = this.f24699d;
        duVar.E(duVar.f19445k);
        bu buVar = this.f24700e;
        buVar.z(buVar.f19346h);
    }

    public final synchronized void i(long j7) {
        j(j7);
    }
}
