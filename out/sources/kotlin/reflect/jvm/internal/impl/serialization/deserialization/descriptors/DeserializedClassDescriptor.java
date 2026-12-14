package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDeclarationsFromSupertypeConflictDataKey;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextClassReceiver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlagsUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ValueClassUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n295#2,2:430\n774#2:432\n865#2,2:433\n1557#2:435\n1628#2,3:436\n1557#2:439\n1628#2,3:440\n1611#2,9:443\n1863#2:452\n1864#2:454\n1620#2:455\n669#2,11:457\n1#3:453\n1#3:456\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor\n*L\n141#1:430,2\n153#1:432\n153#1:433,2\n153#1:435\n153#1:436,3\n159#1:439\n159#1:440,3\n190#1:443,9\n190#1:452\n190#1:454\n190#1:455\n220#1:457,11\n190#1:453\n*E\n"})
public final class DeserializedClassDescriptor extends AbstractClassDescriptor implements DeserializedDescriptor {
    private final NotNullLazyValue A0;
    private final NullableLazyValue B0;
    private final ProtoContainer.Class C0;
    private final Annotations D0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final ProtoBuf.Class f51999j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final BinaryVersion f52000k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final SourceElement f52001l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final ClassId f52002m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Modality f52003n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final DescriptorVisibility f52004o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final ClassKind f52005p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final DeserializationContext f52006q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final boolean f52007r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final MemberScopeImpl f52008s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final a f52009t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final ScopesHolderForClass f52010u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final b f52011v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final DeclarationDescriptor f52012w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final NullableLazyValue f52013x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final NotNullLazyValue f52014y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final NullableLazyValue f52015z0;

    /* JADX INFO: Access modifiers changed from: private */
    final class DeserializedClassMemberScope extends DeserializedMemberScope {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final KotlinTypeRefiner f52016g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final NotNullLazyValue f52017h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final NotNullLazyValue f52018i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ DeserializedClassDescriptor f52019j;

