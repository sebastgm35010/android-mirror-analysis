package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import com.google.android.datatransport.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class hz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6960a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f6962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final hx f6964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.ys.bc f6965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final hy f6966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final hu f6967h;

    public hz(hx hxVar, hu huVar, Executor executor, hy hyVar) {
        new ArrayList();
        this.f6961b = false;
        com.google.android.libraries.navigation.internal.aad.s.a(true, "Delay cannot be 0");
        this.f6964e = hxVar;
        this.f6967h = huVar;
        this.f6962c = executor;
        this.f6966g = hyVar;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0190  */
    /* JADX WARN: Code duplicated, block: B:78:0x019a  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a5  */
    @Override // java.lang.Runnable
    public final void run() {
        int size;
        com.google.android.libraries.navigation.internal.aav.b[] bVarArr;
        int i7;
        int i8;
        com.google.android.libraries.navigation.internal.ys.bc bcVar;
        int i9;
        try {
            Thread.sleep(2000L);
            if (this.f6965f == null) {
                ht htVar = (ht) this.f6964e;
                Context context = htVar.f6948a;
                com.google.android.libraries.navigation.internal.ku.aj ajVarA = com.google.android.libraries.navigation.internal.ku.aj.a(context);
                com.google.android.libraries.navigation.internal.ku.h hVar = com.google.android.libraries.navigation.internal.ku.h.f27870a;
                com.google.android.libraries.navigation.internal.ys.av avVar = (com.google.android.libraries.navigation.internal.ys.av) com.google.android.libraries.navigation.internal.ys.bc.f40705a.q();
                boolean zC = com.google.android.libraries.navigation.internal.aeo.g.c();
                com.google.android.libraries.navigation.internal.vy.c cVar = htVar.f6951d;
                if (zC) {
                    try {
                        String str = (String) ((com.google.android.libraries.navigation.internal.ze.bc) cVar.a()).f42322b;
                        if (!str.isEmpty()) {
                            com.google.android.libraries.navigation.internal.adq.a aVar = (com.google.android.libraries.navigation.internal.adq.a) com.google.android.libraries.navigation.internal.adq.b.f15521a.q();
                            if (!aVar.f15117b.G()) {
                                aVar.x();
                            }
                            com.google.android.libraries.navigation.internal.adq.b bVar = (com.google.android.libraries.navigation.internal.adq.b) aVar.f15117b;
                            bVar.f15523b |= 2;
                            bVar.f15524c = str;
                            if (!avVar.f15117b.G()) {
                                avVar.x();
                            }
                            com.google.android.libraries.navigation.internal.ys.bc bcVar2 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                            com.google.android.libraries.navigation.internal.adq.b bVar2 = (com.google.android.libraries.navigation.internal.adq.b) aVar.v();
                            bVar2.getClass();
                            bcVar2.f40729x = bVar2;
                            bcVar2.f40707b |= 1073741824;
                        }
                    } catch (InterruptedException | ExecutionException unused) {
                        com.google.android.libraries.navigation.internal.aad.p.f(hw.f6956a, 6);
                    }
                }
                if (!avVar.f15117b.G()) {
                    avVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = avVar.f15117b;
                com.google.android.libraries.navigation.internal.ys.bc bcVar3 = (com.google.android.libraries.navigation.internal.ys.bc) biVar;
                bcVar3.f40707b |= 2;
                bcVar3.f40709d = BuildConfig.VERSION_NAME;
                if (!biVar.G()) {
                    avVar.x();
                }
                dz dzVar = htVar.f6952e;
                com.google.android.libraries.navigation.internal.ys.bc bcVar4 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                bcVar4.f40707b |= 1;
                bcVar4.f40708c = 1;
                if (dzVar != null) {
                    String strA = dzVar.a();
                    if (!avVar.f15117b.G()) {
                        avVar.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar5 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                    strA.getClass();
                    bcVar5.f40707b |= 4194304;
                    bcVar5.f40725t = strA;
                }
                String str2 = htVar.f6949b;
                com.google.android.libraries.navigation.internal.aeo.d.c();
                int iHashCode = str2.hashCode();
                if (iHashCode != 71) {
                    if (iHashCode != 72) {
                        if (iHashCode != 76) {
                            if (iHashCode == 80 && str2.equals("P")) {
                                int i10 = com.google.android.libraries.navigation.internal.ys.az.f40695g;
                                if (!avVar.f15117b.G()) {
                                    avVar.x();
                                }
                                com.google.android.libraries.navigation.internal.ys.bc bcVar6 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                                int i11 = i10 - 1;
                                if (i10 == 0) {
                                    throw null;
                                }
                                bcVar6.f40710e = i11;
                                bcVar6.f40707b |= 4;
                            } else {
                                i8 = com.google.android.libraries.navigation.internal.ys.az.f40689a;
                                if (!avVar.f15117b.G()) {
                                    avVar.x();
                                }
                                bcVar = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                                i9 = i8 - 1;
                                if (i8 != 0) {
                                    throw null;
                                }
                                bcVar.f40710e = i9;
                                bcVar.f40707b |= 4;
                            }
                        } else if (str2.equals("L")) {
                            int i12 = com.google.android.libraries.navigation.internal.ys.az.f40696h;
                            if (!avVar.f15117b.G()) {
                                avVar.x();
                            }
                            com.google.android.libraries.navigation.internal.ys.bc bcVar7 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                            int i13 = i12 - 1;
                            if (i12 == 0) {
                                throw null;
                            }
                            bcVar7.f40710e = i13;
                            bcVar7.f40707b |= 4;
                        } else {
                            i8 = com.google.android.libraries.navigation.internal.ys.az.f40689a;
                            if (!avVar.f15117b.G()) {
                                avVar.x();
                            }
                            bcVar = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                            i9 = i8 - 1;
                            if (i8 != 0) {
                                throw null;
                            }
                            bcVar.f40710e = i9;
                            bcVar.f40707b |= 4;
                        }
                    } else if (str2.equals("H")) {
                        int i14 = com.google.android.libraries.navigation.internal.ys.az.f40697i;
                        if (!avVar.f15117b.G()) {
                            avVar.x();
                        }
                        com.google.android.libraries.navigation.internal.ys.bc bcVar8 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                        int i15 = i14 - 1;
                        if (i14 == 0) {
                            throw null;
                        }
                        bcVar8.f40710e = i15;
                        bcVar8.f40707b |= 4;
                    } else {
                        i8 = com.google.android.libraries.navigation.internal.ys.az.f40689a;
                        if (!avVar.f15117b.G()) {
                            avVar.x();
                        }
                        bcVar = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                        i9 = i8 - 1;
                        if (i8 != 0) {
                            throw null;
                        }
                        bcVar.f40710e = i9;
                        bcVar.f40707b |= 4;
                    }
                } else if (str2.equals("G")) {
                    int i16 = com.google.android.libraries.navigation.internal.ys.az.f40690b;
                    if (!avVar.f15117b.G()) {
                        avVar.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar9 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                    int i17 = i16 - 1;
                    if (i16 == 0) {
                        throw null;
                    }
                    bcVar9.f40710e = i17;
                    bcVar9.f40707b |= 4;
                } else {
                    i8 = com.google.android.libraries.navigation.internal.ys.az.f40689a;
                    if (!avVar.f15117b.G()) {
                        avVar.x();
                    }
                    bcVar = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                    i9 = i8 - 1;
                    if (i8 != 0) {
                        throw null;
                    }
                    bcVar.f40710e = i9;
                    bcVar.f40707b |= 4;
                }
                String packageName = context.getPackageName();
                PackageInfo packageInfoA = com.google.android.libraries.navigation.internal.aae.x.f6204b.a(context, packageName);
                if (!avVar.f15117b.G()) {
                    avVar.x();
                }
                com.google.android.libraries.navigation.internal.ys.bc bcVar10 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                packageName.getClass();
                bcVar10.f40707b |= 8;
                bcVar10.f40711f = packageName;
                int i18 = packageInfoA.versionCode;
                if (!avVar.f15117b.G()) {
                    avVar.x();
                }
                com.google.android.libraries.navigation.internal.ys.bc bcVar11 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                bcVar11.f40707b |= 16;
                bcVar11.f40712g = i18;
                String strB = com.google.android.libraries.navigation.internal.aad.d.f6088a.b(context, packageName);
                if (!avVar.f15117b.G()) {
                    avVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar2 = avVar.f15117b;
                com.google.android.libraries.navigation.internal.ys.bc bcVar12 = (com.google.android.libraries.navigation.internal.ys.bc) biVar2;
                bcVar12.f40707b |= 256;
                bcVar12.f40715j = strB;
                if (com.google.android.libraries.navigation.internal.aad.e.f6098h) {
                    int i19 = com.google.android.libraries.navigation.internal.ys.ax.f40684d;
                    if (!biVar2.G()) {
                        avVar.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar13 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                    int i20 = i19 - 1;
                    if (i19 == 0) {
                        throw null;
                    }
                    bcVar13.f40716k = i20;
                    bcVar13.f40707b |= 512;
                } else if (com.google.android.libraries.navigation.internal.aad.e.f6091a) {
                    int i21 = com.google.android.libraries.navigation.internal.ys.ax.f40683c;
                    if (!biVar2.G()) {
                        avVar.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar14 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                    int i22 = i21 - 1;
                    if (i21 == 0) {
                        throw null;
                    }
                    bcVar14.f40716k = i22;
                    bcVar14.f40707b |= 512;
                } else {
                    int i23 = com.google.android.libraries.navigation.internal.ys.ax.f40682b;
                    if (!biVar2.G()) {
                        avVar.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar15 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                    int i24 = i23 - 1;
                    if (i23 == 0) {
                        throw null;
                    }
                    bcVar15.f40716k = i24;
                    bcVar15.f40707b |= 512;
                }
                boolean zC2 = ajVarA.c(packageName);
                if (!avVar.f15117b.G()) {
                    avVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar3 = avVar.f15117b;
                com.google.android.libraries.navigation.internal.ys.bc bcVar16 = (com.google.android.libraries.navigation.internal.ys.bc) biVar3;
                bcVar16.f40707b |= 2048;
                bcVar16.f40717l = zC2;
                if (!biVar3.G()) {
                    avVar.x();
                }
                com.google.android.libraries.navigation.internal.ys.bc bcVar17 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                bcVar17.f40707b |= 32;
                bcVar17.f40713h = 0;
                int iA = com.google.android.libraries.navigation.internal.ku.ai.a(context);
                if (!avVar.f15117b.G()) {
                    avVar.x();
                }
                com.google.android.libraries.navigation.internal.ys.bc bcVar18 = (com.google.android.libraries.navigation.internal.ys.bc) avVar.f15117b;
                bcVar18.f40707b |= 64;
                bcVar18.f40714i = iA;
                this.f6965f = (com.google.android.libraries.navigation.internal.ys.bc) avVar.v();
            }
            synchronized (this) {
                size = this.f6960a.size();
                bVarArr = new com.google.android.libraries.navigation.internal.aav.b[size];
                this.f6960a.toArray(bVarArr);
                this.f6960a.clear();
                i7 = this.f6963d;
                this.f6963d = 0;
                com.google.android.libraries.navigation.internal.aeo.d.n();
                this.f6961b = false;
            }
            if (i7 != 0) {
                com.google.android.libraries.navigation.internal.ys.bg bgVar = this.f6965f.f40726u;
                if (bgVar == null) {
                    bgVar = com.google.android.libraries.navigation.internal.ys.bg.f40736a;
                }
                int iA2 = com.google.android.libraries.navigation.internal.ys.bf.a(bgVar.f40739c);
                if (iA2 == 0) {
                    iA2 = com.google.android.libraries.navigation.internal.ys.bf.f40731a;
                }
                if (iA2 != i7) {
                    com.google.android.libraries.navigation.internal.ys.bc bcVar19 = this.f6965f;
                    com.google.android.libraries.navigation.internal.ys.bg bgVar2 = bcVar19.f40726u;
                    if (bgVar2 == null) {
                        bgVar2 = com.google.android.libraries.navigation.internal.ys.bg.f40736a;
                    }
                    com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) bcVar19.H(5);
                    bbVar.z(bcVar19);
                    com.google.android.libraries.navigation.internal.ys.av avVar2 = (com.google.android.libraries.navigation.internal.ys.av) bbVar;
                    com.google.android.libraries.navigation.internal.adh.bb bbVar2 = (com.google.android.libraries.navigation.internal.adh.bb) bgVar2.H(5);
                    bbVar2.z(bgVar2);
                    com.google.android.libraries.navigation.internal.ys.bd bdVar = (com.google.android.libraries.navigation.internal.ys.bd) bbVar2;
                    if (!bdVar.f15117b.G()) {
                        bdVar.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bg bgVar3 = (com.google.android.libraries.navigation.internal.ys.bg) bdVar.f15117b;
                    bgVar3.f40739c = i7 - 1;
                    bgVar3.f40738b |= 8;
                    if (!avVar2.f15117b.G()) {
                        avVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar20 = (com.google.android.libraries.navigation.internal.ys.bc) avVar2.f15117b;
                    com.google.android.libraries.navigation.internal.ys.bg bgVar4 = (com.google.android.libraries.navigation.internal.ys.bg) bdVar.v();
                    bgVar4.getClass();
                    bcVar20.f40726u = bgVar4;
                    bcVar20.f40707b |= 8388608;
                    this.f6965f = (com.google.android.libraries.navigation.internal.ys.bc) avVar2.v();
                }
            }
            HashMap map = new HashMap();
            for (int i25 = 0; i25 < size; i25++) {
                com.google.android.libraries.navigation.internal.aav.b bVar3 = bVarArr[i25];
                com.google.android.libraries.navigation.internal.ys.av avVar3 = (com.google.android.libraries.navigation.internal.ys.av) map.get(bVar3);
                if (avVar3 != null) {
                    com.google.android.libraries.navigation.internal.adh.bi biVar4 = avVar3.f15117b;
                    int i26 = ((com.google.android.libraries.navigation.internal.ys.bc) biVar4).f40708c + 1;
                    if (!biVar4.G()) {
                        avVar3.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar21 = (com.google.android.libraries.navigation.internal.ys.bc) avVar3.f15117b;
                    bcVar21.f40707b |= 1;
                    bcVar21.f40708c = i26;
                } else {
                    com.google.android.libraries.navigation.internal.ys.bc bcVar22 = this.f6965f;
                    com.google.android.libraries.navigation.internal.adh.bb bbVar3 = (com.google.android.libraries.navigation.internal.adh.bb) bcVar22.H(5);
                    bbVar3.z(bcVar22);
                    com.google.android.libraries.navigation.internal.ys.av avVar4 = (com.google.android.libraries.navigation.internal.ys.av) bbVar3;
                    if (!avVar4.f15117b.G()) {
                        avVar4.x();
                    }
                    com.google.android.libraries.navigation.internal.ys.bc bcVar23 = (com.google.android.libraries.navigation.internal.ys.bc) avVar4.f15117b;
                    com.google.android.libraries.navigation.internal.ys.bc bcVar24 = com.google.android.libraries.navigation.internal.ys.bc.f40705a;
                    bcVar23.f40718m = bVar3.fS;
                    bcVar23.f40707b |= 8192;
                    map.put(bVar3, avVar4);
                }
            }
            ArrayList<com.google.android.libraries.navigation.internal.ys.bc> arrayList = new ArrayList();
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                arrayList.add((com.google.android.libraries.navigation.internal.ys.bc) ((com.google.android.libraries.navigation.internal.ys.av) it.next()).v());
            }
            com.google.android.libraries.navigation.internal.aeo.d.n();
            hu huVar = this.f6967h;
            final com.google.android.libraries.navigation.internal.ys.ae aeVar = new com.google.android.libraries.navigation.internal.ys.ae();
            for (final com.google.android.libraries.navigation.internal.ys.bc bcVar25 : arrayList) {
                AtomicReference atomicReference = hw.f6957b;
                com.google.android.libraries.navigation.internal.lw.o oVar = (com.google.android.libraries.navigation.internal.lw.o) atomicReference.get();
                if (atomicReference != null) {
                    final com.google.android.libraries.navigation.internal.kq.k kVar = huVar.f6954b;
                    final Context context2 = huVar.f6953a;
                    oVar.h(new com.google.android.libraries.navigation.internal.lw.m() { // from class: com.google.android.libraries.navigation.internal.aaf.hs
                        @Override // com.google.android.libraries.navigation.internal.lw.m
                        public final void a(Object obj) {
                            String str3 = hw.f6956a;
                            if (!((com.google.android.libraries.navigation.internal.lx.o) obj).a()) {
                                com.google.android.libraries.navigation.internal.aad.p.f(hw.f6956a, 4);
                                return;
                            }
                            com.google.android.libraries.navigation.internal.mf.c cVar2 = aeVar;
                            Context context3 = context2;
                            com.google.android.libraries.navigation.internal.ys.bc bcVar26 = bcVar25;
                            com.google.android.libraries.navigation.internal.kq.k kVar2 = kVar;
                            com.google.android.libraries.navigation.internal.mi.b bVar4 = new com.google.android.libraries.navigation.internal.mi.b(context3, new com.google.android.libraries.navigation.internal.mf.l(cVar2));
                            com.google.android.libraries.navigation.internal.kz.ba.j(bcVar26);
                            com.google.android.libraries.navigation.internal.kq.j jVar = new com.google.android.libraries.navigation.internal.kq.j(kVar2, bcVar26);
                            jVar.f27782n = bVar4;
                            jVar.b();
                            com.google.android.libraries.navigation.internal.aad.p.f(hw.f6956a, 4);
                        }
                    });
                }
            }
        } catch (InterruptedException unused2) {
            synchronized (this) {
                this.f6961b = false;
            }
        }
    }
}
