package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotFoundClasses f49815b;

    public d(NotFoundClasses notFoundClasses) {
        this.f49815b = notFoundClasses;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return NotFoundClasses.c(this.f49815b, (NotFoundClasses.a) obj);
    }
}
