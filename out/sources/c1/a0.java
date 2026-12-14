package c1;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: classes7.dex */
public class a0 extends y {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Object f1770h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final kotlinx.coroutines.p f1771i0;

    public a0(Object obj, kotlinx.coroutines.p pVar) {
        this.f1770h0 = obj;
        this.f1771i0 = pVar;
    }

    @Override // c1.y
    public void C() {
        this.f1771i0.s(kotlinx.coroutines.r.f53154a);
    }

    @Override // c1.y
    public Object D() {
        return this.f1770h0;
    }

    @Override // c1.y
    public void E(m mVar) {
        kotlinx.coroutines.p pVar = this.f1771i0;
        Result.Companion companion = Result.INSTANCE;
        pVar.resumeWith(Result.b(ResultKt.a(mVar.K())));
    }

    @Override // c1.y
    public kotlinx.coroutines.internal.z F(kotlinx.coroutines.internal.m.b bVar) {
        if (this.f1771i0.t(Unit.f48771a, null) == null) {
            return null;
        }
        return kotlinx.coroutines.r.f53154a;
    }

    @Override // kotlinx.coroutines.internal.m
    public String toString() {
        return r0.a(this) + '@' + r0.b(this) + '(' + D() + ')';
    }
}
