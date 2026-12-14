package com.google.android.libraries.navigation.internal.fz;

import kotlin.Deprecated;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.google.android.libraries.navigation.internal.fz.d[], still in use, count: 1, list:
  (r0v1 com.google.android.libraries.navigation.internal.fz.d[]) from 0x002e: INVOKE (r0v1 com.google.android.libraries.navigation.internal.fz.d[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)] (LINE:47)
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
@Deprecated(message = "Check equality against the sentinel values or type against GoogleAccount/IncognitoAccount.")
public final class d {
    UNKNOWN,
    GOOGLE,
    INCOGNITO,
    SIGNED_OUT;

    static {
        EnumEntriesKt.a(dVarArr);
    }

    private d() {
        super(str, i);
    }

    public static d[] values() {
        return (d[]) f24605e.clone();
    }
}
