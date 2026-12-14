package kotlin;

import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static void a(Throwable th, Throwable exception) {
        Intrinsics.j(th, "<this>");
        Intrinsics.j(exception, "exception");
        if (th != exception) {
            PlatformImplementationsKt.f48995a.a(th, exception);
        }
    }
}
