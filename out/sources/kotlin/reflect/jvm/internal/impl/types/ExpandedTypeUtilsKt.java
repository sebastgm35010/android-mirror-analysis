package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandedTypeUtilsKt {
    public static final KotlinTypeMarker a(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker inlineClassType) {
        Intrinsics.j(typeSystemCommonBackendContext, "<this>");
        Intrinsics.j(inlineClassType, "inlineClassType");
        return b(typeSystemCommonBackendContext, inlineClassType, new HashSet());
    }

    private static final KotlinTypeMarker b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker, HashSet hashSet) {
        KotlinTypeMarker kotlinTypeMarkerB;
        KotlinTypeMarker kotlinTypeMarkerU;
        TypeConstructorMarker typeConstructorMarkerG = typeSystemCommonBackendContext.G(kotlinTypeMarker);
        if (!hashSet.add(typeConstructorMarkerG)) {
            return null;
        }
        TypeParameterMarker typeParameterMarkerA0 = typeSystemCommonBackendContext.a0(typeConstructorMarkerG);
        if (typeParameterMarkerA0 != null) {
            KotlinTypeMarker kotlinTypeMarkerB2 = typeSystemCommonBackendContext.B(typeParameterMarkerA0);
            kotlinTypeMarkerB = b(typeSystemCommonBackendContext, kotlinTypeMarkerB2, hashSet);
            if (kotlinTypeMarkerB == null) {
                return null;
            }
            boolean z6 = typeSystemCommonBackendContext.f0(typeSystemCommonBackendContext.G(kotlinTypeMarkerB2)) || ((kotlinTypeMarkerB2 instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.n0((SimpleTypeMarker) kotlinTypeMarkerB2));
            if ((kotlinTypeMarkerB instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.n0((SimpleTypeMarker) kotlinTypeMarkerB) && typeSystemCommonBackendContext.k0(kotlinTypeMarker) && z6) {
                kotlinTypeMarkerU = typeSystemCommonBackendContext.U(kotlinTypeMarkerB2);
            } else if (!typeSystemCommonBackendContext.k0(kotlinTypeMarkerB) && typeSystemCommonBackendContext.C0(kotlinTypeMarker)) {
                kotlinTypeMarkerU = typeSystemCommonBackendContext.U(kotlinTypeMarkerB);
            }
            return kotlinTypeMarkerU;
        }
        if (!typeSystemCommonBackendContext.f0(typeConstructorMarkerG)) {
            return kotlinTypeMarker;
        }
        KotlinTypeMarker kotlinTypeMarkerY0 = typeSystemCommonBackendContext.y0(kotlinTypeMarker);
        if (kotlinTypeMarkerY0 == null || (kotlinTypeMarkerB = b(typeSystemCommonBackendContext, kotlinTypeMarkerY0, hashSet)) == null) {
            return null;
        }
        if (typeSystemCommonBackendContext.k0(kotlinTypeMarker)) {
            if (typeSystemCommonBackendContext.k0(kotlinTypeMarkerB)) {
                return kotlinTypeMarker;
            }
            return ((kotlinTypeMarkerB instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.n0((SimpleTypeMarker) kotlinTypeMarkerB)) ? kotlinTypeMarker : typeSystemCommonBackendContext.U(kotlinTypeMarkerB);
        }
        return kotlinTypeMarkerB;
    }
}
