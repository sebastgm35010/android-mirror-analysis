package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {
    public static final e A(e eVar, Function2 function2) {
        return s.b(eVar, function2);
    }

    public static final i0 B(e eVar, n0 n0Var, e0 e0Var, Object obj) {
        return r.d(eVar, n0Var, e0Var, obj);
    }

    public static final e C(e eVar, Function3 function3) {
        return p.d(eVar, function3);
    }

    public static final i0 a(v vVar) {
        return r.a(vVar);
    }

    public static final e b(e eVar, int i7, c1.e eVar2) {
        return k.a(eVar, i7, eVar2);
    }

    public static final e d(Function2 function2) {
        return h.a(function2);
    }

    public static final e e(e eVar, Function3 function3) {
        return n.a(eVar, function3);
    }

    public static final Object f(e eVar, f fVar, Continuation continuation) {
        return n.b(eVar, fVar, continuation);
    }

    public static final e g(Function2 function2) {
        return h.b(function2);
    }

    public static final Object h(e eVar, Continuation continuation) {
        return j.a(eVar, continuation);
    }

    public static final Object i(e eVar, Function2 function2, Continuation continuation) {
        return j.b(eVar, function2, continuation);
    }

    public static final e j(e eVar, e eVar2, Function3 function3) {
        return t.b(eVar, eVar2, function3);
    }

    public static final e k(e eVar, e eVar2, e eVar3, Function4 function4) {
        return t.c(eVar, eVar2, eVar3, function4);
    }

    public static final e l(e eVar) {
        return l.a(eVar);
    }

    public static final e m(e eVar, Function2 function2) {
        return o.a(eVar, function2);
    }

    public static final Object n(f fVar, c1.v vVar, Continuation continuation) {
        return i.b(fVar, vVar, continuation);
    }

    public static final Object o(f fVar, e eVar, Continuation continuation) {
        return j.c(fVar, eVar, continuation);
    }

    public static final void p(f fVar) {
        m.a(fVar);
    }

    public static final e q(e eVar) {
        return s.a(eVar);
    }

    public static final Object r(e eVar, Continuation continuation) {
        return q.a(eVar, continuation);
    }

    public static final Object s(e eVar, Function2 function2, Continuation continuation) {
        return q.b(eVar, function2, continuation);
    }

    public static final e t(Function2 function2) {
        return h.c(function2);
    }

    public static final e u(e eVar, e eVar2, Function3 function3) {
        return t.d(eVar, eVar2, function3);
    }

    public static final e v(Object obj) {
        return h.d(obj);
    }

    public static final z1 w(e eVar, n0 n0Var) {
        return j.d(eVar, n0Var);
    }

    public static final e x(e eVar, Function2 function2) {
        return p.a(eVar, function2);
    }

    public static final e y(Iterable iterable) {
        return p.b(iterable);
    }

    public static final e z(e... eVarArr) {
        return p.c(eVarArr);
    }
}
