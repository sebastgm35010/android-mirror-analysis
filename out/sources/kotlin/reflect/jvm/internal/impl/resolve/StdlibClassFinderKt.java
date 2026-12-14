package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public final class StdlibClassFinderKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ModuleCapability f51717a = new ModuleCapability("StdlibClassFinder");

    public static final StdlibClassFinder a(ModuleDescriptor moduleDescriptor) {
        Intrinsics.j(moduleDescriptor, "<this>");
        StdlibClassFinder stdlibClassFinder = (StdlibClassFinder) moduleDescriptor.Q(f51717a);
        return stdlibClassFinder == null ? a.f51718a : stdlibClassFinder;
    }
}
