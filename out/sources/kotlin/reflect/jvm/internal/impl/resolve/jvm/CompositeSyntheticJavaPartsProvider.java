package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSyntheticJavaPartsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyntheticJavaPartsProvider.kt\norg/jetbrains/kotlin/resolve/jvm/CompositeSyntheticJavaPartsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1368#2:109\n1454#2,5:110\n1863#2,2:115\n1368#2:117\n1454#2,5:118\n1863#2,2:123\n1863#2,2:125\n1368#2:127\n1454#2,5:128\n1863#2,2:133\n1797#2,3:135\n*S KotlinDebug\n*F\n+ 1 SyntheticJavaPartsProvider.kt\norg/jetbrains/kotlin/resolve/jvm/CompositeSyntheticJavaPartsProvider\n*L\n55#1:109\n55#1:110,5\n64#1:115,2\n68#1:117\n68#1:118,5\n76#1:123,2\n84#1:125,2\n88#1:127\n88#1:128,5\n97#1:133,2\n105#1:135,3\n*E\n"})
public final class CompositeSyntheticJavaPartsProvider implements SyntheticJavaPartsProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f51771b;

    public CompositeSyntheticJavaPartsProvider(List inner) {
        Intrinsics.j(inner, "inner");
        this.f51771b = inner;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public void a(ClassDescriptor thisDescriptor, List result, LazyJavaResolverContext c7) {
        Intrinsics.j(thisDescriptor, "thisDescriptor");
        Intrinsics.j(result, "result");
        Intrinsics.j(c7, "c");
        Iterator it = this.f51771b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).a(thisDescriptor, result, c7);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public PropertyDescriptorImpl b(ClassDescriptor thisDescriptor, PropertyDescriptorImpl propertyDescriptor, LazyJavaResolverContext c7) {
        Intrinsics.j(thisDescriptor, "thisDescriptor");
        Intrinsics.j(propertyDescriptor, "propertyDescriptor");
        Intrinsics.j(c7, "c");
        Iterator it = this.f51771b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((SyntheticJavaPartsProvider) it.next()).b(thisDescriptor, propertyDescriptor, c7);
        }
        return propertyDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public List c(ClassDescriptor thisDescriptor, LazyJavaResolverContext c7) {
        Intrinsics.j(thisDescriptor, "thisDescriptor");
        Intrinsics.j(c7, "c");
        List list = this.f51771b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k.A(arrayList, ((SyntheticJavaPartsProvider) it.next()).c(thisDescriptor, c7));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public List d(ClassDescriptor thisDescriptor, LazyJavaResolverContext c7) {
        Intrinsics.j(thisDescriptor, "thisDescriptor");
        Intrinsics.j(c7, "c");
        List list = this.f51771b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k.A(arrayList, ((SyntheticJavaPartsProvider) it.next()).d(thisDescriptor, c7));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public void e(ClassDescriptor thisDescriptor, Name name, Collection result, LazyJavaResolverContext c7) {
        Intrinsics.j(thisDescriptor, "thisDescriptor");
        Intrinsics.j(name, "name");
        Intrinsics.j(result, "result");
        Intrinsics.j(c7, "c");
        Iterator it = this.f51771b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).e(thisDescriptor, name, result, c7);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public void f(ClassDescriptor thisDescriptor, Name name, Collection result, LazyJavaResolverContext c7) {
        Intrinsics.j(thisDescriptor, "thisDescriptor");
        Intrinsics.j(name, "name");
        Intrinsics.j(result, "result");
        Intrinsics.j(c7, "c");
        Iterator it = this.f51771b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).f(thisDescriptor, name, result, c7);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public List g(ClassDescriptor thisDescriptor, LazyJavaResolverContext c7) {
        Intrinsics.j(thisDescriptor, "thisDescriptor");
        Intrinsics.j(c7, "c");
        List list = this.f51771b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k.A(arrayList, ((SyntheticJavaPartsProvider) it.next()).g(thisDescriptor, c7));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider
    public void h(ClassDescriptor thisDescriptor, Name name, List result, LazyJavaResolverContext c7) {
        Intrinsics.j(thisDescriptor, "thisDescriptor");
        Intrinsics.j(name, "name");
        Intrinsics.j(result, "result");
        Intrinsics.j(c7, "c");
        Iterator it = this.f51771b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider) it.next()).h(thisDescriptor, name, result, c7);
        }
    }
}
