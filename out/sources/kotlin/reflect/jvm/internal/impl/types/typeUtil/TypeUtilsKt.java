package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.AbstractStubType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nTypeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,406:1\n261#1,14:433\n276#1:451\n265#1,12:452\n261#1,14:464\n276#1:482\n265#1,12:483\n272#1,3:501\n276#1:508\n272#1,3:509\n276#1:516\n272#1,3:517\n276#1:524\n397#1:550\n397#1:551\n397#1:552\n1755#2,3:407\n1557#2:410\n1628#2,3:411\n1863#2,2:414\n1611#2,9:417\n1863#2:426\n1864#2:428\n1620#2:429\n774#2:430\n865#2,2:431\n1557#2:447\n1628#2,3:448\n1557#2:478\n1628#2,3:479\n1755#2,3:495\n1755#2,3:498\n1557#2:504\n1628#2,3:505\n1557#2:512\n1628#2,3:513\n1557#2:520\n1628#2,3:521\n1557#2:525\n1628#2,3:526\n1557#2:529\n1628#2,3:530\n1755#2,3:533\n295#2,2:536\n1557#2:538\n1628#2,3:539\n1557#2:542\n1628#2,3:543\n1557#2:546\n1628#2,3:547\n1#3:416\n1#3:427\n*S KotlinDebug\n*F\n+ 1 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n*L\n200#1:433,14\n200#1:451\n200#1:452,12\n201#1:464,14\n201#1:482\n201#1:483,12\n264#1:501,3\n264#1:508\n265#1:509,3\n265#1:516\n267#1:517,3\n267#1:524\n389#1:550\n392#1:551\n395#1:552\n90#1:407,3\n141#1:410\n141#1:411,3\n157#1:414,2\n183#1:417,9\n183#1:426\n183#1:428\n183#1:429\n189#1:430\n189#1:431,2\n200#1:447\n200#1:448,3\n201#1:478\n201#1:479,3\n239#1:495,3\n251#1:498,3\n264#1:504\n264#1:505,3\n265#1:512\n265#1:513,3\n267#1:520\n267#1:521,3\n274#1:525\n274#1:526,3\n281#1:529\n281#1:530,3\n307#1:533,3\n314#1:536,2\n324#1:538\n324#1:539,3\n343#1:542\n343#1:543,3\n351#1:546\n351#1:547,3\n183#1:427\n*E\n"})
public final class TypeUtilsKt {
    public static final KotlinType A(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        KotlinType kotlinTypeN = TypeUtils.n(kotlinType);
        Intrinsics.i(kotlinTypeN, "makeNotNullable(...)");
        return kotlinTypeN;
    }

    public static final KotlinType B(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        KotlinType kotlinTypeO = TypeUtils.o(kotlinType);
        Intrinsics.i(kotlinTypeO, "makeNullable(...)");
        return kotlinTypeO;
    }

