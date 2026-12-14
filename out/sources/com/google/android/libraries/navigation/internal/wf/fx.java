package com.google.android.libraries.navigation.internal.wf;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.NavigationTrafficData;
import com.google.android.libraries.navigation.RouteSegment;
import com.google.android.libraries.navigation.Waypoint;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fx implements RouteSegment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Waypoint f38542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f38543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavigationTrafficData f38544c;

    public fx(com.google.android.libraries.navigation.internal.uz.a aVar) {
        try {
            this.f38542a = z.c(aVar.f37818a);
            this.f38543b = z.d(aVar.f37819b);
            this.f38544c = new NavigationTrafficData();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.RouteSegment
    public final LatLng getDestinationLatLng() {
        try {
            List list = this.f38543b;
            return (LatLng) list.get(list.size() - 1);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.RouteSegment
    public final Waypoint getDestinationWaypoint() {
        try {
            return this.f38542a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.RouteSegment
    public final List<LatLng> getLatLngs() {
        try {
            return this.f38543b;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.RouteSegment
    public final NavigationTrafficData getTrafficData() {
        try {
            return this.f38544c;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public fx(com.google.android.libraries.navigation.internal.uz.a aVar, NavigationTrafficData navigationTrafficData) {
        try {
            this.f38542a = z.c(aVar.f37818a);
            this.f38543b = z.d(aVar.f37819b);
            this.f38544c = navigationTrafficData;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
