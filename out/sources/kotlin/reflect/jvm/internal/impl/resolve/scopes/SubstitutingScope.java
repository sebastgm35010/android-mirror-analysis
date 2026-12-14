package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Substitutable;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSubstitutingScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubstitutingScope.kt\norg/jetbrains/kotlin/resolve/scopes/SubstitutingScope\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n381#2,3:112\n384#2,4:116\n19#3:115\n1#4:120\n*S KotlinDebug\n*F\n+ 1 SubstitutingScope.kt\norg/jetbrains/kotlin/resolve/scopes/SubstitutingScope\n*L\n52#1:112,3\n52#1:116,4\n54#1:115\n*E\n"})
public final class SubstitutingScope implements MemberScope {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberScope f51831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f51832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TypeSubstitutor f51833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f51834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lazy f51835f;

    public SubstitutingScope(MemberScope workerScope, TypeSubstitutor givenSubstitutor) {
        Intrinsics.j(workerScope, "workerScope");
        Intrinsics.j(givenSubstitutor, "givenSubstitutor");
        this.f51831b = workerScope;
        this.f51832c = LazyKt__LazyJVMKt.b(new f(givenSubstitutor));
        TypeSubstitution typeSubstitutionJ = givenSubstitutor.j();
        Intrinsics.i(typeSubstitutionJ, "getSubstitution(...)");
        this.f51833d = CapturedTypeConstructorKt.h(typeSubstitutionJ, false, 1, null).c();
        this.f51835f = LazyKt__LazyJVMKt.b(new g(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection h(SubstitutingScope this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.l(ResolutionScope.DefaultImpls.a(this$0.f51831b, null, null, 3, null));
    }

    private final Collection k() {
        return (Collection) this.f51835f.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final Collection l(Collection collection) {
        if (this.f51833d.k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetG = CollectionsKt.g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetG.add(m((DeclarationDescriptor) it.next()));
        }
        return linkedHashSetG;
    }

    private final DeclarationDescriptor m(DeclarationDescriptor declarationDescriptor) {
        if (this.f51833d.k()) {
            return declarationDescriptor;
        }
        if (this.f51834e == null) {
            this.f51834e = new HashMap();
        }
        Map map = this.f51834e;
        Intrinsics.g(map);
        Object objC = map.get(declarationDescriptor);
        if (objC == null) {
            if (!(declarationDescriptor instanceof Substitutable)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + declarationDescriptor).toString());
            }
            objC = ((Substitutable) declarationDescriptor).c(this.f51833d);
            if (objC == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + declarationDescriptor + " substitution fails");
            }
            map.put(declarationDescriptor, objC);
        }
        DeclarationDescriptor declarationDescriptor2 = (DeclarationDescriptor) objC;
        Intrinsics.h(declarationDescriptor2, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return declarationDescriptor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TypeSubstitutor n(TypeSubstitutor givenSubstitutor) {
        Intrinsics.j(givenSubstitutor, "$givenSubstitutor");
        return givenSubstitutor.j().c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set a() {
        return this.f51831b.a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection b(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return l(this.f51831b.b(name, location));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection c(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return l(this.f51831b.c(name, location));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set d() {
        return this.f51831b.d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set e() {
        return this.f51831b.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public ClassifierDescriptor f(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        ClassifierDescriptor classifierDescriptorF = this.f51831b.f(name, location);
        if (classifierDescriptorF != null) {
            return (ClassifierDescriptor) m(classifierDescriptorF);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.j(kindFilter, "kindFilter");
        Intrinsics.j(nameFilter, "nameFilter");
        return k();
    }
}
