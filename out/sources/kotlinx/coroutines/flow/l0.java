package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class l0 extends d1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f52911a = AtomicReferenceFieldUpdater.newUpdater(l0.class, Object.class, "_state");

    @NotNull
    volatile /* synthetic */ Object _state = null;

    @Override // d1.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(j0 j0Var) {
        if (this._state != null) {
            return false;
        }
        this._state = k0.f52905a;
        return true;
    }

    public final Object d(Continuation continuation) {
        kotlinx.coroutines.q qVar = new kotlinx.coroutines.q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        if (!androidx.concurrent.futures.a.a(f52911a, this, k0.f52905a, qVar)) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.b(Unit.f48771a));
        }
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU == kotlin.coroutines.intrinsics.a.c() ? objU : Unit.f48771a;
    }

    @Override // d1.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Continuation[] b(j0 j0Var) {
        this._state = null;
        return d1.c.f47251a;
    }

    public final void f() {
        while (true) {
            Object obj = this._state;
            if (obj == null || obj == k0.f52906b) {
                return;
            }
            if (obj == k0.f52905a) {
                if (androidx.concurrent.futures.a.a(f52911a, this, obj, k0.f52906b)) {
                    return;
                }
            } else if (androidx.concurrent.futures.a.a(f52911a, this, obj, k0.f52905a)) {
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.q) obj).resumeWith(Result.b(Unit.f48771a));
                return;
            }
        }
    }

    public final boolean g() {
        Object andSet = f52911a.getAndSet(this, k0.f52905a);
        Intrinsics.g(andSet);
        return andSet == k0.f52906b;
    }
}
