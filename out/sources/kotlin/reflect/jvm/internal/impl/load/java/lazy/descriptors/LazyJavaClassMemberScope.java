package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.PropertiesConventionUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaForKotlinOverridePropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nLazyJavaClassMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassMemberScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n*L\n1#1,890:1\n1454#2,5:891\n1755#2,2:896\n1755#2,3:898\n1757#2:901\n1611#2,9:902\n1863#2:911\n1864#2:913\n1620#2:914\n1755#2,3:915\n1557#2:918\n1628#2,3:919\n827#2:922\n855#2,2:923\n774#2:925\n865#2,2:926\n1755#2,3:928\n1755#2,3:931\n2632#2,3:935\n774#2:938\n865#2,2:939\n774#2:941\n865#2,2:942\n1557#2:944\n1628#2,3:945\n2632#2,3:948\n295#2,2:951\n1557#2:953\n1628#2,3:954\n1454#2,5:957\n2632#2,3:962\n1368#2:965\n1454#2,2:966\n1557#2:968\n1628#2,3:969\n1456#2,3:972\n1557#2:975\n1628#2,3:976\n3193#2,10:979\n1454#2,5:989\n2632#2,3:994\n774#2:998\n865#2,2:999\n1202#2,2:1001\n1230#2,4:1003\n1#3:912\n1#3:934\n58#4:997\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassMemberScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassMemberScope\n*L\n74#1:891,5\n160#1:896,2\n161#1:898,3\n160#1:901\n189#1:902,9\n189#1:911\n189#1:913\n189#1:914\n193#1:915,3\n199#1:918\n199#1:919,3\n202#1:922\n202#1:923,2\n211#1:925\n211#1:926,2\n216#1:928,3\n222#1:931,3\n322#1:935,3\n327#1:938\n327#1:939,2\n354#1:941\n354#1:942,2\n376#1:944\n376#1:945,3\n461#1:948,3\n470#1:951,2\n476#1:953\n476#1:954,3\n489#1:957,5\n495#1:962,3\n649#1:965\n649#1:966,2\n650#1:968\n650#1:969,3\n649#1:972,3\n698#1:975\n698#1:976,3\n749#1:979,10\n879#1:989,5\n95#1:994,3\n811#1:998\n811#1:999,2\n811#1:1001,2\n811#1:1003,4\n189#1:912\n105#1:997\n*E\n"})
public final class LazyJavaClassMemberScope extends LazyJavaScope {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ClassDescriptor f50409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final JavaClass f50410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f50411p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final NotNullLazyValue f50412q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final NotNullLazyValue f50413r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final NotNullLazyValue f50414s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final NotNullLazyValue f50415t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final MemoizedFunctionToNullable f50416u;

