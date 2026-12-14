package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;

/* JADX INFO: loaded from: classes8.dex */
public class f implements i6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f59735b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private volatile i6.a f59736f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Boolean f59737g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Method f59738h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private j6.a f59739i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Queue f59740j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final boolean f59741k0;

    public f(String str, Queue queue, boolean z6) {
        this.f59735b = str;
        this.f59740j0 = queue;
        this.f59741k0 = z6;
    }

    private i6.a y() {
        if (this.f59739i0 == null) {
            this.f59739i0 = new j6.a(this, this.f59740j0);
        }
        return this.f59739i0;
    }

    public boolean A() {
        return this.f59736f0 instanceof b;
    }

    public boolean B() {
        return this.f59736f0 == null;
    }

    public void C(j6.c cVar) {
        if (z()) {
            try {
                this.f59738h0.invoke(this.f59736f0, cVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public void D(i6.a aVar) {
        this.f59736f0 = aVar;
    }

    @Override // i6.a
    public void a(String str, Object obj, Object obj2) {
        x().a(str, obj, obj2);
    }

    @Override // i6.a
    public void b(String str) {
        x().b(str);
    }

    @Override // i6.a
    public void c(String str, Object obj, Object obj2) {
        x().c(str, obj, obj2);
    }

    @Override // i6.a
    public void d(String str, Object obj, Object obj2) {
        x().d(str, obj, obj2);
    }

    @Override // i6.a
    public void debug(String str) {
        x().debug(str);
    }

    @Override // i6.a
    public void e(String str, Throwable th) {
        x().e(str, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f59735b.equals(((f) obj).f59735b);
    }

    @Override // i6.a
    public void error(String str, Throwable th) {
        x().error(str, th);
    }

    @Override // i6.a
    public void f(String str, Throwable th) {
        x().f(str, th);
    }

    @Override // i6.a
    public void g(String str, Throwable th) {
        x().g(str, th);
    }

    @Override // i6.a
    public String getName() {
        return this.f59735b;
    }

    @Override // i6.a
    public void h(String str, Object obj, Object obj2) {
        x().h(str, obj, obj2);
    }

    public int hashCode() {
        return this.f59735b.hashCode();
    }

    @Override // i6.a
    public void i(String str, Object obj) {
        x().i(str, obj);
    }

    @Override // i6.a
    public void j(String str, Object obj) {
        x().j(str, obj);
    }

    @Override // i6.a
    public void k(String str, Object obj, Object obj2) {
        x().k(str, obj, obj2);
    }

    @Override // i6.a
    public void l(String str, Object obj) {
        x().l(str, obj);
    }

    @Override // i6.a
    public void m(String str, Object obj) {
        x().m(str, obj);
    }

    @Override // i6.a
    public void n(String str) {
        x().n(str);
    }

    @Override // i6.a
    public void o(String str) {
        x().o(str);
    }

    @Override // i6.a
    public boolean p() {
        return x().p();
    }

    @Override // i6.a
    public boolean q() {
        return x().q();
    }

    @Override // i6.a
    public void r(String str, Object... objArr) {
        x().r(str, objArr);
    }

    @Override // i6.a
    public boolean s() {
        return x().s();
    }

    @Override // i6.a
    public void t(String str, Object... objArr) {
        x().t(str, objArr);
    }

    @Override // i6.a
    public void u(String str, Object... objArr) {
        x().u(str, objArr);
    }

    @Override // i6.a
    public void v(String str, Object obj) {
        x().v(str, obj);
    }

    @Override // i6.a
    public void w(String str) {
        x().w(str);
    }

    i6.a x() {
        if (this.f59736f0 != null) {
            return this.f59736f0;
        }
        return this.f59741k0 ? b.f59734b : y();
    }

    public boolean z() {
        Boolean bool = this.f59737g0;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f59738h0 = this.f59736f0.getClass().getMethod("log", j6.c.class);
            this.f59737g0 = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f59737g0 = Boolean.FALSE;
        }
        return this.f59737g0.booleanValue();
    }

    @Override // i6.a
    public void debug(String str, Throwable th) {
        x().debug(str, th);
    }
}
