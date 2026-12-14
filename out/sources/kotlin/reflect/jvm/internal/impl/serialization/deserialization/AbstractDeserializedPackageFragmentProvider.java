package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.List;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDeserializedPackageFragmentProvider implements PackageFragmentProviderOptimized {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StorageManager f51878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinMetadataFinder f51879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ModuleDescriptor f51880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected DeserializationComponents f51881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MemoizedFunctionToNullable f51882e;

    public AbstractDeserializedPackageFragmentProvider(StorageManager storageManager, KotlinMetadataFinder finder, ModuleDescriptor moduleDescriptor) {
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(finder, "finder");
        Intrinsics.j(moduleDescriptor, "moduleDescriptor");
        this.f51878a = storageManager;
        this.f51879b = finder;
        this.f51880c = moduleDescriptor;
        this.f51882e = storageManager.c(new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageFragmentDescriptor f(AbstractDeserializedPackageFragmentProvider this$0, FqName fqName) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(fqName, "fqName");
        DeserializedPackageFragment deserializedPackageFragmentE = this$0.e(fqName);
        if (deserializedPackageFragmentE == null) {
            return null;
        }
        deserializedPackageFragmentE.G0(this$0.g());
        return deserializedPackageFragmentE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    public List a(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        return kotlin.collections.f.o(this.f51882e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    public void b(FqName fqName, Collection packageFragments) {
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(packageFragments, "packageFragments");
        CollectionsKt.a(packageFragments, this.f51882e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    public boolean c(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        return (this.f51882e.j(fqName) ? (PackageFragmentDescriptor) this.f51882e.invoke(fqName) : e(fqName)) == null;
    }

    protected abstract DeserializedPackageFragment e(FqName fqName);

    protected final DeserializationComponents g() {
        DeserializationComponents deserializationComponents = this.f51881d;
        if (deserializationComponents != null) {
            return deserializationComponents;
        }
        Intrinsics.B("components");
        return null;
    }

    protected final KotlinMetadataFinder h() {
        return this.f51879b;
    }

    protected final ModuleDescriptor i() {
        return this.f51880c;
    }

    protected final StorageManager j() {
        return this.f51878a;
    }

    protected final void k(DeserializationComponents deserializationComponents) {
        Intrinsics.j(deserializationComponents, "<set-?>");
        this.f51881d = deserializationComponents;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    public Collection n(FqName fqName, Function1 nameFilter) {
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(nameFilter, "nameFilter");
        return x.e();
    }
}
