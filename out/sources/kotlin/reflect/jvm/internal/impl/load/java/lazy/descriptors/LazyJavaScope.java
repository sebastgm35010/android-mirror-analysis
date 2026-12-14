package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyJavaScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,408:1\n1485#2:409\n1510#2,3:410\n1513#2,3:420\n1557#2:423\n1628#2,3:424\n1557#2:427\n1628#2,3:428\n381#3,7:413\n*S KotlinDebug\n*F\n+ 1 LazyJavaScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaScope\n*L\n129#1:409\n129#1:410,3\n129#1:420,3\n165#1:423\n165#1:424,3\n212#1:427\n212#1:428,3\n129#1:413,7\n*E\n"})
public abstract class LazyJavaScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f50436m = {Reflection.j(new PropertyReference1Impl(Reflection.b(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.j(new PropertyReference1Impl(Reflection.b(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.j(new PropertyReference1Impl(Reflection.b(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LazyJavaResolverContext f50437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LazyJavaScope f50438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NotNullLazyValue f50439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final NotNullLazyValue f50440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f50441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MemoizedFunctionToNullable f50442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f50443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final NotNullLazyValue f50444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final NotNullLazyValue f50445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final NotNullLazyValue f50446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final MemoizedFunctionToNotNull f50447l;

    protected static final class MethodSignatureData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KotlinType f50448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final KotlinType f50449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f50450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f50451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f50452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f50453f;

        public MethodSignatureData(KotlinType returnType, KotlinType kotlinType, List valueParameters, List typeParameters, boolean z6, List errors) {
            Intrinsics.j(returnType, "returnType");
            Intrinsics.j(valueParameters, "valueParameters");
            Intrinsics.j(typeParameters, "typeParameters");
            Intrinsics.j(errors, "errors");
            this.f50448a = returnType;
            this.f50449b = kotlinType;
            this.f50450c = valueParameters;
            this.f50451d = typeParameters;
            this.f50452e = z6;
            this.f50453f = errors;
        }

        public final List a() {
            return this.f50453f;
        }

        public final boolean b() {
            return this.f50452e;
        }

        public final KotlinType c() {
            return this.f50449b;
        }

        public final KotlinType d() {
            return this.f50448a;
        }

        public final List e() {
            return this.f50451d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MethodSignatureData)) {
                return false;
            }
            MethodSignatureData methodSignatureData = (MethodSignatureData) obj;
            return Intrinsics.e(this.f50448a, methodSignatureData.f50448a) && Intrinsics.e(this.f50449b, methodSignatureData.f50449b) && Intrinsics.e(this.f50450c, methodSignatureData.f50450c) && Intrinsics.e(this.f50451d, methodSignatureData.f50451d) && this.f50452e == methodSignatureData.f50452e && Intrinsics.e(this.f50453f, methodSignatureData.f50453f);
        }

        public final List f() {
            return this.f50450c;
        }

        public int hashCode() {
            int iHashCode = this.f50448a.hashCode() * 31;
            KotlinType kotlinType = this.f50449b;
            return ((((((((iHashCode + (kotlinType == null ? 0 : kotlinType.hashCode())) * 31) + this.f50450c.hashCode()) * 31) + this.f50451d.hashCode()) * 31) + Boolean.hashCode(this.f50452e)) * 31) + this.f50453f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f50448a + ", receiverType=" + this.f50449b + ", valueParameters=" + this.f50450c + ", typeParameters=" + this.f50451d + ", hasStableParameterNames=" + this.f50452e + ", errors=" + this.f50453f + ')';
        }
    }

    protected static final class ResolvedValueParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f50454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f50455b;

        public ResolvedValueParameters(List descriptors, boolean z6) {
            Intrinsics.j(descriptors, "descriptors");
            this.f50454a = descriptors;
            this.f50455b = z6;
        }

        public final List a() {
            return this.f50454a;
        }

        public final boolean b() {
            return this.f50455b;
        }
    }

    public /* synthetic */ LazyJavaScope(LazyJavaResolverContext lazyJavaResolverContext, LazyJavaScope lazyJavaScope, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, (i7 & 2) != 0 ? null : lazyJavaScope);
    }

    private final PropertyDescriptorImpl E(JavaField javaField) {
        JavaPropertyDescriptor javaPropertyDescriptorB1 = JavaPropertyDescriptor.b1(R(), LazyJavaAnnotationsKt.a(this.f50437b, javaField), Modality.FINAL, UtilsKt.d(javaField.getVisibility()), !javaField.isFinal(), javaField.getName(), this.f50437b.a().t().a(javaField), U(javaField));
        Intrinsics.i(javaPropertyDescriptorB1, "create(...)");
        return javaPropertyDescriptorB1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PropertyDescriptor F(LazyJavaScope this$0, Name name) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(name, "name");
        LazyJavaScope lazyJavaScope = this$0.f50438c;
        if (lazyJavaScope != null) {
            return (PropertyDescriptor) lazyJavaScope.f50442g.invoke(name);
        }
        JavaField javaFieldC = ((DeclaredMemberIndex) this$0.f50440e.invoke()).c(name);
        if (javaFieldC == null || javaFieldC.I()) {
            return null;
        }
        return this$0.a0(javaFieldC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection G(LazyJavaScope this$0, Name name) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(name, "name");
        LazyJavaScope lazyJavaScope = this$0.f50438c;
        if (lazyJavaScope != null) {
            return (Collection) lazyJavaScope.f50441f.invoke(name);
        }
        ArrayList arrayList = new ArrayList();
        for (JavaMethod javaMethod : ((DeclaredMemberIndex) this$0.f50440e.invoke()).e(name)) {
            JavaMethodDescriptor javaMethodDescriptorZ = this$0.Z(javaMethod);
            if (this$0.V(javaMethodDescriptorZ)) {
                this$0.f50437b.a().h().b(javaMethod, javaMethodDescriptorZ);
                arrayList.add(javaMethodDescriptorZ);
            }
        }
        this$0.y(arrayList, name);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeclaredMemberIndex H(LazyJavaScope this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set I(LazyJavaScope this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.x(DescriptorKindFilter.f51806v, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection J(LazyJavaScope this$0, Name name) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) this$0.f50441f.invoke(name));
        this$0.e0(linkedHashSet);
        this$0.B(linkedHashSet, name);
        return CollectionsKt___CollectionsKt.S0(this$0.f50437b.a().r().p(this$0.f50437b, linkedHashSet));
    }

    private final Set M() {
        return (Set) StorageKt.a(this.f50446k, this, f50436m[2]);
    }

    private final Set P() {
        return (Set) StorageKt.a(this.f50444i, this, f50436m[0]);
    }

    private final Set S() {
        return (Set) StorageKt.a(this.f50445j, this, f50436m[1]);
    }

    private final KotlinType T(JavaField javaField) {
        KotlinType kotlinTypeP = this.f50437b.g().p(javaField.getType(), JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, null, 7, null));
        if ((!KotlinBuiltIns.s0(kotlinTypeP) && !KotlinBuiltIns.v0(kotlinTypeP)) || !U(javaField) || !javaField.y()) {
            return kotlinTypeP;
        }
        KotlinType kotlinTypeN = TypeUtils.n(kotlinTypeP);
        Intrinsics.i(kotlinTypeN, "makeNotNullable(...)");
        return kotlinTypeN;
    }

    private final boolean U(JavaField javaField) {
        return javaField.isFinal() && javaField.isStatic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W(LazyJavaScope this$0, Name name) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(name, "name");
        ArrayList arrayList = new ArrayList();
        CollectionsKt.a(arrayList, this$0.f50442g.invoke(name));
        this$0.C(name, arrayList);
        return DescriptorUtils.t(this$0.R()) ? CollectionsKt___CollectionsKt.S0(arrayList) : CollectionsKt___CollectionsKt.S0(this$0.f50437b.a().r().p(this$0.f50437b, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set X(LazyJavaScope this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.D(DescriptorKindFilter.f51807w, null);
    }

    private final PropertyDescriptor a0(JavaField javaField) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        PropertyDescriptorImpl propertyDescriptorImplE = E(javaField);
        objectRef.f49119b = propertyDescriptorImplE;
        propertyDescriptorImplE.R0(null, null, null, null);
        ((PropertyDescriptorImpl) objectRef.f49119b).X0(T(javaField), kotlin.collections.f.k(), O(), null, kotlin.collections.f.k());
        DeclarationDescriptor declarationDescriptorR = R();
        ClassDescriptor classDescriptor = declarationDescriptorR instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorR : null;
        if (classDescriptor != null) {
            objectRef.f49119b = this.f50437b.a().w().b(classDescriptor, (PropertyDescriptorImpl) objectRef.f49119b, this.f50437b);
        }
        Object obj = objectRef.f49119b;
        if (DescriptorUtils.K((VariableDescriptor) obj, ((PropertyDescriptorImpl) obj).getType())) {
            ((PropertyDescriptorImpl) objectRef.f49119b).H0(new z(this, javaField, objectRef));
        }
        this.f50437b.a().h().d(javaField, (PropertyDescriptor) objectRef.f49119b);
        return (PropertyDescriptor) objectRef.f49119b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NullableLazyValue b0(LazyJavaScope this$0, JavaField field, Ref.ObjectRef propertyDescriptor) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(field, "$field");
        Intrinsics.j(propertyDescriptor, "$propertyDescriptor");
        return this$0.f50437b.e().g(new a0(this$0, field, propertyDescriptor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstantValue c0(LazyJavaScope this$0, JavaField field, Ref.ObjectRef propertyDescriptor) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(field, "$field");
        Intrinsics.j(propertyDescriptor, "$propertyDescriptor");
        return this$0.f50437b.a().g().a(field, (PropertyDescriptor) propertyDescriptor.f49119b);
    }

    private final void e0(Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strC = MethodSignatureMappingKt.c((SimpleFunctionDescriptor) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strC, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                List list2 = list;
                Collection collectionB = OverridingUtilsKt.b(list2, j0.f50485b);
                set.removeAll(list2);
                set.addAll(collectionB);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallableDescriptor f0(SimpleFunctionDescriptor selectMostSpecificInEachOverridableGroup) {
        Intrinsics.j(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection t(LazyJavaScope this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.w(DescriptorKindFilter.f51799o, MemberScope.f51822a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set u(LazyJavaScope this$0) {
        Intrinsics.j(this$0, "this$0");
        return this$0.v(DescriptorKindFilter.f51804t, null);
    }

    protected final KotlinType A(JavaMethod method, LazyJavaResolverContext c7) {
        Intrinsics.j(method, "method");
        Intrinsics.j(c7, "c");
        return c7.g().p(method.getReturnType(), JavaTypeAttributesKt.b(TypeUsage.COMMON, method.z().k(), false, null, 6, null));
    }

    protected abstract void B(Collection collection, Name name);

    protected abstract void C(Name name, Collection collection);

    protected abstract Set D(DescriptorKindFilter descriptorKindFilter, Function1 function1);

    protected final NotNullLazyValue K() {
        return this.f50439d;
    }

    protected final LazyJavaResolverContext L() {
        return this.f50437b;
    }

    protected final NotNullLazyValue N() {
        return this.f50440e;
    }

    protected abstract ReceiverParameterDescriptor O();

    protected final LazyJavaScope Q() {
        return this.f50438c;
    }

    protected abstract DeclarationDescriptor R();

    protected boolean V(JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.j(javaMethodDescriptor, "<this>");
        return true;
    }

    protected abstract MethodSignatureData Y(JavaMethod javaMethod, List list, KotlinType kotlinType, List list2);

    protected final JavaMethodDescriptor Z(JavaMethod method) {
        Intrinsics.j(method, "method");
        JavaMethodDescriptor javaMethodDescriptorK1 = JavaMethodDescriptor.k1(R(), LazyJavaAnnotationsKt.a(this.f50437b, method), method.getName(), this.f50437b.a().t().a(method), ((DeclaredMemberIndex) this.f50440e.invoke()).f(method.getName()) != null && method.g().isEmpty());
        Intrinsics.i(javaMethodDescriptorK1, "createJavaMethod(...)");
        LazyJavaResolverContext lazyJavaResolverContextI = ContextKt.i(this.f50437b, javaMethodDescriptorK1, method, 0, 4, null);
        List typeParameters = method.getTypeParameters();
        List arrayList = new ArrayList(kotlin.collections.g.v(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorA = lazyJavaResolverContextI.f().a((JavaTypeParameter) it.next());
            Intrinsics.g(typeParameterDescriptorA);
            arrayList.add(typeParameterDescriptorA);
        }
        ResolvedValueParameters resolvedValueParametersD0 = d0(lazyJavaResolverContextI, javaMethodDescriptorK1, method.g());
        MethodSignatureData methodSignatureDataY = Y(method, arrayList, A(method, lazyJavaResolverContextI), resolvedValueParametersD0.a());
        KotlinType kotlinTypeC = methodSignatureDataY.c();
        javaMethodDescriptorK1.j1(kotlinTypeC != null ? DescriptorFactory.i(javaMethodDescriptorK1, kotlinTypeC, Annotations.f49796c0.b()) : null, O(), kotlin.collections.f.k(), methodSignatureDataY.e(), methodSignatureDataY.f(), methodSignatureDataY.d(), Modality.Companion.a(false, method.isAbstract(), !method.isFinal()), UtilsKt.d(method.getVisibility()), methodSignatureDataY.c() != null ? kotlin.collections.s.f(TuplesKt.a(JavaMethodDescriptor.K0, CollectionsKt___CollectionsKt.g0(resolvedValueParametersD0.a()))) : kotlin.collections.t.i());
        javaMethodDescriptorK1.n1(methodSignatureDataY.b(), resolvedValueParametersD0.b());
        if (!methodSignatureDataY.a().isEmpty()) {
            lazyJavaResolverContextI.a().s().b(javaMethodDescriptorK1, methodSignatureDataY.a());
        }
        return javaMethodDescriptorK1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set a() {
        return P();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection b(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return !a().contains(name) ? kotlin.collections.f.k() : (Collection) this.f50443h.invoke(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection c(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        return !d().contains(name) ? kotlin.collections.f.k() : (Collection) this.f50447l.invoke(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set d() {
        return S();
    }

    protected final ResolvedValueParameters d0(LazyJavaResolverContext lazyJavaResolverContext, FunctionDescriptor function, List jValueParameters) {
        Pair pairA;
        Name name;
        LazyJavaResolverContext c7 = lazyJavaResolverContext;
        Intrinsics.j(c7, "c");
        Intrinsics.j(function, "function");
        Intrinsics.j(jValueParameters, "jValueParameters");
        Iterable<IndexedValue> iterableY0 = CollectionsKt___CollectionsKt.Y0(jValueParameters);
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(iterableY0, 10));
        boolean z6 = false;
        for (IndexedValue indexedValue : iterableY0) {
            int index = indexedValue.getIndex();
            JavaValueParameter javaValueParameter = (JavaValueParameter) indexedValue.getValue();
            Annotations annotationsA = LazyJavaAnnotationsKt.a(c7, javaValueParameter);
            JavaTypeAttributes javaTypeAttributesB = JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, null, 7, null);
            if (javaValueParameter.f()) {
                JavaType type = javaValueParameter.getType();
                JavaArrayType javaArrayType = type instanceof JavaArrayType ? (JavaArrayType) type : null;
                if (javaArrayType == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + javaValueParameter);
                }
                KotlinType kotlinTypeL = lazyJavaResolverContext.g().l(javaArrayType, javaTypeAttributesB, true);
                pairA = TuplesKt.a(kotlinTypeL, lazyJavaResolverContext.d().m().k(kotlinTypeL));
            } else {
                pairA = TuplesKt.a(lazyJavaResolverContext.g().p(javaValueParameter.getType(), javaTypeAttributesB), null);
            }
            KotlinType kotlinType = (KotlinType) pairA.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            KotlinType kotlinType2 = (KotlinType) pairA.getSecond();
            if (Intrinsics.e(function.getName().f(), "equals") && jValueParameters.size() == 1 && Intrinsics.e(lazyJavaResolverContext.d().m().I(), kotlinType)) {
                name = Name.m("other");
            } else {
                name = javaValueParameter.getName();
                if (name == null) {
                    z6 = true;
                }
                if (name == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append('p');
                    sb.append(index);
                    name = Name.m(sb.toString());
                    Intrinsics.i(name, "identifier(...)");
                }
            }
            boolean z7 = z6;
            Name name2 = name;
            Intrinsics.g(name2);
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ValueParameterDescriptorImpl(function, null, index, annotationsA, name2, kotlinType, false, false, false, kotlinType2, lazyJavaResolverContext.a().t().a(javaValueParameter)));
            arrayList = arrayList2;
            z6 = z7;
            c7 = lazyJavaResolverContext;
        }
        return new ResolvedValueParameters(CollectionsKt___CollectionsKt.S0(arrayList), z6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Set e() {
        return M();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.j(kindFilter, "kindFilter");
        Intrinsics.j(nameFilter, "nameFilter");
        return (Collection) this.f50439d.invoke();
    }

    public String toString() {
        return "Lazy scope for " + R();
    }

    protected abstract Set v(DescriptorKindFilter descriptorKindFilter, Function1 function1);

    protected final List w(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.j(kindFilter, "kindFilter");
        Intrinsics.j(nameFilter, "nameFilter");
        NoLookupLocation noLookupLocation = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.a(DescriptorKindFilter.f51787c.c())) {
            for (Name name : v(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    CollectionsKt.a(linkedHashSet, f(name, noLookupLocation));
                }
            }
        }
        if (kindFilter.a(DescriptorKindFilter.f51787c.d()) && !kindFilter.l().contains(DescriptorKindExclude.NonExtensions.f51784a)) {
            for (Name name2 : x(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                    linkedHashSet.addAll(b(name2, noLookupLocation));
                }
            }
        }
        if (kindFilter.a(DescriptorKindFilter.f51787c.i()) && !kindFilter.l().contains(DescriptorKindExclude.NonExtensions.f51784a)) {
            for (Name name3 : D(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(name3)).booleanValue()) {
                    linkedHashSet.addAll(c(name3, noLookupLocation));
                }
            }
        }
        return CollectionsKt___CollectionsKt.S0(linkedHashSet);
    }

    protected abstract Set x(DescriptorKindFilter descriptorKindFilter, Function1 function1);

    protected void y(Collection result, Name name) {
        Intrinsics.j(result, "result");
        Intrinsics.j(name, "name");
    }

    protected abstract DeclaredMemberIndex z();

    public LazyJavaScope(LazyJavaResolverContext c7, LazyJavaScope lazyJavaScope) {
        Intrinsics.j(c7, "c");
        this.f50437b = c7;
        this.f50438c = lazyJavaScope;
        this.f50439d = c7.e().a(new y(this), kotlin.collections.f.k());
        this.f50440e = c7.e().e(new b0(this));
        this.f50441f = c7.e().i(new c0(this));
        this.f50442g = c7.e().c(new d0(this));
        this.f50443h = c7.e().i(new e0(this));
        this.f50444i = c7.e().e(new f0(this));
        this.f50445j = c7.e().e(new g0(this));
        this.f50446k = c7.e().e(new h0(this));
        this.f50447l = c7.e().i(new i0(this));
    }
}
