package com.google.android.gms.maps.model;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes3.dex */
public final class MapStyleOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3512a;

    public MapStyleOptions(String str) {
        this.f3512a = str;
    }

    public static MapStyleOptions loadRawResourceStyle(Context context, int i7) throws Resources.NotFoundException {
        try {
            return new MapStyleOptions(new String(com.google.android.libraries.navigation.internal.ld.h.b(context.getResources().openRawResource(i7), true), StandardCharsets.UTF_8));
        } catch (IOException e7) {
            throw new Resources.NotFoundException("Failed to read resource " + i7 + ": " + e7.toString());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f3512a);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
