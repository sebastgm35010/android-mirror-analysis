package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f52837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f52838b;

    public e0(Object obj, Function1 function1) {
        this.f52837a = obj;
        this.f52838b = function1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f52837a, e0Var.f52837a) && Intrinsics.e(this.f52838b, e0Var.f52838b);
    }

    public int hashCode() {
        Object obj = this.f52837a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f52838b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f52837a + ", onCancellation=" + this.f52838b + ')';
    }
}
