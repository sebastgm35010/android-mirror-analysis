package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class gf extends com.google.android.libraries.navigation.internal.aae.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aeg.d f6794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final gi f6795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aad.u f6796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.aeg.f f6797e;

    public gf(com.google.android.libraries.navigation.internal.aeg.d dVar, @NonNull gi giVar, @NonNull com.google.android.libraries.navigation.internal.aad.u uVar) {
        this.f6794b = dVar;
        this.f6795c = giVar;
        this.f6796d = uVar;
        synchronized (this) {
            this.f6797e = null;
        }
    }

    @Nullable
    private final synchronized com.google.android.libraries.navigation.internal.aeg.f k() {
        return this.f6797e;
    }

    private final synchronized void l(@Nullable com.google.android.libraries.navigation.internal.aeg.f fVar) {
        this.f6797e = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final void a() {
        super.a();
        this.f6795c.d(k(), true);
        l(null);
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final void b() {
        super.b();
        this.f6795c.d(k(), false);
        l(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gf)) {
            return false;
        }
        gf gfVar = (gf) obj;
        return com.google.android.libraries.navigation.internal.aad.r.a(this.f6794b, gfVar.f6794b) && com.google.android.libraries.navigation.internal.aad.r.a(k(), gfVar.k());
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final int h() {
        return 147;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6794b, k()});
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void i(DataOutputStream dataOutputStream) throws IOException {
        com.google.android.libraries.navigation.internal.aeg.f fVar;
        com.google.android.libraries.navigation.internal.aeg.f fVarA = this.f6795c.a();
        if (fVarA == null) {
            fVar = null;
        } else {
            com.google.android.libraries.navigation.internal.aeg.a aVar = (com.google.android.libraries.navigation.internal.aeg.a) com.google.android.libraries.navigation.internal.aeg.f.f18034a.q();
            for (int i7 = 0; i7 < fVarA.f18037c.size(); i7++) {
                com.google.android.libraries.navigation.internal.aeg.e eVar = (com.google.android.libraries.navigation.internal.aeg.e) fVarA.f18037c.get(i7);
                com.google.android.libraries.navigation.internal.aeg.d dVarB = com.google.android.libraries.navigation.internal.aeg.d.b(eVar.f18030c);
                if (dVarB == null) {
                    dVarB = com.google.android.libraries.navigation.internal.aeg.d.UNKNOWN_EVENT_TYPE;
                }
                com.google.android.libraries.navigation.internal.aeg.d dVar = this.f6794b;
                if (dVarB == dVar) {
                    aVar.d(eVar);
                    if (dVar == com.google.android.libraries.navigation.internal.aeg.d.PREMIUM_MAP_LOAD) {
                        String str = eVar.f18032e;
                        if (!aVar.f15117b.G()) {
                            aVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aeg.f fVar2 = (com.google.android.libraries.navigation.internal.aeg.f) aVar.f15117b;
                        str.getClass();
                        fVar2.f18036b |= 2;
                        fVar2.f18038d = str;
                    }
                }
            }
            fVar = (com.google.android.libraries.navigation.internal.aeg.f) aVar.v();
        }
        l(fVar);
        if (fVar == null || fVar.f18037c.size() == 0) {
            return;
        }
        com.google.android.libraries.navigation.internal.aad.p.f(gi.f6800a, 4);
        this.f6796d.b(dataOutputStream, fVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void j(DataInputStream dataInputStream) throws IOException {
        com.google.android.libraries.navigation.internal.aeg.f fVarK = k();
        if (fVarK == null || fVarK.f18037c.size() == 0) {
            return;
        }
        com.google.android.libraries.navigation.internal.aeg.j jVar = (com.google.android.libraries.navigation.internal.aeg.j) this.f6796d.a((com.google.android.libraries.navigation.internal.adh.dg) com.google.android.libraries.navigation.internal.aeg.j.f18045a.H(7), dataInputStream);
        int iA = com.google.android.libraries.navigation.internal.aeg.i.a(jVar.f18048c);
        if (iA == 0) {
            iA = com.google.android.libraries.navigation.internal.aeg.i.f18041a;
        }
        int i7 = jVar.f18047b;
        String str = (i7 & 4) != 0 ? jVar.f18049d : null;
        String str2 = (i7 & 8) != 0 ? jVar.f18050e : null;
        com.google.android.libraries.navigation.internal.aad.p.f(gi.f6800a, 4);
        int i8 = iA - 1;
        if (iA == 0) {
            throw null;
        }
        if (i8 == 0) {
            this.f6795c.c(this.f6794b, false, false, str, str2);
        } else if (i8 == 1) {
            this.f6795c.c(this.f6794b, false, true, str, str2);
        } else {
            if (i8 != 2) {
                return;
            }
            this.f6795c.c(this.f6794b, true, false, str, str2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h
    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("requestEventType", this.f6794b);
        ajVarF.g("requestQuotaEvents", k());
        return ajVarF.toString();
    }
}
