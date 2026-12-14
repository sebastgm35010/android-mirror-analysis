package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nReflectJavaWildcardType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaWildcardType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaWildcardType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class ReflectJavaWildcardType extends ReflectJavaType implements JavaWildcardType {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WildcardType f50123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f50124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f50125d;

    public ReflectJavaWildcardType(WildcardType reflectType) {
        Intrinsics.j(reflectType, "reflectType");
        this.f50123b = reflectType;
        this.f50124c = f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType
    public boolean K() {
        Type[] upperBounds = M().getUpperBounds();
        Intrinsics.i(upperBounds, "getUpperBounds(...)");
        return !Intrinsics.e(ArraysKt___ArraysKt.K(upperBounds), Object.class);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType o() {
        Type[] upperBounds = M().getUpperBounds();
        Type[] lowerBounds = M().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + M());
        }
        if (lowerBounds.length == 1) {
            ReflectJavaType.Factory factory = ReflectJavaType.f50117a;
            Intrinsics.g(lowerBounds);
            Object objM0 = ArraysKt___ArraysKt.m0(lowerBounds);
            Intrinsics.i(objM0, "single(...)");
            return factory.a((Type) objM0);
        }
        if (upperBounds.length == 1) {
            Intrinsics.g(upperBounds);
            Type type = (Type) ArraysKt___ArraysKt.m0(upperBounds);
            if (!Intrinsics.e(type, Object.class)) {
                ReflectJavaType.Factory factory2 = ReflectJavaType.f50117a;
                Intrinsics.g(type);
                return factory2.a(type);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public WildcardType M() {
        return this.f50123b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public Collection getAnnotations() {
        return this.f50124c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public boolean t() {
        return this.f50125d;
    }
}
