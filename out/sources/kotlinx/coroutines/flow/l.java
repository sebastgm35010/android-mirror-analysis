package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1 f52907a = b.f52910b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2 f52908b = a.f52909b;

    static final class a extends Lambda implements Function2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f52909b = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(Intrinsics.e(obj, obj2));
        }
    }

    static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f52910b = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    }

    public static final e a(e eVar) {
        return eVar instanceof i0 ? eVar : b(eVar, f52907a, f52908b);
    }

    private static final e b(e eVar, Function1 function1, Function2 function2) {
        if (eVar instanceof d) {
            d dVar = (d) eVar;
            if (dVar.f52856f0 == function1 && dVar.f52857g0 == function2) {
                return eVar;
            }
        }
        return new d(eVar, function1, function2);
    }
}
