package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJvmPackageScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/JvmPackageScope\n+ 2 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,109:1\n92#2,14:110\n60#2,5:124\n60#2,5:129\n60#2,5:134\n10431#3,5:139\n10431#3,5:144\n1611#4,9:149\n1863#4:158\n1864#4:160\n1620#4:161\n1#5:159\n37#6,2:162\n*S KotlinDebug\n*F\n+ 1 JvmPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/JvmPackageScope\n*L\n58#1:110,14\n63#1:124,5\n68#1:129,5\n74#1:134,5\n76#1:139,5\n80#1:144,5\n46#1:149,9\n46#1:158\n46#1:160\n46#1:161\n46#1:159\n49#1:162,2\n*E\n"})
public final class JvmPackageScope implements MemberScope {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f50379f = {Reflection.j(new PropertyReference1Impl(Reflection.b(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaResolverContext f50380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LazyJavaPackageFragment f50381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LazyJavaPackageScope f50382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final NotNullLazyValue f50383e;

    public JvmPackageScope(LazyJavaResolverContext c7, JavaPackage jPackage, LazyJavaPackageFragment packageFragment) {
        Intrinsics.j(c7, "c");
        Intrinsics.j(jPackage, "jPackage");
        Intrinsics.j(packageFragment, "packageFragment");
        this.f50380b = c7;
        this.f50381c = packageFragment;
        this.f50382d = new LazyJavaPackageScope(c7, jPackage, packageFragment);
        this.f50383e = c7.e().e(new b(this));
    }

    private final MemberScope[] j() {
        return (MemberScope[]) StorageKt.a(this.f50383e, this, f50379f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope[] k(JvmPackageScope this$0) {
        Intrinsics.j(this$0, "this$0");
        Collection collectionValues = this$0.f50381c.J0().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            MemberScope memberScopeC = this$0.f50380b.a().b().c(this$0.f50381c, (KotlinJvmBinaryClass) it.next());
            if (memberScopeC != null) {
                arrayList.add(memberScopeC);
            }
        }
        return (MemberScope[]) ScopeUtilsKt.b(arrayList).toArray(new MemberScope[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set a() {
        MemberScope[] memberScopeArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArrJ) {
            kotlin.collections.k.A(linkedHashSet, memberScope.a());
        }
        linkedHashSet.addAll(this.f50382d.a());
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection b(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f50382d;
        MemberScope[] memberScopeArrJ = j();
        Collection collectionB = lazyJavaPackageScope.b(name, location);
        for (MemberScope memberScope : memberScopeArrJ) {
            collectionB = ScopeUtilsKt.a(collectionB, memberScope.b(name, location));
        }
        return collectionB == null ? kotlin.collections.x.e() : collectionB;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection c(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f50382d;
        MemberScope[] memberScopeArrJ = j();
        Collection collectionC = lazyJavaPackageScope.c(name, location);
        for (MemberScope memberScope : memberScopeArrJ) {
            collectionC = ScopeUtilsKt.a(collectionC, memberScope.c(name, location));
        }
        return collectionC == null ? kotlin.collections.x.e() : collectionC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set d() {
        MemberScope[] memberScopeArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArrJ) {
            kotlin.collections.k.A(linkedHashSet, memberScope.d());
        }
        linkedHashSet.addAll(this.f50382d.d());
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set e() {
        Set setA = MemberScopeKt.a(ArraysKt___ArraysKt.x(j()));
        if (setA == null) {
            return null;
        }
        setA.addAll(this.f50382d.e());
        return setA;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public ClassifierDescriptor f(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        l(name, location);
        ClassDescriptor classDescriptorL0 = this.f50382d.f(name, location);
        if (classDescriptorL0 != null) {
            return classDescriptorL0;
        }
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope memberScope : j()) {
            ClassifierDescriptor classifierDescriptorF = memberScope.f(name, location);
            if (classifierDescriptorF != null) {
                if (!(classifierDescriptorF instanceof ClassifierDescriptorWithTypeParameters) || !((MemberDescriptor) classifierDescriptorF).o0()) {
                    return classifierDescriptorF;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorF;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.j(kindFilter, "kindFilter");
        Intrinsics.j(nameFilter, "nameFilter");
        LazyJavaPackageScope lazyJavaPackageScope = this.f50382d;
        MemberScope[] memberScopeArrJ = j();
        Collection collectionG = lazyJavaPackageScope.g(kindFilter, nameFilter);
        for (MemberScope memberScope : memberScopeArrJ) {
            collectionG = ScopeUtilsKt.a(collectionG, memberScope.g(kindFilter, nameFilter));
        }
        return collectionG == null ? kotlin.collections.x.e() : collectionG;
    }

    public final LazyJavaPackageScope i() {
        return this.f50382d;
    }

    public void l(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        UtilsKt.b(this.f50380b.a().l(), location, this.f50381c, name);
    }

    public String toString() {
        return "scope for " + this.f50381c;
    }
}
