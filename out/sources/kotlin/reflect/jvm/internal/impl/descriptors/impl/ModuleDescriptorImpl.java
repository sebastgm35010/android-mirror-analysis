package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleExceptionKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nModuleDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ModuleDescriptorImpl\n+ 2 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n19#2:181\n19#2:185\n19#2:186\n19#2:188\n774#3:182\n865#3,2:183\n1863#3,2:189\n1557#3:191\n1628#3,3:192\n1#4:187\n*S KotlinDebug\n*F\n+ 1 ModuleDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ModuleDescriptorImpl\n*L\n72#1:181\n75#1:185\n78#1:186\n91#1:188\n72#1:182\n72#1:183,2\n95#1:189,2\n101#1:191\n101#1:192,3\n*E\n"})
public final class ModuleDescriptorImpl extends DeclarationDescriptorImpl implements ModuleDescriptor {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final StorageManager f49952g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final KotlinBuiltIns f49953h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final TargetPlatform f49954i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Name f49955j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Map f49956k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final PackageViewDescriptorFactory f49957l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private ModuleDependencies f49958m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private PackageFragmentProvider f49959n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f49960o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f49961p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final Lazy f49962q0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModuleDescriptorImpl(Name moduleName, StorageManager storageManager, KotlinBuiltIns builtIns, TargetPlatform targetPlatform) {
        this(moduleName, storageManager, builtIns, targetPlatform, null, null, 48, null);
        Intrinsics.j(moduleName, "moduleName");
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(builtIns, "builtIns");
    }

    private final String G0() {
        String string = getName().toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    private final CompositePackageFragmentProvider I0() {
        return (CompositePackageFragmentProvider) this.f49962q0.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final boolean K0() {
        return this.f49959n0 != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CompositePackageFragmentProvider M0(ModuleDescriptorImpl this$0) {
        Intrinsics.j(this$0, "this$0");
        ModuleDependencies moduleDependencies = this$0.f49958m0;
        if (moduleDependencies == null) {
            throw new AssertionError("Dependencies of module " + this$0.G0() + " were not set before querying module content");
        }
        List listC = moduleDependencies.c();
        this$0.F0();
        listC.contains(this$0);
        List list = listC;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ModuleDescriptorImpl) it.next()).K0();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PackageFragmentProvider packageFragmentProvider = ((ModuleDescriptorImpl) it2.next()).f49959n0;
            Intrinsics.g(packageFragmentProvider);
            arrayList.add(packageFragmentProvider);
        }
        return new CompositePackageFragmentProvider(arrayList, "CompositeProvider@ModuleDescriptor for " + this$0.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageViewDescriptor N0(ModuleDescriptorImpl this$0, FqName fqName) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(fqName, "fqName");
        return this$0.f49957l0.a(this$0, fqName, this$0.f49952g0);
    }

    public void F0() {
        if (L0()) {
            return;
        }
        InvalidModuleExceptionKt.a(this);
    }

    public final PackageFragmentProvider H0() {
        F0();
        return I0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    public PackageViewDescriptor J(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        F0();
        return (PackageViewDescriptor) this.f49961p0.invoke(fqName);
    }

    public final void J0(PackageFragmentProvider providerForModuleContent) {
        Intrinsics.j(providerForModuleContent, "providerForModuleContent");
        K0();
        this.f49959n0 = providerForModuleContent;
    }

    public boolean L0() {
        return this.f49960o0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    public List M() {
        ModuleDependencies moduleDependencies = this.f49958m0;
        if (moduleDependencies != null) {
            return moduleDependencies.a();
        }
        throw new AssertionError("Dependencies of module " + G0() + " were not set");
    }

    public final void O0(List descriptors) {
        Intrinsics.j(descriptors, "descriptors");
        P0(descriptors, x.e());
    }

    public final void P0(List descriptors, Set friends) {
        Intrinsics.j(descriptors, "descriptors");
        Intrinsics.j(friends, "friends");
        Q0(new ModuleDependenciesImpl(descriptors, friends, kotlin.collections.f.k(), x.e()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    public Object Q(ModuleCapability capability) {
        Intrinsics.j(capability, "capability");
        Object obj = this.f49956k0.get(capability);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final void Q0(ModuleDependencies dependencies) {
        Intrinsics.j(dependencies, "dependencies");
        this.f49958m0 = dependencies;
    }

    public final void R0(ModuleDescriptorImpl... descriptors) {
        Intrinsics.j(descriptors, "descriptors");
        O0(ArraysKt___ArraysKt.z0(descriptors));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public Object T(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return ModuleDescriptor.DefaultImpls.a(this, declarationDescriptorVisitor, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public DeclarationDescriptor b() {
        return ModuleDescriptor.DefaultImpls.b(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    public KotlinBuiltIns m() {
        return this.f49953h0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    public Collection n(FqName fqName, Function1 nameFilter) {
        Intrinsics.j(fqName, "fqName");
        Intrinsics.j(nameFilter, "nameFilter");
        F0();
        return H0().n(fqName, nameFilter);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (!L0()) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        PackageFragmentProvider packageFragmentProvider = this.f49959n0;
        sb.append(packageFragmentProvider != null ? packageFragmentProvider.getClass().getSimpleName() : null);
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    public boolean y(ModuleDescriptor targetModule) {
        Intrinsics.j(targetModule, "targetModule");
        if (Intrinsics.e(this, targetModule)) {
            return true;
        }
        ModuleDependencies moduleDependencies = this.f49958m0;
        Intrinsics.g(moduleDependencies);
        return CollectionsKt___CollectionsKt.Y(moduleDependencies.b(), targetModule) || M().contains(targetModule) || targetModule.M().contains(this);
    }

    public /* synthetic */ ModuleDescriptorImpl(Name name, StorageManager storageManager, KotlinBuiltIns kotlinBuiltIns, TargetPlatform targetPlatform, Map map, Name name2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(name, storageManager, kotlinBuiltIns, (i7 & 8) != 0 ? null : targetPlatform, (i7 & 16) != 0 ? t.i() : map, (i7 & 32) != 0 ? null : name2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleDescriptorImpl(Name moduleName, StorageManager storageManager, KotlinBuiltIns builtIns, TargetPlatform targetPlatform, Map capabilities, Name name) {
        super(Annotations.f49796c0.b(), moduleName);
        Intrinsics.j(moduleName, "moduleName");
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(builtIns, "builtIns");
        Intrinsics.j(capabilities, "capabilities");
        this.f49952g0 = storageManager;
        this.f49953h0 = builtIns;
        this.f49954i0 = targetPlatform;
        this.f49955j0 = name;
        if (moduleName.n()) {
            this.f49956k0 = capabilities;
            PackageViewDescriptorFactory packageViewDescriptorFactory = (PackageViewDescriptorFactory) Q(PackageViewDescriptorFactory.f49973a.a());
            this.f49957l0 = packageViewDescriptorFactory == null ? PackageViewDescriptorFactory.Default.f49976b : packageViewDescriptorFactory;
            this.f49960o0 = true;
            this.f49961p0 = storageManager.i(new g(this));
            this.f49962q0 = LazyKt__LazyJVMKt.b(new h(this));
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + moduleName);
    }
}
