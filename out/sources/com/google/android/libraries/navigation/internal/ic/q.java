package com.google.android.libraries.navigation.internal.ic;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.google.android.libraries.navigation.internal.ic.q[], still in use, count: 1, list:
  (r0v1 com.google.android.libraries.navigation.internal.ic.q[]) from 0x004e: INVOKE (r0v1 com.google.android.libraries.navigation.internal.ic.q[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)] (LINE:79)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements s {
    ARRIVED_AT_PLACEMARK("ArrivedAtPlacemark"),
    AUTH_TOKEN_RECENCY("AuthTokenRecency"),
    COMPLETED_NAVIGATION("CompletedNavigation"),
    GEOFENCE_DATA("GeofenceData"),
    TRANSIT_TRIP_PARAMS("TransitTripParams"),
    WAYPOINTS_CHANGED_IN_NAVIGATION("WaypointsHaveChangedInNav");


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f26192h;

    static {
        EnumEntriesKt.a(qVarArr);
    }

    private q(String str) {
        super(str, i);
        this.f26192h = str;
    }

    public static q[] values() {
        return (q[]) f26191g.clone();
    }

    @Override // com.google.android.libraries.navigation.internal.ic.s
    public final String a() {
        return this.f26192h;
    }
}
