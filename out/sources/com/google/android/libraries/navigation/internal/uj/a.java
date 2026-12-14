package com.google.android.libraries.navigation.internal.uj;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        b bVar = new b();
        ClassLoader classLoader = Integer.class.getClassLoader();
        ClassLoader classLoader2 = Float.class.getClassLoader();
        bVar.f37523a = (Integer) parcel.readValue(classLoader);
        bVar.f37524b = (Integer) parcel.readValue(classLoader);
        bVar.f37525c = (Integer) parcel.readValue(classLoader);
        bVar.f37526d = (Integer) parcel.readValue(classLoader);
        bVar.f37527e = (Integer) parcel.readValue(classLoader);
        bVar.f37528f = (Integer) parcel.readValue(classLoader);
        bVar.f37529g = parcel.readString();
        bVar.f37530h = (Integer) parcel.readValue(classLoader);
        bVar.f37531i = (Float) parcel.readValue(classLoader2);
        bVar.f37532j = (Float) parcel.readValue(classLoader2);
        bVar.f37533k = parcel.readString();
        bVar.f37534l = (Integer) parcel.readValue(classLoader);
        bVar.f37535m = (Float) parcel.readValue(classLoader2);
        bVar.f37536n = parcel.readString();
        bVar.f37537o = (Integer) parcel.readValue(classLoader);
        bVar.f37538p = (Float) parcel.readValue(classLoader2);
        bVar.f37539q = (Integer) parcel.readValue(classLoader);
        bVar.f37540r = (Float) parcel.readValue(classLoader2);
        bVar.f37541s = (Integer) parcel.readValue(classLoader);
        return bVar;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new b[i7];
    }
}
