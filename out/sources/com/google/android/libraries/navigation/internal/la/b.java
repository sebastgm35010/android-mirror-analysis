package com.google.android.libraries.navigation.internal.la;

import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends RuntimeException {
    public b(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
    }
}
