package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class v implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeParameterUpperBoundEraser f52413b;

    public v(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        this.f52413b = typeParameterUpperBoundEraser;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return TypeParameterUpperBoundEraser.c(this.f52413b);
    }
}
