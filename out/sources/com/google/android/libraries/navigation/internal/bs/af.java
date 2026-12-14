package com.google.android.libraries.navigation.internal.bs;

import android.content.Context;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aco.ju;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.adh.dr;
import com.google.android.libraries.navigation.internal.adh.ee;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class af implements Serializable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final fu f20898l = fu.s(com.google.android.libraries.navigation.internal.acv.al.DRIVE, com.google.android.libraries.navigation.internal.acv.al.BICYCLE, com.google.android.libraries.navigation.internal.acv.al.WALK, com.google.android.libraries.navigation.internal.acv.al.TRANSIT, com.google.android.libraries.navigation.internal.acv.al.TAXI, com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER, new com.google.android.libraries.navigation.internal.acv.al[0]);
    private static final long serialVersionUID = 451564227077576556L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient ac f20899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acv.al f20900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final er f20901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final er f20902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ht.b f20903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ht.b f20904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f20905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ht.b f20906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f20907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f20908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f20909k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private transient er f20910m;

    public af(ae aeVar) {
        ac acVar = aeVar.f20887a;
        com.google.android.libraries.navigation.internal.ya.ar.q(acVar);
        this.f20899a = acVar;
        com.google.android.libraries.navigation.internal.acv.al alVar = aeVar.f20888b;
        com.google.android.libraries.navigation.internal.ya.ar.q(alVar);
        this.f20900b = alVar;
        er erVar = aeVar.f20889c;
        com.google.android.libraries.navigation.internal.ya.ar.q(erVar);
        this.f20901c = er.o(erVar);
        er erVar2 = aeVar.f20890d;
        this.f20902d = erVar2 != null ? er.o(erVar2) : lr.f40142a;
        com.google.android.libraries.navigation.internal.ht.b bVar = aeVar.f20891e;
        this.f20903e = bVar == null ? new com.google.android.libraries.navigation.internal.ht.b(hv.f17144a) : bVar;
        com.google.android.libraries.navigation.internal.ht.b bVar2 = aeVar.f20892f;
        this.f20904f = bVar2 == null ? new com.google.android.libraries.navigation.internal.ht.b(com.google.android.libraries.navigation.internal.aef.av.f16403a) : bVar2;
        this.f20905g = aeVar.f20893g;
        this.f20906h = aeVar.f20894h;
        this.f20907i = aeVar.f20895i;
        this.f20908j = aeVar.f20896j;
        this.f20909k = aeVar.f20897k;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        com.google.android.libraries.navigation.internal.adh.bi biVar;
        objectInputStream.defaultReadObject();
        ij ijVar = ij.f17216a;
        com.google.android.libraries.navigation.internal.adh.ar arVar = com.google.android.libraries.navigation.internal.adh.ar.f15069a;
        di diVar = di.f15213a;
        com.google.android.libraries.navigation.internal.adh.ar arVar2 = com.google.android.libraries.navigation.internal.adh.ar.f15069a;
        try {
            int i7 = objectInputStream.read();
            if (i7 == -1) {
                biVar = null;
            } else {
                int i8 = com.google.android.libraries.navigation.internal.adh.ac.f15036e;
                if ((i7 & 128) != 0) {
                    i7 &= 127;
                    int i9 = 7;
                    while (true) {
                        if (i9 < 32) {
                            int i10 = objectInputStream.read();
                            if (i10 == -1) {
                                throw new com.google.android.libraries.navigation.internal.adh.cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                            }
                            i7 |= (i10 & 127) << i9;
                            if ((i10 & 128) == 0) {
                                break;
                            } else {
                                i9 += 7;
                            }
                        } else {
                            while (true) {
                                if (i9 >= 64) {
                                    throw new com.google.android.libraries.navigation.internal.adh.cc("CodedInputStream encountered a malformed varint.");
                                }
                                int i11 = objectInputStream.read();
                                if (i11 == -1) {
                                    throw new com.google.android.libraries.navigation.internal.adh.cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                }
                                if ((i11 & 128) == 0) {
                                    break;
                                } else {
                                    i9 += 7;
                                }
                            }
                        }
                    }
                }
                com.google.android.libraries.navigation.internal.adh.ac acVarJ = com.google.android.libraries.navigation.internal.adh.ac.J(new com.google.android.libraries.navigation.internal.adh.a(objectInputStream, i7));
                com.google.android.libraries.navigation.internal.adh.bi biVarU = ijVar.u();
                try {
                    dr drVarB = di.f15213a.b(biVarU);
                    drVarB.h(biVarU, com.google.android.libraries.navigation.internal.adh.ad.p(acVarJ), arVar2);
                    drVarB.f(biVarU);
                    acVarJ.z(0);
                    biVar = biVarU;
                } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
                    if (!e7.f15145a) {
                        throw e7;
                    }
                    throw new com.google.android.libraries.navigation.internal.adh.cc(e7);
                } catch (ee e8) {
                    throw e8.a();
                } catch (IOException e9) {
                    if (!(e9.getCause() instanceof com.google.android.libraries.navigation.internal.adh.cc)) {
                        throw new com.google.android.libraries.navigation.internal.adh.cc(e9);
                    }
                    throw ((com.google.android.libraries.navigation.internal.adh.cc) e9.getCause());
                } catch (RuntimeException e10) {
                    if (!(e10.getCause() instanceof com.google.android.libraries.navigation.internal.adh.cc)) {
                        throw e10;
                    }
                    throw ((com.google.android.libraries.navigation.internal.adh.cc) e10.getCause());
                }
            }
            com.google.android.libraries.navigation.internal.adh.bi.I(biVar);
            this.f20899a = new ac((ij) biVar);
        } catch (com.google.android.libraries.navigation.internal.adh.cc e11) {
            if (!e11.f15145a) {
                throw e11;
            }
            throw new com.google.android.libraries.navigation.internal.adh.cc(e11);
        } catch (IOException e12) {
            throw new com.google.android.libraries.navigation.internal.adh.cc(e12);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        ij ijVar = this.f20899a.f20879a;
        int iP = ijVar.p();
        com.google.android.libraries.navigation.internal.adh.ah ahVar = new com.google.android.libraries.navigation.internal.adh.ah(objectOutputStream, com.google.android.libraries.navigation.internal.adh.ai.N(com.google.android.libraries.navigation.internal.adh.ai.W(iP) + iP));
        ahVar.w(iP);
        ijVar.aI(ahVar);
        ahVar.aw();
    }

    public final com.google.android.libraries.navigation.internal.acv.al a() {
        jy jyVar = c().f17150f;
        if (jyVar == null) {
            jyVar = jy.f14297a;
        }
        int iA = ju.a(jyVar.f14301d);
        if (iA == 0) {
            iA = ju.f14288a;
        }
        if (iA == ju.f14289b) {
            com.google.android.libraries.navigation.internal.acv.al alVarB = b(0);
            if (alVarB == com.google.android.libraries.navigation.internal.acv.al.WALK) {
                for (int i7 = 1; i7 < this.f20899a.c(); i7++) {
                    com.google.android.libraries.navigation.internal.acv.al alVarB2 = b(i7);
                    com.google.android.libraries.navigation.internal.acv.al alVar = com.google.android.libraries.navigation.internal.acv.al.TRANSIT;
                    if (alVarB2 == alVar) {
                        alVarB = alVar;
                        break;
                    }
                }
            }
            if (alVarB != null && f20898l.contains(alVarB)) {
                return alVarB;
            }
        }
        return this.f20900b;
    }

    public final com.google.android.libraries.navigation.internal.acv.al b(int i7) {
        ac acVar = this.f20899a;
        if (acVar == null || i7 >= acVar.c()) {
            return null;
        }
        com.google.android.libraries.navigation.internal.acv.al alVarB = com.google.android.libraries.navigation.internal.acv.al.b(this.f20899a.e(i7).f().f14138c);
        return alVarB == null ? com.google.android.libraries.navigation.internal.acv.al.DRIVE : alVarB;
    }

    public final hv c() {
        hv hvVar = hv.f17144a;
        return (hv) this.f20903e.d((dg) hvVar.H(7), hvVar);
    }

    public final synchronized List d(Context context) {
        int i7;
        try {
            if (this.f20910m == null) {
                int iC = this.f20899a.c();
                em emVar = new em();
                int i8 = 0;
                while (i8 < iC) {
                    boolean z6 = true;
                    com.google.android.libraries.navigation.internal.ya.ar.a(i8 >= 0);
                    if (i8 >= this.f20899a.c()) {
                        z6 = false;
                    }
                    com.google.android.libraries.navigation.internal.ya.ar.a(z6);
                    bd bdVar = null;
                    if (this.f20899a == null) {
                        i7 = i8;
                    } else {
                        long j7 = this.f20909k ? this.f20905g : 0L;
                        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DirectionsStorageItem.createRouteDescription()");
                        try {
                            i7 = i8;
                            ba baVarAb = bd.ab(this.f20899a, this.f20905g, j7, i8, context, 0, this.f20901c, this.f20902d, false, c());
                            if (baVarAb != null) {
                                bdVar = new bd(baVarAb);
                            }
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            if (dVarB == null) {
                                throw th;
                            }
                            try {
                                Trace.endSection();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    }
                    bd bdVar2 = bdVar;
                    if (bdVar2 != null) {
                        emVar.h(bdVar2);
                    }
                    i8 = i7 + 1;
                }
                this.f20910m = emVar.g();
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return this.f20910m;
    }
}