    public static final KotlinType C(KotlinType kotlinType, Annotations newAnnotations) {
        Intrinsics.j(kotlinType, "<this>");
        Intrinsics.j(newAnnotations, "newAnnotations");
        return (kotlinType.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? kotlinType : kotlinType.K0().N0(TypeAttributesKt.a(kotlinType.G0(), newAnnotations));
    }

    public static final KotlinType D(KotlinType kotlinType) {
        UnwrappedType unwrappedTypeF;
        Intrinsics.j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeK0 = kotlinType.K0();
        if (unwrappedTypeK0 instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeK0;
            SimpleType simpleTypeP0 = flexibleType.P0();
            if (!simpleTypeP0.H0().getParameters().isEmpty() && simpleTypeP0.H0().c() != null) {
                List parameters = simpleTypeP0.H0().getParameters();
                Intrinsics.i(parameters, "getParameters(...)");
                List list = parameters;
                ArrayList arrayList = new ArrayList(g.v(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new StarProjectionImpl((TypeParameterDescriptor) it.next()));
                }
                simpleTypeP0 = TypeSubstitutionKt.f(simpleTypeP0, arrayList, null, 2, null);
            }
            SimpleType simpleTypeQ0 = flexibleType.Q0();
            if (!simpleTypeQ0.H0().getParameters().isEmpty() && simpleTypeQ0.H0().c() != null) {
                List parameters2 = simpleTypeQ0.H0().getParameters();
                Intrinsics.i(parameters2, "getParameters(...)");
                List list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new StarProjectionImpl((TypeParameterDescriptor) it2.next()));
                }
                simpleTypeQ0 = TypeSubstitutionKt.f(simpleTypeQ0, arrayList2, null, 2, null);
            }
            unwrappedTypeF = KotlinTypeFactory.e(simpleTypeP0, simpleTypeQ0);
        } else {
            if (!(unwrappedTypeK0 instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleType simpleType = (SimpleType) unwrappedTypeK0;
            boolean zIsEmpty = simpleType.H0().getParameters().isEmpty();
            unwrappedTypeF = simpleType;
            if (!zIsEmpty) {
                ClassifierDescriptor classifierDescriptorC = simpleType.H0().c();
                unwrappedTypeF = simpleType;
                if (classifierDescriptorC != null) {
                    List parameters3 = simpleType.H0().getParameters();
                    Intrinsics.i(parameters3, "getParameters(...)");
                    List list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(g.v(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new StarProjectionImpl((TypeParameterDescriptor) it3.next()));
                    }
                    unwrappedTypeF = TypeSubstitutionKt.f(simpleType, arrayList3, null, 2, null);
                }
            }
        }
        return TypeWithEnhancementKt.b(unwrappedTypeF, unwrappedTypeK0);
    }

    public static final boolean E(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return e(kotlinType, c.f52404b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(UnwrappedType it) {
        Intrinsics.j(it, "it");
        ClassifierDescriptor classifierDescriptorC = it.H0().c();
        if (classifierDescriptorC != null) {
            return (classifierDescriptorC instanceof TypeAliasDescriptor) || (classifierDescriptorC instanceof TypeParameterDescriptor);
        }
        return false;
    }

    public static final TypeProjection d(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return new TypeProjectionImpl(kotlinType);
    }

    public static final boolean e(KotlinType kotlinType, Function1 predicate) {
        Intrinsics.j(kotlinType, "<this>");
        Intrinsics.j(predicate, "predicate");
        return TypeUtils.c(kotlinType, predicate);
    }

    private static final boolean f(KotlinType kotlinType, TypeConstructor typeConstructor, Set set) {
        if (Intrinsics.e(kotlinType.H0(), typeConstructor)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorC instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorC : null;
        List listQ = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.q() : null;
        Iterable<IndexedValue> iterableY0 = CollectionsKt___CollectionsKt.Y0(kotlinType.F0());
        if (!(iterableY0 instanceof Collection) || !((Collection) iterableY0).isEmpty()) {
            for (IndexedValue indexedValue : iterableY0) {
                int index = indexedValue.getIndex();
                TypeProjection typeProjection = (TypeProjection) indexedValue.getValue();
                TypeParameterDescriptor typeParameterDescriptor = listQ != null ? (TypeParameterDescriptor) CollectionsKt___CollectionsKt.j0(listQ, index) : null;
                if (typeParameterDescriptor == null || set == null || !set.contains(typeParameterDescriptor)) {
                    if (typeProjection.b()) {
                        continue;
                    } else {
                        KotlinType type = typeProjection.getType();
                        Intrinsics.i(type, "getType(...)");
                        if (f(type, typeConstructor, set)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean g(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return e(kotlinType, b.f52403b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(UnwrappedType it) {
        Intrinsics.j(it, "it");
        ClassifierDescriptor classifierDescriptorC = it.H0().c();
        if (classifierDescriptorC != null) {
            return x(classifierDescriptorC);
        }
        return false;
    }

    public static final boolean i(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return TypeUtils.c(kotlinType, a.f52402b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean j(UnwrappedType unwrappedType) {
        return Boolean.valueOf(TypeUtils.m(unwrappedType));
    }

    public static final TypeProjection k(KotlinType type, Variance projectionKind, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.j(type, "type");
        Intrinsics.j(projectionKind, "projectionKind");
        if ((typeParameterDescriptor != null ? typeParameterDescriptor.h() : null) == projectionKind) {
            projectionKind = Variance.INVARIANT;
        }
        return new TypeProjectionImpl(projectionKind, type);
    }

    public static final Set l(KotlinType kotlinType, Set set) {
        Intrinsics.j(kotlinType, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m(kotlinType, kotlinType, linkedHashSet, set);
        return linkedHashSet;
    }

    private static final void m(KotlinType kotlinType, KotlinType kotlinType2, Set set, Set set2) {
        ClassifierDescriptor classifierDescriptorC = kotlinType.H0().c();
        if (classifierDescriptorC instanceof TypeParameterDescriptor) {
            if (!Intrinsics.e(kotlinType.H0(), kotlinType2.H0())) {
                set.add(classifierDescriptorC);
                return;
            }
            for (KotlinType kotlinType3 : ((TypeParameterDescriptor) classifierDescriptorC).getUpperBounds()) {
                Intrinsics.g(kotlinType3);
                m(kotlinType3, kotlinType2, set, set2);
            }
            return;
        }
        ClassifierDescriptor classifierDescriptorC2 = kotlinType.H0().c();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorC2 instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorC2 : null;
        List listQ = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.q() : null;
        int i7 = 0;
        for (TypeProjection typeProjection : kotlinType.F0()) {
            int i8 = i7 + 1;
            TypeParameterDescriptor typeParameterDescriptor = listQ != null ? (TypeParameterDescriptor) CollectionsKt___CollectionsKt.j0(listQ, i7) : null;
            if ((typeParameterDescriptor == null || set2 == null || !set2.contains(typeParameterDescriptor)) && !typeProjection.b() && !CollectionsKt___CollectionsKt.Y(set, typeProjection.getType().H0().c()) && !Intrinsics.e(typeProjection.getType().H0(), kotlinType2.H0())) {
                KotlinType type = typeProjection.getType();
                Intrinsics.i(type, "getType(...)");
                m(type, kotlinType2, set, set2);
            }
            i7 = i8;
        }
    }

    public static final KotlinBuiltIns n(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        KotlinBuiltIns kotlinBuiltInsM = kotlinType.H0().m();
        Intrinsics.i(kotlinBuiltInsM, "getBuiltIns(...)");
        return kotlinBuiltInsM;
    }

    public static final KotlinType o(TypeParameterDescriptor typeParameterDescriptor) {
        Object obj;
        Intrinsics.j(typeParameterDescriptor, "<this>");
        List upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.i(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.i(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ClassifierDescriptor classifierDescriptorC = ((KotlinType) next).H0().c();
            ClassDescriptor classDescriptor = classifierDescriptorC instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorC : null;
            if (classDescriptor != null && classDescriptor.getKind() != ClassKind.INTERFACE && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        KotlinType kotlinType = (KotlinType) obj;
        if (kotlinType != null) {
            return kotlinType;
        }
        List upperBounds3 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.i(upperBounds3, "getUpperBounds(...)");
        Object objG0 = CollectionsKt___CollectionsKt.g0(upperBounds3);
        Intrinsics.i(objG0, "first(...)");
        return (KotlinType) objG0;
    }

    public static final boolean p(TypeParameterDescriptor typeParameter) {
        Intrinsics.j(typeParameter, "typeParameter");
        return r(typeParameter, null, null, 6, null);
    }

    public static final boolean q(TypeParameterDescriptor typeParameter, TypeConstructor typeConstructor, Set set) {
        Intrinsics.j(typeParameter, "typeParameter");
        List upperBounds = typeParameter.getUpperBounds();
        Intrinsics.i(upperBounds, "getUpperBounds(...)");
        List<KotlinType> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (KotlinType kotlinType : list) {
            Intrinsics.g(kotlinType);
            if (f(kotlinType, typeParameter.p().H0(), set) && (typeConstructor == null || Intrinsics.e(kotlinType.H0(), typeConstructor))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean r(TypeParameterDescriptor typeParameterDescriptor, TypeConstructor typeConstructor, Set set, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            typeConstructor = null;
        }
        if ((i7 & 4) != 0) {
            set = null;
        }
        return q(typeParameterDescriptor, typeConstructor, set);
    }

    public static final boolean s(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return KotlinBuiltIns.f0(kotlinType);
    }

    public static final boolean t(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return KotlinBuiltIns.n0(kotlinType);
    }

    public static final boolean u(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return (kotlinType instanceof AbstractStubType) || ((kotlinType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) kotlinType).T0() instanceof AbstractStubType));
    }

    public static final boolean v(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return (kotlinType instanceof StubTypeForBuilderInference) || ((kotlinType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) kotlinType).T0() instanceof StubTypeForBuilderInference));
    }

    public static final boolean w(KotlinType kotlinType, KotlinType superType) {
        Intrinsics.j(kotlinType, "<this>");
        Intrinsics.j(superType, "superType");
        return KotlinTypeChecker.f52308a.d(kotlinType, superType);
    }

    public static final boolean x(ClassifierDescriptor classifierDescriptor) {
        Intrinsics.j(classifierDescriptor, "<this>");
        return (classifierDescriptor instanceof TypeParameterDescriptor) && (((TypeParameterDescriptor) classifierDescriptor).b() instanceof TypeAliasDescriptor);
    }

    public static final boolean y(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return TypeUtils.m(kotlinType);
    }

    public static final boolean z(KotlinType type) {
        Intrinsics.j(type, "type");
        return (type instanceof ErrorType) && ((ErrorType) type).R0().k();
    }
}
