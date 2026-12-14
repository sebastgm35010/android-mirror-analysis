package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementUtilsKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\ntypeSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/TypeSignatureMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1#2:104\n1755#3,3:105\n*S KotlinDebug\n*F\n+ 1 typeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/TypeSignatureMappingKt\n*L\n55#1:105,3\n*E\n"})
public final class TypeSignatureMappingKt {
    public static final Object a(JvmTypeFactory jvmTypeFactory, Object possiblyPrimitiveType, boolean z6) {
        Intrinsics.j(jvmTypeFactory, "<this>");
        Intrinsics.j(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z6 ? jvmTypeFactory.c(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    public static final Object b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker type, JvmTypeFactory typeFactory, TypeMappingMode mode) {
        Intrinsics.j(typeSystemCommonBackendContext, "<this>");
        Intrinsics.j(type, "type");
        Intrinsics.j(typeFactory, "typeFactory");
        Intrinsics.j(mode, "mode");
        TypeConstructorMarker typeConstructorMarkerG = typeSystemCommonBackendContext.G(type);
        if (!typeSystemCommonBackendContext.O(typeConstructorMarkerG)) {
            return null;
        }
        PrimitiveType primitiveTypeJ0 = typeSystemCommonBackendContext.j0(typeConstructorMarkerG);
        if (primitiveTypeJ0 != null) {
            return a(typeFactory, typeFactory.d(primitiveTypeJ0), typeSystemCommonBackendContext.k0(type) || TypeEnhancementUtilsKt.c(typeSystemCommonBackendContext, type));
        }
        PrimitiveType primitiveTypeP0 = typeSystemCommonBackendContext.p0(typeConstructorMarkerG);
        if (primitiveTypeP0 != null) {
            return typeFactory.a('[' + JvmPrimitiveType.d(primitiveTypeP0).f());
        }
        if (typeSystemCommonBackendContext.h(typeConstructorMarkerG)) {
            FqNameUnsafe fqNameUnsafeW0 = typeSystemCommonBackendContext.w0(typeConstructorMarkerG);
            ClassId classIdN = fqNameUnsafeW0 != null ? JavaToKotlinClassMap.f49643a.n(fqNameUnsafeW0) : null;
            if (classIdN != null) {
                if (!mode.a()) {
                    List listI = JavaToKotlinClassMap.f49643a.i();
                    if (!(listI instanceof Collection) || !listI.isEmpty()) {
                        Iterator it = listI.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.e(((JavaToKotlinClassMap.PlatformMutabilityMapping) it.next()).d(), classIdN)) {
                                return null;
                            }
                        }
                    }
                }
                String strH = JvmClassName.h(classIdN);
                Intrinsics.i(strH, "internalNameByClassId(...)");
                return typeFactory.f(strH);
            }
        }
        return null;
    }
}
