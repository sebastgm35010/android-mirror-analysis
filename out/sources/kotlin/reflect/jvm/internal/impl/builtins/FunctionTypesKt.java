package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKindExtractor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nfunctionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 functionTypes.kt\norg/jetbrains/kotlin/builtins/FunctionTypesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n1#2:302\n1557#3:303\n1628#3,3:304\n230#3,2:307\n1557#3:309\n1628#3,3:310\n1557#3:313\n1628#3,3:314\n1598#3,4:317\n*S KotlinDebug\n*F\n+ 1 functionTypes.kt\norg/jetbrains/kotlin/builtins/FunctionTypesKt\n*L\n160#1:303\n160#1:304,3\n195#1:307,2\n200#1:309\n200#1:310,3\n222#1:313\n222#1:314,3\n225#1:317,4\n*E\n"})
public final class FunctionTypesKt {
    public static final int a(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        AnnotationDescriptor annotationDescriptorA = kotlinType.getAnnotations().a(StandardNames.FqNames.D);
        if (annotationDescriptorA == null) {
            return 0;
        }
        ConstantValue constantValue = (ConstantValue) t.j(annotationDescriptorA.a(), StandardNames.f49536q);
        Intrinsics.h(constantValue, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((IntValue) constantValue).b()).intValue();
    }

