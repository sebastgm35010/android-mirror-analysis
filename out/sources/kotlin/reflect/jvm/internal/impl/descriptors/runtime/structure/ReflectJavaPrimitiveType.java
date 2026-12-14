package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.Collection;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes7.dex */
public final class ReflectJavaPrimitiveType extends ReflectJavaType implements JavaPrimitiveType {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f50113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f50114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f50115d;

    public ReflectJavaPrimitiveType(Class reflectType) {
        Intrinsics.j(reflectType, "reflectType");
        this.f50113b = reflectType;
        this.f50114c = f.k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public Class M() {
        return this.f50113b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public Collection getAnnotations() {
        return this.f50114c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType
    public PrimitiveType getType() {
        if (Intrinsics.e(M(), Void.TYPE)) {
            return null;
        }
        return JvmPrimitiveType.b(M().getName()).k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public boolean t() {
        return this.f50115d;
    }
}
