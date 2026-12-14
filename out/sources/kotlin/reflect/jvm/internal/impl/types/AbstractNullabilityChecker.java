package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractNullabilityChecker\n+ 2 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n132#2,16:861\n148#2,13:878\n132#2,16:891\n148#2,13:908\n1#3:877\n1#3:907\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractNullabilityChecker\n*L\n804#1:861,16\n804#1:878,13\n818#1:891,16\n818#1:908,13\n804#1:877\n818#1:907\n*E\n"})
public final class AbstractNullabilityChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractNullabilityChecker f52177a = new AbstractNullabilityChecker();

    private AbstractNullabilityChecker() {
    }

    private final boolean c(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        if (typeSystemContextJ.A0(simpleTypeMarker)) {
            return true;
        }
        if (typeSystemContextJ.r(simpleTypeMarker)) {
            return false;
        }
        if (typeCheckerState.n() && typeSystemContextJ.v(simpleTypeMarker)) {
            return true;
        }
        return typeSystemContextJ.H0(typeSystemContextJ.e(simpleTypeMarker), typeConstructorMarker);
    }

    private final boolean e(TypeCheckerState typeCheckerState, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        if (AbstractTypeChecker.f52184b) {
            if (!typeSystemContextJ.c(simpleTypeMarker) && !typeSystemContextJ.P(typeSystemContextJ.e(simpleTypeMarker))) {
                typeCheckerState.l(simpleTypeMarker);
            }
            if (!typeSystemContextJ.c(simpleTypeMarker2)) {
                typeCheckerState.l(simpleTypeMarker2);
            }
        }
        if (typeSystemContextJ.r(simpleTypeMarker2) || typeSystemContextJ.I(simpleTypeMarker) || typeSystemContextJ.b0(simpleTypeMarker)) {
            return true;
        }
        if ((simpleTypeMarker instanceof CapturedTypeMarker) && typeSystemContextJ.V((CapturedTypeMarker) simpleTypeMarker)) {
            return true;
        }
        AbstractNullabilityChecker abstractNullabilityChecker = f52177a;
        if (abstractNullabilityChecker.a(typeCheckerState, simpleTypeMarker, TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f52268a)) {
            return true;
        }
        if (typeSystemContextJ.I(simpleTypeMarker2) || abstractNullabilityChecker.a(typeCheckerState, simpleTypeMarker2, TypeCheckerState.SupertypesPolicy.UpperIfFlexible.f52270a) || typeSystemContextJ.y(simpleTypeMarker)) {
            return false;
        }
        return abstractNullabilityChecker.b(typeCheckerState, simpleTypeMarker, typeSystemContextJ.e(simpleTypeMarker2));
    }

    public final boolean a(TypeCheckerState typeCheckerState, SimpleTypeMarker type, TypeCheckerState.SupertypesPolicy supertypesPolicy) {
        Intrinsics.j(typeCheckerState, "<this>");
        Intrinsics.j(type, "type");
        Intrinsics.j(supertypesPolicy, "supertypesPolicy");
        TypeSystemContext typeSystemContextJ = typeCheckerState.j();
        if ((typeSystemContextJ.y(type) && !typeSystemContextJ.r(type)) || typeSystemContextJ.I(type)) {
            return true;
        }
        typeCheckerState.k();
        ArrayDeque arrayDequeH = typeCheckerState.h();
        Intrinsics.g(arrayDequeH);
        Set setI = typeCheckerState.i();
        Intrinsics.g(setI);
        arrayDequeH.push(type);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt___CollectionsKt.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarker = (SimpleTypeMarker) arrayDequeH.pop();
            Intrinsics.g(simpleTypeMarker);
            if (setI.add(simpleTypeMarker)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy2 = typeSystemContextJ.r(simpleTypeMarker) ? TypeCheckerState.SupertypesPolicy.None.f52269a : supertypesPolicy;
                if (!(!Intrinsics.e(supertypesPolicy2, TypeCheckerState.SupertypesPolicy.None.f52269a))) {
                    supertypesPolicy2 = null;
                }
                if (supertypesPolicy2 == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextJ2 = typeCheckerState.j();
                    Iterator it = typeSystemContextJ2.r0(typeSystemContextJ2.e(simpleTypeMarker)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerA = supertypesPolicy2.a(typeCheckerState, (KotlinTypeMarker) it.next());
                        if ((typeSystemContextJ.y(simpleTypeMarkerA) && !typeSystemContextJ.r(simpleTypeMarkerA)) || typeSystemContextJ.I(simpleTypeMarkerA)) {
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

    public final boolean b(TypeCheckerState state, SimpleTypeMarker start, TypeConstructorMarker end) {
        Intrinsics.j(state, "state");
        Intrinsics.j(start, "start");
        Intrinsics.j(end, "end");
        TypeSystemContext typeSystemContextJ = state.j();
        if (f52177a.c(state, start, end)) {
            return true;
        }
        state.k();
        ArrayDeque arrayDequeH = state.h();
        Intrinsics.g(arrayDequeH);
        Set setI = state.i();
        Intrinsics.g(setI);
        arrayDequeH.push(start);
        while (!arrayDequeH.isEmpty()) {
            if (setI.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + CollectionsKt___CollectionsKt.p0(setI, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker simpleTypeMarker = (SimpleTypeMarker) arrayDequeH.pop();
            Intrinsics.g(simpleTypeMarker);
            if (setI.add(simpleTypeMarker)) {
                TypeCheckerState.SupertypesPolicy supertypesPolicy = typeSystemContextJ.r(simpleTypeMarker) ? TypeCheckerState.SupertypesPolicy.None.f52269a : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f52268a;
                if (!(!Intrinsics.e(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.f52269a))) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy == null) {
                    continue;
                } else {
                    TypeSystemContext typeSystemContextJ2 = state.j();
                    Iterator it = typeSystemContextJ2.r0(typeSystemContextJ2.e(simpleTypeMarker)).iterator();
                    while (it.hasNext()) {
                        SimpleTypeMarker simpleTypeMarkerA = supertypesPolicy.a(state, (KotlinTypeMarker) it.next());
                        if (f52177a.c(state, simpleTypeMarkerA, end)) {
                            state.e();
                            return true;
                        }
                        arrayDequeH.add(simpleTypeMarkerA);
                    }
                }
            }
        }
        state.e();
        return false;
    }

    public final boolean d(TypeCheckerState state, SimpleTypeMarker subType, SimpleTypeMarker superType) {
        Intrinsics.j(state, "state");
        Intrinsics.j(subType, "subType");
        Intrinsics.j(superType, "superType");
        return e(state, subType, superType);
    }
}
