package com.google.android.libraries.navigation.internal.bs;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.aco.dp;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.maps.android.BuildConfig;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ao implements Parcelable {
    public static final Parcelable.Creator<ao> CREATOR = new an();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f20921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20922b;

    public ao(int i7, List list) {
        this.f20922b = i7;
        this.f20921a = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        int i7 = this.f20922b;
        String string$ar$edu$9cfe165a_0 = i7 != 0 ? dp.toString$ar$edu$9cfe165a_0(i7) : BuildConfig.TRAVIS;
        List list = this.f20921a;
        String strE = com.google.android.libraries.navigation.internal.b.b.e(string$ar$edu$9cfe165a_0, "[guidance: ", " laneTurns(");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            strE = strE + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + String.valueOf((aq) it.next());
        }
        return String.valueOf(strE).concat(" )]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f20922b;
        parcel.writeInt(i8 == 0 ? -1 : i8 - 1);
        parcel.writeParcelableArray((aq[]) this.f20921a.toArray(new aq[0]), i7);
    }

    public ao(Parcel parcel) {
        this.f20922b = dp.a(parcel.readInt());
        Parcelable[] parcelableArray = parcel.readParcelableArray(aq.class.getClassLoader());
        this.f20921a = er.p((aq[]) Arrays.copyOf(parcelableArray, parcelableArray.length, aq[].class));
    }
}
