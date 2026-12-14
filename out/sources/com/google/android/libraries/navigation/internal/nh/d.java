package com.google.android.libraries.navigation.internal.nh;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bc;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends s implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ab f29278a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CallbackToFutureAdapter.Completer f29279b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bh f29280d;

    d() {
        super(f29278a);
        this.f29279b = null;
        this.f29280d = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: com.google.android.libraries.navigation.internal.nh.b
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                d dVar = this.f29277a;
                synchronized (dVar) {
                    dVar.f29279b = completer;
                }
                return "valueFuture";
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.nh.a
    public final synchronized Object a() {
        try {
        } catch (ExecutionException e7) {
            throw new IllegalStateException(e7);
        }
        return ax.l(this.f29280d);
    }

    @Override // com.google.android.libraries.navigation.internal.nh.a
    public final void b(com.google.android.libraries.navigation.internal.sh.n nVar, Executor executor) {
        super.p(nVar, executor);
    }

    @Override // com.google.android.libraries.navigation.internal.nh.a
    public final void c(com.google.android.libraries.navigation.internal.sh.n nVar) {
        super.s(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nh.s
    public final synchronized bh d() {
        return ax.h(this.f29280d);
    }

    final bh e() {
        synchronized (this) {
            ar.k(this.f29280d.isDone());
        }
        super.r();
        k kVar = (k) this.f29303c.get();
        ArrayList arrayList = new ArrayList();
        while (true) {
            final aa aaVar = (aa) kVar.f29292a.poll();
            if (aaVar == null) {
                return ax.a(arrayList).a(new Callable() { // from class: com.google.android.libraries.navigation.internal.nh.j
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return null;
                    }
                }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
            }
            arrayList.add(CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: com.google.android.libraries.navigation.internal.nh.w
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                    final aa aaVar2 = aaVar;
                    completer.addCancellationListener(new Runnable() { // from class: com.google.android.libraries.navigation.internal.nh.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            aaVar2.a();
                        }
                    }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                    final s sVar = this;
                    aaVar2.f29271a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.nh.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            aa aaVar3 = aaVar2;
                            bh bhVar = bc.f42320a;
                            if (!aaVar3.f29274d) {
                                s sVar2 = sVar;
                                sVar2.q(true);
                                try {
                                    bh bhVarA = aaVar3.f29273c.a(aaVar3.f29272b, sVar2);
                                    sVar2.q(false);
                                    bhVar = bhVarA;
                                } catch (Throwable th) {
                                    sVar2.q(false);
                                    throw th;
                                }
                            }
                            ax.m(bhVar, new z(completer), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                        }
                    });
                    return "dispatch";
                }
            }));
        }
    }

    final synchronized Object f(Object obj) {
        Object obj2;
        try {
            CallbackToFutureAdapter.Completer completer = this.f29279b;
            if (completer != null) {
                completer.set(obj);
                obj2 = null;
                this.f29279b = null;
            } else {
                Object objA = a();
                this.f29280d = ax.g(obj);
                obj2 = objA;
            }
        } catch (Throwable th) {
            throw th;
        }
        return obj2;
    }

    public d(byte[] bArr) {
        super(f29278a);
        this.f29279b = null;
        this.f29280d = ax.g(GrsBaseInfo.CountryCodeSource.UNKNOWN);
    }
}
