package com.google.android.libraries.navigation.internal.ow;

import android.annotation.SuppressLint;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class de implements com.google.android.libraries.navigation.internal.pf.cs {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pf.bk f30562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.af f30563f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f30567j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dd f30558a = new dd(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.da
        @Override // com.google.android.libraries.navigation.internal.ya.aa
        public final Object a(Object obj) {
            return com.google.android.libraries.navigation.internal.yc.da.c((Set) obj).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.cy
                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj2) {
                    return ((ah) obj2).f30312f;
                }
            }).e();
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dd f30566i = new dd(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.db
        @Override // com.google.android.libraries.navigation.internal.ya.aa
        public final Object a(Object obj) {
            return com.google.android.libraries.navigation.internal.yc.er.o((Set) obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dd f30559b = new dd(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.db
        @Override // com.google.android.libraries.navigation.internal.ya.aa
        public final Object a(Object obj) {
            return com.google.android.libraries.navigation.internal.yc.er.o((Set) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dd f30560c = new dd(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.dc
        @Override // com.google.android.libraries.navigation.internal.ya.aa
        public final Object a(Object obj) {
            return com.google.android.libraries.navigation.internal.yc.da.c((Set) obj).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.cz
                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj2) {
                    return ((ab) obj2).f30301c;
                }
            }).e();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f30561d = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f30564g = new LinkedHashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f30565h = new LinkedHashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.afa.bj f30568k = new com.google.android.libraries.navigation.internal.afa.bz();

    @SuppressLint({"UseSparseArrays"})
    public de() {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.cs
    public final boolean X() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.cs
    public final void Y(com.google.android.libraries.navigation.internal.pf.cr crVar) {
        com.google.android.libraries.navigation.internal.yc.eg egVarA;
        com.google.android.libraries.navigation.internal.yc.eg egVarA2;
        com.google.android.libraries.navigation.internal.yc.eg egVarA3;
        com.google.android.libraries.navigation.internal.yc.eg egVarA4;
        synchronized (this) {
            try {
                this.f30567j = false;
                egVarA = this.f30558a.a();
                egVarA2 = this.f30560c.a();
                egVarA3 = this.f30559b.a();
                egVarA4 = this.f30566i.a();
                com.google.android.libraries.navigation.internal.afa.bj bjVar = this.f30568k;
                if (!bjVar.isEmpty()) {
                    com.google.android.libraries.navigation.internal.afc.gi giVarListIterator = ((com.google.android.libraries.navigation.internal.afa.bz) bjVar).l().listIterator();
                    while (giVarListIterator.hasNext()) {
                        com.google.android.libraries.navigation.internal.afa.bh bhVar = (com.google.android.libraries.navigation.internal.afa.bh) giVarListIterator.next();
                        int iA = bhVar.a();
                        com.google.android.libraries.navigation.internal.nu.aa aaVar = (com.google.android.libraries.navigation.internal.nu.aa) bhVar.getValue();
                        if (iA != 0) {
                            if (aaVar != null) {
                                crVar.f31655e.a(iA, aaVar);
                            } else if (crVar.f31655e.c(iA)) {
                                crVar.f31655e.b(iA);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (egVarA != null) {
            crVar.f31652b.addAll(egVarA);
        }
        if (egVarA3 != null) {
            crVar.f31654d.addAll(egVarA3);
        }
        if (egVarA2 != null) {
            crVar.f31656f.addAll(egVarA2);
        }
        if (egVarA4 != null) {
            crVar.a(0, egVarA4);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.cs
    public final com.google.android.libraries.navigation.internal.acg.an Z() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.cs
    public final void aa(com.google.android.libraries.navigation.internal.pf.bk bkVar) {
        synchronized (this) {
            try {
                this.f30562e = bkVar;
                this.f30567j = false;
                for (com.google.android.libraries.navigation.internal.nu.ac acVar : this.f30565h) {
                    bkVar.e(acVar);
                    this.f30564g.add(acVar);
                }
                this.f30565h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.cs
    public final void d(com.google.android.libraries.navigation.internal.pf.bk bkVar) {
        synchronized (this) {
            try {
                for (com.google.android.libraries.navigation.internal.nu.ac acVar : this.f30564g) {
                    bkVar.o(acVar);
                    this.f30565h.add(acVar);
                }
                this.f30564g.clear();
                this.f30567j = false;
                this.f30562e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(com.google.android.libraries.navigation.internal.nu.ac acVar) {
        synchronized (this) {
            try {
                if (this.f30562e == null) {
                    this.f30565h.add(acVar);
                } else if (!this.f30564g.contains(acVar)) {
                    this.f30562e.e(acVar);
                    this.f30564g.add(acVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        h(false);
    }

    final void h(boolean z6) {
        boolean z7;
        com.google.android.libraries.navigation.internal.pf.bk bkVar;
        synchronized (this) {
            try {
                z7 = this.f30567j;
                if (z6) {
                    this.f30558a.d();
                    this.f30566i.d();
                    this.f30560c.d();
                }
                this.f30559b.d();
                bkVar = this.f30562e;
                this.f30567j = bkVar != null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bkVar == null || z7) {
            return;
        }
        bkVar.l(this);
    }

    final void i(ah ahVar) {
        boolean zC;
        synchronized (this) {
            try {
                zC = ahVar instanceof ab ? this.f30560c.c(ahVar) : this.f30558a.c(ahVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zC) {
            h(true);
        }
    }
}
