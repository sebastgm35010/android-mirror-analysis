package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.DeprecationCausedByFunctionNInfo;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DescriptorBasedDeprecationInfoKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nsignatureEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1557#2:291\n1628#2,3:292\n1557#2:295\n1628#2,3:296\n1557#2:300\n1628#2,3:301\n1755#2,3:304\n1755#2,3:307\n1567#2:310\n1598#2,4:311\n1557#2:315\n1628#2,3:316\n1557#2:319\n1628#2,3:320\n1#3:299\n*S KotlinDebug\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n*L\n55#1:291\n55#1:292,3\n66#1:295\n66#1:296,3\n117#1:300\n117#1:301,3\n138#1:304,3\n144#1:307,3\n150#1:310\n150#1:311,4\n164#1:315\n164#1:316,3\n214#1:319\n214#1:320,3\n*E\n"})
public final class SignatureEnhancement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JavaTypeEnhancement f50566a;

    public SignatureEnhancement(JavaTypeEnhancement typeEnhancement) {
        Intrinsics.j(typeEnhancement, "typeEnhancement");
        this.f50566a = typeEnhancement;
    }

    private final boolean f(KotlinType kotlinType) {
        return TypeUtils.c(kotlinType, l0.f50608b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g(UnwrappedType unwrappedType) {
        ClassifierDescriptor classifierDescriptorC = unwrappedType.H0().c();
        if (classifierDescriptorC == null) {
            return Boolean.FALSE;
        }
        Name name = classifierDescriptorC.getName();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f49643a;
        return Boolean.valueOf(Intrinsics.e(name, javaToKotlinClassMap.h().g()) && Intrinsics.e(DescriptorUtilsKt.k(classifierDescriptorC), javaToKotlinClassMap.h()));
    }

    private final KotlinType h(CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z6, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z7, Function1 function1) {
        m0 m0Var = new m0(annotated, z6, lazyJavaResolverContext, annotationQualifierApplicabilityType, false, 16, null);
        KotlinType kotlinType = (KotlinType) function1.invoke(callableMemberDescriptor);
        Collection collectionE = callableMemberDescriptor.e();
        Intrinsics.i(collectionE, "getOverriddenDescriptors(...)");
        Collection<CallableMemberDescriptor> collection = collectionE;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collection, 10));
        for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
            Intrinsics.g(callableMemberDescriptor2);
            arrayList.add((KotlinType) function1.invoke(callableMemberDescriptor2));
        }
        return i(m0Var, kotlinType, arrayList, typeEnhancementInfo, z7);
    }

    private final KotlinType i(m0 m0Var, KotlinType kotlinType, List list, TypeEnhancementInfo typeEnhancementInfo, boolean z6) {
        return this.f50566a.a(kotlinType, m0Var.d(kotlinType, list, typeEnhancementInfo, z6), m0Var.z());
    }

    static /* synthetic */ KotlinType j(SignatureEnhancement signatureEnhancement, CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z6, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z7, Function1 function1, int i7, Object obj) {
        return signatureEnhancement.h(callableMemberDescriptor, annotated, z6, lazyJavaResolverContext, annotationQualifierApplicabilityType, typeEnhancementInfo, (i7 & 32) != 0 ? false : z7, function1);
    }

    static /* synthetic */ KotlinType k(SignatureEnhancement signatureEnhancement, m0 m0Var, KotlinType kotlinType, List list, TypeEnhancementInfo typeEnhancementInfo, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            typeEnhancementInfo = null;
        }
        TypeEnhancementInfo typeEnhancementInfo2 = typeEnhancementInfo;
        if ((i7 & 8) != 0) {
            z6 = false;
        }
        return signatureEnhancement.i(m0Var, kotlinType, list, typeEnhancementInfo2, z6);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    private final CallableMemberDescriptor l(CallableMemberDescriptor callableMemberDescriptor, LazyJavaResolverContext lazyJavaResolverContext) {
        CallableMemberDescriptor callableMemberDescriptor2;
        KotlinType kotlinTypeT;
        PredefinedFunctionEnhancementInfo predefinedFunctionEnhancementInfo;
        Pair pairA;
        KotlinType type;
        ReceiverParameterDescriptor receiverParameterDescriptorC0;
        KotlinType type2;
        List listA;
        PropertyDescriptorImpl propertyDescriptorImpl;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplN0;
        if (!(callableMemberDescriptor instanceof JavaCallableMemberDescriptor)) {
            return callableMemberDescriptor;
        }
        if (callableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && callableMemberDescriptor.F0().e().size() == 1) {
            return callableMemberDescriptor;
        }
        LazyJavaResolverContext lazyJavaResolverContextK = ContextKt.k(lazyJavaResolverContext, u(callableMemberDescriptor, lazyJavaResolverContext));
        if (!(callableMemberDescriptor instanceof JavaPropertyDescriptor) || (propertyGetterDescriptorImplN0 = (propertyDescriptorImpl = (PropertyDescriptorImpl) callableMemberDescriptor).getGetter()) == null || propertyGetterDescriptorImplN0.V()) {
            callableMemberDescriptor2 = callableMemberDescriptor;
        } else {
            PropertyGetterDescriptorImpl propertyGetterDescriptorImplN1 = propertyDescriptorImpl.getGetter();
            Intrinsics.g(propertyGetterDescriptorImplN1);
            callableMemberDescriptor2 = propertyGetterDescriptorImplN1;
        }
        TypeEnhancementInfo typeEnhancementInfo = null;
        if (callableMemberDescriptor.c0() != null) {
            FunctionDescriptor functionDescriptor = callableMemberDescriptor2 instanceof FunctionDescriptor ? (FunctionDescriptor) callableMemberDescriptor2 : null;
            kotlinTypeT = t(callableMemberDescriptor, functionDescriptor != null ? (ValueParameterDescriptor) functionDescriptor.K(JavaMethodDescriptor.K0) : null, lazyJavaResolverContextK, null, false, h0.f50597b);
        } else {
            kotlinTypeT = null;
        }
        JavaMethodDescriptor javaMethodDescriptor = callableMemberDescriptor instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) callableMemberDescriptor : null;
        if (javaMethodDescriptor != null) {
            SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f50721a;
            DeclarationDescriptor declarationDescriptorB = javaMethodDescriptor.b();
            Intrinsics.h(declarationDescriptorB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            String strA = MethodSignatureBuildingUtilsKt.a(signatureBuildingComponents, (ClassDescriptor) declarationDescriptorB, MethodSignatureMappingKt.c(javaMethodDescriptor, false, false, 3, null));
            if (strA != null) {
                predefinedFunctionEnhancementInfo = (PredefinedFunctionEnhancementInfo) PredefinedEnhancementInfoKt.e0().get(strA);
            } else {
                predefinedFunctionEnhancementInfo = null;
            }
        } else {
            predefinedFunctionEnhancementInfo = null;
        }
        if (predefinedFunctionEnhancementInfo != null) {
            predefinedFunctionEnhancementInfo.a().size();
            ((JavaMethodDescriptor) callableMemberDescriptor).g().size();
        }
        boolean z6 = (UtilsKt.c(lazyJavaResolverContext.a().i()) || lazyJavaResolverContextK.a().q().b()) && UtilsKt.b(callableMemberDescriptor);
        List listG = callableMemberDescriptor2.g();
        String str = "getValueParameters(...)";
        Intrinsics.i(listG, "getValueParameters(...)");
        List<ValueParameterDescriptor> list = listG;
        char c7 = '\n';
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (ValueParameterDescriptor valueParameterDescriptor : list) {
            ArrayList arrayList2 = arrayList;
            arrayList2.add(t(callableMemberDescriptor, valueParameterDescriptor, lazyJavaResolverContextK, (predefinedFunctionEnhancementInfo == null || (listA = predefinedFunctionEnhancementInfo.a()) == null) ? typeEnhancementInfo : (TypeEnhancementInfo) CollectionsKt___CollectionsKt.j0(listA, valueParameterDescriptor.getIndex()), z6, new i0(valueParameterDescriptor)));
            str = str;
            arrayList = arrayList2;
            c7 = '\n';
            typeEnhancementInfo = null;
        }
        ArrayList arrayList3 = arrayList;
        String str2 = str;
        PropertyDescriptor propertyDescriptor = callableMemberDescriptor instanceof PropertyDescriptor ? (PropertyDescriptor) callableMemberDescriptor : null;
        KotlinType kotlinTypeJ = j(this, callableMemberDescriptor, callableMemberDescriptor2, true, lazyJavaResolverContextK, (propertyDescriptor == null || !JavaDescriptorUtilKt.a(propertyDescriptor)) ? AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE : AnnotationQualifierApplicabilityType.FIELD, predefinedFunctionEnhancementInfo != null ? predefinedFunctionEnhancementInfo.b() : null, false, j0.f50603b, 32, null);
        KotlinType returnType = callableMemberDescriptor.getReturnType();
        Intrinsics.g(returnType);
        if (f(returnType) || !((receiverParameterDescriptorC0 = callableMemberDescriptor.c0()) == null || (type2 = receiverParameterDescriptorC0.getType()) == null || !f(type2))) {
            pairA = TuplesKt.a(DescriptorBasedDeprecationInfoKt.a(), new DeprecationCausedByFunctionNInfo(callableMemberDescriptor));
        } else {
            List listG2 = callableMemberDescriptor.g();
            Intrinsics.i(listG2, str2);
            List list2 = listG2;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        KotlinType type3 = ((ValueParameterDescriptor) it.next()).getType();
                        Intrinsics.i(type3, "getType(...)");
                        if (f(type3)) {
                            pairA = TuplesKt.a(DescriptorBasedDeprecationInfoKt.a(), new DeprecationCausedByFunctionNInfo(callableMemberDescriptor));
                        }
                    }
                }
            }
            pairA = null;
        }
        if (kotlinTypeT == null && kotlinTypeJ == null) {
            if (!arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                do {
                    if (!it2.hasNext()) {
                        if (pairA != null) {
                            break;
                        }
                        return callableMemberDescriptor;
                    }
                } while (((KotlinType) it2.next()) == null);
            } else if (pairA != null) {
                return callableMemberDescriptor;
            }
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptor = (JavaCallableMemberDescriptor) callableMemberDescriptor;
        if (kotlinTypeT == null) {
            ReceiverParameterDescriptor receiverParameterDescriptorC1 = callableMemberDescriptor.c0();
            type = receiverParameterDescriptorC1 != null ? receiverParameterDescriptorC1.getType() : null;
        } else {
            type = kotlinTypeT;
        }
        ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(arrayList3, 10));
        int i7 = 0;
        for (Object obj : arrayList3) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            KotlinType type4 = (KotlinType) obj;
            if (type4 == null) {
                type4 = ((ValueParameterDescriptor) callableMemberDescriptor.g().get(i7)).getType();
                Intrinsics.i(type4, "getType(...)");
            }
            arrayList4.add(type4);
            i7 = i8;
        }
        if (kotlinTypeJ == null) {
            kotlinTypeJ = callableMemberDescriptor.getReturnType();
            Intrinsics.g(kotlinTypeJ);
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptorH0 = javaCallableMemberDescriptor.h0(type, arrayList4, kotlinTypeJ, pairA);
        Intrinsics.h(javaCallableMemberDescriptorH0, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
        return javaCallableMemberDescriptorH0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType m(CallableMemberDescriptor it) {
        Intrinsics.j(it, "it");
        ReceiverParameterDescriptor receiverParameterDescriptorC0 = it.c0();
        Intrinsics.g(receiverParameterDescriptorC0);
        KotlinType type = receiverParameterDescriptorC0.getType();
        Intrinsics.i(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType n(ValueParameterDescriptor valueParameterDescriptor, CallableMemberDescriptor it) {
        Intrinsics.j(it, "it");
        KotlinType type = ((ValueParameterDescriptor) it.g().get(valueParameterDescriptor.getIndex())).getType();
        Intrinsics.i(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType o(CallableMemberDescriptor it) {
        Intrinsics.j(it, "it");
        KotlinType returnType = it.getReturnType();
        Intrinsics.g(returnType);
        return returnType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(UnwrappedType it) {
        Intrinsics.j(it, "it");
        return it instanceof RawType;
    }

    private final KotlinType t(CallableMemberDescriptor callableMemberDescriptor, ValueParameterDescriptor valueParameterDescriptor, LazyJavaResolverContext lazyJavaResolverContext, TypeEnhancementInfo typeEnhancementInfo, boolean z6, Function1 function1) {
        LazyJavaResolverContext lazyJavaResolverContextK;
        return h(callableMemberDescriptor, valueParameterDescriptor, false, (valueParameterDescriptor == null || (lazyJavaResolverContextK = ContextKt.k(lazyJavaResolverContext, valueParameterDescriptor.getAnnotations())) == null) ? lazyJavaResolverContext : lazyJavaResolverContextK, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, typeEnhancementInfo, z6, function1);
    }

    private final Annotations u(CallableMemberDescriptor callableMemberDescriptor, LazyJavaResolverContext lazyJavaResolverContext) {
        ClassifierDescriptor classifierDescriptorA = DescriptorUtilKt.a(callableMemberDescriptor);
        if (classifierDescriptorA == null) {
            return callableMemberDescriptor.getAnnotations();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptor = classifierDescriptorA instanceof LazyJavaClassDescriptor ? (LazyJavaClassDescriptor) classifierDescriptorA : null;
        List listO0 = lazyJavaClassDescriptor != null ? lazyJavaClassDescriptor.O0() : null;
        List list = listO0;
        if (list == null || list.isEmpty()) {
            return callableMemberDescriptor.getAnnotations();
        }
        List list2 = listO0;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new LazyJavaAnnotationDescriptor(lazyJavaResolverContext, (JavaAnnotation) it.next(), true));
        }
        return Annotations.f49796c0.a(CollectionsKt___CollectionsKt.y0(callableMemberDescriptor.getAnnotations(), arrayList));
    }

    public final Collection p(LazyJavaResolverContext c7, Collection platformSignatures) {
        Intrinsics.j(c7, "c");
        Intrinsics.j(platformSignatures, "platformSignatures");
        Collection collection = platformSignatures;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(l((CallableMemberDescriptor) it.next(), c7));
        }
        return arrayList;
    }

    public final KotlinType q(KotlinType type, LazyJavaResolverContext context) {
        Intrinsics.j(type, "type");
        Intrinsics.j(context, "context");
        KotlinType kotlinTypeK = k(this, new m0(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, kotlin.collections.f.k(), null, false, 12, null);
        return kotlinTypeK == null ? type : kotlinTypeK;
    }

    public final List r(TypeParameterDescriptor typeParameter, List bounds, LazyJavaResolverContext context) {
        Intrinsics.j(typeParameter, "typeParameter");
        Intrinsics.j(bounds, "bounds");
        Intrinsics.j(context, "context");
        List<KotlinType> list = bounds;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (KotlinType kotlinType : list) {
            if (!TypeUtilsKt.e(kotlinType, k0.f50606b)) {
                KotlinType kotlinTypeK = k(this, new m0(typeParameter, false, context, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null), kotlinType, kotlin.collections.f.k(), null, false, 12, null);
                if (kotlinTypeK != null) {
                    kotlinType = kotlinTypeK;
                }
            }
            arrayList.add(kotlinType);
        }
        return arrayList;
    }
}
