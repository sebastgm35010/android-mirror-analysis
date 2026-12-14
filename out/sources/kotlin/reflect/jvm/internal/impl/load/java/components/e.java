package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class e implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JavaTargetAnnotationDescriptor f50312b;

    public e(JavaTargetAnnotationDescriptor javaTargetAnnotationDescriptor) {
        this.f50312b = javaTargetAnnotationDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JavaTargetAnnotationDescriptor.i(this.f50312b);
    }
}