    /* synthetic */ class a extends FunctionReference implements Function1 {
        a(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection invoke(Name p6) {
            Intrinsics.j(p6, "p0");
            return ((LazyJavaClassMemberScope) this.receiver).q1(p6);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "searchMethodsByNameWithoutBuiltinMagic";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(LazyJavaClassMemberScope.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    /* synthetic */ class b extends FunctionReference implements Function1 {
        b(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection invoke(Name p6) {
            Intrinsics.j(p6, "p0");
            return ((LazyJavaClassMemberScope) this.receiver).r1(p6);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.b(LazyJavaClassMemberScope.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }
    }

    public /* synthetic */ LazyJavaClassMemberScope(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor, JavaClass javaClass, boolean z6, LazyJavaClassMemberScope lazyJavaClassMemberScope, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, classDescriptor, javaClass, z6, (i7 & 16) != 0 ? null : lazyJavaClassMemberScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection A0(LazyJavaClassMemberScope this$0, Name it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return this$0.q1(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection B0(LazyJavaClassMemberScope this$0, Name it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return this$0.r1(it);
    }

    private final Collection C0() {
        if (!this.f50411p) {
            return L().a().k().c().g(R());
        }
        Collection collectionE = R().k().e();
        Intrinsics.i(collectionE, "getSupertypes(...)");
        return collectionE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List D0(LazyJavaClassMemberScope this$0, LazyJavaResolverContext c7) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(c7, "$c");
        Collection collectionL = this$0.f50410o.l();
        ArrayList arrayList = new ArrayList(collectionL.size());
        Iterator it = collectionL.iterator();
        while (it.hasNext()) {
            arrayList.add(this$0.o1((JavaConstructor) it.next()));
        }
        if (this$0.f50410o.B()) {
            ClassConstructorDescriptor classConstructorDescriptorG0 = this$0.G0();
            String strC = MethodSignatureMappingKt.c(classConstructorDescriptorG0, false, false, 2, null);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList.add(classConstructorDescriptorG0);
                        c7.a().h().a(this$0.f50410o, classConstructorDescriptorG0);
                        break;
                    }
                } while (!Intrinsics.e(MethodSignatureMappingKt.c((ClassConstructorDescriptor) it2.next(), false, false, 2, null), strC));
            } else {
                arrayList.add(classConstructorDescriptorG0);
                c7.a().h().a(this$0.f50410o, classConstructorDescriptorG0);
                break;
            }
        }
        c7.a().w().a(this$0.R(), arrayList, c7);
        SignatureEnhancement signatureEnhancementR = c7.a().r();
        boolean zIsEmpty = arrayList.isEmpty();
        List listO = arrayList;
        if (zIsEmpty) {
            listO = kotlin.collections.f.o(this$0.F0());
        }
        return CollectionsKt___CollectionsKt.S0(signatureEnhancementR.p(c7, listO));
    }

    private final List E0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Pair pair;
        Collection collectionR = this.f50410o.r();
        ArrayList arrayList = new ArrayList(collectionR.size());
        JavaTypeAttributes javaTypeAttributesB = JavaTypeAttributesKt.b(TypeUsage.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionR) {
            if (Intrinsics.e(((JavaMethod) obj).getName(), JvmAnnotationNames.f50206c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair2 = new Pair(arrayList2, arrayList3);
        List list = (List) pair2.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        List<JavaMethod> list2 = (List) pair2.getSecond();
        list.size();
        JavaMethod javaMethod = (JavaMethod) CollectionsKt___CollectionsKt.i0(list);
        if (javaMethod != null) {
            JavaType returnType = javaMethod.getReturnType();
            if (returnType instanceof JavaArrayType) {
                JavaArrayType javaArrayType = (JavaArrayType) returnType;
                pair = new Pair(L().g().l(javaArrayType, javaTypeAttributesB, true), L().g().p(javaArrayType.j(), javaTypeAttributesB));
            } else {
                pair = new Pair(L().g().p(returnType, javaTypeAttributesB), null);
            }
            s0(arrayList, classConstructorDescriptorImpl, 0, javaMethod, (KotlinType) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), (KotlinType) pair.getSecond());
        }
        int i7 = 0;
        int i8 = javaMethod == null ? 0 : 1;
        for (JavaMethod javaMethod2 : list2) {
            s0(arrayList, classConstructorDescriptorImpl, i7 + i8, javaMethod2, L().g().p(javaMethod2.getReturnType(), javaTypeAttributesB), null);
            i7++;
        }
        return arrayList;
    }

    private final ClassConstructorDescriptor F0() {
        boolean zK = this.f50410o.k();
        if ((this.f50410o.J() || !this.f50410o.C()) && !zK) {
            return null;
        }
        ClassDescriptor classDescriptorR = R();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorO1 = JavaClassConstructorDescriptor.o1(classDescriptorR, Annotations.f49796c0.b(), true, L().a().t().a(this.f50410o));
        Intrinsics.i(javaClassConstructorDescriptorO1, "createJavaConstructor(...)");
        List listE0 = zK ? E0(javaClassConstructorDescriptorO1) : Collections.emptyList();
        javaClassConstructorDescriptorO1.U0(false);
        javaClassConstructorDescriptorO1.l1(listE0, Z0(classDescriptorR));
        javaClassConstructorDescriptorO1.T0(true);
        javaClassConstructorDescriptorO1.b1(classDescriptorR.p());
        L().a().h().a(this.f50410o, javaClassConstructorDescriptorO1);
        return javaClassConstructorDescriptorO1;
    }

    private final ClassConstructorDescriptor G0() {
        ClassDescriptor classDescriptorR = R();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorO1 = JavaClassConstructorDescriptor.o1(classDescriptorR, Annotations.f49796c0.b(), true, L().a().t().a(this.f50410o));
        Intrinsics.i(javaClassConstructorDescriptorO1, "createJavaConstructor(...)");
        List listM0 = M0(javaClassConstructorDescriptorO1);
        javaClassConstructorDescriptorO1.U0(false);
        javaClassConstructorDescriptorO1.l1(listM0, Z0(classDescriptorR));
        javaClassConstructorDescriptorO1.T0(false);
        javaClassConstructorDescriptorO1.b1(classDescriptorR.p());
        return javaClassConstructorDescriptorO1;
    }

    private final SimpleFunctionDescriptor H0(SimpleFunctionDescriptor simpleFunctionDescriptor, CallableDescriptor callableDescriptor, Collection collection) {
        Collection<SimpleFunctionDescriptor> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return simpleFunctionDescriptor;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : collection2) {
            if (!Intrinsics.e(simpleFunctionDescriptor, simpleFunctionDescriptor2) && simpleFunctionDescriptor2.v0() == null && Q0(simpleFunctionDescriptor2, callableDescriptor)) {
                FunctionDescriptor functionDescriptorBuild = simpleFunctionDescriptor.j().e().build();
                Intrinsics.g(functionDescriptorBuild);
                return (SimpleFunctionDescriptor) functionDescriptorBuild;
            }
        }
        return simpleFunctionDescriptor;
    }

    private final SimpleFunctionDescriptor I0(FunctionDescriptor functionDescriptor, Function1 function1) {
        Object next;
        Name name = functionDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        Iterator it = ((Iterable) function1.invoke(name)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!e1((SimpleFunctionDescriptor) next, functionDescriptor));
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) next;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        FunctionDescriptor.CopyBuilder copyBuilderJ = simpleFunctionDescriptor.j();
        List listG = functionDescriptor.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        List list = listG;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it2.next()).getType());
        }
        List listG2 = simpleFunctionDescriptor.g();
        Intrinsics.i(listG2, "getValueParameters(...)");
        copyBuilderJ.n(UtilKt.a(arrayList, listG2, functionDescriptor));
        copyBuilderJ.t();
        copyBuilderJ.g();
        copyBuilderJ.d(JavaMethodDescriptor.L0, Boolean.TRUE);
        return (SimpleFunctionDescriptor) copyBuilderJ.build();
    }

    private final JavaPropertyDescriptor J0(PropertyDescriptor propertyDescriptor, Function1 function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptorX0;
        PropertySetterDescriptorImpl propertySetterDescriptorImplM = null;
        if (!P0(propertyDescriptor, function1)) {
            return null;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorW0 = W0(propertyDescriptor, function1);
        Intrinsics.g(simpleFunctionDescriptorW0);
        if (propertyDescriptor.z()) {
            simpleFunctionDescriptorX0 = X0(propertyDescriptor, function1);
            Intrinsics.g(simpleFunctionDescriptorX0);
        } else {
            simpleFunctionDescriptorX0 = null;
        }
        if (simpleFunctionDescriptorX0 != null) {
            simpleFunctionDescriptorX0.f();
            simpleFunctionDescriptorW0.f();
        }
        JavaForKotlinOverridePropertyDescriptor javaForKotlinOverridePropertyDescriptor = new JavaForKotlinOverridePropertyDescriptor(R(), simpleFunctionDescriptorW0, simpleFunctionDescriptorX0, propertyDescriptor);
        KotlinType returnType = simpleFunctionDescriptorW0.getReturnType();
        Intrinsics.g(returnType);
        javaForKotlinOverridePropertyDescriptor.X0(returnType, kotlin.collections.f.k(), O(), null, kotlin.collections.f.k());
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplK = DescriptorFactory.k(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorW0.getAnnotations(), false, false, false, simpleFunctionDescriptorW0.getSource());
        propertyGetterDescriptorImplK.I0(simpleFunctionDescriptorW0);
        propertyGetterDescriptorImplK.L0(javaForKotlinOverridePropertyDescriptor.getType());
        Intrinsics.i(propertyGetterDescriptorImplK, "apply(...)");
        if (simpleFunctionDescriptorX0 != null) {
            List listG = simpleFunctionDescriptorX0.g();
            Intrinsics.i(listG, "getValueParameters(...)");
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt___CollectionsKt.i0(listG);
            if (valueParameterDescriptor == null) {
                throw new AssertionError("No parameter found for " + simpleFunctionDescriptorX0);
            }
            propertySetterDescriptorImplM = DescriptorFactory.m(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorX0.getAnnotations(), valueParameterDescriptor.getAnnotations(), false, false, false, simpleFunctionDescriptorX0.getVisibility(), simpleFunctionDescriptorX0.getSource());
            propertySetterDescriptorImplM.I0(simpleFunctionDescriptorX0);
        }
        javaForKotlinOverridePropertyDescriptor.Q0(propertyGetterDescriptorImplK, propertySetterDescriptorImplM);
        return javaForKotlinOverridePropertyDescriptor;
    }

    private final JavaPropertyDescriptor K0(JavaMethod javaMethod, KotlinType kotlinType, Modality modality) {
        JavaPropertyDescriptor javaPropertyDescriptorB1 = JavaPropertyDescriptor.b1(R(), LazyJavaAnnotationsKt.a(L(), javaMethod), modality, UtilsKt.d(javaMethod.getVisibility()), false, javaMethod.getName(), L().a().t().a(javaMethod), false);
        Intrinsics.i(javaPropertyDescriptorB1, "create(...)");
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplD = DescriptorFactory.d(javaPropertyDescriptorB1, Annotations.f49796c0.b());
        Intrinsics.i(propertyGetterDescriptorImplD, "createDefaultGetter(...)");
        javaPropertyDescriptorB1.Q0(propertyGetterDescriptorImplD, null);
        KotlinType kotlinTypeA = kotlinType == null ? A(javaMethod, ContextKt.i(L(), javaPropertyDescriptorB1, javaMethod, 0, 4, null)) : kotlinType;
        javaPropertyDescriptorB1.X0(kotlinTypeA, kotlin.collections.f.k(), O(), null, kotlin.collections.f.k());
        propertyGetterDescriptorImplD.L0(kotlinTypeA);
        return javaPropertyDescriptorB1;
    }

    static /* synthetic */ JavaPropertyDescriptor L0(LazyJavaClassMemberScope lazyJavaClassMemberScope, JavaMethod javaMethod, KotlinType kotlinType, Modality modality, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            kotlinType = null;
        }
        return lazyJavaClassMemberScope.K0(javaMethod, kotlinType, modality);
    }

    private final List M0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Collection collectionA = this.f50410o.A();
        ArrayList arrayList = new ArrayList(collectionA.size());
        JavaTypeAttributes javaTypeAttributesB = JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, null, 6, null);
        Iterator it = collectionA.iterator();
        int i7 = 0;
        while (true) {
            int i8 = i7;
            if (!it.hasNext()) {
                return arrayList;
            }
            i7 = i8 + 1;
            JavaRecordComponent javaRecordComponent = (JavaRecordComponent) it.next();
            KotlinType kotlinTypeP = L().g().p(javaRecordComponent.getType(), javaTypeAttributesB);
            arrayList.add(new ValueParameterDescriptorImpl(classConstructorDescriptorImpl, null, i8, Annotations.f49796c0.b(), javaRecordComponent.getName(), kotlinTypeP, false, false, false, javaRecordComponent.f() ? L().a().m().m().k(kotlinTypeP) : null, L().a().t().a(javaRecordComponent)));
        }
    }

