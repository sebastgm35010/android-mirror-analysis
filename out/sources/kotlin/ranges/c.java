package kotlin.ranges;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static final void a(boolean z6, Number step) {
        Intrinsics.j(step, "step");
        if (z6) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }

    public static ClosedFloatingPointRange b(double d7, double d8) {
        return new a(d7, d8);
    }

    public static ClosedFloatingPointRange c(float f7, float f8) {
        return new b(f7, f8);
    }
}
