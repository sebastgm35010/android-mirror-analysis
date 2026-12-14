package b1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends e implements w0 {

    @Nullable
    private volatile d _immediate;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f1679b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final String f1680f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final boolean f1681g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final d f1682h0;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f1683b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ d f1684f0;

        public a(p pVar, d dVar) {
            this.f1683b = pVar;
            this.f1684f0 = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f1683b.B(this.f1684f0, Unit.f48771a);
        }
    }

    static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ Runnable f1686f0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable) {
            super(1);
            this.f1686f0 = runnable;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.f48771a;
        }

        public final void invoke(Throwable th) {
            d.this.f1679b.removeCallbacks(this.f1686f0);
        }
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(d dVar, Runnable runnable) {
        dVar.f1679b.removeCallbacks(runnable);
    }

    private final void w(CoroutineContext coroutineContext, Runnable runnable) {
        d2.c(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        d1.b().dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.j0
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.f1679b.post(runnable)) {
            return;
        }
        w(coroutineContext, runnable);
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f1679b == this.f1679b;
    }

    public int hashCode() {
        return System.identityHashCode(this.f1679b);
    }

    @Override // kotlinx.coroutines.j0
    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return (this.f1681g0 && Intrinsics.e(Looper.myLooper(), this.f1679b.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.w0
    public void k(long j7, p pVar) {
        a aVar = new a(pVar, this);
        if (this.f1679b.postDelayed(aVar, kotlin.ranges.d.k(j7, 4611686018427387903L))) {
            pVar.w(new b(aVar));
        } else {
            w(pVar.getF48726b(), aVar);
        }
    }

    @Override // kotlinx.coroutines.w0
    public f1 m(long j7, final Runnable runnable, CoroutineContext coroutineContext) {
        if (this.f1679b.postDelayed(runnable, kotlin.ranges.d.k(j7, 4611686018427387903L))) {
            return new f1() { // from class: b1.c
                @Override // kotlinx.coroutines.f1
                public final void dispose() {
                    d.A(this.f1677b, runnable);
                }
            };
        }
        w(coroutineContext, runnable);
        return o2.f53144b;
    }

    @Override // kotlinx.coroutines.j0
    public String toString() {
        String strQ = q();
        if (strQ != null) {
            return strQ;
        }
        String string = this.f1680f0;
        if (string == null) {
            string = this.f1679b.toString();
        }
        if (!this.f1681g0) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // kotlinx.coroutines.l2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public d p() {
        return this.f1682h0;
    }

    public /* synthetic */ d(Handler handler, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i7 & 2) != 0 ? null : str);
    }

    private d(Handler handler, String str, boolean z6) {
        super(null);
        this.f1679b = handler;
        this.f1680f0 = str;
        this.f1681g0 = z6;
        this._immediate = z6 ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, str, true);
            this._immediate = dVar;
        }
        this.f1682h0 = dVar;
    }
}
