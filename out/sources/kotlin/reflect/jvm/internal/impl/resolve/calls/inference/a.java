package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeProjection f51728b;

    public a(TypeProjection typeProjection) {
        this.f51728b = typeProjection;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return CapturedTypeConstructorKt.d(this.f51728b);
    }
}
