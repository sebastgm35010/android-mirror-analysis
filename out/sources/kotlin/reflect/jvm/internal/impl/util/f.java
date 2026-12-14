package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

/* JADX INFO: loaded from: classes7.dex */
class f implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f52493b = new f();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ReturnsCheck.ReturnsBoolean.c((KotlinBuiltIns) obj);
    }
}
