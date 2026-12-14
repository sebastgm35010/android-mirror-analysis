package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class w implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeParameterUpperBoundEraser f52414b;

    public w(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        this.f52414b = typeParameterUpperBoundEraser;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeParameterUpperBoundEraser.f(this.f52414b, (TypeParameterUpperBoundEraser.a) obj);
    }
}
