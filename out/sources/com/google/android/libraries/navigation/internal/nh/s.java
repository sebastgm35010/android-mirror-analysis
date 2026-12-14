package com.google.android.libraries.navigation.internal.nh;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ab f29301a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThreadLocal f29303c = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReadWriteLock f29302b = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f29304d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ThreadLocal f29305e = new r();

    public s(ab abVar) {
        this.f29301a = abVar;
    }

    private final void c(u uVar, Executor executor) {
        ar.q(uVar);
        ar.q(executor);
        this.f29302b.writeLock().lock();
        try {
            if (this.f29304d.containsKey(uVar)) {
                throw new IllegalArgumentException("Observer already added");
            }
            this.f29304d.put(uVar, new aa(uVar, executor, this.f29301a));
            this.f29302b.writeLock().unlock();
            k();
        } catch (Throwable th) {
            this.f29302b.writeLock().unlock();
            throw th;
        }
    }

    protected abstract bh d();

    protected void k() {
    }

    protected final void o(u uVar, Executor executor) {
        u();
        this.f29302b.writeLock().lock();
        try {
            c(uVar, executor);
            aa aaVar = (aa) this.f29304d.get(uVar);
            this.f29302b.writeLock().unlock();
            if (!d().isDone() || aaVar == null) {
                return;
            }
            aaVar.b(this);
        } catch (Throwable th) {
            this.f29302b.writeLock().unlock();
            throw th;
        }
    }

    protected final void p(u uVar, Executor executor) {
        u();
        c(uVar, executor);
    }

    final void q(boolean z6) {
        this.f29305e.set(Boolean.valueOf(z6));
    }

    public final void r() {
        ar.k(!((Boolean) this.f29305e.get()).booleanValue());
        this.f29302b.readLock().lock();
        try {
            ArrayList arrayList = null;
            for (Map.Entry entry : this.f29304d.entrySet()) {
                u uVar = (u) entry.getKey();
                if (uVar instanceof ad) {
                    ar.k(true);
                    ad adVar = (ad) uVar;
                    u uVar2 = (u) adVar.f29276a.get();
                    if ((uVar2 != null ? ad.b(uVar2) : null) == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(adVar);
                    }
                }
                ((k) this.f29303c.get()).f29292a.offer((aa) entry.getValue());
            }
            this.f29302b.readLock().unlock();
            if (arrayList != null) {
                this.f29302b.writeLock().lock();
                try {
                    this.f29304d.keySet().removeAll(arrayList);
                    this.f29302b.writeLock().unlock();
                    k();
                } catch (Throwable th) {
                    this.f29302b.writeLock().unlock();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            this.f29302b.readLock().unlock();
            throw th2;
        }
    }

    protected final void s(u uVar) {
        ar.q(uVar);
        this.f29302b.writeLock().lock();
        try {
            aa aaVar = (aa) this.f29304d.get(uVar);
            if (aaVar == null) {
                throw new IllegalArgumentException("removeObserver can only be called after addObserver is called");
            }
            aaVar.a();
            this.f29304d.remove(uVar);
            this.f29302b.writeLock().unlock();
            k();
        } catch (Throwable th) {
            this.f29302b.writeLock().unlock();
            throw th;
        }
    }

    public final int t() {
        this.f29302b.readLock().lock();
        try {
            return this.f29304d.size();
        } finally {
            this.f29302b.readLock().unlock();
        }
    }

    protected void u() {
    }
}
