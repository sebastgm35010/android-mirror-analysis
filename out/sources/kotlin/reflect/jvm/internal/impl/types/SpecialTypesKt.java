package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSpecialTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialTypes.kt\norg/jetbrains/kotlin/types/SpecialTypesKt\n+ 2 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n102#2,2:217\n104#2,6:222\n112#2,7:229\n1557#3:219\n1628#3,2:220\n1630#3:228\n*S KotlinDebug\n*F\n+ 1 SpecialTypes.kt\norg/jetbrains/kotlin/types/SpecialTypesKt\n*L\n214#1:217,2\n214#1:222,6\n214#1:229,7\n214#1:219\n214#1:220,2\n214#1:228\n*E\n"})
public final class SpecialTypesKt {
    public static final AbbreviatedType a(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeK0 = kotlinType.K0();
        if (unwrappedTypeK0 instanceof AbbreviatedType) {
            return (AbbreviatedType) unwrappedTypeK0;
        }
        return null;
    }

    public static final SimpleType b(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        AbbreviatedType abbreviatedTypeA = a(kotlinType);
        if (abbreviatedTypeA != null) {
            return abbreviatedTypeA.T0();
        }
        return null;
    }

    public static final boolean c(KotlinType kotlinType) {
        Intrinsics.j(kotlinType, "<this>");
        return kotlinType.K0() instanceof DefinitelyNotNullType;
    }

    private static final IntersectionTypeConstructor d(IntersectionTypeConstructor intersectionTypeConstructor) {
        KotlinType kotlinType;
        Collection collectionE = intersectionTypeConstructor.e();
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(collectionE, 10));
        Iterator it = collectionE.iterator();
        boolean z6 = false;
        while (true) {
            kotlinType = null;
            if (!it.hasNext()) {
                break;
            }
            KotlinType kotlinTypeF = (KotlinType) it.next();
            if (TypeUtils.l(kotlinTypeF)) {
                kotlinTypeF = f(kotlinTypeF.K0(), false, 1, null);
                z6 = true;
            }
            arrayList.add(kotlinTypeF);
        }
        if (!z6) {
            return null;
        }
        KotlinType kotlinTypeL = intersectionTypeConstructor.l();
        if (kotlinTypeL != null) {
            if (TypeUtils.l(kotlinTypeL)) {
                kotlinTypeL = f(kotlinTypeL.K0(), false, 1, null);
            }
            kotlinType = kotlinTypeL;
        }
        return new IntersectionTypeConstructor(arrayList).s(kotlinType);
    }

    public static final UnwrappedType e(UnwrappedType unwrappedType, boolean z6) {
        Intrinsics.j(unwrappedType, "<this>");
        DefinitelyNotNullType definitelyNotNullTypeC = DefinitelyNotNullType.Companion.c(DefinitelyNotNullType.f52202h0, unwrappedType, z6, false, 4, null);
        if (definitelyNotNullTypeC != null) {
            return definitelyNotNullTypeC;
        }
        SimpleType simpleTypeG = g(unwrappedType);
        return simpleTypeG != null ? simpleTypeG : unwrappedType.L0(false);
    }

    public static /* synthetic */ UnwrappedType f(UnwrappedType unwrappedType, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        return e(unwrappedType, z6);
    }

    private static final SimpleType g(KotlinType kotlinType) {
        IntersectionTypeConstructor intersectionTypeConstructorD;
        TypeConstructor typeConstructorH0 = kotlinType.H0();
        IntersectionTypeConstructor intersectionTypeConstructor = typeConstructorH0 instanceof IntersectionTypeConstructor ? (IntersectionTypeConstructor) typeConstructorH0 : null;
        if (intersectionTypeConstructor == null || (intersectionTypeConstructorD = d(intersectionTypeConstructor)) == null) {
            return null;
        }
        return intersectionTypeConstructorD.j();
    }

    public static final SimpleType h(SimpleType simpleType, boolean z6) {
        Intrinsics.j(simpleType, "<this>");
        DefinitelyNotNullType definitelyNotNullTypeC = DefinitelyNotNullType.Companion.c(DefinitelyNotNullType.f52202h0, simpleType, z6, false, 4, null);
        if (definitelyNotNullTypeC != null) {
            return definitelyNotNullTypeC;
        }
        SimpleType simpleTypeG = g(simpleType);
        return simpleTypeG == null ? simpleType.L0(false) : simpleTypeG;
    }

    public static /* synthetic */ SimpleType i(SimpleType simpleType, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        return h(simpleType, z6);
    }

    public static final SimpleType j(SimpleType simpleType, SimpleType abbreviatedType) {
        Intrinsics.j(simpleType, "<this>");
        Intrinsics.j(abbreviatedType, "abbreviatedType");
        return KotlinTypeKt.a(simpleType) ? simpleType : new AbbreviatedType(simpleType, abbreviatedType);
    }

    public static final NewCapturedType k(NewCapturedType newCapturedType) {
        Intrinsics.j(newCapturedType, "<this>");
        return new NewCapturedType(newCapturedType.Q0(), newCapturedType.H0(), newCapturedType.S0(), newCapturedType.G0(), newCapturedType.I0(), true);
    }
}
