package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
class c0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinType f49406b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KClassImpl.Data f49407f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final KClassImpl f49408g0;

    public c0(KotlinType kotlinType, KClassImpl.Data data, KClassImpl kClassImpl) {
        this.f49406b = kotlinType;
        this.f49407f0 = data;
        this.f49408g0 = kClassImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.Y(this.f49406b, this.f49407f0, this.f49408g0);
    }
}
