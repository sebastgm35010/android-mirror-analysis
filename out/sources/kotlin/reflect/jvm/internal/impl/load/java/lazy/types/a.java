package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JavaTypeResolver f50532b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TypeParameterDescriptor f50533f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final JavaTypeAttributes f50534g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final TypeConstructor f50535h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final JavaClassifierType f50536i0;

    public a(JavaTypeResolver javaTypeResolver, TypeParameterDescriptor typeParameterDescriptor, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor, JavaClassifierType javaClassifierType) {
        this.f50532b = javaTypeResolver;
        this.f50533f0 = typeParameterDescriptor;
        this.f50534g0 = javaTypeAttributes;
        this.f50535h0 = typeConstructor;
        this.f50536i0 = javaClassifierType;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JavaTypeResolver.e(this.f50532b, this.f50533f0, this.f50534g0, this.f50535h0, this.f50536i0);
    }
}
