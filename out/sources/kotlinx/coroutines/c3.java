package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
final class c3 extends kotlinx.coroutines.internal.x implements Runnable {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final long f52817h0;

    public c3(long j7, Continuation continuation) {
        super(continuation.getF48726b(), continuation);
        this.f52817h0 = j7;
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.h2
    public String r0() {
        return super.r0() + "(timeMillis=" + this.f52817h0 + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        N(d3.a(this.f52817h0, this));
    }
}
