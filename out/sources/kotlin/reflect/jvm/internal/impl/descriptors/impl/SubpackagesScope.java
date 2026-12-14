package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
public class SubpackagesScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ModuleDescriptor f50018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FqName f50019c;

    public SubpackagesScope(ModuleDescriptor moduleDescriptor, FqName fqName) {
        Intrinsics.j(moduleDescriptor, "moduleDescriptor");
        Intrinsics.j(fqName, "fqName");
        this.f50018b = moduleDescriptor;
        this.f50019c = fqName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set e() {
        return x.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.j(kindFilter, "kindFilter");
        Intrinsics.j(nameFilter, "nameFilter");
        if (!kindFilter.a(DescriptorKindFilter.f51787c.f())) {
            return kotlin.collections.f.k();
        }
        if (this.f50019c.d() && kindFilter.l().contains(DescriptorKindExclude.TopLevelPackages.f51786a)) {
            return kotlin.collections.f.k();
        }
        Collection collectionN = this.f50018b.n(this.f50019c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionN.size());
        Iterator it = collectionN.iterator();
        while (it.hasNext()) {
            Name nameG = ((FqName) it.next()).g();
            Intrinsics.i(nameG, "shortName(...)");
            if (((Boolean) nameFilter.invoke(nameG)).booleanValue()) {
                CollectionsKt.a(arrayList, h(nameG));
            }
        }
        return arrayList;
    }

    protected final PackageViewDescriptor h(Name name) {
        Intrinsics.j(name, "name");
        if (name.n()) {
            return null;
        }
        ModuleDescriptor moduleDescriptor = this.f50018b;
        FqName fqNameC = this.f50019c.c(name);
        Intrinsics.i(fqNameC, "child(...)");
        PackageViewDescriptor packageViewDescriptorJ = moduleDescriptor.J(fqNameC);
        if (packageViewDescriptorJ.isEmpty()) {
            return null;
        }
        return packageViewDescriptorJ;
    }

    public String toString() {
        return "subpackages of " + this.f50019c + " from " + this.f50018b;
    }
}
