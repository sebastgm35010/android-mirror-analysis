package j6;

import java.util.Queue;
import org.slf4j.helpers.f;

/* JADX INFO: loaded from: classes8.dex */
public class a implements i6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f48578b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    f f48579f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    Queue f48580g0;

    public a(f fVar, Queue queue) {
        this.f48579f0 = fVar;
        this.f48578b = fVar.getName();
        this.f48580g0 = queue;
    }

    private void x(b bVar, i6.d dVar, String str, Object[] objArr, Throwable th) {
        d dVar2 = new d();
        dVar2.i(System.currentTimeMillis());
        dVar2.c(bVar);
        dVar2.d(this.f48579f0);
        dVar2.e(this.f48578b);
        dVar2.f(str);
        dVar2.b(objArr);
        dVar2.h(th);
        dVar2.g(Thread.currentThread().getName());
        this.f48580g0.add(dVar2);
    }

    private void y(b bVar, String str, Object[] objArr, Throwable th) {
        x(bVar, null, str, objArr, th);
    }

    @Override // i6.a
    public void a(String str, Object obj, Object obj2) {
        y(b.DEBUG, str, new Object[]{obj, obj2}, null);
    }

    @Override // i6.a
    public void b(String str) {
        y(b.ERROR, str, null, null);
    }

    @Override // i6.a
    public void c(String str, Object obj, Object obj2) {
        y(b.TRACE, str, new Object[]{obj, obj2}, null);
    }

    @Override // i6.a
    public void d(String str, Object obj, Object obj2) {
        y(b.WARN, str, new Object[]{obj, obj2}, null);
    }

    @Override // i6.a
    public void debug(String str) {
        y(b.TRACE, str, null, null);
    }

    @Override // i6.a
    public void e(String str, Throwable th) {
        y(b.INFO, str, null, th);
    }

    @Override // i6.a
    public void error(String str, Throwable th) {
        y(b.ERROR, str, null, th);
    }

    @Override // i6.a
    public void f(String str, Throwable th) {
        y(b.WARN, str, null, th);
    }

    @Override // i6.a
    public void g(String str, Throwable th) {
        y(b.TRACE, str, null, th);
    }

    @Override // i6.a
    public String getName() {
        return this.f48578b;
    }

    @Override // i6.a
    public void h(String str, Object obj, Object obj2) {
        y(b.INFO, str, new Object[]{obj, obj2}, null);
    }

    @Override // i6.a
    public void i(String str, Object obj) {
        y(b.INFO, str, new Object[]{obj}, null);
    }

    @Override // i6.a
    public void j(String str, Object obj) {
        y(b.WARN, str, new Object[]{obj}, null);
    }

    @Override // i6.a
    public void k(String str, Object obj, Object obj2) {
        y(b.ERROR, str, new Object[]{obj, obj2}, null);
    }

    @Override // i6.a
    public void l(String str, Object obj) {
        y(b.DEBUG, str, new Object[]{obj}, null);
    }

    @Override // i6.a
    public void m(String str, Object obj) {
        y(b.ERROR, str, new Object[]{obj}, null);
    }

    @Override // i6.a
    public void n(String str) {
        y(b.INFO, str, null, null);
    }

    @Override // i6.a
    public void o(String str) {
        y(b.TRACE, str, null, null);
    }

    @Override // i6.a
    public boolean p() {
        return true;
    }

    @Override // i6.a
    public boolean q() {
        return true;
    }

    @Override // i6.a
    public void r(String str, Object... objArr) {
        y(b.WARN, str, objArr, null);
    }

    @Override // i6.a
    public boolean s() {
        return true;
    }

    @Override // i6.a
    public void t(String str, Object... objArr) {
        y(b.DEBUG, str, objArr, null);
    }

    @Override // i6.a
    public void u(String str, Object... objArr) {
        y(b.TRACE, str, objArr, null);
    }

    @Override // i6.a
    public void v(String str, Object obj) {
        y(b.TRACE, str, new Object[]{obj}, null);
    }

    @Override // i6.a
    public void w(String str) {
        y(b.WARN, str, null, null);
    }

    @Override // i6.a
    public void debug(String str, Throwable th) {
        y(b.DEBUG, str, null, th);
    }
}
