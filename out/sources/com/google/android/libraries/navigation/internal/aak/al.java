package com.google.android.libraries.navigation.internal.aak;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.ep;
import com.mapbox.api.tilequery.TilequeryCriteria;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f7267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final da f7268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ep f7269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final y f7270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Map f7271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.av f7272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.az f7273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.lq.bn f7274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final f f7275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.nu.y f7276j;

    @VisibleForTesting
    public al(@NonNull da daVar, @NonNull ep epVar, @NonNull com.google.android.libraries.navigation.internal.aad.z zVar, @NonNull f fVar) {
        this.f7268b = daVar;
        this.f7269c = epVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "MapEventManagerPhoenix.uiThreadChecker");
        this.f7267a = zVar;
        this.f7275i = fVar;
        this.f7270d = new y(daVar);
        this.f7272f = null;
        this.f7273g = null;
        this.f7271e = new HashMap();
    }

    public final void a(@NonNull com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f7267a.a();
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, TilequeryCriteria.TILEQUERY_GEOMETRY_POINT);
        com.google.android.libraries.navigation.internal.lq.az azVar = this.f7273g;
        if (azVar == null) {
            return;
        }
        try {
            azVar.a(f.d(zVar.t()));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    public final void b() {
        this.f7270d.e();
    }
}
