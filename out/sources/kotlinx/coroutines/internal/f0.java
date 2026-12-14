package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 implements CoroutineContext.Key {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadLocal f53083b;

    public f0(ThreadLocal threadLocal) {
        this.f53083b = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && Intrinsics.e(this.f53083b, ((f0) obj).f53083b);
    }

    public int hashCode() {
        return this.f53083b.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f53083b + ')';
    }
}
