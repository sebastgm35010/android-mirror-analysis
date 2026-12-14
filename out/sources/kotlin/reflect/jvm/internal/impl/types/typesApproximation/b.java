package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

/* JADX INFO: loaded from: classes7.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeParameterDescriptor f52409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinType f52410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KotlinType f52411c;

    public b(TypeParameterDescriptor typeParameter, KotlinType inProjection, KotlinType outProjection) {
        Intrinsics.j(typeParameter, "typeParameter");
        Intrinsics.j(inProjection, "inProjection");
        Intrinsics.j(outProjection, "outProjection");
        this.f52409a = typeParameter;
        this.f52410b = inProjection;
        this.f52411c = outProjection;
    }

    public final KotlinType a() {
        return this.f52410b;
    }

    public final KotlinType b() {
        return this.f52411c;
    }

    public final TypeParameterDescriptor c() {
        return this.f52409a;
    }

    public final boolean d() {
        return KotlinTypeChecker.f52308a.d(this.f52410b, this.f52411c);
    }
}
