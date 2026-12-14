package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
final class c extends SequenceScope implements Iterator, Continuation, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52685b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Object f52686f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Iterator f52687g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Continuation f52688h0;

    private final Throwable g() {
        int i7 = this.f52685b;
        if (i7 == 4) {
            return new NoSuchElementException();
        }
        if (i7 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f52685b);
    }

    private final Object h() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // kotlin.sequences.SequenceScope
    public Object c(Object obj, Continuation continuation) {
        this.f52686f0 = obj;
        this.f52685b = 3;
        this.f52688h0 = continuation;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        if (objC == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objC == kotlin.coroutines.intrinsics.a.c() ? objC : Unit.f48771a;
    }

    @Override // kotlin.sequences.SequenceScope
    public Object d(Iterator it, Continuation continuation) {
        if (!it.hasNext()) {
            return Unit.f48771a;
        }
        this.f52687g0 = it;
        this.f52685b = 2;
        this.f52688h0 = continuation;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        if (objC == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objC == kotlin.coroutines.intrinsics.a.c() ? objC : Unit.f48771a;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext */
    public CoroutineContext getF48726b() {
        return EmptyCoroutineContext.f48964b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i7 = this.f52685b;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 == 2 || i7 == 3) {
                        return true;
                    }
                    if (i7 == 4) {
                        return false;
                    }
                    throw g();
                }
                Iterator it = this.f52687g0;
                Intrinsics.g(it);
                if (it.hasNext()) {
                    this.f52685b = 2;
                    return true;
                }
                this.f52687g0 = null;
            }
            this.f52685b = 5;
            Continuation continuation = this.f52688h0;
            Intrinsics.g(continuation);
            this.f52688h0 = null;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.b(Unit.f48771a));
        }
    }

    public final void k(Continuation continuation) {
        this.f52688h0 = continuation;
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i7 = this.f52685b;
        if (i7 == 0 || i7 == 1) {
            return h();
        }
        if (i7 == 2) {
            this.f52685b = 1;
            Iterator it = this.f52687g0;
            Intrinsics.g(it);
            return it.next();
        }
        if (i7 != 3) {
            throw g();
        }
        this.f52685b = 0;
        Object obj = this.f52686f0;
        this.f52686f0 = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) throws Throwable {
        ResultKt.b(obj);
        this.f52685b = 4;
    }
}
