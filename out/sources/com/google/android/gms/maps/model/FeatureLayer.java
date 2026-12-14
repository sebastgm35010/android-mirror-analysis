package com.google.android.gms.maps.model;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class FeatureLayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lr.f f3473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private StyleFactory f3474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f3475c = new HashMap();

    public interface OnFeatureClickListener {
        void onFeatureClick(FeatureClickEvent featureClickEvent);
    }

    public interface StyleFactory {
        @Nullable
        FeatureStyle getStyle(Feature feature);
    }

    public FeatureLayer(com.google.android.libraries.navigation.internal.lr.f fVar) {
        ba.j(fVar);
        this.f3473a = fVar;
    }

    public final void addOnFeatureClickListener(@NonNull OnFeatureClickListener onFeatureClickListener) {
        try {
            e eVar = new e();
            this.f3475c.put(onFeatureClickListener, eVar);
            this.f3473a.c(eVar);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Nullable
    public String getDatasetId() {
        try {
            return this.f3473a.a();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    @Nullable
    public StyleFactory getFeatureStyle() {
        return this.f3474b;
    }

    @FeatureType
    public String getFeatureType() {
        try {
            return this.f3473a.b();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public boolean isAvailable() {
        try {
            return this.f3473a.f();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void removeOnFeatureClickListener(@NonNull OnFeatureClickListener onFeatureClickListener) {
        try {
            if (this.f3475c.containsKey(onFeatureClickListener)) {
                this.f3473a.d((com.google.android.libraries.navigation.internal.lr.r) this.f3475c.get(onFeatureClickListener));
                this.f3475c.remove(onFeatureClickListener);
            }
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public void setFeatureStyle(@Nullable StyleFactory styleFactory) {
        this.f3474b = styleFactory;
        if (styleFactory == null) {
            try {
                this.f3473a.e(null);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } else {
            try {
                this.f3473a.e(new d());
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        }
    }
}
