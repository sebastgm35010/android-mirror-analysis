package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 TypeSystemContext.kt\norg/jetbrains/kotlin/types/model/TypeSystemContextKt\n*L\n1#1,860:1\n1#2:861\n1#2:878\n1#2:933\n1#2:971\n132#3,16:862\n148#3,13:879\n46#3,8:903\n132#3,16:917\n148#3,13:934\n132#3,16:955\n148#3,13:972\n1628#4,3:892\n1557#4:895\n1628#4,3:896\n1557#4:899\n1628#4,3:900\n1734#4,3:911\n1734#4,3:914\n774#4:947\n865#4:948\n866#4:954\n1368#4:985\n1454#4,5:986\n1755#4,3:991\n1755#4,3:994\n582#5,5:949\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractTypeChecker\n*L\n355#1:878\n647#1:933\n717#1:971\n355#1:862,16\n355#1:879,13\n500#1:903,8\n647#1:917,16\n647#1:934,13\n717#1:955,16\n717#1:972,13\n398#1:892,3\n401#1:895\n401#1:896,3\n414#1:899\n414#1:900,3\n586#1:911,3\n597#1:914,3\n692#1:947\n692#1:948\n692#1:954\n726#1:985\n726#1:986,5\n308#1:991,3\n316#1:994,3\n693#1:949,5\n*E\n"})
public final class AbstractTypeChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractTypeChecker f52183a = new AbstractTypeChecker();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f52184b;

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f52186b;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeVariance.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f52185a = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f52186b = iArr2;
        }
    }

    private AbstractTypeChecker() {
    }

    private final List A(TypeCheckerState typeCheckerState, List list) {
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TypeArgumentListMarker typeArgumentListMarkerX = typeSystemContextJ.X((SimpleTypeMarker) obj);
            int iD0 = typeSystemContextJ.d0(typeArgumentListMarkerX);
            int i7 = 0;
            while (true) {
                if (i7 >= iD0) {
                    arrayList.add(obj);
                    break;
                }
                if (typeSystemContextJ.J(typeSystemContextJ.T(typeSystemContextJ.k(typeArgumentListMarkerX, i7))) != null) {
                    break;
                }
                i7++;
            }
        }
        return arrayList.isEmpty() ^ true ? arrayList : list;
    }

    private final Boolean c(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        if (!typeSystemContextJ.v0(simpleTypeMarker) && !typeSystemContextJ.v0(simpleTypeMarker2)) {
            return null;
        }
        if (f(typeSystemContextJ, simpleTypeMarker) && f(typeSystemContextJ, simpleTypeMarker2)) {
            return Boolean.TRUE;
        }
        if (typeSystemContextJ.v0(simpleTypeMarker)) {
            if (g(typeSystemContextJ, typeCheckerState, simpleTypeMarker, simpleTypeMarker2, false)) {
                return Boolean.TRUE;
            }
        } else if (typeSystemContextJ.v0(simpleTypeMarker2) && (e(typeSystemContextJ, simpleTypeMarker) || g(typeSystemContextJ, typeCheckerState, simpleTypeMarker2, simpleTypeMarker, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static final boolean d(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        if (!(simpleTypeMarker instanceof CapturedTypeMarker)) {
            return false;
        }
        TypeArgumentMarker typeArgumentMarkerM = typeSystemContext.M(typeSystemContext.h0((CapturedTypeMarker) simpleTypeMarker));
        return !typeSystemContext.o(typeArgumentMarkerM) && typeSystemContext.v0(typeSystemContext.q(typeSystemContext.T(typeArgumentMarkerM)));
    }

    private static final boolean e(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        TypeConstructorMarker typeConstructorMarkerE = typeSystemContext.e(simpleTypeMarker);
        if (typeConstructorMarkerE instanceof IntersectionTypeConstructorMarker) {
            Collection collectionR0 = typeSystemContext.r0(typeConstructorMarkerE);
            if (!(collectionR0 instanceof Collection) || !collectionR0.isEmpty()) {
                Iterator it = collectionR0.iterator();
                while (it.hasNext()) {
                    SimpleTypeMarker simpleTypeMarkerA = typeSystemContext.a((KotlinTypeMarker) it.next());
                    if (simpleTypeMarkerA != null && typeSystemContext.v0(simpleTypeMarkerA)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static final boolean f(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        return typeSystemContext.v0(simpleTypeMarker) || d(typeSystemContext, simpleTypeMarker);
    }

    private static final boolean g(TypeSystemContext typeSystemContext, TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2, boolean z6) {
        Collection<KotlinTypeMarker> collectionS0 = typeSystemContext.s0(simpleTypeMarker);
        if ((collectionS0 instanceof Collection) && collectionS0.isEmpty()) {
            return false;
        }
        for (KotlinTypeMarker kotlinTypeMarker : collectionS0) {
            if (Intrinsics.e(typeSystemContext.G(kotlinTypeMarker), typeSystemContext.e(simpleTypeMarker2)) || (z6 && v(f52183a, typeCheckerState, simpleTypeMarker2, kotlinTypeMarker, false, 8, null))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x013c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0148  */
    private final Boolean h(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        SimpleTypeMarker simpleTypeMarkerN;
        TypeParameterMarker typeParameterMarkerO;
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        boolean z6 = false;
        if (typeSystemContextJ.s(simpleTypeMarker) || typeSystemContextJ.s(simpleTypeMarker2)) {
            if (typeCheckerState.m()) {
                return Boolean.TRUE;
            }
            return (!typeSystemContextJ.r(simpleTypeMarker) || typeSystemContextJ.r(simpleTypeMarker2)) ? Boolean.valueOf(AbstractStrictEqualityTypeChecker.f52178a.b(typeSystemContextJ, typeSystemContextJ.f(simpleTypeMarker, false), typeSystemContextJ.f(simpleTypeMarker2, false))) : Boolean.FALSE;
        }
        if (typeSystemContextJ.z(simpleTypeMarker) && typeSystemContextJ.z(simpleTypeMarker2)) {
            return Boolean.valueOf(f52183a.r(typeSystemContextJ, simpleTypeMarker, simpleTypeMarker2) || typeCheckerState.n());
        }
        if (typeSystemContextJ.v(simpleTypeMarker) || typeSystemContextJ.v(simpleTypeMarker2)) {
            return Boolean.valueOf(typeCheckerState.n());
        }
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerE0 = typeSystemContextJ.E0(simpleTypeMarker2);
        if (definitelyNotNullTypeMarkerE0 == null || (simpleTypeMarkerN = typeSystemContextJ.n(definitelyNotNullTypeMarkerE0)) == null) {
            simpleTypeMarkerN = simpleTypeMarker2;
        }
        CapturedTypeMarker capturedTypeMarkerB = typeSystemContextJ.b(simpleTypeMarkerN);
        KotlinTypeMarker kotlinTypeMarkerN = capturedTypeMarkerB != null ? typeSystemContextJ.N(capturedTypeMarkerB) : null;
        if (capturedTypeMarkerB != null && kotlinTypeMarkerN != null) {
            if (typeSystemContextJ.r(simpleTypeMarker2)) {
                kotlinTypeMarkerN = typeSystemContextJ.m(kotlinTypeMarkerN, true);
            } else if (typeSystemContextJ.I(simpleTypeMarker2)) {
                kotlinTypeMarkerN = typeSystemContextJ.x0(kotlinTypeMarkerN);
            }
            KotlinTypeMarker kotlinTypeMarker = kotlinTypeMarkerN;
            int i7 = WhenMappings.f52186b[typeCheckerState.g(simpleTypeMarker, capturedTypeMarkerB).ordinal()];
            if (i7 == 1) {
                return Boolean.valueOf(v(f52183a, typeCheckerState, simpleTypeMarker, kotlinTypeMarker, false, 8, null));
            }
            if (i7 != 2) {
                if (i7 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (v(f52183a, typeCheckerState, simpleTypeMarker, kotlinTypeMarker, false, 8, null)) {
                return Boolean.TRUE;
            }
        }
        TypeConstructorMarker typeConstructorMarkerE = typeSystemContextJ.e(simpleTypeMarker2);
        if (typeSystemContextJ.P(typeConstructorMarkerE)) {
            typeSystemContextJ.r(simpleTypeMarker2);
            Collection collectionR0 = typeSystemContextJ.r0(typeConstructorMarkerE);
            if ((collectionR0 instanceof Collection) && collectionR0.isEmpty()) {
                z6 = true;
            } else {
                Iterator it = collectionR0.iterator();
                while (it.hasNext()) {
                    if (!v(f52183a, typeCheckerState, simpleTypeMarker, (KotlinTypeMarker) it.next(), false, 8, null)) {
                    }
                }
                z6 = true;
            }
            return Boolean.valueOf(z6);
        }
        TypeConstructorMarker typeConstructorMarkerE2 = typeSystemContextJ.e(simpleTypeMarker);
        if (simpleTypeMarker instanceof CapturedTypeMarker) {
            typeParameterMarkerO = f52183a.o(typeCheckerState.j(), simpleTypeMarker2, simpleTypeMarker);
            if (typeParameterMarkerO != null && typeSystemContextJ.W(typeParameterMarkerO, typeSystemContextJ.e(simpleTypeMarker2))) {
                return Boolean.TRUE;
            }
        } else if (typeSystemContextJ.P(typeConstructorMarkerE2)) {
            Collection collectionR1 = typeSystemContextJ.r0(typeConstructorMarkerE2);
            if ((collectionR1 instanceof Collection) && collectionR1.isEmpty()) {
                typeParameterMarkerO = f52183a.o(typeCheckerState.j(), simpleTypeMarker2, simpleTypeMarker);
                if (typeParameterMarkerO != null) {
                    return Boolean.TRUE;
                }
            } else {
                Iterator it2 = collectionR1.iterator();
                while (it2.hasNext()) {
                    if (!(((KotlinTypeMarker) it2.next()) instanceof CapturedTypeMarker)) {
                    }
                }
                typeParameterMarkerO = f52183a.o(typeCheckerState.j(), simpleTypeMarker2, simpleTypeMarker);
                if (typeParameterMarkerO != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    private final List i(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeCheckerState.SupertypesPolicy supertypesPolicyU0;
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        List listC = typeSystemContextJ.C(simpleTypeMarker, typeConstructorMarker);
        if (listC != null) {
            return listC;
        }
        if (!typeSystemContextJ.O(typeConstructorMarker) && typeSystemContextJ.y(simpleTypeMarker)) {
            return kotlin.collections.f.k();
        }
        if (typeSystemContextJ.F0(typeConstructorMarker)) {
            if (!typeSystemContextJ.H0(typeSystemContextJ.e(simpleTypeMarker), typeConstructorMarker)) {
                return kotlin.collections.f.k();
            }
            SimpleTypeMarker simpleTypeMarkerD0 = typeSystemContextJ.D0(simpleTypeMarker, CaptureStatus.FOR_SUBTYPING);
            if (simpleTypeMarkerD0 != null) {
                simpleTypeMarker = simpleTypeMarkerD0;
            }
            return kotlin.collections.e.e(simpleTypeMarker);
        }
        SmartList smartList = new SmartList();
        typeCheckerState.k();
        ArrayDeque arrayDequeH = typeCheckerState.h();
        Intrinsics.g(arrayDequeH);
        Set setI = typeCheckerState.i();
        Intrinsics.g(setI);
        arrayDequeH.push(simpleTypeMarker);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + simpleTypeMarker + ". Supertypes = " + CollectionsKt___CollectionsKt.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarker2 = (SimpleTypeMarker) arrayDequeH.pop();
            Intrinsics.g(simpleTypeMarker2);
            if (setI.add(simpleTypeMarker2)) {
                SimpleTypeMarker simpleTypeMarkerD1 = typeSystemContextJ.D0(simpleTypeMarker2, CaptureStatus.FOR_SUBTYPING);
                if (simpleTypeMarkerD1 == null) {
                    simpleTypeMarkerD1 = simpleTypeMarker2;
                }
                if (typeSystemContextJ.H0(typeSystemContextJ.e(simpleTypeMarkerD1), typeConstructorMarker)) {
                    smartList.add(simpleTypeMarkerD1);
                    supertypesPolicyU0 = TypeCheckerState.SupertypesPolicy.None.f52269a;
                } else {
                    supertypesPolicyU0 = typeSystemContextJ.i(simpleTypeMarkerD1) == 0 ? TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f52268a : typeCheckerState.j().u0(simpleTypeMarkerD1);
                }
                if (!(!Intrinsics.e(supertypesPolicyU0, TypeCheckerState.SupertypesPolicy.None.f52269a))) {
                    supertypesPolicyU0 = null;
                }
                if (supertypesPolicyU0 != null) {
                    TypeSystemContext typeSystemContextJ2 = typeCheckerState.j();
                    Iterator it = typeSystemContextJ2.r0(typeSystemContextJ2.e(simpleTypeMarker2)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(supertypesPolicyU0.a(typeCheckerState, (KotlinTypeMarker) it.next()));
                    }
                }
            }
        }
        typeCheckerState.e();
        return smartList;
    }

    private final List j(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        return A(typeCheckerState, i(typeCheckerState, simpleTypeMarker, typeConstructorMarker));
    }

    private final boolean k(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z6) {
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        KotlinTypeMarker kotlinTypeMarkerO = typeCheckerState.o(typeCheckerState.p(kotlinTypeMarker));
        KotlinTypeMarker kotlinTypeMarkerO2 = typeCheckerState.o(typeCheckerState.p(kotlinTypeMarker2));
        AbstractTypeChecker abstractTypeChecker = f52183a;
        Boolean boolH = abstractTypeChecker.h(typeCheckerState, typeSystemContextJ.Q(kotlinTypeMarkerO), typeSystemContextJ.q(kotlinTypeMarkerO2));
        if (boolH == null) {
            Boolean boolC = typeCheckerState.c(kotlinTypeMarkerO, kotlinTypeMarkerO2, z6);
            return boolC != null ? boolC.booleanValue() : abstractTypeChecker.w(typeCheckerState, typeSystemContextJ.Q(kotlinTypeMarkerO), typeSystemContextJ.q(kotlinTypeMarkerO2));
        }
        boolean zBooleanValue = boolH.booleanValue();
        typeCheckerState.c(kotlinTypeMarkerO, kotlinTypeMarkerO2, z6);
        return zBooleanValue;
    }

    private final TypeParameterMarker o(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        KotlinTypeMarker kotlinTypeMarkerT;
        int i7 = typeSystemContext.i(kotlinTypeMarker);
        int i8 = 0;
        while (true) {
            if (i8 >= i7) {
                return null;
            }
            TypeArgumentMarker typeArgumentMarkerI0 = typeSystemContext.i0(kotlinTypeMarker, i8);
            TypeArgumentMarker typeArgumentMarker = typeSystemContext.o(typeArgumentMarkerI0) ^ true ? typeArgumentMarkerI0 : null;
            if (typeArgumentMarker != null && (kotlinTypeMarkerT = typeSystemContext.T(typeArgumentMarker)) != null) {
                boolean z6 = typeSystemContext.Y(typeSystemContext.q0(typeSystemContext.Q(kotlinTypeMarkerT))) && typeSystemContext.Y(typeSystemContext.q0(typeSystemContext.Q(kotlinTypeMarker2)));
                if (Intrinsics.e(kotlinTypeMarkerT, kotlinTypeMarker2) || (z6 && Intrinsics.e(typeSystemContext.G(kotlinTypeMarkerT), typeSystemContext.G(kotlinTypeMarker2)))) {
                    return typeSystemContext.Z(typeSystemContext.G(kotlinTypeMarker), i8);
                }
                TypeParameterMarker typeParameterMarkerO = o(typeSystemContext, kotlinTypeMarkerT, kotlinTypeMarker2);
                if (typeParameterMarkerO != null) {
                    return typeParameterMarkerO;
                }
            }
            i8++;
        }
    }

    private final boolean p(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker) {
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        TypeConstructorMarker typeConstructorMarkerE = typeSystemContextJ.e(simpleTypeMarker);
        if (typeSystemContextJ.O(typeConstructorMarkerE)) {
            return typeSystemContextJ.D(typeConstructorMarkerE);
        }
        if (typeSystemContextJ.D(typeSystemContextJ.e(simpleTypeMarker))) {
            return true;
        }
        typeCheckerState.k();
        ArrayDeque arrayDequeH = typeCheckerState.h();
        Intrinsics.g(arrayDequeH);
        Set setI = typeCheckerState.i();
        Intrinsics.g(setI);
        arrayDequeH.push(simpleTypeMarker);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + simpleTypeMarker + ". Supertypes = " + CollectionsKt___CollectionsKt.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarker2 = (SimpleTypeMarker) arrayDequeH.pop();
            Intrinsics.g(simpleTypeMarker2);
            if (setI.add(simpleTypeMarker2)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy = typeSystemContextJ.y(simpleTypeMarker2) ? TypeCheckerState.SupertypesPolicy.None.f52269a : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f52268a;
                if (!(!Intrinsics.e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f52269a))) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextJ2 = typeCheckerState.j();
                    Iterator it = typeSystemContextJ2.r0(typeSystemContextJ2.e(simpleTypeMarker2)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerA = supertypesPolicy.a(typeCheckerState, (KotlinTypeMarker) it.next());
                        if (typeSystemContextJ.D(typeSystemContextJ.e(simpleTypeMarkerA))) {
                            typeCheckerState.e();
                            return true;
                        }
                        arrayDequeH.add(simpleTypeMarkerA);
                    }
                }
            }
        }
        typeCheckerState.e();
        return false;
    }

    private final boolean q(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker) {
        return (!typeSystemContext.H(typeSystemContext.G(kotlinTypeMarker)) || typeSystemContext.F(kotlinTypeMarker) || typeSystemContext.I(kotlinTypeMarker) || typeSystemContext.b0(kotlinTypeMarker) || typeSystemContext.j(kotlinTypeMarker)) ? false : true;
    }

    private final boolean r(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        SimpleTypeMarker simpleTypeMarkerN;
        SimpleTypeMarker simpleTypeMarkerN2;
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerE0 = typeSystemContext.E0(simpleTypeMarker);
        if (definitelyNotNullTypeMarkerE0 == null || (simpleTypeMarkerN = typeSystemContext.n(definitelyNotNullTypeMarkerE0)) == null) {
            simpleTypeMarkerN = simpleTypeMarker;
        }
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerE1 = typeSystemContext.E0(simpleTypeMarker2);
        if (definitelyNotNullTypeMarkerE1 == null || (simpleTypeMarkerN2 = typeSystemContext.n(definitelyNotNullTypeMarkerE1)) == null) {
            simpleTypeMarkerN2 = simpleTypeMarker2;
        }
        if (typeSystemContext.e(simpleTypeMarkerN) != typeSystemContext.e(simpleTypeMarkerN2)) {
            return false;
        }
        if (typeSystemContext.I(simpleTypeMarker) || !typeSystemContext.I(simpleTypeMarker2)) {
            return !typeSystemContext.r(simpleTypeMarker) || typeSystemContext.r(simpleTypeMarker2);
        }
        return false;
    }

    public static /* synthetic */ boolean v(AbstractTypeChecker abstractTypeChecker, TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z6, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            z6 = false;
        }
        return abstractTypeChecker.u(typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, z6);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    private final boolean w(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        Collection<SimpleTypeMarker> arrayList;
        SimpleTypeMarker simpleTypeMarkerA;
        KotlinTypeMarker kotlinTypeMarkerT;
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        if (f52184b) {
            if (!typeSystemContextJ.c(simpleTypeMarker) && !typeSystemContextJ.P(typeSystemContextJ.e(simpleTypeMarker))) {
                typeCheckerState.l(simpleTypeMarker);
            }
            if (!typeSystemContextJ.c(simpleTypeMarker2)) {
                typeCheckerState.l(simpleTypeMarker2);
            }
        }
        boolean z6 = false;
        if (!AbstractNullabilityChecker.f52177a.d(typeCheckerState, simpleTypeMarker, simpleTypeMarker2)) {
            return false;
        }
        AbstractTypeChecker abstractTypeChecker = f52183a;
        Boolean boolC = abstractTypeChecker.c(typeCheckerState, typeSystemContextJ.Q(simpleTypeMarker), typeSystemContextJ.q(simpleTypeMarker2));
        if (boolC != null) {
            boolean zBooleanValue = boolC.booleanValue();
            TypeCheckerState.d(typeCheckerState, simpleTypeMarker, simpleTypeMarker2, false, 4, null);
            return zBooleanValue;
        }
        TypeConstructorMarker typeConstructorMarkerE = typeSystemContextJ.e(simpleTypeMarker2);
        boolean z7 = true;
        if ((typeSystemContextJ.H0(typeSystemContextJ.e(simpleTypeMarker), typeConstructorMarkerE) && typeSystemContextJ.o0(typeConstructorMarkerE) == 0) || typeSystemContextJ.u(typeSystemContextJ.e(simpleTypeMarker2))) {
            return true;
        }
        List<SimpleTypeMarker> listN = abstractTypeChecker.n(typeCheckerState, simpleTypeMarker, typeConstructorMarkerE);
        int i7 = 10;
        if (listN.size() > 1) {
            TypeSystemContext typeSystemContextJ2 = typeCheckerState.j();
            TypeSystemInferenceExtensionContext typeSystemInferenceExtensionContext = typeSystemContextJ2 instanceof TypeSystemInferenceExtensionContext ? (TypeSystemInferenceExtensionContext) typeSystemContextJ2 : null;
            if (typeSystemInferenceExtensionContext == null || !typeSystemInferenceExtensionContext.t()) {
                List<SimpleTypeMarker> list = listN;
                arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                for (SimpleTypeMarker simpleTypeMarker3 : list) {
                    simpleTypeMarkerA = typeSystemContextJ.a(typeCheckerState.o(simpleTypeMarker3));
                    if (simpleTypeMarkerA == null) {
                        simpleTypeMarker3 = simpleTypeMarkerA;
                    }
                    arrayList.add(simpleTypeMarker3);
                }
            } else {
                arrayList = new LinkedHashSet();
                for (SimpleTypeMarker simpleTypeMarker4 : listN) {
                    SimpleTypeMarker simpleTypeMarkerA2 = typeSystemContextJ.a(typeCheckerState.o(simpleTypeMarker4));
                    if (simpleTypeMarkerA2 != null) {
                        simpleTypeMarker4 = simpleTypeMarkerA2;
                    }
                    arrayList.add(simpleTypeMarker4);
                }
            }
        } else {
            List<SimpleTypeMarker> list2 = listN;
            arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
            while (r4.hasNext()) {
                simpleTypeMarkerA = typeSystemContextJ.a(typeCheckerState.o(simpleTypeMarker3));
                if (simpleTypeMarkerA == null) {
                    simpleTypeMarker3 = simpleTypeMarkerA;
                }
                arrayList.add(simpleTypeMarker3);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return f52183a.p(typeCheckerState, simpleTypeMarker);
        }
        if (size == 1) {
            return f52183a.s(typeCheckerState, typeSystemContextJ.X((SimpleTypeMarker) CollectionsKt___CollectionsKt.f0(arrayList)), simpleTypeMarker2);
        }
        ArgumentList argumentList = new ArgumentList(typeSystemContextJ.o0(typeConstructorMarkerE));
        int iO0 = typeSystemContextJ.o0(typeConstructorMarkerE);
        int i8 = 0;
        boolean z8 = false;
        while (i8 < iO0) {
            z8 = (z8 || typeSystemContextJ.c0(typeSystemContextJ.Z(typeConstructorMarkerE, i8)) != TypeVariance.OUT) ? z7 : z6;
            if (!z8) {
                ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(arrayList, i7));
                for (SimpleTypeMarker simpleTypeMarker5 : arrayList) {
                    TypeArgumentMarker typeArgumentMarkerM0 = typeSystemContextJ.m0(simpleTypeMarker5, i8);
                    if (typeArgumentMarkerM0 != null) {
                        if (typeSystemContextJ.R(typeArgumentMarkerM0) != TypeVariance.INV) {
                            typeArgumentMarkerM0 = null;
                        }
                        if (typeArgumentMarkerM0 != null && (kotlinTypeMarkerT = typeSystemContextJ.T(typeArgumentMarkerM0)) != null) {
                            arrayList2.add(kotlinTypeMarkerT);
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + simpleTypeMarker5 + ", subType: " + simpleTypeMarker + ", superType: " + simpleTypeMarker2).toString());
                }
                argumentList.add(typeSystemContextJ.g0(typeSystemContextJ.K(arrayList2)));
            }
            i8++;
            z6 = false;
            z7 = true;
            i7 = 10;
        }
        if (z8 || !f52183a.s(typeCheckerState, argumentList, simpleTypeMarker2)) {
            return typeCheckerState.q(new a(arrayList, typeCheckerState, typeSystemContextJ, simpleTypeMarker2));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Collection supertypesWithSameConstructor, TypeCheckerState state, TypeSystemContext this_with, SimpleTypeMarker superType, TypeCheckerState.ForkPointContext runForkingPoint) {
        Intrinsics.j(supertypesWithSameConstructor, "$supertypesWithSameConstructor");
        Intrinsics.j(state, "$state");
        Intrinsics.j(this_with, "$this_with");
        Intrinsics.j(superType, "$superType");
        Intrinsics.j(runForkingPoint, "$this$runForkingPoint");
        Iterator it = supertypesWithSameConstructor.iterator();
        while (it.hasNext()) {
            runForkingPoint.a(new b(state, this_with, (SimpleTypeMarker) it.next(), superType));
        }
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(TypeCheckerState state, TypeSystemContext this_with, SimpleTypeMarker subTypeArguments, SimpleTypeMarker superType) {
        Intrinsics.j(state, "$state");
        Intrinsics.j(this_with, "$this_with");
        Intrinsics.j(subTypeArguments, "$subTypeArguments");
        Intrinsics.j(superType, "$superType");
        return f52183a.s(state, this_with.X(subTypeArguments), superType);
    }

    private final boolean z(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, TypeConstructorMarker typeConstructorMarker) {
        TypeParameterMarker typeParameterMarkerB0;
        SimpleTypeMarker simpleTypeMarkerA = typeSystemContext.a(kotlinTypeMarker);
        if (!(simpleTypeMarkerA instanceof CapturedTypeMarker)) {
            return false;
        }
        CapturedTypeMarker capturedTypeMarker = (CapturedTypeMarker) simpleTypeMarkerA;
        if (typeSystemContext.E(capturedTypeMarker) || !typeSystemContext.o(typeSystemContext.M(typeSystemContext.h0(capturedTypeMarker))) || typeSystemContext.L(capturedTypeMarker) != CaptureStatus.FOR_SUBTYPING) {
            return false;
        }
        TypeConstructorMarker typeConstructorMarkerG = typeSystemContext.G(kotlinTypeMarker2);
        TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker = typeConstructorMarkerG instanceof TypeVariableTypeConstructorMarker ? (TypeVariableTypeConstructorMarker) typeConstructorMarkerG : null;
        return (typeVariableTypeConstructorMarker == null || (typeParameterMarkerB0 = typeSystemContext.B0(typeVariableTypeConstructorMarker)) == null || !typeSystemContext.W(typeParameterMarkerB0, typeConstructorMarker)) ? false : true;
    }

    public final TypeVariance l(TypeVariance declared, TypeVariance useSite) {
        Intrinsics.j(declared, "declared");
        Intrinsics.j(useSite, "useSite");
        TypeVariance typeVariance = TypeVariance.INV;
        if (declared == typeVariance) {
            return useSite;
        }
        if (useSite == typeVariance || declared == useSite) {
            return declared;
        }
        return null;
    }

    public final boolean m(TypeCheckerState state, KotlinTypeMarker a7, KotlinTypeMarker b7) {
        Intrinsics.j(state, "state");
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        TypeSystemContext typeSystemContextJ = state.j();
        if (a7 == b7) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = f52183a;
        if (abstractTypeChecker.q(typeSystemContextJ, a7) && abstractTypeChecker.q(typeSystemContextJ, b7)) {
            KotlinTypeMarker kotlinTypeMarkerO = state.o(state.p(a7));
            KotlinTypeMarker kotlinTypeMarkerO2 = state.o(state.p(b7));
            SimpleTypeMarker simpleTypeMarkerQ = typeSystemContextJ.Q(kotlinTypeMarkerO);
            if (!typeSystemContextJ.H0(typeSystemContextJ.G(kotlinTypeMarkerO), typeSystemContextJ.G(kotlinTypeMarkerO2))) {
                return false;
            }
            if (typeSystemContextJ.i(simpleTypeMarkerQ) == 0) {
                return typeSystemContextJ.t0(kotlinTypeMarkerO) || typeSystemContextJ.t0(kotlinTypeMarkerO2) || typeSystemContextJ.r(simpleTypeMarkerQ) == typeSystemContextJ.r(typeSystemContextJ.Q(kotlinTypeMarkerO2));
            }
        }
        return v(abstractTypeChecker, state, a7, b7, false, 8, null) && v(abstractTypeChecker, state, b7, a7, false, 8, null);
    }

    public final List n(TypeCheckerState state, SimpleTypeMarker subType, TypeConstructorMarker superConstructor) {
        TypeCheckerState.SupertypesPolicy supertypesPolicy;
        Intrinsics.j(state, "state");
        Intrinsics.j(subType, "subType");
        Intrinsics.j(superConstructor, "superConstructor");
        TypeSystemContext typeSystemContextJ = state.j();
        if (typeSystemContextJ.y(subType)) {
            return f52183a.j(state, subType, superConstructor);
        }
        if (!typeSystemContextJ.O(superConstructor) && !typeSystemContextJ.w(superConstructor)) {
            return f52183a.i(state, subType, superConstructor);
        }
        SmartList<SimpleTypeMarker> smartList = new SmartList();
        state.k();
        ArrayDeque arrayDequeH = state.h();
        Intrinsics.g(arrayDequeH);
        Set setI = state.i();
        Intrinsics.g(setI);
        arrayDequeH.push(subType);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + CollectionsKt___CollectionsKt.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarker = (SimpleTypeMarker) arrayDequeH.pop();
            Intrinsics.g(simpleTypeMarker);
            if (setI.add(simpleTypeMarker)) {
                if (typeSystemContextJ.y(simpleTypeMarker)) {
                    smartList.add(simpleTypeMarker);
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.None.f52269a;
                } else {
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f52268a;
                }
                if (!(!Intrinsics.e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f52269a))) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy != null) {
                    TypeSystemContext typeSystemContextJ2 = state.j();
                    Iterator it = typeSystemContextJ2.r0(typeSystemContextJ2.e(simpleTypeMarker)).iterator();
                    while (it.hasNext()) {
                        arrayDequeH.add(supertypesPolicy.a(state, (KotlinTypeMarker) it.next()));
                    }
                }
            }
        }
        state.e();
        ArrayList arrayList = new ArrayList();
        for (SimpleTypeMarker simpleTypeMarker2 : smartList) {
            AbstractTypeChecker abstractTypeChecker = f52183a;
            Intrinsics.g(simpleTypeMarker2);
            kotlin.collections.k.A(arrayList, abstractTypeChecker.j(state, simpleTypeMarker2, superConstructor));
        }
        return arrayList;
    }

    public final boolean s(TypeCheckerState typeCheckerState, TypeArgumentListMarker capturedSubArguments, SimpleTypeMarker superType) {
        boolean zM;
        Intrinsics.j(typeCheckerState, "<this>");
        Intrinsics.j(capturedSubArguments, "capturedSubArguments");
        Intrinsics.j(superType, "superType");
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        TypeConstructorMarker typeConstructorMarkerE = typeSystemContextJ.e(superType);
        int iD0 = typeSystemContextJ.d0(capturedSubArguments);
        int iO0 = typeSystemContextJ.o0(typeConstructorMarkerE);
        if (iD0 != iO0 || iD0 != typeSystemContextJ.i(superType)) {
            return false;
        }
        for (int i7 = 0; i7 < iO0; i7++) {
            TypeArgumentMarker typeArgumentMarkerI0 = typeSystemContextJ.i0(superType, i7);
            if (!typeSystemContextJ.o(typeArgumentMarkerI0)) {
                KotlinTypeMarker kotlinTypeMarkerT = typeSystemContextJ.T(typeArgumentMarkerI0);
                TypeArgumentMarker typeArgumentMarkerK = typeSystemContextJ.k(capturedSubArguments, i7);
                typeSystemContextJ.R(typeArgumentMarkerK);
                TypeVariance typeVariance = TypeVariance.INV;
                KotlinTypeMarker kotlinTypeMarkerT2 = typeSystemContextJ.T(typeArgumentMarkerK);
                AbstractTypeChecker abstractTypeChecker = f52183a;
                TypeVariance typeVarianceL = abstractTypeChecker.l(typeSystemContextJ.c0(typeSystemContextJ.Z(typeConstructorMarkerE, i7)), typeSystemContextJ.R(typeArgumentMarkerI0));
                if (typeVarianceL == null) {
                    return typeCheckerState.m();
                }
                if (typeVarianceL != typeVariance || (!abstractTypeChecker.z(typeSystemContextJ, kotlinTypeMarkerT2, kotlinTypeMarkerT, typeConstructorMarkerE) && !abstractTypeChecker.z(typeSystemContextJ, kotlinTypeMarkerT, kotlinTypeMarkerT2, typeConstructorMarkerE))) {
                    if (typeCheckerState.f52263g > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + kotlinTypeMarkerT2).toString());
                    }
                    typeCheckerState.f52263g++;
                    int i8 = WhenMappings.f52185a[typeVarianceL.ordinal()];
                    if (i8 == 1) {
                        zM = abstractTypeChecker.m(typeCheckerState, kotlinTypeMarkerT2, kotlinTypeMarkerT);
                    } else if (i8 == 2) {
                        zM = v(abstractTypeChecker, typeCheckerState, kotlinTypeMarkerT2, kotlinTypeMarkerT, false, 8, null);
                    } else {
                        if (i8 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM = v(abstractTypeChecker, typeCheckerState, kotlinTypeMarkerT, kotlinTypeMarkerT2, false, 8, null);
                    }
                    typeCheckerState.f52263g--;
                    if (!zM) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean t(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType) {
        Intrinsics.j(state, "state");
        Intrinsics.j(subType, "subType");
        Intrinsics.j(superType, "superType");
        return v(this, state, subType, superType, false, 8, null);
    }

    public final boolean u(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType, boolean z6) {
        Intrinsics.j(state, "state");
        Intrinsics.j(subType, "subType");
        Intrinsics.j(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.f(subType, superType)) {
            return k(state, subType, superType, z6);
        }
        return false;
    }
}
