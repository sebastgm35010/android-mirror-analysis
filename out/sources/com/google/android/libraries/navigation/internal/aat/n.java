package com.google.android.libraries.navigation.internal.aat;

import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aad.u;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aeg.be;
import com.google.android.libraries.navigation.internal.aeg.bx;
import com.google.android.libraries.navigation.internal.aeg.cl;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends com.google.android.libraries.navigation.internal.aae.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8332b = "n";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aar.d f8333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final m f8334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final u f8336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final l f8337g;

    public n(@NonNull com.google.android.libraries.navigation.internal.aar.d dVar, @NonNull m mVar) {
        u uVar = u.f6120a;
        l lVar = l.f8319b;
        s.k(dVar, "key");
        this.f8333c = dVar;
        this.f8334d = mVar;
        this.f8335e = true;
        this.f8336f = uVar;
        s.k(lVar, "streetViewProtoDefaults");
        this.f8337g = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final void b() {
        super.b();
        p.f(f8332b, 6);
        this.f8334d.c(this.f8333c, true, false, new HashMap());
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final boolean e() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n) && r.a(this.f8333c, ((n) obj).f8333c)) {
            Boolean bool = Boolean.TRUE;
            if (r.a(bool, bool)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final int h() {
        return 40;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8333c, Boolean.TRUE});
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void i(@NonNull DataOutputStream dataOutputStream) throws IOException {
        l lVar = this.f8337g;
        com.google.android.libraries.navigation.internal.aar.d dVar = this.f8333c;
        be beVarA = lVar.a(dVar.f8217b, dVar.f8218c, dVar.f8219d);
        if (!beVarA.f15117b.G()) {
            beVarA.x();
        }
        com.google.android.libraries.navigation.internal.aar.d dVar2 = this.f8333c;
        bx bxVar = (bx) beVarA.f15117b;
        bx bxVar2 = bx.f17858a;
        bxVar.f17860b |= 1;
        bxVar.f17861c = dVar2.f8216a;
        bx bxVar3 = (bx) beVarA.v();
        if (p.f(f8332b, 4)) {
            com.google.android.libraries.navigation.internal.aau.l.b(bxVar3);
        }
        this.f8336f.b(dataOutputStream, bxVar3);
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void j(@NonNull DataInputStream dataInputStream) throws IOException {
        cl clVar = (cl) this.f8336f.a((dg) cl.f17921a.H(7), dataInputStream);
        if (p.f(f8332b, 4)) {
            com.google.android.libraries.navigation.internal.aau.l.c(clVar);
        }
        this.f8334d.c(this.f8333c, false, (clVar.f17923b & 128) != 0 && clVar.f17931j, this.f8337g.b(clVar));
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h
    public final String toString() {
        aj ajVarF = aj.f(this);
        ajVarF.g("key", this.f8333c);
        return ajVarF.e("isImmediateRequest", true).toString();
    }
}
