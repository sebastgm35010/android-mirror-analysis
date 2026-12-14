package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f49402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f49403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClassLoader f49404c;

    public b2(ClassLoader classLoader) {
        Intrinsics.j(classLoader, "classLoader");
        this.f49402a = new WeakReference(classLoader);
        this.f49403b = System.identityHashCode(classLoader);
        this.f49404c = classLoader;
    }

    public final void a(ClassLoader classLoader) {
        this.f49404c = classLoader;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b2) && this.f49402a.get() == ((b2) obj).f49402a.get();
    }

    public int hashCode() {
        return this.f49403b;
    }

    public String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f49402a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
