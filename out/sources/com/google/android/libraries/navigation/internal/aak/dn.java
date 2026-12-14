package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Point;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.VisibleRegion;
import com.google.android.libraries.navigation.internal.aaf.gd;
import com.google.android.libraries.navigation.internal.ow.gq;
import com.mapbox.api.tilequery.TilequeryCriteria;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class dn implements gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final Point f7512a = new Point(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final VisibleRegion f7513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final gq f7514c;

    public dn(@NonNull gq gqVar, @NonNull VisibleRegion visibleRegion) {
        this.f7514c = gqVar;
        this.f7513b = visibleRegion;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gd
    @NonNull
    public final Point a(@NonNull LatLng latLng) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLng, EasyDriveProp.LOC);
        Point pointA = this.f7514c.a(f.e(latLng));
        return pointA != null ? pointA : f7512a;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gd
    @Nullable
    public final LatLng b(@NonNull Point point) {
        com.google.android.libraries.navigation.internal.aad.s.k(point, TilequeryCriteria.TILEQUERY_GEOMETRY_POINT);
        com.google.android.libraries.geo.mapcore.api.model.r rVarB = this.f7514c.b(point);
        if (rVarB == null) {
            return null;
        }
        return f.d(rVarB);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gd
    @NonNull
    public final VisibleRegion c() {
        return this.f7513b;
    }
}
