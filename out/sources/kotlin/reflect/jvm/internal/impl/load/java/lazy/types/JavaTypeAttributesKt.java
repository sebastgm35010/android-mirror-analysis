package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJavaTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaTypeAttributes.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeAttributesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class JavaTypeAttributesKt {
    public static final JavaTypeAttributes a(TypeUsage typeUsage, boolean z6, boolean z7, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.j(typeUsage, "<this>");
        return new JavaTypeAttributes(typeUsage, null, z7, z6, typeParameterDescriptor != null ? w.d(typeParameterDescriptor) : null, null, 34, null);
    }

    public static /* synthetic */ JavaTypeAttributes b(TypeUsage typeUsage, boolean z6, boolean z7, TypeParameterDescriptor typeParameterDescriptor, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        if ((i7 & 4) != 0) {
            typeParameterDescriptor = null;
        }
        return a(typeUsage, z6, z7, typeParameterDescriptor);
    }
}
