package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public interface TypeMappingConfiguration<T> {
    Object a(ClassDescriptor classDescriptor);

    String b(ClassDescriptor classDescriptor);

    KotlinType c(KotlinType kotlinType);

    String d(ClassDescriptor classDescriptor);

    void e(KotlinType kotlinType, ClassDescriptor classDescriptor);

    KotlinType f(Collection collection);
}