    private final SimpleFunctionDescriptor N0(SimpleFunctionDescriptor simpleFunctionDescriptor, Name name) {
        FunctionDescriptor.CopyBuilder copyBuilderJ = simpleFunctionDescriptor.j();
        copyBuilderJ.f(name);
        copyBuilderJ.t();
        copyBuilderJ.g();
        FunctionDescriptor functionDescriptorBuild = copyBuilderJ.build();
        Intrinsics.g(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    private final SimpleFunctionDescriptor O0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FqName fqNameL;
        FqNameUnsafe fqNameUnsafeP;
        List listG = simpleFunctionDescriptor.g();
        Intrinsics.i(listG, "getValueParameters(...)");
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt___CollectionsKt.t0(listG);
        if (valueParameterDescriptor != null) {
            ClassifierDescriptor classifierDescriptorC = valueParameterDescriptor.getType().H0().c();
            if (classifierDescriptorC == null || (fqNameUnsafeP = DescriptorUtilsKt.p(classifierDescriptorC)) == null) {
                fqNameL = null;
            } else {
                if (!fqNameUnsafeP.f()) {
                    fqNameUnsafeP = null;
                }
                if (fqNameUnsafeP != null) {
                    fqNameL = fqNameUnsafeP.l();
                } else {
                    fqNameL = null;
                }
            }
            if (!Intrinsics.e(fqNameL, StandardNames.f49541v)) {
                valueParameterDescriptor = null;
            }
            if (valueParameterDescriptor != null) {
                FunctionDescriptor.CopyBuilder copyBuilderJ = simpleFunctionDescriptor.j();
                List listG2 = simpleFunctionDescriptor.g();
                Intrinsics.i(listG2, "getValueParameters(...)");
                SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) copyBuilderJ.n(CollectionsKt___CollectionsKt.b0(listG2, 1)).h(((TypeProjection) valueParameterDescriptor.getType().F0().get(0)).getType()).build();
                SimpleFunctionDescriptorImpl simpleFunctionDescriptorImpl = (SimpleFunctionDescriptorImpl) simpleFunctionDescriptor2;
                if (simpleFunctionDescriptorImpl != null) {
                    simpleFunctionDescriptorImpl.c1(true);
                }
                return simpleFunctionDescriptor2;
            }
        }
        return null;
    }

