package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public interface PackageViewDescriptorFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f49973a = Companion.f49974a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f49974a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ModuleCapability f49975b = new ModuleCapability("PackageViewDescriptorFactory");

        private Companion() {
        }

        public final ModuleCapability a() {
            return f49975b;
        }
    }

    public static final class Default implements PackageViewDescriptorFactory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Default f49976b = new Default();

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageViewDescriptorFactory
        public PackageViewDescriptor a(ModuleDescriptorImpl module, FqName fqName, StorageManager storageManager) {
            Intrinsics.j(module, "module");
            Intrinsics.j(fqName, "fqName");
            Intrinsics.j(storageManager, "storageManager");
            return new LazyPackageViewDescriptorImpl(module, fqName, storageManager);
        }
    }

    PackageViewDescriptor a(ModuleDescriptorImpl moduleDescriptorImpl, FqName fqName, StorageManager storageManager);
}
