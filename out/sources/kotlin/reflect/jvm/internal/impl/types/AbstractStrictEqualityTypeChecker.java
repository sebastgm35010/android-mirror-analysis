package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes7.dex */
public final class AbstractStrictEqualityTypeChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractStrictEqualityTypeChecker f52178a = new AbstractStrictEqualityTypeChecker();

    private AbstractStrictEqualityTypeChecker() {
    }

    private final boolean a(TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        if (typeSystemContext.i(simpleTypeMarker) == typeSystemContext.i(simpleTypeMarker2) && typeSystemContext.r(simpleTypeMarker) == typeSystemContext.r(simpleTypeMarker2)) {
            if ((typeSystemContext.E0(simpleTypeMarker) == null) == (typeSystemContext.E0(simpleTypeMarker2) == null) && typeSystemContext.H0(typeSystemContext.e(simpleTypeMarker), typeSystemContext.e(simpleTypeMarker2))) {
                if (typeSystemContext.x(simpleTypeMarker, simpleTypeMarker2)) {
                    return true;
                }
                int i7 = typeSystemContext.i(simpleTypeMarker);
                for (int i8 = 0; i8 < i7; i8++) {
                    TypeArgumentMarker typeArgumentMarkerI0 = typeSystemContext.i0(simpleTypeMarker, i8);
                    TypeArgumentMarker typeArgumentMarkerI1 = typeSystemContext.i0(simpleTypeMarker2, i8);
                    if (typeSystemContext.o(typeArgumentMarkerI0) != typeSystemContext.o(typeArgumentMarkerI1)) {
                        return false;
                    }
                    if (!typeSystemContext.o(typeArgumentMarkerI0) && (typeSystemContext.R(typeArgumentMarkerI0) != typeSystemContext.R(typeArgumentMarkerI1) || !c(typeSystemContext, typeSystemContext.T(typeArgumentMarkerI0), typeSystemContext.T(typeArgumentMarkerI1)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final boolean c(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        if (kotlinTypeMarker == kotlinTypeMarker2) {
            return true;
        }
        SimpleTypeMarker simpleTypeMarkerA = typeSystemContext.a(kotlinTypeMarker);
        SimpleTypeMarker simpleTypeMarkerA2 = typeSystemContext.a(kotlinTypeMarker2);
        if (simpleTypeMarkerA != null && simpleTypeMarkerA2 != null) {
            return a(typeSystemContext, simpleTypeMarkerA, simpleTypeMarkerA2);
        }
        FlexibleTypeMarker flexibleTypeMarkerJ = typeSystemContext.J(kotlinTypeMarker);
        FlexibleTypeMarker flexibleTypeMarkerJ2 = typeSystemContext.J(kotlinTypeMarker2);
        if (flexibleTypeMarkerJ == null || flexibleTypeMarkerJ2 == null) {
            return false;
        }
        return a(typeSystemContext, typeSystemContext.d(flexibleTypeMarkerJ), typeSystemContext.d(flexibleTypeMarkerJ2)) && a(typeSystemContext, typeSystemContext.g(flexibleTypeMarkerJ), typeSystemContext.g(flexibleTypeMarkerJ2));
    }

    public final boolean b(TypeSystemContext context, KotlinTypeMarker a7, KotlinTypeMarker b7) {
        Intrinsics.j(context, "context");
        Intrinsics.j(a7, "a");
        Intrinsics.j(b7, "b");
        return c(context, a7, b7);
    }
}
