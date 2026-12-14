package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyPackageViewDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPackageViewDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/LazyPackageViewDescriptorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1557#2:72\n1628#2,3:73\n*S KotlinDebug\n*F\n+ 1 LazyPackageViewDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/LazyPackageViewDescriptorImpl\n*L\n49#1:72\n49#1:73,3\n*E\n"})
public class LazyPackageViewDescriptorImpl extends DeclarationDescriptorImpl implements PackageViewDescriptor {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f49933l0 = {Reflection.j(new PropertyReference1Impl(Reflection.b(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(LazyPackageViewDescriptorImpl.class), "empty", "getEmpty()Z"))};

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ModuleDescriptorImpl f49934g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final FqName f49935h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final NotNullLazyValue f49936i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final NotNullLazyValue f49937j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final MemberScope f49938k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyPackageViewDescriptorImpl(ModuleDescriptorImpl module, FqName fqName, StorageManager storageManager) {
        super(Annotations.f49796c0.b(), fqName.h());
        Intrinsics.j(module, "module");
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(storageManager, "storageManager");
        this.f49934g0 = module;
        this.f49935h0 = fqName;
        this.f49936i0 = storageManager.e(new d(this));
        this.f49937j0 = storageManager.e(new e(this));
        this.f49938k0 = new LazyScopeAdapter(storageManager, new f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G0(LazyPackageViewDescriptorImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        return PackageFragmentProviderKt.b(this$0.A0().H0(), this$0.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List H0(LazyPackageViewDescriptorImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        return PackageFragmentProviderKt.c(this$0.A0().H0(), this$0.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope L0(LazyPackageViewDescriptorImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.isEmpty()) {
            return MemberScope.Empty.f51825b;
        }
        List listI = this$0.I();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(((PackageFragmentDescriptor) it.next()).o());
        }
        List listB0 = CollectionsKt___CollectionsKt.B0(arrayList, new SubpackagesScope(this$0.A0(), this$0.d()));
        return ChainedMemberScope.f51781d.a("package view scope for " + this$0.d() + " in " + this$0.A0().getName(), listB0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    public List I() {
        return (List) StorageKt.a(this.f49936i0, this, f49933l0[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public PackageViewDescriptor b() {
        if (d().d()) {
            return null;
        }
        ModuleDescriptorImpl moduleDescriptorImplA0 = A0();
        FqName fqNameE = d().e();
        Intrinsics.i(fqNameE, "parent(...)");
        return moduleDescriptorImplA0.J(fqNameE);
    }

    protected final boolean J0() {
        return ((Boolean) StorageKt.a(this.f49937j0, this, f49933l0[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public ModuleDescriptorImpl A0() {
        return this.f49934g0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public Object T(DeclarationDescriptorVisitor visitor, Object obj) {
        Intrinsics.j(visitor, "visitor");
        return visitor.b(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    public FqName d() {
        return this.f49935h0;
    }

    public boolean equals(Object obj) {
        PackageViewDescriptor packageViewDescriptor = obj instanceof PackageViewDescriptor ? (PackageViewDescriptor) obj : null;
        return packageViewDescriptor != null && Intrinsics.e(d(), packageViewDescriptor.d()) && Intrinsics.e(A0(), packageViewDescriptor.A0());
    }

    public int hashCode() {
        return (A0().hashCode() * 31) + d().hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    public boolean isEmpty() {
        return J0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    public MemberScope o() {
        return this.f49938k0;
    }
}