    public static final SimpleType b(KotlinBuiltIns builtIns, Annotations annotations, KotlinType kotlinType, List contextReceiverTypes, List parameterTypes, List list, KotlinType returnType, boolean z6) {
        Intrinsics.j(builtIns, "builtIns");
        Intrinsics.j(annotations, "annotations");
        Intrinsics.j(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.j(parameterTypes, "parameterTypes");
        Intrinsics.j(returnType, "returnType");
        List listG = g(kotlinType, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        ClassDescriptor classDescriptorF = f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (kotlinType == null ? 0 : 1), z6);
        if (kotlinType != null) {
            annotations = u(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = t(annotations, builtIns, contextReceiverTypes.size());
        }
        return KotlinTypeFactory.h(TypeAttributesKt.b(annotations), classDescriptorF, listG);
    }

    public static final Name d(KotlinType kotlinType) {
        String str;
        Intrinsics.j(kotlinType, "<this>");
        AnnotationDescriptor annotationDescriptorA = kotlinType.getAnnotations().a(StandardNames.FqNames.E);
        if (annotationDescriptorA == null) {
            return null;
        }
        Object objF0 = CollectionsKt___CollectionsKt.F0(annotationDescriptorA.a().values());
        StringValue stringValue = objF0 instanceof StringValue ? (StringValue) objF0 : null;
        if (stringValue != null && (str = (String) stringValue.b()) != null) {
            if (!Name.o(str)) {
                str = null;
            }
            if (str != null) {
                return Name.m(str);
            }
        }
        return null;
    }

    public static final List e(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        p(kotlinType);
        int iA = a(kotlinType);
        if (iA == 0) {
            return f.k();
        }
        List listSubList = kotlinType.F0().subList(0, iA);
        ArrayList arrayList = new ArrayList(g.v(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        return arrayList;
    }

    public static final ClassDescriptor f(KotlinBuiltIns builtIns, int i7, boolean z6) {
        Intrinsics.j(builtIns, "builtIns");
        ClassDescriptor classDescriptorX = z6 ? builtIns.X(i7) : builtIns.C(i7);
        Intrinsics.g(classDescriptorX);
        return classDescriptorX;
    }

    public static final List g(KotlinType kotlinType, List contextReceiverTypes, List parameterTypes, List list, KotlinType returnType, KotlinBuiltIns builtIns) {
        Name name;
        Intrinsics.j(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.j(parameterTypes, "parameterTypes");
        Intrinsics.j(returnType, "returnType");
        Intrinsics.j(builtIns, "builtIns");
        int i7 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (kotlinType != null ? 1 : 0) + 1);
        List list2 = contextReceiverTypes;
        ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(TypeUtilsKt.d((KotlinType) it.next()));
        }
        arrayList.addAll(arrayList2);
        CollectionsKt.a(arrayList, kotlinType != null ? TypeUtilsKt.d(kotlinType) : null);
        for (Object obj : parameterTypes) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            KotlinType kotlinTypeC = (KotlinType) obj;
            if (list == null || (name = (Name) list.get(i7)) == null || name.n()) {
                name = null;
            }
            if (name != null) {
                FqName fqName = StandardNames.FqNames.E;
                Name name2 = StandardNames.f49532m;
                String strF = name.f();
                Intrinsics.i(strF, "asString(...)");
                kotlinTypeC = TypeUtilsKt.C(kotlinTypeC, Annotations.f49796c0.a(CollectionsKt___CollectionsKt.z0(kotlinTypeC.getAnnotations(), new BuiltInAnnotationDescriptor(builtIns, fqName, s.f(TuplesKt.a(name2, new StringValue(strF))), false, 8, null))));
            }
            arrayList.add(TypeUtilsKt.d(kotlinTypeC));
            i7 = i8;
        }
        arrayList.add(TypeUtilsKt.d(returnType));
        return arrayList;
    }

    public static final FunctionTypeKind h(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.j(declarationDescriptor, "<this>");
        if ((declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.B0(declarationDescriptor)) {
            return i(DescriptorUtilsKt.p(declarationDescriptor));
        }
        return null;
    }

    private static final FunctionTypeKind i(FqNameUnsafe fqNameUnsafe) {
        if (!fqNameUnsafe.f() || fqNameUnsafe.e()) {
            return null;
        }
        FunctionTypeKindExtractor functionTypeKindExtractorA = FunctionTypeKindExtractor.f49633c.a();
        FqName fqNameE = fqNameUnsafe.l().e();
        Intrinsics.i(fqNameE, "parent(...)");
        String strF = fqNameUnsafe.i().f();
        Intrinsics.i(strF, "asString(...)");
        return functionTypeKindExtractorA.b(fqNameE, strF);
    }

    public static final FunctionTypeKind j(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        if (classifierDescriptorC != null) {
            return h(classifierDescriptorC);
        }
        return null;
    }

    public static final KotlinType k(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        p(kotlinType);
        if (!s(kotlinType)) {
            return null;
        }
        return ((TypeProjection) kotlinType.F0().get(a(kotlinType))).getType();
    }

    public static final KotlinType l(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        p(kotlinType);
        KotlinType type = ((TypeProjection) CollectionsKt___CollectionsKt.r0(kotlinType.F0())).getType();
        Intrinsics.i(type, "getType(...)");
        return type;
    }

    public static final List m(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        p(kotlinType);
        List listF0 = kotlinType.F0();
        return listF0.subList(a(kotlinType) + (n(kotlinType) ? 1 : 0), listF0.size() - 1);
    }

    public static final boolean n(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return p(kotlinType) && s(kotlinType);
    }

    public static final boolean o(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.j(declarationDescriptor, "<this>");
        FunctionTypeKind functionTypeKindH = h(declarationDescriptor);
        return Intrinsics.e(functionTypeKindH, FunctionTypeKind.Function.f49629e) || Intrinsics.e(functionTypeKindH, FunctionTypeKind.SuspendFunction.f49632e);
    }

    public static final boolean p(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        return classifierDescriptorC != null && o(classifierDescriptorC);
    }

    public static final boolean q(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return Intrinsics.e(j(kotlinType), FunctionTypeKind.Function.f49629e);
    }

    public static final boolean r(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return Intrinsics.e(j(kotlinType), FunctionTypeKind.SuspendFunction.f49632e);
    }

    private static final boolean s(KotlinType kotlinType) {
        return kotlinType.getAnnotations().a(StandardNames.FqNames.C) != null;
    }

    public static final Annotations t(Annotations annotations, KotlinBuiltIns builtIns, int i7) {
        Intrinsics.j(annotations, "<this>");
        Intrinsics.j(builtIns, "builtIns");
        FqName fqName = StandardNames.FqNames.D;
        return annotations.j(fqName) ? annotations : Annotations.f49796c0.a(CollectionsKt___CollectionsKt.z0(annotations, new BuiltInAnnotationDescriptor(builtIns, fqName, s.f(TuplesKt.a(StandardNames.f49536q, new IntValue(i7))), false, 8, null)));
    }

    public static final Annotations u(Annotations annotations, KotlinBuiltIns builtIns) {
        Intrinsics.j(annotations, "<this>");
        Intrinsics.j(builtIns, "builtIns");
        FqName fqName = StandardNames.FqNames.C;
        return annotations.j(fqName) ? annotations : Annotations.f49796c0.a(CollectionsKt___CollectionsKt.z0(annotations, new BuiltInAnnotationDescriptor(builtIns, fqName, t.i(), false, 8, null)));
    }
}
