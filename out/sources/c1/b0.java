package c1;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends a0 {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Function1 f1778j0;

    public b0(Object obj, kotlinx.coroutines.p pVar, Function1 function1) {
        super(obj, pVar);
        this.f1778j0 = function1;
    }

    @Override // c1.y
    public void G() {
        kotlinx.coroutines.internal.t.b(this.f1778j0, D(), this.f1771i0.getF48726b());
    }

    @Override // kotlinx.coroutines.internal.m
    public boolean x() {
        if (!super.x()) {
            return false;
        }
        G();
        return true;
    }
}
