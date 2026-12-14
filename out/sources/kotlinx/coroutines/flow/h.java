package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class h {

    public static final class a implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f52880b;

        public a(Object obj) {
            this.f52880b = obj;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, Continuation continuation) {
            Object objEmit = fVar.emit(this.f52880b, continuation);
            return objEmit == kotlin.coroutines.intrinsics.a.c() ? objEmit : Unit.f48771a;
        }
    }

    public static final e a(Function2 function2) {
        return new b(function2, null, 0, null, 14, null);
    }

    public static final e b(Function2 function2) {
        return new c(function2, null, 0, null, 14, null);
    }

    public static final e c(Function2 function2) {
        return new x(function2);
    }

    public static final e d(Object obj) {
        return new a(obj);
    }
}
