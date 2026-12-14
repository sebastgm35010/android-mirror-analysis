package com.google.android.libraries.navigation.internal.wf;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.ListenableResultFuture;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.RoutingOptions;
import com.google.android.libraries.navigation.SimulationOptions;
import com.google.android.libraries.navigation.Simulator;
import com.google.android.libraries.navigation.Waypoint;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class gc implements Simulator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fj f38559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fy f38560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.uu.i f38561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bm.b f38562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.we.a f38563e;

    public gc(com.google.android.libraries.navigation.internal.uu.i iVar, com.google.android.libraries.navigation.internal.bm.b bVar, com.google.android.libraries.navigation.internal.we.a aVar, fj fjVar, fy fyVar) {
        this.f38561c = iVar;
        this.f38562d = bVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
        this.f38563e = aVar;
        this.f38559a = fjVar;
        this.f38560b = fyVar;
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized void hideDummyTrafficPrompt() {
        try {
            this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aK);
            this.f38561c.a();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized void pause() {
        try {
            this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aL);
            this.f38561c.b();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized void resume() {
        try {
            this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aM);
            this.f38561c.c();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized void setUserLocation(LatLng latLng) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(latLng, "location cannot be null");
            this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aN);
            this.f38561c.d(new com.google.android.libraries.geo.mapcore.api.model.r(latLng.latitude, latLng.longitude));
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized void showDummyTrafficPrompt() {
        try {
            this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aO);
            this.f38561c.e();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final void simulateLocationsAlongExistingRoute() {
        try {
            this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aP);
            ((com.google.android.libraries.navigation.internal.rm.o) this.f38561c).g(new com.google.android.libraries.navigation.internal.uu.h());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized ListenableResultFuture<Navigator.RouteStatus> simulateLocationsAlongNewRoute(List<Waypoint> list) {
        try {
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
        return simulateLocationsAlongNewRoute(list, new RoutingOptions());
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized void unsetUserLocation() {
        try {
            this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aR);
            this.f38561c.h();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized ListenableResultFuture<Navigator.RouteStatus> simulateLocationsAlongNewRoute(List<Waypoint> list, RoutingOptions routingOptions) {
        try {
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
        return simulateLocationsAlongNewRoute(list, routingOptions, new SimulationOptions());
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized void simulateLocationsAlongExistingRoute(SimulationOptions simulationOptions) {
        try {
            this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aP);
            this.f38561c.g(simulationOptions.a());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Simulator
    public final synchronized ListenableResultFuture<Navigator.RouteStatus> simulateLocationsAlongNewRoute(final List<Waypoint> list, RoutingOptions routingOptions, SimulationOptions simulationOptions) {
        try {
            try {
                com.google.android.libraries.navigation.internal.aad.t.c(list, "Tried to set a null destination list.");
                com.google.android.libraries.navigation.internal.aad.t.a(!list.isEmpty(), "Tried to set an empty destination list.");
                Iterator<Waypoint> it = list.iterator();
                while (it.hasNext()) {
                    com.google.android.libraries.navigation.internal.aad.t.c(it.next(), "Tried to set a null destination.");
                }
                com.google.android.libraries.navigation.internal.aad.t.c(routingOptions, "Tried to set null routing options. Use new RoutingOptions() instead.");
                com.google.android.libraries.navigation.internal.aad.t.c(simulationOptions, "Tried to set null simulation options. Use new SimulationOptions() instead.");
                this.f38563e.a(com.google.android.libraries.navigation.internal.ys.p.aQ);
                if (this.f38559a.a()) {
                    com.google.android.libraries.navigation.internal.uv.b bVarI = this.f38561c.i(Waypoint.d(list), ge.b(routingOptions, false, false, this.f38562d), routingOptions.getLocationTimeoutMs(), simulationOptions.a());
                    bVarI.c(new com.google.android.libraries.navigation.internal.uu.a() { // from class: com.google.android.libraries.navigation.internal.wf.gb
                        @Override // com.google.android.libraries.navigation.internal.uu.a
                        public final void a(Object obj) {
                            if (fy.a((com.google.android.libraries.navigation.internal.uu.c) obj)) {
                                this.f38557a.f38559a.b(list.size());
                            }
                        }
                    });
                    return new ga(bVarI);
                }
                m mVarE = m.e();
                mVarE.d(Navigator.RouteStatus.QUOTA_CHECK_FAILED);
                return mVarE;
            } catch (Throwable th) {
                throw th;
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }
}
