package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BuiltInAnnotationDescriptor f49810b;

    public b(BuiltInAnnotationDescriptor builtInAnnotationDescriptor) {
        this.f49810b = builtInAnnotationDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return BuiltInAnnotationDescriptor.e(this.f49810b);
    }
}
