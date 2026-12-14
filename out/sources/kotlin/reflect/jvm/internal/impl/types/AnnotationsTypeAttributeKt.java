package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.util.NullableArrayMapAccessor;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAnnotationsTypeAttribute.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationsTypeAttribute.kt\norg/jetbrains/kotlin/types/AnnotationsTypeAttributeKt\n+ 2 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes$Companion\n*L\n1#1,40:1\n42#2:41\n*S KotlinDebug\n*F\n+ 1 AnnotationsTypeAttribute.kt\norg/jetbrains/kotlin/types/AnnotationsTypeAttributeKt\n*L\n37#1:41\n*E\n"})
public final class AnnotationsTypeAttributeKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f52195a = {Reflection.j(new PropertyReference1Impl(Reflection.d(AnnotationsTypeAttributeKt.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ReadOnlyProperty f52196b;

    static {
        NullableArrayMapAccessor nullableArrayMapAccessorC = TypeAttributes.f52255f0.c(Reflection.b(AnnotationsTypeAttribute.class));
        Intrinsics.h(nullableArrayMapAccessorC, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f52196b = nullableArrayMapAccessorC;
    }

    public static final Annotations a(TypeAttributes typeAttributes) {
        Annotations annotationsE;
        Intrinsics.j(typeAttributes, "<this>");
        AnnotationsTypeAttribute annotationsTypeAttributeB = b(typeAttributes);
        return (annotationsTypeAttributeB == null || (annotationsE = annotationsTypeAttributeB.e()) == null) ? Annotations.f49796c0.b() : annotationsE;
    }

    public static final AnnotationsTypeAttribute b(TypeAttributes typeAttributes) {
        Intrinsics.j(typeAttributes, "<this>");
        return (AnnotationsTypeAttribute) f52196b.getValue(typeAttributes, f52195a[0]);
    }
}
