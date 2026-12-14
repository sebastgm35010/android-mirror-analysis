package c1;

import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends y implements w {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Throwable f1798h0;

    public m(Throwable th) {
        this.f1798h0 = th;
    }

    @Override // c1.y
    public kotlinx.coroutines.internal.z F(kotlinx.coroutines.internal.m.b bVar) {
        return kotlinx.coroutines.r.f53154a;
    }

    public final Throwable J() {
        Throwable th = this.f1798h0;
        return th == null ? new n("Channel was closed") : th;
    }

    public final Throwable K() {
        Throwable th = this.f1798h0;
        return th == null ? new o("Channel was closed") : th;
    }

    @Override // c1.w
    public kotlinx.coroutines.internal.z e(Object obj, kotlinx.coroutines.internal.m.b bVar) {
        return kotlinx.coroutines.r.f53154a;
    }

    @Override // kotlinx.coroutines.internal.m
    public String toString() {
        return "Closed@" + r0.b(this) + '[' + this.f1798h0 + ']';
    }

    @Override // c1.y
    public void C() {
    }

    @Override // c1.w
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public m a() {
        return this;
    }

    @Override // c1.y
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public m D() {
        return this;
    }

    @Override // c1.y
    public void E(m mVar) {
    }

    @Override // c1.w
    public void d(Object obj) {
    }
}
