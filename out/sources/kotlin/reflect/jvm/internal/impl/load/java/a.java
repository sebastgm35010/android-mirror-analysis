package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f50271b = new a();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(AbstractAnnotationTypeQualifierResolver.f(obj));
    }
}
