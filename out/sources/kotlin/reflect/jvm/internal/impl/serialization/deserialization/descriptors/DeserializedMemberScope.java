package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.resolve.MemberComparator;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DeserializedMemberScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f52027f = {Reflection.j(new PropertyReference1Impl(Reflection.b(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), Reflection.j(new PropertyReference1Impl(Reflection.b(DeserializedMemberScope.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeserializationContext f52028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f52029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NotNullLazyValue f52030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final NullableLazyValue f52031e;

    /* JADX INFO: Access modifiers changed from: private */
    final class OptimizedImplementation implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ KProperty[] f52032j = {Reflection.j(new PropertyReference1Impl(Reflection.b(OptimizedImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.j(new PropertyReference1Impl(Reflection.b(OptimizedImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f52033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f52034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f52035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final MemoizedFunctionToNotNull f52036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final MemoizedFunctionToNotNull f52037e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final MemoizedFunctionToNullable f52038f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final NotNullLazyValue f52039g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final NotNullLazyValue f52040h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ DeserializedMemberScope f52041i;

        public OptimizedImplementation(DeserializedMemberScope deserializedMemberScope, List functionList, List propertyList, List typeAliasList) throws IOException {
            Map mapI;
            Intrinsics.j(functionList, "functionList");
            Intrinsics.j(propertyList, "propertyList");
            Intrinsics.j(typeAliasList, "typeAliasList");
            this.f52041i = deserializedMemberScope;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                Name nameB = NameResolverUtilKt.b(deserializedMemberScope.s().g(), ((ProtoBuf.Function) ((MessageLite) obj)).b0());
                Object arrayList = linkedHashMap.get(nameB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(nameB, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f52033a = r(linkedHashMap);
            DeserializedMemberScope deserializedMemberScope2 = this.f52041i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                Name nameB2 = NameResolverUtilKt.b(deserializedMemberScope2.s().g(), ((ProtoBuf.Property) ((MessageLite) obj2)).a0());
                Object arrayList2 = linkedHashMap2.get(nameB2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(nameB2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f52034b = r(linkedHashMap2);
            if (this.f52041i.s().c().g().f()) {
                DeserializedMemberScope deserializedMemberScope3 = this.f52041i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    Name nameB3 = NameResolverUtilKt.b(deserializedMemberScope3.s().g(), ((ProtoBuf.TypeAlias) ((MessageLite) obj3)).U());
                    Object arrayList3 = linkedHashMap3.get(nameB3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(nameB3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapI = r(linkedHashMap3);
            } else {
                mapI = kotlin.collections.t.i();
            }
            this.f52035c = mapI;
            this.f52036d = this.f52041i.s().h().i(new z(this));
            this.f52037e = this.f52041i.s().h().i(new a0(this));
            this.f52038f = this.f52041i.s().h().c(new b0(this));
            this.f52039g = this.f52041i.s().h().e(new c0(this, this.f52041i));
            this.f52040h = this.f52041i.s().h().e(new d0(this, this.f52041i));
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002c  */
        private final Collection m(Name name) {
            List<ProtoBuf.Function> listK;
            Map map = this.f52033a;
            Parser PARSER = ProtoBuf.Function.A0;
            Intrinsics.i(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f52041i;
            byte[] bArr = (byte[]) map.get(name);
            if (bArr != null) {
                List listH = SequencesKt___SequencesKt.H(SequencesKt__SequencesKt.i(new DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1(PARSER, new ByteArrayInputStream(bArr), this.f52041i)));
                if (listH != null) {
                    listK = listH;
                } else {
                    listK = kotlin.collections.f.k();
                }
            } else {
                listK = kotlin.collections.f.k();
            }
            ArrayList arrayList = new ArrayList(listK.size());
            for (ProtoBuf.Function function : listK) {
                MemberDeserializer memberDeserializerF = deserializedMemberScope.s().f();
                Intrinsics.g(function);
                SimpleFunctionDescriptor simpleFunctionDescriptorS = memberDeserializerF.s(function);
                if (!deserializedMemberScope.A(simpleFunctionDescriptorS)) {
                    simpleFunctionDescriptorS = null;
                }
                if (simpleFunctionDescriptorS != null) {
                    arrayList.add(simpleFunctionDescriptorS);
                }
            }
            deserializedMemberScope.n(name, arrayList);
            return CollectionsKt.c(arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002c  */
        private final Collection n(Name name) {
            List<ProtoBuf.Property> listK;
            Map map = this.f52034b;
            Parser PARSER = ProtoBuf.Property.A0;
            Intrinsics.i(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f52041i;
            byte[] bArr = (byte[]) map.get(name);
            if (bArr != null) {
                List listH = SequencesKt___SequencesKt.H(SequencesKt__SequencesKt.i(new DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1(PARSER, new ByteArrayInputStream(bArr), this.f52041i)));
                if (listH != null) {
                    listK = listH;
                } else {
                    listK = kotlin.collections.f.k();
                }
            } else {
                listK = kotlin.collections.f.k();
            }
            ArrayList arrayList = new ArrayList(listK.size());
            for (ProtoBuf.Property property : listK) {
                MemberDeserializer memberDeserializerF = deserializedMemberScope.s().f();
                Intrinsics.g(property);
                PropertyDescriptor propertyDescriptorU = memberDeserializerF.u(property);
                if (propertyDescriptorU != null) {
                    arrayList.add(propertyDescriptorU);
                }
            }
            deserializedMemberScope.o(name, arrayList);
            return CollectionsKt.c(arrayList);
        }

        private final TypeAliasDescriptor o(Name name) {
            ProtoBuf.TypeAlias typeAliasL0;
            byte[] bArr = (byte[]) this.f52035c.get(name);
            if (bArr == null || (typeAliasL0 = ProtoBuf.TypeAlias.l0(new ByteArrayInputStream(bArr), this.f52041i.s().c().k())) == null) {
                return null;
            }
            return this.f52041i.s().f().z(typeAliasL0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set p(OptimizedImplementation this$0, DeserializedMemberScope this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            return kotlin.collections.y.k(this$0.f52033a.keySet(), this$1.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection q(OptimizedImplementation this$0, Name it) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(it, "it");
            return this$0.m(it);
        }

        private final Map r(Map map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.s.e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((AbstractMessageLite) it.next()).g(byteArrayOutputStream);
                    arrayList.add(Unit.f48771a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection s(OptimizedImplementation this$0, Name it) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(it, "it");
            return this$0.n(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TypeAliasDescriptor t(OptimizedImplementation this$0, Name it) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(it, "it");
            return this$0.o(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set u(OptimizedImplementation this$0, DeserializedMemberScope this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            return kotlin.collections.y.k(this$0.f52034b.keySet(), this$1.x());
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Set a() {
            return (Set) StorageKt.a(this.f52039g, this, f52032j[0]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Collection b(Name name, LookupLocation location) {
            Intrinsics.j(name, "name");
            Intrinsics.j(location, "location");
            return !a().contains(name) ? kotlin.collections.f.k() : (Collection) this.f52036d.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Collection c(Name name, LookupLocation location) {
            Intrinsics.j(name, "name");
            Intrinsics.j(location, "location");
            return !d().contains(name) ? kotlin.collections.f.k() : (Collection) this.f52037e.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Set d() {
            return (Set) StorageKt.a(this.f52040h, this, f52032j[1]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public void e(Collection result, DescriptorKindFilter kindFilter, Function1 nameFilter, LookupLocation location) {
            Intrinsics.j(result, "result");
            Intrinsics.j(kindFilter, "kindFilter");
            Intrinsics.j(nameFilter, "nameFilter");
            Intrinsics.j(location, "location");
            if (kindFilter.a(DescriptorKindFilter.f51787c.i())) {
                Set<Name> setD = d();
                ArrayList arrayList = new ArrayList();
                for (Name name : setD) {
                    if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                        arrayList.addAll(c(name, location));
                    }
                }
                MemberComparator.NameAndTypeMemberComparator INSTANCE = MemberComparator.NameAndTypeMemberComparator.f51692b;
                Intrinsics.i(INSTANCE, "INSTANCE");
                kotlin.collections.j.z(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.a(DescriptorKindFilter.f51787c.d())) {
                Set<Name> setA = a();
                ArrayList arrayList2 = new ArrayList();
                for (Name name2 : setA) {
                    if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                        arrayList2.addAll(b(name2, location));
                    }
                }
                MemberComparator.NameAndTypeMemberComparator INSTANCE2 = MemberComparator.NameAndTypeMemberComparator.f51692b;
                Intrinsics.i(INSTANCE2, "INSTANCE");
                kotlin.collections.j.z(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public TypeAliasDescriptor f(Name name) {
            Intrinsics.j(name, "name");
            return (TypeAliasDescriptor) this.f52038f.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Set g() {
            return this.f52035c.keySet();
        }
    }

    private interface a {
        Set a();

        Collection b(Name name, LookupLocation lookupLocation);

        Collection c(Name name, LookupLocation lookupLocation);

        Set d();

        void e(Collection collection, DescriptorKindFilter descriptorKindFilter, Function1 function1, LookupLocation lookupLocation);

        TypeAliasDescriptor f(Name name);

        Set g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements a {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final /* synthetic */ KProperty[] f52045o = {Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "allProperties", "getAllProperties()Ljava/util/List;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.j(new PropertyReference1Impl(Reflection.b(b.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f52046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f52047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f52048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final NotNullLazyValue f52049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final NotNullLazyValue f52050e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final NotNullLazyValue f52051f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final NotNullLazyValue f52052g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final NotNullLazyValue f52053h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final NotNullLazyValue f52054i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final NotNullLazyValue f52055j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final NotNullLazyValue f52056k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final NotNullLazyValue f52057l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final NotNullLazyValue f52058m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ DeserializedMemberScope f52059n;

        public b(DeserializedMemberScope deserializedMemberScope, List functionList, List propertyList, List typeAliasList) {
            Intrinsics.j(functionList, "functionList");
            Intrinsics.j(propertyList, "propertyList");
            Intrinsics.j(typeAliasList, "typeAliasList");
            this.f52059n = deserializedMemberScope;
            this.f52046a = functionList;
            this.f52047b = propertyList;
            this.f52048c = deserializedMemberScope.s().c().g().f() ? typeAliasList : kotlin.collections.f.k();
            this.f52049d = deserializedMemberScope.s().h().e(new p(this));
            this.f52050e = deserializedMemberScope.s().h().e(new q(this));
            this.f52051f = deserializedMemberScope.s().h().e(new r(this));
            this.f52052g = deserializedMemberScope.s().h().e(new s(this));
            this.f52053h = deserializedMemberScope.s().h().e(new t(this));
            this.f52054i = deserializedMemberScope.s().h().e(new u(this));
            this.f52055j = deserializedMemberScope.s().h().e(new v(this));
            this.f52056k = deserializedMemberScope.s().h().e(new w(this));
            this.f52057l = deserializedMemberScope.s().h().e(new x(this, deserializedMemberScope));
            this.f52058m = deserializedMemberScope.s().h().e(new y(this, deserializedMemberScope));
        }

        private final List A() {
            List list = this.f52048c;
            DeserializedMemberScope deserializedMemberScope = this.f52059n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TypeAliasDescriptor typeAliasDescriptorZ = deserializedMemberScope.s().f().z((ProtoBuf.TypeAlias) ((MessageLite) it.next()));
                if (typeAliasDescriptorZ != null) {
                    arrayList.add(typeAliasDescriptorZ);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(b this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List C(b this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set D(b this$0, DeserializedMemberScope this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            List list = this$0.f52046a;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope = this$0.f52059n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtilKt.b(deserializedMemberScope.s().g(), ((ProtoBuf.Function) ((MessageLite) it.next())).b0()));
            }
            return kotlin.collections.y.k(linkedHashSet, this$1.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map E(b this$0) {
            Intrinsics.j(this$0, "this$0");
            List listF = this$0.F();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listF) {
                Name name = ((SimpleFunctionDescriptor) obj).getName();
                Intrinsics.i(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        private final List F() {
            return (List) StorageKt.a(this.f52052g, this, f52045o[3]);
        }

        private final List G() {
            return (List) StorageKt.a(this.f52053h, this, f52045o[4]);
        }

        private final List H() {
            return (List) StorageKt.a(this.f52051f, this, f52045o[2]);
        }

        private final List I() {
            return (List) StorageKt.a(this.f52049d, this, f52045o[0]);
        }

        private final List J() {
            return (List) StorageKt.a(this.f52050e, this, f52045o[1]);
        }

        private final Map K() {
            return (Map) StorageKt.a(this.f52055j, this, f52045o[6]);
        }

        private final Map L() {
            return (Map) StorageKt.a(this.f52056k, this, f52045o[7]);
        }

        private final Map M() {
            return (Map) StorageKt.a(this.f52054i, this, f52045o[5]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map N(b this$0) {
            Intrinsics.j(this$0, "this$0");
            List listG = this$0.G();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listG) {
                Name name = ((PropertyDescriptor) obj).getName();
                Intrinsics.i(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map O(b this$0) {
            Intrinsics.j(this$0, "this$0");
            List listH = this$0.H();
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(kotlin.collections.s.e(kotlin.collections.g.v(listH, 10)), 16));
            for (Object obj : listH) {
                Name name = ((TypeAliasDescriptor) obj).getName();
                Intrinsics.i(name, "getName(...)");
                linkedHashMap.put(name, obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set P(b this$0, DeserializedMemberScope this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            List list = this$0.f52047b;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope = this$0.f52059n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtilKt.b(deserializedMemberScope.s().g(), ((ProtoBuf.Property) ((MessageLite) it.next())).a0()));
            }
            return kotlin.collections.y.k(linkedHashSet, this$1.x());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List r(b this$0) {
            Intrinsics.j(this$0, "this$0");
            return CollectionsKt___CollectionsKt.A0(this$0.I(), this$0.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List s(b this$0) {
            Intrinsics.j(this$0, "this$0");
            return CollectionsKt___CollectionsKt.A0(this$0.J(), this$0.v());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List t(b this$0) {
            Intrinsics.j(this$0, "this$0");
            return this$0.A();
        }

        private final List u() {
            Set setW = this.f52059n.w();
            ArrayList arrayList = new ArrayList();
            Iterator it = setW.iterator();
            while (it.hasNext()) {
                kotlin.collections.k.A(arrayList, x((Name) it.next()));
            }
            return arrayList;
        }

        private final List v() {
            Set setX = this.f52059n.x();
            ArrayList arrayList = new ArrayList();
            Iterator it = setX.iterator();
            while (it.hasNext()) {
                kotlin.collections.k.A(arrayList, y((Name) it.next()));
            }
            return arrayList;
        }

        private final List w() {
            List list = this.f52046a;
            DeserializedMemberScope deserializedMemberScope = this.f52059n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SimpleFunctionDescriptor simpleFunctionDescriptorS = deserializedMemberScope.s().f().s((ProtoBuf.Function) ((MessageLite) it.next()));
                if (!deserializedMemberScope.A(simpleFunctionDescriptorS)) {
                    simpleFunctionDescriptorS = null;
                }
                if (simpleFunctionDescriptorS != null) {
                    arrayList.add(simpleFunctionDescriptorS);
                }
            }
            return arrayList;
        }

        private final List x(Name name) {
            List listI = I();
            DeserializedMemberScope deserializedMemberScope = this.f52059n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (Intrinsics.e(((DeclarationDescriptor) obj).getName(), name)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.n(name, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List y(Name name) {
            List listJ = J();
            DeserializedMemberScope deserializedMemberScope = this.f52059n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (Intrinsics.e(((DeclarationDescriptor) obj).getName(), name)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.o(name, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List z() {
            List list = this.f52047b;
            DeserializedMemberScope deserializedMemberScope = this.f52059n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PropertyDescriptor propertyDescriptorU = deserializedMemberScope.s().f().u((ProtoBuf.Property) ((MessageLite) it.next()));
                if (propertyDescriptorU != null) {
                    arrayList.add(propertyDescriptorU);
                }
            }
            return arrayList;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Set a() {
            return (Set) StorageKt.a(this.f52057l, this, f52045o[8]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Collection b(Name name, LookupLocation location) {
            Collection collection;
            Intrinsics.j(name, "name");
            Intrinsics.j(location, "location");
            return (a().contains(name) && (collection = (Collection) K().get(name)) != null) ? collection : kotlin.collections.f.k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Collection c(Name name, LookupLocation location) {
            Collection collection;
            Intrinsics.j(name, "name");
            Intrinsics.j(location, "location");
            return (d().contains(name) && (collection = (Collection) L().get(name)) != null) ? collection : kotlin.collections.f.k();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Set d() {
            return (Set) StorageKt.a(this.f52058m, this, f52045o[9]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public void e(Collection result, DescriptorKindFilter kindFilter, Function1 nameFilter, LookupLocation location) {
            Intrinsics.j(result, "result");
            Intrinsics.j(kindFilter, "kindFilter");
            Intrinsics.j(nameFilter, "nameFilter");
            Intrinsics.j(location, "location");
            if (kindFilter.a(DescriptorKindFilter.f51787c.i())) {
                for (Object obj : G()) {
                    Name name = ((PropertyDescriptor) obj).getName();
                    Intrinsics.i(name, "getName(...)");
                    if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.a(DescriptorKindFilter.f51787c.d())) {
                for (Object obj2 : F()) {
                    Name name2 = ((SimpleFunctionDescriptor) obj2).getName();
                    Intrinsics.i(name2, "getName(...)");
                    if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public TypeAliasDescriptor f(Name name) {
            Intrinsics.j(name, "name");
            return (TypeAliasDescriptor) M().get(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.a
        public Set g() {
            List list = this.f52048c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope = this.f52059n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtilKt.b(deserializedMemberScope.s().g(), ((ProtoBuf.TypeAlias) ((MessageLite) it.next())).U()));
            }
            return linkedHashSet;
        }
    }

    protected DeserializedMemberScope(DeserializationContext c7, List functionList, List propertyList, List typeAliasList, Function0 classNames) {
        Intrinsics.j(c7, "c");
        Intrinsics.j(functionList, "functionList");
        Intrinsics.j(propertyList, "propertyList");
        Intrinsics.j(typeAliasList, "typeAliasList");
        Intrinsics.j(classNames, "classNames");
        this.f52028b = c7;
        this.f52029c = q(functionList, propertyList, typeAliasList);
        this.f52030d = c7.h().e(new n(classNames));
        this.f52031e = c7.h().g(new o(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(Function0 classNames) {
        Intrinsics.j(classNames, "$classNames");
        return CollectionsKt___CollectionsKt.W0((Iterable) classNames.invoke());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set l(DeserializedMemberScope this$0) {
        Intrinsics.j(this$0, "this$0");
        Set setV = this$0.v();
        if (setV == null) {
            return null;
        }
        return kotlin.collections.y.k(kotlin.collections.y.k(this$0.t(), this$0.f52029c.g()), setV);
    }

    private final a q(List list, List list2, List list3) {
        return this.f52028b.c().g().d() ? new b(this, list, list2, list3) : new OptimizedImplementation(this, list, list2, list3);
    }

    private final ClassDescriptor r(Name name) {
        return this.f52028b.c().b(p(name));
    }

    private final Set u() {
        return (Set) StorageKt.b(this.f52031e, this, f52027f[1]);
    }

    private final TypeAliasDescriptor y(Name name) {
        return this.f52029c.f(name);
    }

    protected boolean A(SimpleFunctionDescriptor function) {
        Intrinsics.j(function, "function");
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set a() {
        return this.f52029c.a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection b(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return this.f52029c.b(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection c(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return this.f52029c.c(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set d() {
        return this.f52029c.d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set e() {
        return u();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public ClassifierDescriptor f(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        if (z(name)) {
            return r(name);
        }
        if (this.f52029c.g().contains(name)) {
            return y(name);
        }
        return null;
    }

    protected abstract void j(Collection collection, Function1 function1);

    protected final Collection m(DescriptorKindFilter kindFilter, Function1 nameFilter, LookupLocation location) {
        Intrinsics.j(kindFilter, "kindFilter");
        Intrinsics.j(nameFilter, "nameFilter");
        Intrinsics.j(location, "location");
        ArrayList arrayList = new ArrayList(0);
        DescriptorKindFilter.Companion companion = DescriptorKindFilter.f51787c;
        if (kindFilter.a(companion.g())) {
            j(arrayList, nameFilter);
        }
        this.f52029c.e(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.a(companion.c())) {
            for (Name name : t()) {
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    CollectionsKt.a(arrayList, r(name));
                }
            }
        }
        if (kindFilter.a(DescriptorKindFilter.f51787c.h())) {
            for (Name name2 : this.f52029c.g()) {
                if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                    CollectionsKt.a(arrayList, this.f52029c.f(name2));
                }
            }
        }
        return CollectionsKt.c(arrayList);
    }

    protected void n(Name name, List functions) {
        Intrinsics.j(name, "name");
        Intrinsics.j(functions, "functions");
    }

    protected void o(Name name, List descriptors) {
        Intrinsics.j(name, "name");
        Intrinsics.j(descriptors, "descriptors");
    }

    protected abstract ClassId p(Name name);

    protected final DeserializationContext s() {
        return this.f52028b;
    }

    public final Set t() {
        return (Set) StorageKt.a(this.f52030d, this, f52027f[0]);
    }

    protected abstract Set v();

    protected abstract Set w();

    protected abstract Set x();

    protected boolean z(Name name) {
        Intrinsics.j(name, "name");
        return t().contains(name);
    }
}
