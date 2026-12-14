package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class IndoorBuilding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.lr.j f3504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final k f3505b;

    public IndoorBuilding(@NonNull com.google.android.libraries.navigation.internal.lr.j jVar) {
        k kVar = k.f3597a;
        this.f3504a = jVar;
        this.f3505b = kVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IndoorBuilding)) {
            return false;
        }
        try {
            return this.f3504a.e(((IndoorBuilding) obj).f3504a);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public int getActiveLevelIndex() {
        try {
            return this.f3504a.a();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public int getDefaultLevelIndex() {
        try {
            return this.f3504a.b();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public List<IndoorLevel> getLevels() {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f3504a.d());
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new IndoorLevel((com.google.android.libraries.navigation.internal.lr.l) it.next()));
            }
            return arrayList2;
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public int hashCode() {
        try {
            return this.f3504a.c();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isUnderground() {
        try {
            return this.f3504a.f();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }
}
