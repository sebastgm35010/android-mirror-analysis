package j3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f48426a;

    public b(Object obj) {
        this.f48426a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f48426a, ((b) obj).f48426a);
    }

    public int hashCode() {
        Object obj = this.f48426a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "ApiRequest(context=" + this.f48426a + ')';
    }
}
