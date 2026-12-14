package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ModuleCapability<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f49745a;

    public ModuleCapability(String name) {
        Intrinsics.j(name, "name");
        this.f49745a = name;
    }

    public String toString() {
        return this.f49745a;
    }
}
