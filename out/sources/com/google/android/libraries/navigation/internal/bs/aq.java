package com.google.android.libraries.navigation.internal.bs;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.aco.dt;

/* JADX INFO: loaded from: classes4.dex */
public final class aq implements Parcelable {
    public static final Parcelable.Creator<aq> CREATOR = new ap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt f20923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20924b;

    public aq(dt dtVar, boolean z6) {
        this.f20923a = dtVar;
        this.f20924b = z6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        int iOrdinal = this.f20923a.ordinal();
        if (iOrdinal == 0) {
            return "↑";
        }
        if (iOrdinal == 1) {
            return this.f20924b ? "↗" : "↖";
        }
        if (iOrdinal == 2) {
            return this.f20924b ? "↱" : "↰";
        }
        if (iOrdinal == 3) {
            return this.f20924b ? "↘" : "↙";
        }
        if (iOrdinal == 4) {
            return this.f20924b ? "↷" : "↶";
        }
        if (iOrdinal != 5) {
            return MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        return this.f20924b ? "↿" : "↾";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        dt dtVar = this.f20923a;
        parcel.writeInt(dtVar == null ? -1 : dtVar.f13696g);
        parcel.writeInt(this.f20924b ? 1 : 0);
    }

    public aq(Parcel parcel) {
        this.f20923a = dt.b(parcel.readInt());
        this.f20924b = parcel.readInt() != 0;
    }
}
