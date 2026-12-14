package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyJavaStaticClassScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaStaticClassScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaStaticClassScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,171:1\n1485#2:172\n1510#2,3:173\n1513#2,3:183\n1557#2:192\n1628#2,3:193\n381#3,7:176\n77#4:186\n97#4,5:187\n*S KotlinDebug\n*F\n+ 1 LazyJavaStaticClassScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaStaticClassScope\n*L\n112#1:172\n112#1:173,3\n112#1:183,3\n168#1:192\n168#1:193,3\n112#1:176,7\n114#1:186\n114#1:187,5\n*E\n"})
public final class LazyJavaStaticClassScope extends LazyJavaStaticScope {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final JavaClass f50456n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final JavaClassDescriptor f50457o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaStaticClassScope(LazyJavaResolverContext c7, JavaClass jClass, JavaClassDescriptor ownerDescriptor) {
        super(c7);
        Intrinsics.j(c7, "c");
        Intrinsics.j(jClass, "jClass");
        Intrinsics.j(ownerDescriptor, "ownerDescriptor");
        this.f50456n = jClass;
        this.f50457o = ownerDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m0(JavaMember it) {
        Intrinsics.j(it, "it");
        return it.isStatic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection n0(Name name, MemberScope it) {
        Intrinsics.j(name, "$name");
        Intrinsics.j(it, "it");
        return it.c(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection o0(MemberScope it) {
        Intrinsics.j(it, "it");
        return it.d();
    }

    private final Set p0(final ClassDescriptor classDescriptor, final Set set, final Function1 function1) {
        DFS.b(kotlin.collections.e.e(classDescriptor), n0.f50495a, new DFS.AbstractNodeHandler<ClassDescriptor, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$2
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean a(ClassDescriptor current) {
                Intrinsics.j(current, "current");
                if (current == classDescriptor) {
                    return true;
                }
                MemberScope memberScopeP0 = current.p0();
                Intrinsics.i(memberScopeP0, "getStaticScope(...)");
                if (!(memberScopeP0 instanceof LazyJavaStaticScope)) {
                    return true;
                }
                set.addAll((Collection) function1.invoke(memberScopeP0));
                return false;
            }

            public void d() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            public /* bridge */ /* synthetic */ Object result() {
                d();
                return Unit.f48771a;
            }
        });
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable q0(ClassDescriptor classDescriptor) {
        Collection collectionE = classDescriptor.k().e();
        Intrinsics.i(collectionE, "getSupertypes(...)");
        return SequencesKt___SequencesKt.k(SequencesKt___SequencesKt.B(CollectionsKt___CollectionsKt.W(collectionE), o0.f50497b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassDescriptor r0(KotlinType kotlinType) {
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        if (classifierDescriptorC instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorC;
        }
        return null;
    }

    private final PropertyDescriptor t0(PropertyDescriptor propertyDescriptor) {
        if (propertyDescriptor.getKind().f()) {
            return propertyDescriptor;
        }
        Collection collectionE = propertyDescriptor.e();
        Intrinsics.i(collectionE, "getOverriddenDescriptors(...)");
        Collection<PropertyDescriptor> collection = collectionE;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collection, 10));
        for (PropertyDescriptor propertyDescriptor2 : collection) {
            Intrinsics.g(propertyDescriptor2);
            arrayList.add(t0(propertyDescriptor2));
        }
        return (PropertyDescriptor) CollectionsKt___CollectionsKt.E0(CollectionsKt___CollectionsKt.Z(arrayList));
    }

    private final Set u0(Name name, ClassDescriptor classDescriptor) {
        LazyJavaStaticClassScope lazyJavaStaticClassScopeB = UtilKt.b(classDescriptor);
        return lazyJavaStaticClassScopeB == null ? kotlin.collections.x.e() : CollectionsKt___CollectionsKt.W0(lazyJavaStaticClassScopeB.b(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected void B(Collection result, Name name) {
        Intrinsics.j(result, "result");
        Intrinsics.j(name, "name");
        Collection collectionE = DescriptorResolverUtils.e(name, u0(name, R()), result, R(), L().a().c(), L().a().k().b());
        Intrinsics.i(collectionE, "resolveOverridesForStaticMembers(...)");
        result.addAll(collectionE);
        if (this.f50456n.F()) {
            if (Intrinsics.e(name, StandardNames.f49525f)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorG = DescriptorFactory.g(R());
                Intrinsics.i(simpleFunctionDescriptorG, "createEnumValueOfMethod(...)");
                result.add(simpleFunctionDescriptorG);
            } else if (Intrinsics.e(name, StandardNames.f49523d)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorH = DescriptorFactory.h(R());
                Intrinsics.i(simpleFunctionDescriptorH, "createEnumValuesMethod(...)");
                result.add(simpleFunctionDescriptorH);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticScope, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected void C(Name name, Collection result) {
        Intrinsics.j(name, "name");
        Intrinsics.j(result, "result");
        Set setP0 = p0(R(), new LinkedHashSet(), new m0(name));
        if (!result.isEmpty()) {
            Collection collectionE = DescriptorResolverUtils.e(name, setP0, result, R(), L().a().c(), L().a().k().b());
            Intrinsics.i(collectionE, "resolveOverridesForStaticMembers(...)");
            result.addAll(collectionE);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setP0) {
                PropertyDescriptor propertyDescriptorT0 = t0((PropertyDescriptor) obj);
                Object arrayList = linkedHashMap.get(propertyDescriptorT0);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(propertyDescriptorT0, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionE2 = DescriptorResolverUtils.e(name, (Collection) ((Map.Entry) it.next()).getValue(), result, R(), L().a().c(), L().a().k().b());
                Intrinsics.i(collectionE2, "resolveOverridesForStaticMembers(...)");
                kotlin.collections.k.A(arrayList2, collectionE2);
            }
            result.addAll(arrayList2);
        }
        if (this.f50456n.F() && Intrinsics.e(name, StandardNames.f49524e)) {
            CollectionsKt.a(result, DescriptorFactory.f(R()));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected Set D(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        Set setV0 = CollectionsKt___CollectionsKt.V0(((DeclaredMemberIndex) N().invoke()).d());
        p0(R(), setV0, l0.f50490b);
        if (this.f50456n.F()) {
            setV0.add(StandardNames.f49524e);
        }
        return setV0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public ClassifierDescriptor f(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public ClassDeclaredMemberIndex z() {
        return new ClassDeclaredMemberIndex(this.f50456n, k0.f50487b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public JavaClassDescriptor R() {
        return this.f50457o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected Set v(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        return kotlin.collections.x.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected Set x(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        Set setV0 = CollectionsKt___CollectionsKt.V0(((DeclaredMemberIndex) N().invoke()).a());
        LazyJavaStaticClassScope lazyJavaStaticClassScopeB = UtilKt.b(R());
        Set setA = lazyJavaStaticClassScopeB != null ? lazyJavaStaticClassScopeB.a() : null;
        if (setA == null) {
            setA = kotlin.collections.x.e();
        }
        setV0.addAll(setA);
        if (this.f50456n.F()) {
            setV0.addAll(kotlin.collections.f.n(StandardNames.f49525f, StandardNames.f49523d));
        }
        setV0.addAll(L().a().w().g(R(), L()));
        return setV0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected void y(Collection result, Name name) {
        Intrinsics.j(result, "result");
        Intrinsics.j(name, "name");
        L().a().w().e(R(), name, result, L());
    }
}
