package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KotlinBuiltIns f49809b;

    public a(KotlinBuiltIns kotlinBuiltIns) {
        this.f49809b = kotlinBuiltIns;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AnnotationUtilKt.d(this.f49809b, (ModuleDescriptor) obj);
    }
}
