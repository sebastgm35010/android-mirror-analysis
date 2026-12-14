package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6800a = "gi";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashSet f6801b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    boolean f6802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.ya.br f6803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final gh f6804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final HashMap f6805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aad.h f6806g;

    @VisibleForTesting
    public gi(@NonNull com.google.android.libraries.navigation.internal.ya.br brVar, @NonNull gh ghVar, @NonNull com.google.android.libraries.navigation.internal.aad.h hVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(brVar, "drd");
        this.f6803d = brVar;
        this.f6804e = ghVar;
        this.f6806g = hVar;
        synchronized (this) {
            this.f6802c = false;
            this.f6805f = new HashMap();
        }
    }

    private final void f() {
        synchronized (this) {
            try {
                if (this.f6802c) {
                    return;
                }
                com.google.android.libraries.navigation.internal.aeg.f fVarA = a();
                if (fVarA != null && fVarA.f18037c.size() != 0) {
                    com.google.android.libraries.navigation.internal.aeg.d dVarB = com.google.android.libraries.navigation.internal.aeg.d.b(((com.google.android.libraries.navigation.internal.aeg.e) fVarA.f18037c.get(0)).f18030c);
                    if (dVarB == null) {
                        dVarB = com.google.android.libraries.navigation.internal.aeg.d.UNKNOWN_EVENT_TYPE;
                    }
                    this.f6802c = true;
                    ((com.google.android.libraries.navigation.internal.aae.q) this.f6803d.a()).j(new gf(dVarB, this, com.google.android.libraries.navigation.internal.aad.u.f6120a));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final synchronized com.google.android.libraries.navigation.internal.aeg.f a() {
        return (com.google.android.libraries.navigation.internal.aeg.f) this.f6806g.a();
    }

    public final void b(com.google.android.libraries.navigation.internal.aeg.d dVar, @Nullable String str, @Nullable dz dzVar) {
        com.google.android.libraries.navigation.internal.aeg.a aVar;
        com.google.android.libraries.navigation.internal.aad.p.f(f6800a, 4);
        com.google.android.libraries.navigation.internal.aeg.b bVar = (com.google.android.libraries.navigation.internal.aeg.b) com.google.android.libraries.navigation.internal.aeg.e.f18027a.q();
        if (!bVar.f15117b.G()) {
            bVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.e eVar = (com.google.android.libraries.navigation.internal.aeg.e) bVar.f15117b;
        eVar.f18030c = dVar.f17977j;
        eVar.f18029b |= 1;
        if (!com.google.android.libraries.navigation.internal.aad.x.a(str)) {
            if (!bVar.f15117b.G()) {
                bVar.x();
            }
            com.google.android.libraries.navigation.internal.aeg.e eVar2 = (com.google.android.libraries.navigation.internal.aeg.e) bVar.f15117b;
            str.getClass();
            eVar2.f18029b |= 16;
            eVar2.f18032e = str;
        }
        if (com.google.android.libraries.navigation.internal.aeo.g.f18261a.a().a() && dzVar != null) {
            String strA = dzVar.a();
            if (!bVar.f15117b.G()) {
                bVar.x();
            }
            com.google.android.libraries.navigation.internal.aeg.e eVar3 = (com.google.android.libraries.navigation.internal.aeg.e) bVar.f15117b;
            strA.getClass();
            eVar3.f18029b |= 32;
            eVar3.f18033f = strA;
        }
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.aeg.f fVarA = a();
                if (fVarA != null) {
                    com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) fVarA.H(5);
                    bbVar.z(fVarA);
                    aVar = (com.google.android.libraries.navigation.internal.aeg.a) bbVar;
                } else {
                    aVar = (com.google.android.libraries.navigation.internal.aeg.a) com.google.android.libraries.navigation.internal.aeg.f.f18034a.q();
                }
                aVar.d((com.google.android.libraries.navigation.internal.aeg.e) bVar.v());
                if (!com.google.android.libraries.navigation.internal.aad.x.a(str)) {
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aeg.f fVar = (com.google.android.libraries.navigation.internal.aeg.f) aVar.f15117b;
                    str.getClass();
                    fVar.f18036b |= 2;
                    fVar.f18038d = str;
                }
                this.f6806g.b((com.google.android.libraries.navigation.internal.aeg.f) aVar.v());
            } catch (Throwable th) {
                throw th;
            }
        }
        f();
    }

    public final void c(com.google.android.libraries.navigation.internal.aeg.d dVar, boolean z6, boolean z7, @Nullable String str, @Nullable String str2) {
        gh ghVar;
        com.google.android.libraries.navigation.internal.aad.p.f(f6800a, 4);
        if (com.google.android.libraries.navigation.internal.aeo.ab.c() && !z7 && !z6) {
            this.f6801b.add(dVar);
        }
        synchronized (this) {
            ghVar = (gh) this.f6805f.get(dVar);
        }
        if (ghVar != null) {
            ghVar.e(z6, z7, str, str2);
        } else {
            this.f6804e.e(z6, z7, str, str2);
        }
    }

    public final void d(@Nullable com.google.android.libraries.navigation.internal.aeg.f fVar, boolean z6) {
        com.google.android.libraries.navigation.internal.aad.p.f(f6800a, 4);
        synchronized (this) {
            boolean z7 = false;
            try {
                this.f6802c = false;
                if (z6) {
                    com.google.android.libraries.navigation.internal.aeg.f fVar2 = (com.google.android.libraries.navigation.internal.aeg.f) this.f6806g.a();
                    if (fVar2 == null) {
                        return;
                    }
                    if (fVar2.f18037c.size() != 0 && fVar != null && fVar.f18037c.size() != 0) {
                        com.google.android.libraries.navigation.internal.aeg.a aVar = (com.google.android.libraries.navigation.internal.aeg.a) com.google.android.libraries.navigation.internal.aeg.f.f18034a.q();
                        int i7 = 0;
                        int i8 = 0;
                        while (i7 < fVar2.f18037c.size() && i8 < fVar.f18037c.size()) {
                            if (com.google.android.libraries.navigation.internal.aad.r.a((com.google.android.libraries.navigation.internal.aeg.e) fVar2.f18037c.get(i7), (com.google.android.libraries.navigation.internal.aeg.e) fVar.f18037c.get(i8))) {
                                i8++;
                            } else {
                                aVar.d((com.google.android.libraries.navigation.internal.aeg.e) fVar2.f18037c.get(i7));
                            }
                            i7++;
                        }
                        while (i7 < fVar2.f18037c.size()) {
                            aVar.d((com.google.android.libraries.navigation.internal.aeg.e) fVar2.f18037c.get(i7));
                            i7++;
                        }
                        fVar2 = (com.google.android.libraries.navigation.internal.aeg.f) aVar.v();
                    }
                    this.f6806g.b(fVar2);
                    if (fVar2 != null && fVar2.f18037c.size() > 0) {
                        z7 = true;
                    }
                    com.google.android.libraries.navigation.internal.aad.p.f(f6800a, 4);
                    if (z7) {
                        f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void e(com.google.android.libraries.navigation.internal.aeg.d dVar, @Nullable gh ghVar) {
        this.f6805f.put(dVar, ghVar);
    }
}
