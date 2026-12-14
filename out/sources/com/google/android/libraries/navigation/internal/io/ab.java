package com.google.android.libraries.navigation.internal.io;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f26561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f26562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f26563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f26564d;

    public ab(Executor executor) {
        this(executor, false);
    }

    public final void a() {
        synchronized (this.f26562b) {
            this.f26564d = true;
        }
    }

    public final void b() {
        if (this.f26564d) {
            synchronized (this.f26562b) {
                while (!this.f26563c.isEmpty()) {
                    try {
                        er erVarO = er.o(this.f26563c);
                        this.f26563c.clear();
                        nk it = erVarO.iterator();
                        while (it.hasNext()) {
                            this.f26561a.execute((Runnable) it.next());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f26564d = false;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (!this.f26564d) {
            this.f26561a.execute(runnable);
            return;
        }
        synchronized (this.f26562b) {
            try {
                if (this.f26564d) {
                    this.f26563c.add(runnable);
                } else {
                    this.f26561a.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ab(Executor executor, boolean z6) {
        this.f26562b = new Object();
        this.f26563c = new ArrayList();
        ar.q(executor);
        this.f26561a = executor;
        this.f26564d = z6;
    }
}
