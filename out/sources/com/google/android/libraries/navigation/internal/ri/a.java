package com.google.android.libraries.navigation.internal.ri;

import com.google.android.libraries.navigation.internal.afb.ea;
import com.google.android.libraries.navigation.internal.afb.eb;
import com.google.android.libraries.navigation.internal.afb.ec;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public static final a f34069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ea f34070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ea f34071c;

    static {
        eb ebVar = ec.f19450a;
        Intrinsics.i(ebVar, "emptyMap(...)");
        Intrinsics.i(ebVar, "emptyMap(...)");
        f34069a = new a(ebVar, ebVar);
    }

    public a(ea laneAwareRoutePolylineMap, ea laneChangesMap) {
        Intrinsics.j(laneAwareRoutePolylineMap, "laneAwareRoutePolylineMap");
        Intrinsics.j(laneChangesMap, "laneChangesMap");
        this.f34070b = laneAwareRoutePolylineMap;
        this.f34071c = laneChangesMap;
    }

    public final com.google.android.libraries.navigation.internal.bh.a a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f34070b, aVar.f34070b) && Intrinsics.e(this.f34071c, aVar.f34071c);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "LaneAwarePolylineChangedEvent(laneAwareRoutePolylineMap=" + this.f34070b + ", laneChangesMap=" + this.f34071c + ")";
    }
}
