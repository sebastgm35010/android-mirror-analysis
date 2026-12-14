package c1;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i {
    public static final f a(int i7, e eVar, Function1 function1) {
        if (i7 == -2) {
            return new d(eVar == e.SUSPEND ? f.f1790a0.a() : 1, eVar, function1);
        }
        if (i7 == -1) {
            if (eVar == e.SUSPEND) {
                return new p(function1);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i7 == 0) {
            return eVar == e.SUSPEND ? new x(function1) : new d(1, eVar, function1);
        }
        if (i7 != Integer.MAX_VALUE) {
            return (i7 == 1 && eVar == e.DROP_OLDEST) ? new p(function1) : new d(i7, eVar, function1);
        }
        return new q(function1);
    }

    public static /* synthetic */ f b(int i7, e eVar, Function1 function1, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = 0;
        }
        if ((i8 & 2) != 0) {
            eVar = e.SUSPEND;
        }
        if ((i8 & 4) != 0) {
            function1 = null;
        }
        return a(i7, eVar, function1);
    }
}
