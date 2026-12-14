package com.google.android.libraries.navigation.internal.cr;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.google.android.libraries.navigation.internal.cr.i[], still in use, count: 1, list:
  (r0v1 com.google.android.libraries.navigation.internal.cr.i[]) from 0x0024: INVOKE (r0v1 com.google.android.libraries.navigation.internal.cr.i[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)] (LINE:37)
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
public final class i {
    NONE,
    LANE_AWARE_FRAGMENT,
    DIRECTIONS_ROUTE_POLYLINE_OVERLAY;

    static {
        EnumEntriesKt.a(iVarArr);
    }

    private i() {
        super(str, i);
    }

    public static i[] values() {
        return (i[]) f21849d.clone();
    }
}
