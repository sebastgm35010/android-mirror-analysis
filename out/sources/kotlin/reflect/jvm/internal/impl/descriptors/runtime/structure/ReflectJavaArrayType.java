package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;

/* JADX INFO: loaded from: classes7.dex */
public final class ReflectJavaArrayType extends ReflectJavaType implements JavaArrayType {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f50094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReflectJavaType f50095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Collection f50096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f50097e;

    public ReflectJavaArrayType(Type reflectType) {
        ReflectJavaType reflectJavaTypeA;
        Intrinsics.j(reflectType, "reflectType");
        this.f50094b = reflectType;
        Type typeM = M();
        if (!(typeM instanceof GenericArrayType)) {
            if (typeM instanceof Class) {
                Class cls = (Class) typeM;
                if (cls.isArray()) {
                    ReflectJavaType.Factory factory = ReflectJavaType.f50117a;
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics.i(componentType, "getComponentType(...)");
                    reflectJavaTypeA = factory.a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + M().getClass() + "): " + M());
        }
        ReflectJavaType.Factory factory2 = ReflectJavaType.f50117a;
        Type genericComponentType = ((GenericArrayType) typeM).getGenericComponentType();
        Intrinsics.i(genericComponentType, "getGenericComponentType(...)");
        reflectJavaTypeA = factory2.a(genericComponentType);
        this.f50095c = reflectJavaTypeA;
        this.f50096d = f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    protected Type M() {
        return this.f50094b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType j() {
        return this.f50095c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public Collection getAnnotations() {
        return this.f50096d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public boolean t() {
        return this.f50097e;
    }
}
