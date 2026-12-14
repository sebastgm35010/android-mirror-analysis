package com.google.android.libraries.navigation.internal.lw;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28589a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f28590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28591c;

    public final void a(@NonNull p pVar) {
        synchronized (this.f28589a) {
            try {
                if (this.f28590b == null) {
                    this.f28590b = new ArrayDeque();
                }
                this.f28590b.add(pVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(@NonNull o oVar) {
        p pVar;
        synchronized (this.f28589a) {
            if (this.f28590b != null && !this.f28591c) {
                this.f28591c = true;
                while (true) {
                    synchronized (this.f28589a) {
                        try {
                            pVar = (p) this.f28590b.poll();
                            if (pVar == null) {
                                this.f28591c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    pVar.a(oVar);
                }
            }
        }
    }
}
