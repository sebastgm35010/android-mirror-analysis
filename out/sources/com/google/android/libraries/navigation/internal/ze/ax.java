package com.google.android.libraries.navigation.internal.ze;

import com.google.android.libraries.navigation.internal.yc.er;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ax extends az {
    public static av a(Iterable iterable) {
        return new av(true, er.n(iterable));
    }

    @SafeVarargs
    public static av b(bh... bhVarArr) {
        return new av(true, er.p(bhVarArr));
    }

    public static bh c(Iterable iterable) {
        return new v(er.n(iterable), true);
    }

    @SafeVarargs
    public static bh d(bh... bhVarArr) {
        return new v(er.p(bhVarArr), true);
    }

    public static bh e() {
        ba baVar = ba.f42319a;
        return baVar != null ? baVar : new ba();
    }

    public static bh f(Throwable th) {
        com.google.android.libraries.navigation.internal.ya.ar.q(th);
        return new bb(th);
    }

    public static bh g(Object obj) {
        return obj == null ? bc.f42320a : new bc(obj);
    }

    public static bh h(bh bhVar) {
        if (bhVar.isDone()) {
            return bhVar;
        }
        aw awVar = new aw(bhVar);
        bhVar.l(awVar, ac.INSTANCE);
        return awVar;
    }

    public static bh i(Callable callable, Executor executor) {
        cg cgVar = new cg(callable);
        executor.execute(cgVar);
        return cgVar;
    }

    public static bh j(s sVar, Executor executor) {
        cg cgVar = new cg(sVar);
        executor.execute(cgVar);
        return cgVar;
    }

    public static bh k(bh bhVar, long j7, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (bhVar.isDone()) {
            return bhVar;
        }
        cd cdVar = new cd(bhVar);
        cb cbVar = new cb(cdVar);
        cdVar.f42357b = scheduledExecutorService.schedule(cbVar, j7, timeUnit);
        bhVar.l(cbVar, ac.INSTANCE);
        return cdVar;
    }

    public static Object l(Future future) throws ExecutionException {
        com.google.android.libraries.navigation.internal.ya.ar.o(future.isDone(), "Future was expected to be done: %s", future);
        return ci.a(future);
    }

    public static void m(bh bhVar, as asVar, Executor executor) {
        bhVar.l(new at(bhVar, asVar), executor);
    }

    public static void n(bh bhVar, Future future) {
        if (bhVar instanceof d) {
            ((d) bhVar).o(future);
        } else {
            if (bhVar == null || !bhVar.isCancelled() || future == null) {
                return;
            }
            future.cancel(false);
        }
    }
}
