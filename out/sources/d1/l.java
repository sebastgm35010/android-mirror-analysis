package d1;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.i3;
import kotlinx.coroutines.n0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l {

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f47289b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        Object f47290f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f47291g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f47292h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        int f47293i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private /* synthetic */ Object f47294j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.e[] f47295k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        final /* synthetic */ Function0 f47296l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        final /* synthetic */ Function3 f47297m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.f f47298n0;

        /* JADX INFO: renamed from: d1.l$a$a, reason: collision with other inner class name */
        static final class C0203a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f47299b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.e[] f47300f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            final /* synthetic */ int f47301g0;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            final /* synthetic */ AtomicInteger f47302h0;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            final /* synthetic */ c1.f f47303i0;

            /* JADX INFO: renamed from: d1.l$a$a$a, reason: collision with other inner class name */
            static final class C0204a implements kotlinx.coroutines.flow.f {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ c1.f f47304b;

                /* JADX INFO: renamed from: f0, reason: collision with root package name */
                final /* synthetic */ int f47305f0;

                /* JADX INFO: renamed from: d1.l$a$a$a$a, reason: collision with other inner class name */
                static final class C0205a extends ContinuationImpl {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    /* synthetic */ Object f47306b;

                    /* JADX INFO: renamed from: g0, reason: collision with root package name */
                    int f47308g0;

                    C0205a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f47306b = obj;
                        this.f47308g0 |= Integer.MIN_VALUE;
                        return C0204a.this.emit(null, this);
                    }
                }

                C0204a(c1.f fVar, int i7) {
                    this.f47304b = fVar;
                    this.f47305f0 = i7;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.f
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    C0205a c0205a;
                    if (continuation instanceof C0205a) {
                        c0205a = (C0205a) continuation;
                        int i7 = c0205a.f47308g0;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            c0205a.f47308g0 = i7 - Integer.MIN_VALUE;
                        } else {
                            c0205a = new C0205a(continuation);
                        }
                    } else {
                        c0205a = new C0205a(continuation);
                    }
                    Object obj2 = c0205a.f47306b;
                    Object objC = kotlin.coroutines.intrinsics.a.c();
                    int i8 = c0205a.f47308g0;
                    if (i8 != 0) {
                        if (i8 == 1) {
                            ResultKt.b(obj2);
                        } else {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.b(obj2);
                        }
                        return Unit.f48771a;
                    }
                    ResultKt.b(obj2);
                    c1.f fVar = this.f47304b;
                    IndexedValue indexedValue = new IndexedValue(this.f47305f0, obj);
                    c0205a.f47308g0 = 1;
                    if (fVar.E(indexedValue, c0205a) == objC) {
                        return objC;
                    }
                    c0205a.f47308g0 = 2;
                    if (i3.a(c0205a) == objC) {
                        return objC;
                    }
                    return Unit.f48771a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0203a(kotlinx.coroutines.flow.e[] eVarArr, int i7, AtomicInteger atomicInteger, c1.f fVar, Continuation continuation) {
                super(2, continuation);
                this.f47300f0 = eVarArr;
                this.f47301g0 = i7;
                this.f47302h0 = atomicInteger;
                this.f47303i0 = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C0203a(this.f47300f0, this.f47301g0, this.f47302h0, this.f47303i0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objC = kotlin.coroutines.intrinsics.a.c();
                int i7 = this.f47299b;
                try {
                    if (i7 == 0) {
                        ResultKt.b(obj);
                        kotlinx.coroutines.flow.e[] eVarArr = this.f47300f0;
                        int i8 = this.f47301g0;
                        kotlinx.coroutines.flow.e eVar = eVarArr[i8];
                        C0204a c0204a = new C0204a(this.f47303i0, i8);
                        this.f47299b = 1;
                        if (eVar.collect(c0204a, this) == objC) {
                            return objC;
                        }
                    } else {
                        if (i7 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    if (this.f47302h0.decrementAndGet() == 0) {
                        c1.z.a.a(this.f47303i0, null, 1, null);
                    }
                    return Unit.f48771a;
                } catch (Throwable th) {
                    if (this.f47302h0.decrementAndGet() == 0) {
                        c1.z.a.a(this.f47303i0, null, 1, null);
                    }
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(n0 n0Var, Continuation continuation) {
                return ((C0203a) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlinx.coroutines.flow.e[] eVarArr, Function0 function0, Function3 function3, kotlinx.coroutines.flow.f fVar, Continuation continuation) {
            super(2, continuation);
            this.f47295k0 = eVarArr;
            this.f47296l0 = function0;
            this.f47297m0 = function3;
            this.f47298n0 = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.f47295k0, this.f47296l0, this.f47297m0, this.f47298n0, continuation);
            aVar.f47294j0 = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00bd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00be  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ca A[LOOP:0: B:28:0x00ca->B:48:?, LOOP_START, PHI: r6 r10
  0x00ca: PHI (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:25:0x00c5, B:48:?] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r10v8 kotlin.collections.IndexedValue) = (r10v7 kotlin.collections.IndexedValue), (r10v21 kotlin.collections.IndexedValue) binds: [B:25:0x00c5, B:48:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x00da  */
        /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:40:0x0111 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x0112  */
        /* JADX WARN: Code duplicated, block: B:43:0x0134 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ef A[EDGE_INSN: B:46:0x00ef->B:35:0x00ef BREAK  A[LOOP:0: B:28:0x00ca->B:48:?], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0135 -> B:45:0x0137). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d1.l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(n0 n0Var, Continuation continuation) {
            return ((a) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public static final Object a(kotlinx.coroutines.flow.f fVar, kotlinx.coroutines.flow.e[] eVarArr, Function0 function0, Function3 function3, Continuation continuation) {
        Object objA = o.a(new a(eVarArr, function0, function3, fVar, null), continuation);
        return objA == kotlin.coroutines.intrinsics.a.c() ? objA : Unit.f48771a;
    }
}
