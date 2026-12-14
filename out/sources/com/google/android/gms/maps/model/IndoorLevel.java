package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes3.dex */
public final class IndoorLevel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lr.l f3506a;

    public IndoorLevel(com.google.android.libraries.navigation.internal.lr.l lVar) {
        ba.j(lVar);
        this.f3506a = lVar;
    }

    public void activate() {
        try {
            this.f3506a.d();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IndoorLevel)) {
            return false;
        }
        try {
            return this.f3506a.e(((IndoorLevel) obj).f3506a);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @NonNull
    public String getName() {
        try {
            return this.f3506a.b();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @NonNull
    public String getShortName() {
        try {
            return this.f3506a.c();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public int hashCode() {
        try {
            return this.f3506a.a();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
