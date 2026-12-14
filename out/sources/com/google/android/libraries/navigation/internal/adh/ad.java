package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements dl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ac f15042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15044c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15045d;

    private ad(ac acVar) {
        Charset charset = ca.f15142a;
        this.f15042a = acVar;
        acVar.f15041d = this;
    }

    private final void Q(Object obj, dr drVar, ar arVar) throws IOException {
        int i7 = this.f15045d;
        this.f15045d = eu.c(eu.a(this.f15043b), 4);
        try {
            drVar.h(obj, this, arVar);
            if (this.f15043b != this.f15045d) {
                throw new cc("Failed to parse the message.");
            }
            this.f15045d = i7;
        } catch (Throwable th) {
            this.f15045d = i7;
            throw th;
        }
    }

    private final void R(Object obj, dr drVar, ar arVar) throws IOException {
        ac acVar = this.f15042a;
        int iN = acVar.n();
        if (acVar.f15038a >= acVar.f15039b) {
            throw new cc("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = acVar.e(iN);
        this.f15042a.f15038a++;
        drVar.h(obj, this, arVar);
        this.f15042a.z(0);
        ac acVar2 = this.f15042a;
        acVar2.f15038a--;
        acVar2.A(iE);
    }

    private final void S(int i7) throws IOException {
        if (this.f15042a.d() != i7) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private static final void T(int i7) throws IOException {
        if ((i7 & 3) != 0) {
            throw new cc("Failed to parse the message.");
        }
    }

    private static final void U(int i7) throws IOException {
        if ((i7 & 7) != 0) {
            throw new cc("Failed to parse the message.");
        }
    }

    public static ad p(ac acVar) {
        ad adVar = acVar.f15041d;
        return adVar != null ? adVar : new ad(acVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void A(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            int iB = eu.b(this.f15043b);
            if (iB != 0) {
                if (iB != 2) {
                    throw new cb();
                }
                ac acVar = this.f15042a;
                int iD = acVar.d() + acVar.n();
                do {
                    bjVar.h(this.f15042a.f());
                } while (this.f15042a.d() < iD);
                S(iD);
                return;
            }
            do {
                bjVar.h(this.f15042a.f());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw new cb();
                }
                ac acVar2 = this.f15042a;
                int iD2 = acVar2.d() + acVar2.n();
                do {
                    list.add(Integer.valueOf(this.f15042a.f()));
                } while (this.f15042a.d() < iD2);
                S(iD2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.f15042a.f()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void B(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            int iB = eu.b(this.f15043b);
            if (iB == 2) {
                int iN = this.f15042a.n();
                T(iN);
                int iD = this.f15042a.d() + iN;
                do {
                    bjVar.h(this.f15042a.g());
                } while (this.f15042a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw new cb();
            }
            do {
                bjVar.h(this.f15042a.g());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 == 2) {
                int iN2 = this.f15042a.n();
                T(iN2);
                int iD2 = this.f15042a.d() + iN2;
                do {
                    list.add(Integer.valueOf(this.f15042a.g()));
                } while (this.f15042a.d() < iD2);
                return;
            }
            if (iB2 != 5) {
                throw new cb();
            }
            do {
                list.add(Integer.valueOf(this.f15042a.g()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void C(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof cm) {
            cm cmVar = (cm) list;
            int iB = eu.b(this.f15043b);
            if (iB != 1) {
                if (iB != 2) {
                    throw new cb();
                }
                int iN = this.f15042a.n();
                U(iN);
                int iD = this.f15042a.d() + iN;
                do {
                    cmVar.f(this.f15042a.o());
                } while (this.f15042a.d() < iD);
                return;
            }
            do {
                cmVar.f(this.f15042a.o());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 1) {
                if (iB2 != 2) {
                    throw new cb();
                }
                int iN2 = this.f15042a.n();
                U(iN2);
                int iD2 = this.f15042a.d() + iN2;
                do {
                    list.add(Long.valueOf(this.f15042a.o()));
                } while (this.f15042a.d() < iD2);
                return;
            }
            do {
                list.add(Long.valueOf(this.f15042a.o()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void D(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof ay) {
            ay ayVar = (ay) list;
            int iB = eu.b(this.f15043b);
            if (iB == 2) {
                int iN = this.f15042a.n();
                T(iN);
                int iD = this.f15042a.d() + iN;
                do {
                    ayVar.g(this.f15042a.c());
                } while (this.f15042a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw new cb();
            }
            do {
                ayVar.g(this.f15042a.c());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 == 2) {
                int iN2 = this.f15042a.n();
                T(iN2);
                int iD2 = this.f15042a.d() + iN2;
                do {
                    list.add(Float.valueOf(this.f15042a.c()));
                } while (this.f15042a.d() < iD2);
                return;
            }
            if (iB2 != 5) {
                throw new cb();
            }
            do {
                list.add(Float.valueOf(this.f15042a.c()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void E(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            int iB = eu.b(this.f15043b);
            if (iB != 0) {
                if (iB != 2) {
                    throw new cb();
                }
                ac acVar = this.f15042a;
                int iD = acVar.d() + acVar.n();
                do {
                    bjVar.h(this.f15042a.h());
                } while (this.f15042a.d() < iD);
                S(iD);
                return;
            }
            do {
                bjVar.h(this.f15042a.h());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw new cb();
                }
                ac acVar2 = this.f15042a;
                int iD2 = acVar2.d() + acVar2.n();
                do {
                    list.add(Integer.valueOf(this.f15042a.h()));
                } while (this.f15042a.d() < iD2);
                S(iD2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.f15042a.h()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void F(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof cm) {
            cm cmVar = (cm) list;
            int iB = eu.b(this.f15043b);
            if (iB != 0) {
                if (iB != 2) {
                    throw new cb();
                }
                ac acVar = this.f15042a;
                int iD = acVar.d() + acVar.n();
                do {
                    cmVar.f(this.f15042a.p());
                } while (this.f15042a.d() < iD);
                S(iD);
                return;
            }
            do {
                cmVar.f(this.f15042a.p());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw new cb();
                }
                ac acVar2 = this.f15042a;
                int iD2 = acVar2.d() + acVar2.n();
                do {
                    list.add(Long.valueOf(this.f15042a.p()));
                } while (this.f15042a.d() < iD2);
                S(iD2);
                return;
            }
            do {
                list.add(Long.valueOf(this.f15042a.p()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void G(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            int iB = eu.b(this.f15043b);
            if (iB == 2) {
                int iN = this.f15042a.n();
                T(iN);
                int iD = this.f15042a.d() + iN;
                do {
                    bjVar.h(this.f15042a.k());
                } while (this.f15042a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw new cb();
            }
            do {
                bjVar.h(this.f15042a.k());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 == 2) {
                int iN2 = this.f15042a.n();
                T(iN2);
                int iD2 = this.f15042a.d() + iN2;
                do {
                    list.add(Integer.valueOf(this.f15042a.k()));
                } while (this.f15042a.d() < iD2);
                return;
            }
            if (iB2 != 5) {
                throw new cb();
            }
            do {
                list.add(Integer.valueOf(this.f15042a.k()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void H(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof cm) {
            cm cmVar = (cm) list;
            int iB = eu.b(this.f15043b);
            if (iB != 1) {
                if (iB != 2) {
                    throw new cb();
                }
                int iN = this.f15042a.n();
                U(iN);
                int iD = this.f15042a.d() + iN;
                do {
                    cmVar.f(this.f15042a.t());
                } while (this.f15042a.d() < iD);
                return;
            }
            do {
                cmVar.f(this.f15042a.t());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 1) {
                if (iB2 != 2) {
                    throw new cb();
                }
                int iN2 = this.f15042a.n();
                U(iN2);
                int iD2 = this.f15042a.d() + iN2;
                do {
                    list.add(Long.valueOf(this.f15042a.t()));
                } while (this.f15042a.d() < iD2);
                return;
            }
            do {
                list.add(Long.valueOf(this.f15042a.t()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void I(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            int iB = eu.b(this.f15043b);
            if (iB != 0) {
                if (iB != 2) {
                    throw new cb();
                }
                ac acVar = this.f15042a;
                int iD = acVar.d() + acVar.n();
                do {
                    bjVar.h(this.f15042a.l());
                } while (this.f15042a.d() < iD);
                S(iD);
                return;
            }
            do {
                bjVar.h(this.f15042a.l());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw new cb();
                }
                ac acVar2 = this.f15042a;
                int iD2 = acVar2.d() + acVar2.n();
                do {
                    list.add(Integer.valueOf(this.f15042a.l()));
                } while (this.f15042a.d() < iD2);
                S(iD2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.f15042a.l()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void J(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof cm) {
            cm cmVar = (cm) list;
            int iB = eu.b(this.f15043b);
            if (iB != 0) {
                if (iB != 2) {
                    throw new cb();
                }
                ac acVar = this.f15042a;
                int iD = acVar.d() + acVar.n();
                do {
                    cmVar.f(this.f15042a.u());
                } while (this.f15042a.d() < iD);
                S(iD);
                return;
            }
            do {
                cmVar.f(this.f15042a.u());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw new cb();
                }
                ac acVar2 = this.f15042a;
                int iD2 = acVar2.d() + acVar2.n();
                do {
                    list.add(Long.valueOf(this.f15042a.u()));
                } while (this.f15042a.d() < iD2);
                S(iD2);
                return;
            }
            do {
                list.add(Long.valueOf(this.f15042a.u()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    public final void K(List list, boolean z6) throws IOException {
        int iM;
        int iM2;
        if (eu.b(this.f15043b) != 2) {
            throw new cb();
        }
        if ((list instanceof cj) && !z6) {
            cj cjVar = (cj) list;
            do {
                o();
                cjVar.b();
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            do {
                list.add(z6 ? v() : u());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void L(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            int iB = eu.b(this.f15043b);
            if (iB != 0) {
                if (iB != 2) {
                    throw new cb();
                }
                ac acVar = this.f15042a;
                int iD = acVar.d() + acVar.n();
                do {
                    bjVar.h(this.f15042a.n());
                } while (this.f15042a.d() < iD);
                S(iD);
                return;
            }
            do {
                bjVar.h(this.f15042a.n());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw new cb();
                }
                ac acVar2 = this.f15042a;
                int iD2 = acVar2.d() + acVar2.n();
                do {
                    list.add(Integer.valueOf(this.f15042a.n()));
                } while (this.f15042a.d() < iD2);
                S(iD2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.f15042a.n()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void M(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof cm) {
            cm cmVar = (cm) list;
            int iB = eu.b(this.f15043b);
            if (iB != 0) {
                if (iB != 2) {
                    throw new cb();
                }
                ac acVar = this.f15042a;
                int iD = acVar.d() + acVar.n();
                do {
                    cmVar.f(this.f15042a.v());
                } while (this.f15042a.d() < iD);
                S(iD);
                return;
            }
            do {
                cmVar.f(this.f15042a.v());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw new cb();
                }
                ac acVar2 = this.f15042a;
                int iD2 = acVar2.d() + acVar2.n();
                do {
                    list.add(Long.valueOf(this.f15042a.v()));
                } while (this.f15042a.d() < iD2);
                S(iD2);
                return;
            }
            do {
                list.add(Long.valueOf(this.f15042a.v()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    public final void N(int i7) throws IOException {
        if (eu.b(this.f15043b) != i7) {
            throw new cb();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final boolean O() throws IOException {
        N(0);
        return this.f15042a.D();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final boolean P() throws IOException {
        int i7;
        if (this.f15042a.C() || (i7 = this.f15043b) == this.f15045d) {
            return false;
        }
        return this.f15042a.E(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final double a() throws IOException {
        N(1);
        return this.f15042a.b();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final float b() throws IOException {
        N(5);
        return this.f15042a.c();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final int c() throws IOException {
        int iM = this.f15044c;
        if (iM != 0) {
            this.f15043b = iM;
            this.f15044c = 0;
        } else {
            iM = this.f15042a.m();
            this.f15043b = iM;
        }
        if (iM == 0 || iM == this.f15045d) {
            return Integer.MAX_VALUE;
        }
        return eu.a(iM);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final int d() throws IOException {
        N(0);
        return this.f15042a.f();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final int e() throws IOException {
        N(5);
        return this.f15042a.g();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final int f() throws IOException {
        N(0);
        return this.f15042a.h();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final int g() throws IOException {
        N(5);
        return this.f15042a.k();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final int h() throws IOException {
        N(0);
        return this.f15042a.l();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final int i() throws IOException {
        N(0);
        return this.f15042a.n();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final long j() throws IOException {
        N(1);
        return this.f15042a.o();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final long k() throws IOException {
        N(0);
        return this.f15042a.p();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final long l() throws IOException {
        N(1);
        return this.f15042a.t();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final long m() throws IOException {
        N(0);
        return this.f15042a.u();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final long n() throws IOException {
        N(0);
        return this.f15042a.v();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final x o() throws IOException {
        N(2);
        return this.f15042a.w();
    }

    public final Object q(es esVar, Class cls, ar arVar) throws IOException {
        es esVar2 = es.f15283a;
        switch (esVar.ordinal()) {
            case 0:
                return Double.valueOf(a());
            case 1:
                return Float.valueOf(b());
            case 2:
                return Long.valueOf(k());
            case 3:
                return Long.valueOf(n());
            case 4:
                return Integer.valueOf(f());
            case 5:
                return Long.valueOf(j());
            case 6:
                return Integer.valueOf(e());
            case 7:
                return Boolean.valueOf(O());
            case 8:
                return v();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                return t(cls, arVar);
            case 11:
                return o();
            case 12:
                return Integer.valueOf(i());
            case 13:
                return Integer.valueOf(d());
            case 14:
                return Integer.valueOf(g());
            case 15:
                return Long.valueOf(l());
            case 16:
                return Integer.valueOf(h());
            case 17:
                return Long.valueOf(m());
        }
    }

    public final Object r(dr drVar, ar arVar) throws IOException {
        Object objE = drVar.e();
        Q(objE, drVar, arVar);
        drVar.f(objE);
        return objE;
    }

    public final Object s(dr drVar, ar arVar) throws IOException {
        Object objE = drVar.e();
        R(objE, drVar, arVar);
        drVar.f(objE);
        return objE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final Object t(Class cls, ar arVar) throws IOException {
        N(2);
        return s(di.f15213a.a(cls), arVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final String u() throws IOException {
        N(2);
        return this.f15042a.x();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final String v() throws IOException {
        N(2);
        return this.f15042a.y();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void w(Object obj, dr drVar, ar arVar) throws IOException {
        N(3);
        Q(obj, drVar, arVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void x(Object obj, dr drVar, ar arVar) throws IOException {
        N(2);
        R(obj, drVar, arVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void y(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof m) {
            m mVar = (m) list;
            int iB = eu.b(this.f15043b);
            if (iB != 0) {
                if (iB != 2) {
                    throw new cb();
                }
                ac acVar = this.f15042a;
                int iD = acVar.d() + acVar.n();
                do {
                    mVar.f(this.f15042a.D());
                } while (this.f15042a.d() < iD);
                S(iD);
                return;
            }
            do {
                mVar.f(this.f15042a.D());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw new cb();
                }
                ac acVar2 = this.f15042a;
                int iD2 = acVar2.d() + acVar2.n();
                do {
                    list.add(Boolean.valueOf(this.f15042a.D()));
                } while (this.f15042a.d() < iD2);
                S(iD2);
                return;
            }
            do {
                list.add(Boolean.valueOf(this.f15042a.D()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dl
    public final void z(List list) throws IOException {
        int iM;
        int iM2;
        if (list instanceof ak) {
            ak akVar = (ak) list;
            int iB = eu.b(this.f15043b);
            if (iB != 1) {
                if (iB != 2) {
                    throw new cb();
                }
                int iN = this.f15042a.n();
                U(iN);
                int iD = this.f15042a.d() + iN;
                do {
                    akVar.g(this.f15042a.b());
                } while (this.f15042a.d() < iD);
                return;
            }
            do {
                akVar.g(this.f15042a.b());
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM2 = this.f15042a.m();
                }
            } while (iM2 == this.f15043b);
        } else {
            int iB2 = eu.b(this.f15043b);
            if (iB2 != 1) {
                if (iB2 != 2) {
                    throw new cb();
                }
                int iN2 = this.f15042a.n();
                U(iN2);
                int iD2 = this.f15042a.d() + iN2;
                do {
                    list.add(Double.valueOf(this.f15042a.b()));
                } while (this.f15042a.d() < iD2);
                return;
            }
            do {
                list.add(Double.valueOf(this.f15042a.b()));
                if (this.f15042a.C()) {
                    return;
                } else {
                    iM = this.f15042a.m();
                }
            } while (iM == this.f15043b);
            iM2 = iM;
        }
        this.f15044c = iM2;
    }
}