        public DeserializedClassMemberScope(DeserializedClassDescriptor deserializedClassDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f52019j = deserializedClassDescriptor;
            DeserializationContext deserializationContextY0 = deserializedClassDescriptor.Y0();
            List listF0 = deserializedClassDescriptor.Z0().F0();
            Intrinsics.i(listF0, "getFunctionList(...)");
            List listT0 = deserializedClassDescriptor.Z0().T0();
            Intrinsics.i(listT0, "getPropertyList(...)");
            List listB1 = deserializedClassDescriptor.Z0().b1();
            Intrinsics.i(listB1, "getTypeAliasList(...)");
            List listQ0 = deserializedClassDescriptor.Z0().Q0();
            Intrinsics.i(listQ0, "getNestedClassNameList(...)");
            List list = listQ0;
            NameResolver nameResolverG = deserializedClassDescriptor.Y0().g();
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(NameResolverUtilKt.b(nameResolverG, ((Number) it.next()).intValue()));
            }
            super(deserializationContextY0, listF0, listT0, listB1, new g(arrayList));
            this.f52016g = kotlinTypeRefiner;
            this.f52017h = s().h().e(new h(this));
            this.f52018i = s().h().e(new i(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(List it) {
            Intrinsics.j(it, "$it");
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(DeserializedClassMemberScope this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.m(DescriptorKindFilter.f51799o, MemberScope.f51822a.c(), NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        }

        private final void G(Name name, Collection collection, final List list) {
            s().c().n().b().v(name, collection, new ArrayList(list), H(), new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$generateFakeOverrides$1
                @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
                public void a(CallableMemberDescriptor fakeOverride) {
                    Intrinsics.j(fakeOverride, "fakeOverride");
                    OverridingUtil.K(fakeOverride, null);
                    list.add(fakeOverride);
                }

                @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
                protected void e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                    Intrinsics.j(fromSuper, "fromSuper");
                    Intrinsics.j(fromCurrent, "fromCurrent");
                    if (fromCurrent instanceof FunctionDescriptorImpl) {
                        ((FunctionDescriptorImpl) fromCurrent).P0(DeserializedDeclarationsFromSupertypeConflictDataKey.f49740a, fromSuper);
                    }
                }
            });
        }

        private final DeserializedClassDescriptor H() {
            return this.f52019j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection J(DeserializedClassMemberScope this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.f52016g.g(this$0.H());
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        protected boolean A(SimpleFunctionDescriptor function) {
            Intrinsics.j(function, "function");
            return s().c().t().a(this.f52019j, function);
        }

        public void I(Name name, LookupLocation location) {
            Intrinsics.j(name, "name");
            Intrinsics.j(location, "location");
            UtilsKt.a(s().c().p(), location, H(), name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Collection b(Name name, LookupLocation location) {
            Intrinsics.j(name, "name");
            Intrinsics.j(location, "location");
            I(name, location);
            return super.b(name, location);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        public Collection c(Name name, LookupLocation location) {
            Intrinsics.j(name, "name");
            Intrinsics.j(location, "location");
            I(name, location);
            return super.c(name, location);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
        public ClassifierDescriptor f(Name name, LookupLocation location) {
            ClassDescriptor classDescriptorI;
            Intrinsics.j(name, "name");
            Intrinsics.j(location, "location");
            I(name, location);
            b bVar = H().f52011v0;
            return (bVar == null || (classDescriptorI = bVar.i(name)) == null) ? super.f(name, location) : classDescriptorI;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
        public Collection g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
            Intrinsics.j(kindFilter, "kindFilter");
            Intrinsics.j(nameFilter, "nameFilter");
            return (Collection) this.f52017h.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        protected void j(Collection result, Function1 nameFilter) {
            Intrinsics.j(result, "result");
            Intrinsics.j(nameFilter, "nameFilter");
            b bVar = H().f52011v0;
            List listD = bVar != null ? bVar.d() : null;
            if (listD == null) {
                listD = kotlin.collections.f.k();
            }
            result.addAll(listD);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        protected void n(Name name, List functions) {
            Intrinsics.j(name, "name");
            Intrinsics.j(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f52018i.invoke()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((KotlinType) it.next()).o().b(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            functions.addAll(s().c().c().d(name, this.f52019j));
            G(name, arrayList, functions);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        protected void o(Name name, List descriptors) {
            Intrinsics.j(name, "name");
            Intrinsics.j(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f52018i.invoke()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((KotlinType) it.next()).o().c(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            G(name, arrayList, descriptors);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        protected ClassId p(Name name) {
            Intrinsics.j(name, "name");
            return this.f52019j.f52002m0.d(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        protected Set v() {
            List listE = H().f52009t0.e();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                Set setE = ((KotlinType) it.next()).o().e();
                if (setE == null) {
                    return null;
                }
                kotlin.collections.k.A(linkedHashSet, setE);
            }
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        protected Set w() {
            List listE = H().f52009t0.e();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                kotlin.collections.k.A(linkedHashSet, ((KotlinType) it.next()).o().a());
            }
            linkedHashSet.addAll(s().c().c().e(this.f52019j));
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        protected Set x() {
            List listE = H().f52009t0.e();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                kotlin.collections.k.A(linkedHashSet, ((KotlinType) it.next()).o().d());
            }
            return linkedHashSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class a extends AbstractClassTypeConstructor {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final NotNullLazyValue f52021d;

        public a() {
            super(DeserializedClassDescriptor.this.Y0().h());
            this.f52021d = DeserializedClassDescriptor.this.Y0().h().e(new j(DeserializedClassDescriptor.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List L(DeserializedClassDescriptor this$0) {
            Intrinsics.j(this$0, "this$0");
            return TypeParameterUtilsKt.g(this$0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeserializedClassDescriptor c() {
            return DeserializedClassDescriptor.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public boolean d() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List getParameters() {
            return (List) this.f52021d.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        protected Collection r() {
            String strF;
            FqName fqNameA;
            List listO = ProtoTypeTableUtilKt.o(DeserializedClassDescriptor.this.Z0(), DeserializedClassDescriptor.this.Y0().j());
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listO, 10));
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                arrayList.add(deserializedClassDescriptor.Y0().i().u((ProtoBuf.Type) it.next()));
            }
            List listA0 = CollectionsKt___CollectionsKt.A0(arrayList, DeserializedClassDescriptor.this.Y0().c().c().c(DeserializedClassDescriptor.this));
            ArrayList<NotFoundClasses.MockClassDescriptor> arrayList2 = new ArrayList();
            Iterator it2 = listA0.iterator();
            while (it2.hasNext()) {
                ClassifierDescriptor classifierDescriptorC = ((KotlinType) it2.next()).H0().c();
                NotFoundClasses.MockClassDescriptor mockClassDescriptor = classifierDescriptorC instanceof NotFoundClasses.MockClassDescriptor ? (NotFoundClasses.MockClassDescriptor) classifierDescriptorC : null;
                if (mockClassDescriptor != null) {
                    arrayList2.add(mockClassDescriptor);
                }
            }
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterJ = DeserializedClassDescriptor.this.Y0().c().j();
                DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
                ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(arrayList2, 10));
                for (NotFoundClasses.MockClassDescriptor mockClassDescriptor2 : arrayList2) {
                    ClassId classIdN = DescriptorUtilsKt.n(mockClassDescriptor2);
                    if (classIdN == null || (fqNameA = classIdN.a()) == null || (strF = fqNameA.b()) == null) {
                        strF = mockClassDescriptor2.getName().f();
                        Intrinsics.i(strF, "asString(...)");
                    }
                    arrayList3.add(strF);
                }
                errorReporterJ.b(deserializedClassDescriptor2, arrayList3);
            }
            return CollectionsKt___CollectionsKt.S0(listA0);
        }

        public String toString() {
            String string = DeserializedClassDescriptor.this.getName().toString();
            Intrinsics.i(string, "toString(...)");
            return string;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        protected SupertypeLoopChecker v() {
            return SupertypeLoopChecker.EMPTY.f49769a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f52023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MemoizedFunctionToNullable f52024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final NotNullLazyValue f52025c;

        public b() {
            List listA0 = DeserializedClassDescriptor.this.Z0().A0();
            Intrinsics.i(listA0, "getEnumEntryList(...)");
            List list = listA0;
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(kotlin.collections.s.e(kotlin.collections.g.v(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(NameResolverUtilKt.b(DeserializedClassDescriptor.this.Y0().g(), ((ProtoBuf.EnumEntry) obj).D()), obj);
            }
            this.f52023a = linkedHashMap;
            this.f52024b = DeserializedClassDescriptor.this.Y0().h().c(new k(this, DeserializedClassDescriptor.this));
            this.f52025c = DeserializedClassDescriptor.this.Y0().h().e(new l(this));
        }

        private final Set e() {
            HashSet hashSet = new HashSet();
            Iterator it = DeserializedClassDescriptor.this.k().e().iterator();
            while (it.hasNext()) {
                for (DeclarationDescriptor declarationDescriptor : ResolutionScope.DefaultImpls.a(((KotlinType) it.next()).o(), null, null, 3, null)) {
                    if ((declarationDescriptor instanceof SimpleFunctionDescriptor) || (declarationDescriptor instanceof PropertyDescriptor)) {
                        hashSet.add(((CallableMemberDescriptor) declarationDescriptor).getName());
                    }
                }
            }
            List listF0 = DeserializedClassDescriptor.this.Z0().F0();
            Intrinsics.i(listF0, "getFunctionList(...)");
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            Iterator it2 = listF0.iterator();
            while (it2.hasNext()) {
                hashSet.add(NameResolverUtilKt.b(deserializedClassDescriptor.Y0().g(), ((ProtoBuf.Function) it2.next()).b0()));
            }
            List listT0 = DeserializedClassDescriptor.this.Z0().T0();
            Intrinsics.i(listT0, "getPropertyList(...)");
            DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
            Iterator it3 = listT0.iterator();
            while (it3.hasNext()) {
                hashSet.add(NameResolverUtilKt.b(deserializedClassDescriptor2.Y0().g(), ((ProtoBuf.Property) it3.next()).a0()));
            }
            return kotlin.collections.y.k(hashSet, hashSet);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ClassDescriptor f(b this$0, DeserializedClassDescriptor this$1, Name name) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            Intrinsics.j(name, "name");
            ProtoBuf.EnumEntry enumEntry = (ProtoBuf.EnumEntry) this$0.f52023a.get(name);
            if (enumEntry != null) {
                return EnumEntrySyntheticClassDescriptor.G0(this$1.Y0().h(), this$1, name, this$0.f52025c, new DeserializedAnnotations(this$1.Y0().h(), new m(this$1, enumEntry)), SourceElement.f49767a);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List g(DeserializedClassDescriptor this$0, ProtoBuf.EnumEntry proto) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(proto, "$proto");
            return CollectionsKt___CollectionsKt.S0(this$0.Y0().c().d().c(this$0.d1(), proto));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set h(b this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.e();
        }

        public final Collection d() {
            Set setKeySet = this.f52023a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                ClassDescriptor classDescriptorI = i((Name) it.next());
                if (classDescriptorI != null) {
                    arrayList.add(classDescriptorI);
                }
            }
            return arrayList;
        }

        public final ClassDescriptor i(Name name) {
            Intrinsics.j(name, "name");
            return (ClassDescriptor) this.f52024b.invoke(name);
        }
    }

    /* synthetic */ class c extends FunctionReference implements Function1 {
        c(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SimpleType invoke(ProtoBuf.Type p6) {
            Intrinsics.j(p6, "p0");
            return TypeDeserializer.q((TypeDeserializer) this.receiver, p6, false, 2, null);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "simpleType";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(Intrinsics.Kotlin.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }
    }

    /* synthetic */ class d extends FunctionReference implements Function1 {
        d(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SimpleType invoke(Name p6) {
            Intrinsics.j(p6, "p0");
            return ((DeserializedClassDescriptor) this.receiver).e1(p6);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "getValueClassPropertyType";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(DeserializedClassDescriptor.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }
    }

    /* synthetic */ class e extends FunctionReference implements Function1 {
        e(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DeserializedClassMemberScope invoke(KotlinTypeRefiner p6) {
            Intrinsics.j(p6, "p0");
            return new DeserializedClassMemberScope((DeserializedClassDescriptor) this.receiver, p6);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(DeserializedClassMemberScope.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedClassDescriptor(DeserializationContext outerContext, ProtoBuf.Class classProto, NameResolver nameResolver, BinaryVersion metadataVersion, SourceElement sourceElement) {
        MemberScopeImpl staticScopeForKotlinEnum;
        super(outerContext.h(), NameResolverUtilKt.a(nameResolver, classProto.C0()).h());
        Intrinsics.j(outerContext, "outerContext");
        Intrinsics.j(classProto, "classProto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(metadataVersion, "metadataVersion");
        Intrinsics.j(sourceElement, "sourceElement");
        this.f51999j0 = classProto;
        this.f52000k0 = metadataVersion;
        this.f52001l0 = sourceElement;
        this.f52002m0 = NameResolverUtilKt.a(nameResolver, classProto.C0());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f51966a;
        this.f52003n0 = protoEnumFlags.b((ProtoBuf.Modality) Flags.f51240e.d(classProto.B0()));
        this.f52004o0 = ProtoEnumFlagsUtilsKt.a(protoEnumFlags, (ProtoBuf.Visibility) Flags.f51239d.d(classProto.B0()));
        ClassKind classKindA = protoEnumFlags.a((ProtoBuf.Class.Kind) Flags.f51241f.d(classProto.B0()));
        this.f52005p0 = classKindA;
        List listE1 = classProto.e1();
        Intrinsics.i(listE1, "getTypeParameterList(...)");
        ProtoBuf.TypeTable typeTableF1 = classProto.f1();
        Intrinsics.i(typeTableF1, "getTypeTable(...)");
        TypeTable typeTable = new TypeTable(typeTableF1);
        VersionRequirementTable.Companion companion = VersionRequirementTable.f51269b;
        ProtoBuf.VersionRequirementTable versionRequirementTableH1 = classProto.h1();
        Intrinsics.i(versionRequirementTableH1, "getVersionRequirementTable(...)");
        DeserializationContext deserializationContextA = outerContext.a(this, listE1, nameResolver, typeTable, companion.a(versionRequirementTableH1), metadataVersion);
        this.f52006q0 = deserializationContextA;
        Boolean boolD = Flags.f51248m.d(classProto.B0());
        Intrinsics.i(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        this.f52007r0 = zBooleanValue;
        ClassKind classKind = ClassKind.ENUM_CLASS;
        if (classKindA == classKind) {
            staticScopeForKotlinEnum = new StaticScopeForKotlinEnum(deserializationContextA.h(), this, zBooleanValue || Intrinsics.e(deserializationContextA.c().i().a(), Boolean.TRUE));
        } else {
            staticScopeForKotlinEnum = MemberScope.Empty.f51825b;
        }
        this.f52008s0 = staticScopeForKotlinEnum;
        this.f52009t0 = new a();
        this.f52010u0 = ScopesHolderForClass.f49761e.a(this, deserializationContextA.h(), deserializationContextA.c().n().c(), new e(this));
        this.f52011v0 = classKindA == classKind ? new b() : null;
        DeclarationDescriptor declarationDescriptorE = outerContext.e();
        this.f52012w0 = declarationDescriptorE;
        this.f52013x0 = deserializationContextA.h().g(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(this));
        this.f52014y0 = deserializationContextA.h().e(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.b(this));
        this.f52015z0 = deserializationContextA.h().g(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c(this));
        this.A0 = deserializationContextA.h().e(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.d(this));
        this.B0 = deserializationContextA.h().g(new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.e(this));
        NameResolver nameResolverG = deserializationContextA.g();
        TypeTable typeTableJ = deserializationContextA.j();
        DeserializedClassDescriptor deserializedClassDescriptor = declarationDescriptorE instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) declarationDescriptorE : null;
        this.C0 = new ProtoContainer.Class(classProto, nameResolverG, typeTableJ, sourceElement, deserializedClassDescriptor != null ? deserializedClassDescriptor.C0 : null);
        this.D0 = !Flags.f51238c.d(classProto.B0()).booleanValue() ? Annotations.f49796c0.b() : new NonEmptyDeserializedAnnotations(deserializationContextA.h(), new f(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List P0(DeserializedClassDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return CollectionsKt___CollectionsKt.S0(this$0.f52006q0.c().d().b(this$0.C0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassDescriptor Q0(DeserializedClassDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.R0();
    }

    private final ClassDescriptor R0() {
        if (!this.f51999j0.i1()) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorF = a1().f(NameResolverUtilKt.b(this.f52006q0.g(), this.f51999j0.o0()), NoLookupLocation.FROM_DESERIALIZATION);
        if (classifierDescriptorF instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorF;
        }
        return null;
    }

    private final Collection S0() {
        return CollectionsKt___CollectionsKt.A0(CollectionsKt___CollectionsKt.A0(U0(), kotlin.collections.f.o(w())), this.f52006q0.c().c().b(this));
    }

    private final ClassConstructorDescriptor T0() {
        Object next;
        if (this.f52005p0.g()) {
            ClassConstructorDescriptorImpl classConstructorDescriptorImplL = DescriptorFactory.l(this, SourceElement.f49767a);
            classConstructorDescriptorImplL.b1(p());
            return classConstructorDescriptorImplL;
        }
        List listR0 = this.f51999j0.r0();
        Intrinsics.i(listR0, "getConstructorList(...)");
        Iterator it = listR0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!Flags.f51249n.d(((ProtoBuf.Constructor) next).H()).booleanValue()));
        ProtoBuf.Constructor constructor = (ProtoBuf.Constructor) next;
        if (constructor != null) {
            return this.f52006q0.f().r(constructor, true);
        }
        return null;
    }

    private final List U0() {
        List listR0 = this.f51999j0.r0();
        Intrinsics.i(listR0, "getConstructorList(...)");
        ArrayList<ProtoBuf.Constructor> arrayList = new ArrayList();
        for (Object obj : listR0) {
            Boolean boolD = Flags.f51249n.d(((ProtoBuf.Constructor) obj).H());
            Intrinsics.i(boolD, "get(...)");
            if (boolD.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(arrayList, 10));
        for (ProtoBuf.Constructor constructor : arrayList) {
            MemberDeserializer memberDeserializerF = this.f52006q0.f();
            Intrinsics.g(constructor);
            arrayList2.add(memberDeserializerF.r(constructor, false));
        }
        return arrayList2;
    }

    private final Collection V0() {
        if (this.f52003n0 != Modality.SEALED) {
            return kotlin.collections.f.k();
        }
        List<Integer> listU0 = this.f51999j0.U0();
        Intrinsics.g(listU0);
        if (!(!listU0.isEmpty())) {
            return CliSealedClassInheritorsProvider.f51685a.a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listU0) {
            DeserializationComponents deserializationComponentsC = this.f52006q0.c();
            NameResolver nameResolverG = this.f52006q0.g();
            Intrinsics.g(num);
            ClassDescriptor classDescriptorB = deserializationComponentsC.b(NameResolverUtilKt.a(nameResolverG, num.intValue()));
            if (classDescriptorB != null) {
                arrayList.add(classDescriptorB);
            }
        }
        return arrayList;
    }

    private final ValueClassRepresentation W0() {
        if (!isInline() && !r()) {
            return null;
        }
        ValueClassRepresentation valueClassRepresentationA = ValueClassUtilKt.a(this.f51999j0, this.f52006q0.g(), this.f52006q0.j(), new c(this.f52006q0.i()), new d(this));
        if (valueClassRepresentationA != null) {
            return valueClassRepresentationA;
        }
        if (this.f52000k0.c(1, 5, 1)) {
            return null;
        }
        ClassConstructorDescriptor classConstructorDescriptorW = w();
        if (classConstructorDescriptorW == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List listG = classConstructorDescriptorW.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        Name name = ((ValueParameterDescriptor) CollectionsKt___CollectionsKt.g0(listG)).getName();
        Intrinsics.i(name, "getName(...)");
        SimpleType simpleTypeE1 = e1(name);
        if (simpleTypeE1 != null) {
            return new InlineClassRepresentation(name, simpleTypeE1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection X0(DeserializedClassDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.S0();
    }

    private final DeserializedClassMemberScope a1() {
        return (DeserializedClassMemberScope) this.f52010u0.c(this.f52006q0.c().n().c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SimpleType e1(Name name) {
        Iterator it = a1().c(name, NoLookupLocation.FROM_DESERIALIZATION).iterator();
        boolean z6 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z6) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((PropertyDescriptor) next).c0() == null) {
                if (!z6) {
                    z6 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        PropertyDescriptor propertyDescriptor = (PropertyDescriptor) obj;
        return (SimpleType) (propertyDescriptor != null ? propertyDescriptor.getType() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassConstructorDescriptor g1(DeserializedClassDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection h1(DeserializedClassDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.V0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ValueClassRepresentation i1(DeserializedClassDescriptor this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.W0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean D0() {
        Boolean boolD = Flags.f51243h.d(this.f51999j0.B0());
        Intrinsics.i(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public Collection S() {
        return (Collection) this.A0.invoke();
    }

    public final DeserializationContext Y0() {
        return this.f52006q0;
    }

    public final ProtoBuf.Class Z0() {
        return this.f51999j0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    public DeclarationDescriptor b() {
        return this.f52012w0;
    }

    public final BinaryVersion b1() {
        return this.f52000k0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public MemberScopeImpl p0() {
        return this.f52008s0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ValueClassRepresentation d0() {
        return (ValueClassRepresentation) this.B0.invoke();
    }

    public final ProtoContainer.Class d1() {
        return this.C0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public Modality f() {
        return this.f52003n0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean f0() {
        return false;
    }

    public final boolean f1(Name name) {
        Intrinsics.j(name, "name");
        return a1().t().contains(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public List g0() {
        List listB = ProtoTypeTableUtilKt.b(this.f51999j0, this.f52006q0.j());
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReceiverParameterDescriptorImpl(R(), new ContextClassReceiver(this, this.f52006q0.i().u((ProtoBuf.Type) it.next()), null, null), Annotations.f49796c0.b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return this.D0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        return this.f52005p0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return this.f52001l0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    public DescriptorVisibility getVisibility() {
        return this.f52004o0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean i0() {
        return Flags.f51241f.d(this.f51999j0.B0()) == ProtoBuf.Class.Kind.COMPANION_OBJECT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        Boolean boolD = Flags.f51244i.d(this.f51999j0.B0());
        Intrinsics.i(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return Flags.f51246k.d(this.f51999j0.B0()).booleanValue() && this.f52000k0.e(1, 4, 1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public TypeConstructor k() {
        return this.f52009t0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean k0() {
        Boolean boolD = Flags.f51247l.d(this.f51999j0.B0());
        Intrinsics.i(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public Collection l() {
        return (Collection) this.f52014y0.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    protected MemberScope n0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f52010u0.c(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean o0() {
        Boolean boolD = Flags.f51245j.d(this.f51999j0.B0());
        Intrinsics.i(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public List q() {
        return this.f52006q0.i().m();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassDescriptor q0() {
        return (ClassDescriptor) this.f52015z0.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean r() {
        return Flags.f51246k.d(this.f51999j0.B0()).booleanValue() && this.f52000k0.c(1, 4, 2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("deserialized ");
        sb.append(o0() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public boolean u() {
        Boolean boolD = Flags.f51242g.d(this.f51999j0.B0());
        Intrinsics.i(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassConstructorDescriptor w() {
        return (ClassConstructorDescriptor) this.f52013x0.invoke();
    }
}
