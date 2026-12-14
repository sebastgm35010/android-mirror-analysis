package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassDescriptor f50537b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final RawSubstitution f50538f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final SimpleType f50539g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final JavaTypeAttributes f50540h0;

    public b(ClassDescriptor classDescriptor, RawSubstitution rawSubstitution, SimpleType simpleType, JavaTypeAttributes javaTypeAttributes) {
        this.f50537b = classDescriptor;
        this.f50538f0 = rawSubstitution;
        this.f50539g0 = simpleType;
        this.f50540h0 = javaTypeAttributes;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return RawSubstitution.k(this.f50537b, this.f50538f0, this.f50539g0, this.f50540h0, (KotlinTypeRefiner) obj);
    }
}
