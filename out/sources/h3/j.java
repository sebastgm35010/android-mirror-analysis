package h3;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {
    public static final void a(boolean z6, Function0 doNext) {
        Unit unit;
        Intrinsics.j(doNext, "doNext");
        i iVar = i.f47803a;
        iVar.m(z6);
        Function1 function1E = iVar.e();
        if (function1E != null) {
            function1E.invoke(Boolean.valueOf(z6));
            unit = Unit.f48771a;
        } else {
            unit = null;
        }
        if (unit == null) {
            doNext.invoke();
        }
    }
}
