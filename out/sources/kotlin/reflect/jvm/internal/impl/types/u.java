package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class u implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StarProjectionImpl f52412b;

    public u(StarProjectionImpl starProjectionImpl) {
        this.f52412b = starProjectionImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return StarProjectionImpl.d(this.f52412b);
    }
}
