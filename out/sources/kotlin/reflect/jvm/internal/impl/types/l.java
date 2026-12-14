package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class l implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f52382b = new l();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return IntersectionTypeConstructor.p((KotlinType) obj);
    }
}
