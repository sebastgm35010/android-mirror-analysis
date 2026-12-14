package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes7.dex */
public interface TypeSystemCommonBackendContext extends TypeSystemContext {
    KotlinTypeMarker B(TypeParameterMarker typeParameterMarker);

    boolean S(KotlinTypeMarker kotlinTypeMarker, FqName fqName);

    KotlinTypeMarker U(KotlinTypeMarker kotlinTypeMarker);

    boolean f0(TypeConstructorMarker typeConstructorMarker);

    boolean h(TypeConstructorMarker typeConstructorMarker);

    PrimitiveType j0(TypeConstructorMarker typeConstructorMarker);

    PrimitiveType p0(TypeConstructorMarker typeConstructorMarker);

    FqNameUnsafe w0(TypeConstructorMarker typeConstructorMarker);

    KotlinTypeMarker y0(KotlinTypeMarker kotlinTypeMarker);
}
