package d1;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements CoroutineContext {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f47309b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final /* synthetic */ CoroutineContext f47310f0;

    public m(Throwable th, CoroutineContext coroutineContext) {
        this.f47309b = th;
        this.f47310f0 = coroutineContext;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return this.f47310f0.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return this.f47310f0.get(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return this.f47310f0.minusKey(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return this.f47310f0.plus(coroutineContext);
    }
}
