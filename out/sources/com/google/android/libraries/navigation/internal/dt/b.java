package com.google.android.libraries.navigation.internal.dt;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.abb.kw;
import com.google.android.libraries.navigation.internal.abb.kx;
import com.google.android.libraries.navigation.internal.abb.ky;
import com.google.android.libraries.navigation.internal.abb.kz;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kz f23142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23143b;

    public b(int i7, kz kzVar) {
        this.f23143b = i7;
        kx kxVar = kzVar.f9283c;
        kxVar = kxVar == null ? kx.f9275a : kxVar;
        bb bbVar = (bb) kxVar.H(5);
        bbVar.z(kxVar);
        kw kwVar = (kw) bbVar;
        if (!kwVar.f15117b.G()) {
            kwVar.x();
        }
        kx kxVar2 = (kx) kwVar.f15117b;
        kxVar2.f9277b &= -3;
        kx kxVar3 = kx.f9275a;
        kxVar2.f9278c = kxVar3.f9278c;
        kx kxVar4 = (kx) kwVar.v();
        if (kxVar3.equals(kxVar4)) {
            bb bbVar2 = (bb) kzVar.H(5);
            bbVar2.z(kzVar);
            ky kyVar = (ky) bbVar2;
            if (!kyVar.f15117b.G()) {
                kyVar.x();
            }
            kz kzVar2 = (kz) kyVar.f15117b;
            kzVar2.f9283c = null;
            kzVar2.f9282b &= -5;
            this.f23142a = (kz) kyVar.v();
            return;
        }
        bb bbVar3 = (bb) kzVar.H(5);
        bbVar3.z(kzVar);
        ky kyVar2 = (ky) bbVar3;
        if (!kyVar2.f15117b.G()) {
            kyVar2.x();
        }
        kz kzVar3 = (kz) kyVar2.f15117b;
        kxVar4.getClass();
        kzVar3.f9283c = kxVar4;
        kzVar3.f9282b |= 4;
        this.f23142a = (kz) kyVar2.v();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f23143b == bVar.f23143b && this.f23142a.equals(bVar.f23142a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f23143b), this.f23142a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        com.google.android.libraries.navigation.internal.du.a aVar = (com.google.android.libraries.navigation.internal.du.a) com.google.android.libraries.navigation.internal.du.b.f23144a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        int i8 = this.f23143b;
        bi biVar = aVar.f15117b;
        com.google.android.libraries.navigation.internal.du.b bVar = (com.google.android.libraries.navigation.internal.du.b) biVar;
        if (i8 == 0) {
            throw null;
        }
        bVar.f23147c = i8 - 1;
        bVar.f23146b |= 1;
        kz kzVar = this.f23142a;
        if (!biVar.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.du.b bVar2 = (com.google.android.libraries.navigation.internal.du.b) aVar.f15117b;
        kzVar.getClass();
        bVar2.f23148d = kzVar;
        bVar2.f23146b |= 2;
        parcel.writeByteArray(((com.google.android.libraries.navigation.internal.du.b) aVar.v()).m());
    }
}
