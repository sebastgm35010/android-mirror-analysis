package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.y2;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 implements y2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f53075b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ThreadLocal f53076f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final CoroutineContext.Key f53077g0;

    public e0(Object obj, ThreadLocal threadLocal) {
        this.f53075b = obj;
        this.f53076f0 = threadLocal;
        this.f53077g0 = new f0(threadLocal);
    }

    @Override // kotlinx.coroutines.y2
    public Object G(CoroutineContext coroutineContext) {
        Object obj = this.f53076f0.get();
        this.f53076f0.set(this.f53075b);
        return obj;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return y2.a.a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        if (Intrinsics.e(getKey(), key)) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.Key getKey() {
        return this.f53077g0;
    }

    @Override // kotlinx.coroutines.y2
    public void i(CoroutineContext coroutineContext, Object obj) {
        this.f53076f0.set(obj);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return Intrinsics.e(getKey(), key) ? EmptyCoroutineContext.f48964b : this;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return y2.a.b(this, coroutineContext);
    }

    public String toString() {
        return "ThreadLocal(value=" + this.f53075b + ", threadLocal = " + this.f53076f0 + ')';
    }
}
