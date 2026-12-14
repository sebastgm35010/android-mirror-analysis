package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.x0;

/* JADX INFO: loaded from: classes7.dex */
final class h0 implements e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f52881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f52882c;

    static final class a extends SuspendLambda implements Function3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52883b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private /* synthetic */ Object f52884f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        /* synthetic */ int f52885g0;

        a(Continuation continuation) {
            super(3, continuation);
        }

        public final Object c(f fVar, int i7, Continuation continuation) {
            a aVar = h0.this.new a(continuation);
            aVar.f52884f0 = fVar;
            aVar.f52885g0 = i7;
            return aVar.invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return c((f) obj, ((Number) obj2).intValue(), (Continuation) obj3);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x008d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x009b A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            f fVar;
            c0 c0Var;
            long j7;
            c0 c0Var2;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.f52883b;
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 == 2) {
                        fVar = (f) this.f52884f0;
                        ResultKt.b(obj);
                        if (h0.this.f52882c > 0) {
                            c0Var = c0.STOP;
                            this.f52884f0 = fVar;
                            this.f52883b = 3;
                            if (fVar.emit(c0Var, this) == objC) {
                                return objC;
                            }
                            j7 = h0.this.f52882c;
                            this.f52884f0 = fVar;
                            this.f52883b = 4;
                            if (x0.a(j7, this) == objC) {
                                return objC;
                            }
                        }
                    } else if (i7 == 3) {
                        fVar = (f) this.f52884f0;
                        ResultKt.b(obj);
                        j7 = h0.this.f52882c;
                        this.f52884f0 = fVar;
                        this.f52883b = 4;
                        if (x0.a(j7, this) == objC) {
                            return objC;
                        }
                    } else if (i7 == 4) {
                        fVar = (f) this.f52884f0;
                        ResultKt.b(obj);
                    } else if (i7 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0Var2 = c0.STOP_AND_RESET_REPLAY_CACHE;
                    this.f52884f0 = null;
                    this.f52883b = 5;
                    if (fVar.emit(c0Var2, this) == objC) {
                        return objC;
                    }
                }
                ResultKt.b(obj);
            } else {
                ResultKt.b(obj);
                fVar = (f) this.f52884f0;
                if (this.f52885g0 > 0) {
                    c0 c0Var3 = c0.START;
                    this.f52883b = 1;
                    if (fVar.emit(c0Var3, this) == objC) {
                        return objC;
                    }
                } else {
                    long j8 = h0.this.f52881b;
                    this.f52884f0 = fVar;
                    this.f52883b = 2;
                    if (x0.a(j8, this) == objC) {
                        return objC;
                    }
                    if (h0.this.f52882c > 0) {
                        c0Var = c0.STOP;
                        this.f52884f0 = fVar;
                        this.f52883b = 3;
                        if (fVar.emit(c0Var, this) == objC) {
                            return objC;
                        }
                        j7 = h0.this.f52882c;
                        this.f52884f0 = fVar;
                        this.f52883b = 4;
                        if (x0.a(j7, this) == objC) {
                            return objC;
                        }
                    }
                    c0Var2 = c0.STOP_AND_RESET_REPLAY_CACHE;
                    this.f52884f0 = null;
                    this.f52883b = 5;
                    if (fVar.emit(c0Var2, this) == objC) {
                        return objC;
                    }
                }
            }
            return Unit.f48771a;
        }
    }

    static final class b extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f52887b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        /* synthetic */ Object f52888f0;

        b(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c0 c0Var, Continuation continuation) {
            return ((b) create(c0Var, continuation)).invokeSuspend(Unit.f48771a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            b bVar = new b(continuation);
            bVar.f52888f0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.f52887b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return Boxing.a(((c0) this.f52888f0) != c0.START);
        }
    }

    public h0(long j7, long j8) {
        this.f52881b = j7;
        this.f52882c = j8;
        if (j7 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j7 + " ms) cannot be negative").toString());
        }
        if (j8 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j8 + " ms) cannot be negative").toString());
    }

    @Override // kotlinx.coroutines.flow.e0
    public e a(i0 i0Var) {
        return g.l(g.m(g.C(i0Var, new a(null)), new b(null)));
    }

    public boolean equals(Object obj) {
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (this.f52881b == h0Var.f52881b && this.f52882c == h0Var.f52882c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Long.hashCode(this.f52881b) * 31) + Long.hashCode(this.f52882c);
    }

    public String toString() {
        List listD = kotlin.collections.e.d(2);
        if (this.f52881b > 0) {
            listD.add("stopTimeout=" + this.f52881b + "ms");
        }
        if (this.f52882c < Long.MAX_VALUE) {
            listD.add("replayExpiration=" + this.f52882c + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + CollectionsKt___CollectionsKt.p0(kotlin.collections.e.a(listD), null, null, null, 0, null, null, 63, null) + ')';
    }
}
