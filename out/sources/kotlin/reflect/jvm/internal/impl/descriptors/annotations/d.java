package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class d implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f49812b = new d();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return CompositeAnnotations.e((Annotations) obj);
    }
}
