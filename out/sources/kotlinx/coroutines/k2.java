package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
final class k2 extends v2 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Continuation f53138g0;

    public k2(CoroutineContext coroutineContext, Function2 function2) {
        super(coroutineContext, false);
        this.f53138g0 = IntrinsicsKt__IntrinsicsJvmKt.a(function2, this, this);
    }

    @Override // kotlinx.coroutines.h2
    protected void x0() throws Throwable {
        e1.a.b(this.f53138g0, this);
    }
}