    private final boolean P0(PropertyDescriptor propertyDescriptor, Function1 function1) {
        if (JavaDescriptorUtilKt.a(propertyDescriptor)) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorW0 = W0(propertyDescriptor, function1);
        SimpleFunctionDescriptor simpleFunctionDescriptorX0 = X0(propertyDescriptor, function1);
        if (simpleFunctionDescriptorW0 == null) {
            return false;
        }
        if (propertyDescriptor.z()) {
            return simpleFunctionDescriptorX0 != null && simpleFunctionDescriptorX0.f() == simpleFunctionDescriptorW0.f();
        }
        return true;
    }

    private final boolean Q0(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil.OverrideCompatibilityInfo.Result resultC = OverridingUtil.f51694f.F(callableDescriptor2, callableDescriptor, true).c();
        Intrinsics.i(resultC, "getResult(...)");
        return resultC == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !JavaIncompatibilityRulesOverridabilityCondition.f50173a.a(callableDescriptor2, callableDescriptor);
    }

    private final boolean R0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.f50252a;
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        Name nameB = companion.b(name);
        if (nameB == null) {
            return false;
        }
        Set setB1 = b1(nameB);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            if (SpecialBuiltinMembers.d((SimpleFunctionDescriptor) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorN0 = N0(simpleFunctionDescriptor, nameB);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (S0((SimpleFunctionDescriptor) it.next(), simpleFunctionDescriptorN0)) {
                return true;
            }
        }
        return false;
    }

    private final boolean S0(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        if (BuiltinMethodsWithDifferentJvmName.f50148o.m(simpleFunctionDescriptor)) {
            functionDescriptor = functionDescriptor.a();
        }
        Intrinsics.g(functionDescriptor);
        return Q0(functionDescriptor, simpleFunctionDescriptor);
    }

