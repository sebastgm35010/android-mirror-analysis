package com.google.android.libraries.navigation.internal.adi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.adh.ai;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class b<T extends cy> implements c<T> {
    public static final Parcelable.Creator<b<?>> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f15360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile cy f15361b;

    public b(byte[] bArr, cy cyVar) {
        boolean z6 = true;
        if (bArr == null && cyVar == null) {
            z6 = false;
        }
        ar.b(z6, "Must have a message or bytes");
        this.f15360a = bArr;
        this.f15361b = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adi.c
    public final cy a(cy cyVar, com.google.android.libraries.navigation.internal.adh.ar arVar) {
        try {
            if (this.f15361b == null) {
                bb bbVar = (bb) ((bi) cyVar).H(5);
                bbVar.z((bi) cyVar);
                this.f15361b = bbVar.m(this.f15360a, arVar).v();
            }
            return this.f15361b;
        } catch (cc e7) {
            throw new IllegalStateException(e7);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        if (this.f15360a == null) {
            byte[] bArr = new byte[this.f15361b.p()];
            try {
                this.f15361b.aI(ai.ab(bArr));
                this.f15360a = bArr;
            } catch (IOException e7) {
                throw new AssertionError(e7);
            }
        }
        parcel.writeInt(this.f15360a.length);
        parcel.writeByteArray(this.f15360a);
    }
}
