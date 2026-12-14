package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class StampStyle extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<StampStyle> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BitmapDescriptor f3569a;

    static abstract class Builder<T extends Builder<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        BitmapDescriptor f3570a;

        protected abstract Builder a();

        public T stamp(BitmapDescriptor bitmapDescriptor) {
            this.f3570a = bitmapDescriptor;
            return (T) a();
        }
    }

    protected StampStyle(BitmapDescriptor bitmapDescriptor) {
        this.f3569a = bitmapDescriptor;
    }

    public boolean a() {
        return false;
    }

    public BitmapDescriptor getStamp() {
        return this.f3569a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 2, this.f3569a.f3454a.asBinder());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public StampStyle(IBinder iBinder) {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        if (iBinder == null) {
            jVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            jVar = iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lg.l ? (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lg.j(iBinder);
        }
        this.f3569a = new BitmapDescriptor(jVar);
    }
}
