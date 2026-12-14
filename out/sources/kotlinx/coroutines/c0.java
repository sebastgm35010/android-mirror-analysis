package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f52811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f52812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f52813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f52814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f52815e;

    public c0(Object obj, n nVar, Function1 function1, Object obj2, Throwable th) {
        this.f52811a = obj;
        this.f52812b = nVar;
        this.f52813c = function1;
        this.f52814d = obj2;
        this.f52815e = th;
    }

    public static /* synthetic */ c0 b(c0 c0Var, Object obj, n nVar, Function1 function1, Object obj2, Throwable th, int i7, Object obj3) {
        if ((i7 & 1) != 0) {
            obj = c0Var.f52811a;
        }
        if ((i7 & 2) != 0) {
            nVar = c0Var.f52812b;
        }
        n nVar2 = nVar;
        if ((i7 & 4) != 0) {
            function1 = c0Var.f52813c;
        }
        Function1 function2 = function1;
        if ((i7 & 8) != 0) {
            obj2 = c0Var.f52814d;
        }
        Object obj4 = obj2;
        if ((i7 & 16) != 0) {
            th = c0Var.f52815e;
        }
        return c0Var.a(obj, nVar2, function2, obj4, th);
    }

    public final c0 a(Object obj, n nVar, Function1 function1, Object obj2, Throwable th) {
        return new c0(obj, nVar, function1, obj2, th);
    }

    public final boolean c() {
        return this.f52815e != null;
    }

    public final void d(q qVar, Throwable th) {
        n nVar = this.f52812b;
        if (nVar != null) {
            qVar.l(nVar, th);
        }
        Function1 function1 = this.f52813c;
        if (function1 != null) {
            qVar.m(function1, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f52811a, c0Var.f52811a) && Intrinsics.e(this.f52812b, c0Var.f52812b) && Intrinsics.e(this.f52813c, c0Var.f52813c) && Intrinsics.e(this.f52814d, c0Var.f52814d) && Intrinsics.e(this.f52815e, c0Var.f52815e);
    }

    public int hashCode() {
        Object obj = this.f52811a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        n nVar = this.f52812b;
        int iHashCode2 = (iHashCode + (nVar == null ? 0 : nVar.hashCode())) * 31;
        Function1 function1 = this.f52813c;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Object obj2 = this.f52814d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f52815e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f52811a + ", cancelHandler=" + this.f52812b + ", onCancellation=" + this.f52813c + ", idempotentResume=" + this.f52814d + ", cancelCause=" + this.f52815e + ')';
    }

    public /* synthetic */ c0(Object obj, n nVar, Function1 function1, Object obj2, Throwable th, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i7 & 2) != 0 ? null : nVar, (i7 & 4) != 0 ? null : function1, (i7 & 8) != 0 ? null : obj2, (i7 & 16) != 0 ? null : th);
    }
}
