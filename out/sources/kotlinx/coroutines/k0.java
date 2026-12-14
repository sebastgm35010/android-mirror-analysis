package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public interface k0 extends CoroutineContext.Element {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final a f53128d0 = a.f53129b;

    public static final class a implements CoroutineContext.Key {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ a f53129b = new a();

        private a() {
        }
    }

    void n(CoroutineContext coroutineContext, Throwable th);
}
