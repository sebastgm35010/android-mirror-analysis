package com.google.android.libraries.navigation.internal.aat;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewSource;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aad.u;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aeg.bd;
import com.google.android.libraries.navigation.internal.aeg.be;
import com.google.android.libraries.navigation.internal.aeg.bi;
import com.google.android.libraries.navigation.internal.aeg.bm;
import com.google.android.libraries.navigation.internal.aeg.bx;
import com.google.android.libraries.navigation.internal.aeg.cl;
import com.google.android.libraries.navigation.internal.aeg.y;
import com.google.android.libraries.navigation.internal.aeg.z;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.google.android.libraries.navigation.internal.aae.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f8309f = "k";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f8310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final LatLng f8311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f8312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final StreetViewSource f8313e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final j f8314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final String f8315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final u f8316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final l f8317j;

    @VisibleForTesting
    public k(@Nullable String str, @Nullable LatLng latLng, @Nullable Integer num, @Nullable StreetViewSource streetViewSource, @NonNull j jVar, @NonNull String str2, @NonNull u uVar, @NonNull l lVar) {
        s.a((str == null && latLng == null) ? false : true, "Failed to provide PanoID or LatLng.");
        s.a(str == null || latLng == null, "Cannot set both PanoID and LatLng.");
        this.f8310b = str;
        this.f8311c = latLng;
        this.f8312d = num;
        this.f8313e = streetViewSource;
        s.k(jVar, "callback");
        this.f8314g = jVar;
        s.k(str2, "debugStr");
        this.f8315h = str2;
        this.f8316i = uVar;
        s.k(lVar, "streetViewProtoDefaults");
        this.f8317j = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h, com.google.android.libraries.navigation.internal.aae.n
    public final void b() {
        super.b();
        p.f(f8309f, 6);
        this.f8314g.c(this, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return r.a(this.f8310b, kVar.f8310b) && r.a(this.f8311c, kVar.f8311c) && r.a(this.f8312d, kVar.f8312d) && r.a(this.f8313e, kVar.f8313e);
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final int h() {
        return 40;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8310b, this.f8311c, this.f8312d, this.f8313e});
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void i(@NonNull DataOutputStream dataOutputStream) throws IOException {
        be beVarA = this.f8317j.a(0, 0, 0);
        bi biVar = l.f8321d;
        if (!beVarA.f15117b.G()) {
            beVarA.x();
        }
        bx bxVar = (bx) beVarA.f15117b;
        bx bxVar2 = bx.f17858a;
        biVar.getClass();
        bxVar.f17866h = biVar;
        bxVar.f17860b |= 32;
        String str = this.f8310b;
        if (str != null) {
            if (!beVarA.f15117b.G()) {
                beVarA.x();
            }
            bx bxVar3 = (bx) beVarA.f15117b;
            bxVar3.f17860b |= 1;
            bxVar3.f17861c = str;
        } else {
            LatLng latLng = this.f8311c;
            s.k(latLng, "LatLng");
            y yVar = (y) z.f18100a.q();
            int iO = com.google.android.libraries.navigation.internal.aau.k.o(latLng.latitude);
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            z zVar = (z) yVar.f15117b;
            zVar.f18102b |= 1;
            zVar.f18103c = iO;
            int iO2 = com.google.android.libraries.navigation.internal.aau.k.o(latLng.longitude);
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            z zVar2 = (z) yVar.f15117b;
            zVar2.f18102b |= 2;
            zVar2.f18104d = iO2;
            z zVar3 = (z) yVar.v();
            if (!beVarA.f15117b.G()) {
                beVarA.x();
            }
            bx bxVar4 = (bx) beVarA.f15117b;
            zVar3.getClass();
            bxVar4.f17862d = zVar3;
            bxVar4.f17860b |= 2;
            Integer num = this.f8312d;
            if (num != null) {
                int iIntValue = num.intValue();
                if (!beVarA.f15117b.G()) {
                    beVarA.x();
                }
                bx bxVar5 = (bx) beVarA.f15117b;
                bxVar5.f17860b |= 4;
                bxVar5.f17863e = iIntValue;
            }
            if (r.a(this.f8313e, StreetViewSource.OUTDOOR)) {
                bm bmVar = bm.OUTDOOR;
                if (!beVarA.f15117b.G()) {
                    beVarA.x();
                }
                bx bxVar6 = (bx) beVarA.f15117b;
                bxVar6.f17864f = bmVar.f17827c;
                bxVar6.f17860b |= 8;
            }
        }
        bx bxVar7 = (bx) beVarA.v();
        if (p.f(f8309f, 4)) {
            com.google.android.libraries.navigation.internal.aau.l.b(bxVar7);
        }
        this.f8316i.b(dataOutputStream, bxVar7);
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void j(@NonNull DataInputStream dataInputStream) throws IOException {
        cl clVar = (cl) this.f8316i.a((dg) cl.f17921a.H(7), dataInputStream);
        String str = f8309f;
        if (p.f(str, 4)) {
            com.google.android.libraries.navigation.internal.aau.l.c(clVar);
        }
        int i7 = clVar.f17923b;
        if ((i7 & 1) == 0 || (i7 & 2) == 0) {
            if (p.f(str, 6)) {
                com.google.android.libraries.navigation.internal.aau.l.c(clVar);
            }
            this.f8314g.c(this, null, null);
        } else {
            byte[] bArr = (byte[]) this.f8317j.b(clVar).get(new com.google.android.libraries.navigation.internal.aar.d(clVar.f17924c, 0, 0, 0));
            j jVar = this.f8314g;
            bd bdVar = clVar.f17925d;
            if (bdVar == null) {
                bdVar = bd.f17794a;
            }
            jVar.c(this, bdVar, bArr);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aae.h
    public final String toString() {
        return String.format("StreetViewMetadataProtoRequest[%s]", this.f8315h);
    }
}
