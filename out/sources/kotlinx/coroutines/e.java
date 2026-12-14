package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ AtomicIntegerFieldUpdater f52830b = AtomicIntegerFieldUpdater.newUpdater(e.class, "notCompletedCount");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0[] f52831a;

    @NotNull
    volatile /* synthetic */ int notCompletedCount;

    private final class a extends g2 {

        @NotNull
        private volatile /* synthetic */ Object _disposer = null;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final p f52832i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public f1 f52833j0;

        public a(p pVar) {
            this.f52832i0 = pVar;
        }

        @Override // kotlinx.coroutines.f0
        public void C(Throwable th) {
            if (th != null) {
                Object objX = this.f52832i0.x(th);
                if (objX != null) {
                    this.f52832i0.s(objX);
                    b bVarF = F();
                    if (bVarF != null) {
                        bVarF.b();
                        return;
                    }
                    return;
                }
                return;
            }
            if (e.f52830b.decrementAndGet(e.this) == 0) {
                p pVar = this.f52832i0;
                u0[] u0VarArr = e.this.f52831a;
                ArrayList arrayList = new ArrayList(u0VarArr.length);
                for (u0 u0Var : u0VarArr) {
                    arrayList.add(u0Var.getCompleted());
                }
                pVar.resumeWith(Result.b(arrayList));
            }
        }

        public final b F() {
            return (b) this._disposer;
        }

        public final f1 G() {
            f1 f1Var = this.f52833j0;
            if (f1Var != null) {
                return f1Var;
            }
            Intrinsics.B("handle");
            return null;
        }

        public final void H(b bVar) {
            this._disposer = bVar;
        }

        public final void I(f1 f1Var) {
            this.f52833j0 = f1Var;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            C((Throwable) obj);
            return Unit.f48771a;
        }
    }

    private final class b extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a[] f52835b;

        public b(a[] aVarArr) {
            this.f52835b = aVarArr;
        }

        @Override // kotlinx.coroutines.o
        public void a(Throwable th) {
            b();
        }

        public final void b() {
            for (a aVar : this.f52835b) {
                aVar.G().dispose();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.f48771a;
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f52835b + ']';
        }
    }

    public e(u0[] u0VarArr) {
        this.f52831a = u0VarArr;
        this.notCompletedCount = u0VarArr.length;
    }

    public final Object b(Continuation continuation) {
        q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        int length = this.f52831a.length;
        a[] aVarArr = new a[length];
        for (int i7 = 0; i7 < length; i7++) {
            u0 u0Var = this.f52831a[i7];
            u0Var.start();
            a aVar = new a(qVar);
            aVar.I(u0Var.h(aVar));
            Unit unit = Unit.f48771a;
            aVarArr[i7] = aVar;
        }
        b bVar = new b(aVarArr);
        for (int i8 = 0; i8 < length; i8++) {
            aVarArr[i8].H(bVar);
        }
        if (qVar.isCompleted()) {
            bVar.b();
        } else {
            qVar.w(bVar);
        }
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }
}