    private final boolean T0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SimpleFunctionDescriptor simpleFunctionDescriptorO0 = O0(simpleFunctionDescriptor);
        if (simpleFunctionDescriptorO0 == null) {
            return false;
        }
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        Set<SimpleFunctionDescriptor> setB1 = b1(name);
        if ((setB1 instanceof Collection) && setB1.isEmpty()) {
            return false;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : setB1) {
            if (simpleFunctionDescriptor2.isSuspend() && Q0(simpleFunctionDescriptorO0, simpleFunctionDescriptor2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map U0(LazyJavaClassMemberScope this$0) {
        Intrinsics.j(this$0, "this$0");
        Collection fields = this$0.f50410o.getFields();
        ArrayList arrayList = new ArrayList();
        for (Object obj : fields) {
            if (((JavaField) obj).I()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(kotlin.collections.s.e(kotlin.collections.g.v(arrayList, 10)), 16));
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((JavaField) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }

    private final SimpleFunctionDescriptor V0(PropertyDescriptor propertyDescriptor, String str, Function1 function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        Name nameM = Name.m(str);
        Intrinsics.i(nameM, "identifier(...)");
        Iterator it = ((Iterable) function1.invoke(nameM)).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.g().size() == 0) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f52308a;
                KotlinType returnType = simpleFunctionDescriptor2.getReturnType();
                if (returnType != null && kotlinTypeChecker.d(returnType, propertyDescriptor.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    private final SimpleFunctionDescriptor W0(PropertyDescriptor propertyDescriptor, Function1 function1) {
        PropertyGetterDescriptor getter = propertyDescriptor.getGetter();
        PropertyGetterDescriptor propertyGetterDescriptor = getter != null ? (PropertyGetterDescriptor) SpecialBuiltinMembers.g(getter) : null;
        String strB = propertyGetterDescriptor != null ? ClassicBuiltinSpecialProperties.f50156a.b(propertyGetterDescriptor) : null;
        if (strB != null && !SpecialBuiltinMembers.l(R(), propertyGetterDescriptor)) {
            return V0(propertyDescriptor, strB, function1);
        }
        String strF = propertyDescriptor.getName().f();
        Intrinsics.i(strF, "asString(...)");
        return V0(propertyDescriptor, JvmAbi.b(strF), function1);
    }

    private final SimpleFunctionDescriptor X0(PropertyDescriptor propertyDescriptor, Function1 function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        KotlinType returnType;
        String strF = propertyDescriptor.getName().f();
        Intrinsics.i(strF, "asString(...)");
        Name nameM = Name.m(JvmAbi.e(strF));
        Intrinsics.i(nameM, "identifier(...)");
        Iterator it = ((Iterable) function1.invoke(nameM)).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.g().size() == 1 && (returnType = simpleFunctionDescriptor2.getReturnType()) != null && KotlinBuiltIns.C0(returnType)) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f52308a;
                List listG = simpleFunctionDescriptor2.g();
                Intrinsics.i(listG, "getValueParameters(...)");
                if (kotlinTypeChecker.a(((ValueParameterDescriptor) CollectionsKt___CollectionsKt.E0(listG)).getType(), propertyDescriptor.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set Y0(LazyJavaResolverContext c7, LazyJavaClassMemberScope this$0) {
        Intrinsics.j(c7, "$c");
        Intrinsics.j(this$0, "this$0");
        return CollectionsKt___CollectionsKt.W0(c7.a().w().c(this$0.R(), c7));
    }

    private final DescriptorVisibility Z0(ClassDescriptor classDescriptor) {
        DescriptorVisibility visibility = classDescriptor.getVisibility();
        Intrinsics.i(visibility, "getVisibility(...)");
        if (!Intrinsics.e(visibility, JavaDescriptorVisibilities.f50170b)) {
            return visibility;
        }
        DescriptorVisibility PROTECTED_AND_PACKAGE = JavaDescriptorVisibilities.f50171c;
        Intrinsics.i(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
        return PROTECTED_AND_PACKAGE;
    }

    private final Set b1(Name name) {
        Collection collectionC0 = C0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionC0.iterator();
        while (it.hasNext()) {
            kotlin.collections.k.A(linkedHashSet, ((KotlinType) it.next()).o().b(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    private final Set d1(Name name) {
        Collection collectionC0 = C0();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionC0.iterator();
        while (it.hasNext()) {
            Collection collectionC = ((KotlinType) it.next()).o().c(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(collectionC, 10));
            Iterator it2 = collectionC.iterator();
            while (it2.hasNext()) {
                arrayList2.add((PropertyDescriptor) it2.next());
            }
            kotlin.collections.k.A(arrayList, arrayList2);
        }
        return CollectionsKt___CollectionsKt.W0(arrayList);
    }

    private final boolean e1(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        String strC = MethodSignatureMappingKt.c(simpleFunctionDescriptor, false, false, 2, null);
        FunctionDescriptor functionDescriptorA = functionDescriptor.a();
        Intrinsics.i(functionDescriptorA, "getOriginal(...)");
        return Intrinsics.e(strC, MethodSignatureMappingKt.c(functionDescriptorA, false, false, 2, null)) && !Q0(simpleFunctionDescriptor, functionDescriptor);
    }

    private final boolean f1(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        List listA = PropertiesConventionUtilKt.a(name);
        if (!(listA instanceof Collection) || !listA.isEmpty()) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                Set<PropertyDescriptor> setD1 = d1((Name) it.next());
                if (!(setD1 instanceof Collection) || !setD1.isEmpty()) {
                    for (PropertyDescriptor propertyDescriptor : setD1) {
                        if (P0(propertyDescriptor, new p(simpleFunctionDescriptor, this))) {
                            if (!propertyDescriptor.z()) {
                                String strF = simpleFunctionDescriptor.getName().f();
                                Intrinsics.i(strF, "asString(...)");
                                if (!JvmAbi.d(strF)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (R0(simpleFunctionDescriptor) || s1(simpleFunctionDescriptor) || T0(simpleFunctionDescriptor)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection g1(SimpleFunctionDescriptor function, LazyJavaClassMemberScope this$0, Name accessorName) {
        Intrinsics.j(function, "$function");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(accessorName, "accessorName");
        return Intrinsics.e(function.getName(), accessorName) ? kotlin.collections.e.e(function) : CollectionsKt___CollectionsKt.A0(this$0.q1(accessorName), this$0.r1(accessorName));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set h1(LazyJavaClassMemberScope this$0) {
        Intrinsics.j(this$0, "this$0");
        return CollectionsKt___CollectionsKt.W0(this$0.f50410o.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClassDescriptor i1(LazyJavaClassMemberScope this$0, LazyJavaResolverContext c7, Name name) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(c7, "$c");
        Intrinsics.j(name, "name");
        if (((Set) this$0.f50413r.invoke()).contains(name)) {
            JavaClassFinder javaClassFinderD = c7.a().d();
            ClassId classIdN = DescriptorUtilsKt.n(this$0.R());
            Intrinsics.g(classIdN);
            JavaClass javaClassB = javaClassFinderD.b(new JavaClassFinder.Request(classIdN.d(name), null, this$0.f50410o, 2, null));
            if (javaClassB == null) {
                return null;
            }
            LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(c7, this$0.R(), javaClassB, null, 8, null);
            c7.a().e().a(lazyJavaClassDescriptor);
            return lazyJavaClassDescriptor;
        }
        if (!((Set) this$0.f50414s.invoke()).contains(name)) {
            JavaField javaField = (JavaField) ((Map) this$0.f50415t.invoke()).get(name);
            if (javaField == null) {
                return null;
            }
            return EnumEntrySyntheticClassDescriptor.G0(c7.e(), this$0.R(), name, c7.e().e(new s(this$0)), LazyJavaAnnotationsKt.a(c7, javaField), c7.a().t().a(javaField));
        }
        List listC = kotlin.collections.e.c();
        c7.a().w().h(this$0.R(), name, listC, c7);
        List listA = kotlin.collections.e.a(listC);
        int size = listA.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (ClassDescriptor) CollectionsKt___CollectionsKt.E0(listA);
        }
        throw new IllegalStateException(("Multiple classes with same name are generated: " + listA).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set j1(LazyJavaClassMemberScope this$0) {
        Intrinsics.j(this$0, "this$0");
        return kotlin.collections.y.k(this$0.a(), this$0.d());
    }

    private final SimpleFunctionDescriptor k1(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1 function1, Collection collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptorI0;
        FunctionDescriptor functionDescriptorL = BuiltinMethodsWithSpecialGenericSignature.l(simpleFunctionDescriptor);
        if (functionDescriptorL == null || (simpleFunctionDescriptorI0 = I0(functionDescriptorL, function1)) == null) {
            return null;
        }
        if (!f1(simpleFunctionDescriptorI0)) {
            simpleFunctionDescriptorI0 = null;
        }
        if (simpleFunctionDescriptorI0 != null) {
            return H0(simpleFunctionDescriptorI0, functionDescriptorL, collection);
        }
        return null;
    }

    private final SimpleFunctionDescriptor l1(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1 function1, Name name, Collection collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) SpecialBuiltinMembers.g(simpleFunctionDescriptor);
        if (simpleFunctionDescriptor2 == null) {
            return null;
        }
        String strE = SpecialBuiltinMembers.e(simpleFunctionDescriptor2);
        Intrinsics.g(strE);
        Name nameM = Name.m(strE);
        Intrinsics.i(nameM, "identifier(...)");
        Iterator it = ((Collection) function1.invoke(nameM)).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorN0 = N0((SimpleFunctionDescriptor) it.next(), name);
            if (S0(simpleFunctionDescriptor2, simpleFunctionDescriptorN0)) {
                return H0(simpleFunctionDescriptorN0, simpleFunctionDescriptor2, collection);
            }
        }
        return null;
    }

    private final SimpleFunctionDescriptor m1(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1 function1) {
        if (!simpleFunctionDescriptor.isSuspend()) {
            return null;
        }
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        Iterator it = ((Iterable) function1.invoke(name)).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorO0 = O0((SimpleFunctionDescriptor) it.next());
            if (simpleFunctionDescriptorO0 == null || !Q0(simpleFunctionDescriptorO0, simpleFunctionDescriptor)) {
                simpleFunctionDescriptorO0 = null;
            }
            if (simpleFunctionDescriptorO0 != null) {
                return simpleFunctionDescriptorO0;
            }
        }
        return null;
    }

    private final JavaClassConstructorDescriptor o1(JavaConstructor javaConstructor) {
        ClassDescriptor classDescriptorR = R();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorO1 = JavaClassConstructorDescriptor.o1(classDescriptorR, LazyJavaAnnotationsKt.a(L(), javaConstructor), false, L().a().t().a(javaConstructor));
        Intrinsics.i(javaClassConstructorDescriptorO1, "createJavaConstructor(...)");
        LazyJavaResolverContext lazyJavaResolverContextH = ContextKt.h(L(), javaClassConstructorDescriptorO1, javaConstructor, classDescriptorR.q().size());
        LazyJavaScope.ResolvedValueParameters resolvedValueParametersD0 = d0(lazyJavaResolverContextH, javaClassConstructorDescriptorO1, javaConstructor.g());
        List listQ = classDescriptorR.q();
        Intrinsics.i(listQ, "getDeclaredTypeParameters(...)");
        List list = listQ;
        List typeParameters = javaConstructor.getTypeParameters();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorA = lazyJavaResolverContextH.f().a((JavaTypeParameter) it.next());
            Intrinsics.g(typeParameterDescriptorA);
            arrayList.add(typeParameterDescriptorA);
        }
        javaClassConstructorDescriptorO1.m1(resolvedValueParametersD0.a(), UtilsKt.d(javaConstructor.getVisibility()), CollectionsKt___CollectionsKt.A0(list, arrayList));
        javaClassConstructorDescriptorO1.T0(false);
        javaClassConstructorDescriptorO1.U0(resolvedValueParametersD0.b());
        javaClassConstructorDescriptorO1.b1(classDescriptorR.p());
        lazyJavaResolverContextH.a().h().a(javaConstructor, javaClassConstructorDescriptorO1);
        return javaClassConstructorDescriptorO1;
    }

    private final JavaMethodDescriptor p1(JavaRecordComponent javaRecordComponent) {
        JavaMethodDescriptor javaMethodDescriptorK1 = JavaMethodDescriptor.k1(R(), LazyJavaAnnotationsKt.a(L(), javaRecordComponent), javaRecordComponent.getName(), L().a().t().a(javaRecordComponent), true);
        Intrinsics.i(javaMethodDescriptorK1, "createJavaMethod(...)");
        javaMethodDescriptorK1.j1(null, O(), kotlin.collections.f.k(), kotlin.collections.f.k(), kotlin.collections.f.k(), L().g().p(javaRecordComponent.getType(), JavaTypeAttributesKt.b(TypeUsage.COMMON, false, false, null, 6, null)), Modality.Companion.a(false, false, true), DescriptorVisibilities.f49727e, null);
        javaMethodDescriptorK1.n1(false, false);
        L().a().h().b(javaRecordComponent, javaMethodDescriptorK1);
        return javaMethodDescriptorK1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection q1(Name name) {
        Collection collectionE = ((DeclaredMemberIndex) N().invoke()).e(name);
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collectionE, 10));
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            arrayList.add(Z((JavaMethod) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection r1(Name name) {
        Set setB1 = b1(name);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (!SpecialBuiltinMembers.d(simpleFunctionDescriptor) && BuiltinMethodsWithSpecialGenericSignature.l(simpleFunctionDescriptor) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void s0(List list, ConstructorDescriptor constructorDescriptor, int i7, JavaMethod javaMethod, KotlinType kotlinType, KotlinType kotlinType2) {
        Annotations annotationsB = Annotations.f49796c0.b();
        Name name = javaMethod.getName();
        KotlinType kotlinTypeN = TypeUtils.n(kotlinType);
        Intrinsics.i(kotlinTypeN, "makeNotNullable(...)");
        list.add(new ValueParameterDescriptorImpl(constructorDescriptor, null, i7, annotationsB, name, kotlinTypeN, javaMethod.L(), false, false, kotlinType2 != null ? TypeUtils.n(kotlinType2) : null, L().a().t().a(javaMethod)));
    }

    private final boolean s1(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f50149o;
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.i(name, "getName(...)");
        if (!builtinMethodsWithSpecialGenericSignature.n(name)) {
            return false;
        }
        Name name2 = simpleFunctionDescriptor.getName();
        Intrinsics.i(name2, "getName(...)");
        Set setB1 = b1(name2);
        ArrayList arrayList = new ArrayList();
        Iterator it = setB1.iterator();
        while (it.hasNext()) {
            FunctionDescriptor functionDescriptorL = BuiltinMethodsWithSpecialGenericSignature.l((SimpleFunctionDescriptor) it.next());
            if (functionDescriptorL != null) {
                arrayList.add(functionDescriptorL);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (e1(simpleFunctionDescriptor, (FunctionDescriptor) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private final void t0(Collection collection, Name name, Collection collection2, boolean z6) {
        Collection collectionD = DescriptorResolverUtils.d(name, collection2, collection, R(), L().a().c(), L().a().k().b());
        Intrinsics.i(collectionD, "resolveOverridesForNonStaticMembers(...)");
        if (!z6) {
            collection.addAll(collectionD);
            return;
        }
        Collection<SimpleFunctionDescriptor> collection3 = collectionD;
        List listA0 = CollectionsKt___CollectionsKt.A0(collection, collection3);
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collection3, 10));
        for (SimpleFunctionDescriptor simpleFunctionDescriptorH0 : collection3) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) SpecialBuiltinMembers.j(simpleFunctionDescriptorH0);
            if (simpleFunctionDescriptor == null) {
                Intrinsics.g(simpleFunctionDescriptorH0);
            } else {
                Intrinsics.g(simpleFunctionDescriptorH0);
                simpleFunctionDescriptorH0 = H0(simpleFunctionDescriptorH0, simpleFunctionDescriptor, listA0);
            }
            arrayList.add(simpleFunctionDescriptorH0);
        }
        collection.addAll(arrayList);
    }

    private final void u0(Name name, Collection collection, Collection collection2, Collection collection3, Function1 function1) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) it.next();
            CollectionsKt.a(collection3, l1(simpleFunctionDescriptor, function1, name, collection));
            CollectionsKt.a(collection3, k1(simpleFunctionDescriptor, function1, collection));
            CollectionsKt.a(collection3, m1(simpleFunctionDescriptor, function1));
        }
    }

    private final void v0(Set set, Collection collection, Set set2, Function1 function1) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            PropertyDescriptor propertyDescriptor = (PropertyDescriptor) it.next();
            JavaPropertyDescriptor javaPropertyDescriptorJ0 = J0(propertyDescriptor, function1);
            if (javaPropertyDescriptorJ0 != null) {
                collection.add(javaPropertyDescriptorJ0);
                if (set2 != null) {
                    set2.add(propertyDescriptor);
                    return;
                }
                return;
            }
        }
    }

    private final void w0(Name name, Collection collection) {
        JavaMethod javaMethod = (JavaMethod) CollectionsKt___CollectionsKt.F0(((DeclaredMemberIndex) N().invoke()).e(name));
        if (javaMethod == null) {
            return;
        }
        collection.add(L0(this, javaMethod, null, Modality.FINAL, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(JavaMember it) {
        Intrinsics.j(it, "it");
        return !it.isStatic();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected void B(Collection result, Name name) {
        Intrinsics.j(result, "result");
        Intrinsics.j(name, "name");
        Set setB1 = b1(name);
        if (!SpecialGenericSignatures.f50252a.k(name) && !BuiltinMethodsWithSpecialGenericSignature.f50149o.n(name)) {
            if (!(setB1 instanceof Collection) || !setB1.isEmpty()) {
                Iterator it = setB1.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((FunctionDescriptor) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : setB1) {
                if (f1((SimpleFunctionDescriptor) obj)) {
                    arrayList.add(obj);
                }
            }
            t0(result, name, arrayList, false);
            return;
        }
        SmartSet smartSetA = SmartSet.f52514g0.a();
        Collection collectionD = DescriptorResolverUtils.d(name, setB1, kotlin.collections.f.k(), R(), ErrorReporter.f51940a, L().a().k().b());
        Intrinsics.i(collectionD, "resolveOverridesForNonStaticMembers(...)");
        u0(name, result, collectionD, result, new a(this));
        u0(name, result, collectionD, smartSetA, new b(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setB1) {
            if (f1((SimpleFunctionDescriptor) obj2)) {
                arrayList2.add(obj2);
            }
        }
        t0(result, name, CollectionsKt___CollectionsKt.A0(arrayList2, smartSetA), true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected void C(Name name, Collection result) {
        Intrinsics.j(name, "name");
        Intrinsics.j(result, "result");
        if (this.f50410o.k()) {
            w0(name, result);
        }
        Set setD1 = d1(name);
        if (setD1.isEmpty()) {
            return;
        }
        SmartSet.Companion companion = SmartSet.f52514g0;
        SmartSet smartSetA = companion.a();
        SmartSet smartSetA2 = companion.a();
        v0(setD1, result, smartSetA, new q(this));
        v0(kotlin.collections.y.i(setD1, smartSetA), smartSetA2, null, new r(this));
        Collection collectionD = DescriptorResolverUtils.d(name, kotlin.collections.y.k(setD1, smartSetA2), result, R(), L().a().c(), L().a().k().b());
        Intrinsics.i(collectionD, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(collectionD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected Set D(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        if (this.f50410o.k()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((DeclaredMemberIndex) N().invoke()).d());
        Collection collectionE = R().k().e();
        Intrinsics.i(collectionE, "getSupertypes(...)");
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            kotlin.collections.k.A(linkedHashSet, ((KotlinType) it.next()).o().d());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected ReceiverParameterDescriptor O() {
        return DescriptorUtils.l(R());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected boolean V(JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.j(javaMethodDescriptor, "<this>");
        if (this.f50410o.k()) {
            return false;
        }
        return f1(javaMethodDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected LazyJavaScope.MethodSignatureData Y(JavaMethod method, List methodTypeParameters, KotlinType returnType, List valueParameters) {
        Intrinsics.j(method, "method");
        Intrinsics.j(methodTypeParameters, "methodTypeParameters");
        Intrinsics.j(returnType, "returnType");
        Intrinsics.j(valueParameters, "valueParameters");
        SignaturePropagator.PropagatedSignature propagatedSignatureA = L().a().s().a(method, R(), returnType, null, valueParameters, methodTypeParameters);
        Intrinsics.i(propagatedSignatureA, "resolvePropagatedSignature(...)");
        KotlinType kotlinTypeD = propagatedSignatureA.d();
        Intrinsics.i(kotlinTypeD, "getReturnType(...)");
        KotlinType kotlinTypeC = propagatedSignatureA.c();
        List listF = propagatedSignatureA.f();
        Intrinsics.i(listF, "getValueParameters(...)");
        List listE = propagatedSignatureA.e();
        Intrinsics.i(listE, "getTypeParameters(...)");
        boolean zG = propagatedSignatureA.g();
        List listB = propagatedSignatureA.b();
        Intrinsics.i(listB, "getErrors(...)");
        return new LazyJavaScope.MethodSignatureData(kotlinTypeD, kotlinTypeC, listF, listE, zG, listB);
    }

    public final NotNullLazyValue a1() {
        return this.f50412q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection b(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        n1(name, location);
        return super.b(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection c(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        n1(name, location);
        return super.c(name, location);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor R() {
        return this.f50409n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public ClassifierDescriptor f(Name name, LookupLocation location) {
        MemoizedFunctionToNullable memoizedFunctionToNullable;
        ClassDescriptor classDescriptor;
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        n1(name, location);
        LazyJavaClassMemberScope lazyJavaClassMemberScope = (LazyJavaClassMemberScope) Q();
        return (lazyJavaClassMemberScope == null || (memoizedFunctionToNullable = lazyJavaClassMemberScope.f50416u) == null || (classDescriptor = (ClassDescriptor) memoizedFunctionToNullable.invoke(name)) == null) ? (ClassifierDescriptor) this.f50416u.invoke(name) : classDescriptor;
    }

    public void n1(Name name, LookupLocation location) {
        Intrinsics.j(name, "name");
        Intrinsics.j(location, "location");
        kotlin.reflect.jvm.internal.impl.incremental.UtilsKt.a(L().a().l(), location, R(), name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public String toString() {
        return "Lazy Java member scope for " + this.f50410o.d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected Set v(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        return kotlin.collections.y.k((Set) this.f50413r.invoke(), ((Map) this.f50415t.invoke()).keySet());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet x(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.j(kindFilter, "kindFilter");
        Collection collectionE = R().k().e();
        Intrinsics.i(collectionE, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionE.iterator();
        while (it.hasNext()) {
            kotlin.collections.k.A(linkedHashSet, ((KotlinType) it.next()).o().a());
        }
        linkedHashSet.addAll(((DeclaredMemberIndex) N().invoke()).a());
        linkedHashSet.addAll(((DeclaredMemberIndex) N().invoke()).b());
        linkedHashSet.addAll(v(kindFilter, function1));
        linkedHashSet.addAll(L().a().w().d(R(), L()));
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    protected void y(Collection result, Name name) {
        Intrinsics.j(result, "result");
        Intrinsics.j(name, "name");
        if (this.f50410o.B() && ((DeclaredMemberIndex) N().invoke()).f(name) != null) {
            Collection collection = result;
            if (collection.isEmpty()) {
                JavaRecordComponent javaRecordComponentF = ((DeclaredMemberIndex) N().invoke()).f(name);
                Intrinsics.g(javaRecordComponentF);
                result.add(p1(javaRecordComponentF));
            } else {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (((SimpleFunctionDescriptor) it.next()).g().isEmpty()) {
                    }
                }
                JavaRecordComponent javaRecordComponentF2 = ((DeclaredMemberIndex) N().invoke()).f(name);
                Intrinsics.g(javaRecordComponentF2);
                result.add(p1(javaRecordComponentF2));
            }
        }
        L().a().w().f(R(), name, result, L());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public ClassDeclaredMemberIndex z() {
        return new ClassDeclaredMemberIndex(this.f50410o, o.f50496b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassMemberScope(LazyJavaResolverContext c7, ClassDescriptor ownerDescriptor, JavaClass jClass, boolean z6, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        super(c7, lazyJavaClassMemberScope);
        Intrinsics.j(c7, "c");
        Intrinsics.j(ownerDescriptor, "ownerDescriptor");
        Intrinsics.j(jClass, "jClass");
        this.f50409n = ownerDescriptor;
        this.f50410o = jClass;
        this.f50411p = z6;
        this.f50412q = c7.e().e(new j(this, c7));
        this.f50413r = c7.e().e(new k(this));
        this.f50414s = c7.e().e(new l(c7, this));
        this.f50415t = c7.e().e(new m(this));
        this.f50416u = c7.e().c(new n(this, c7));
    }
}
