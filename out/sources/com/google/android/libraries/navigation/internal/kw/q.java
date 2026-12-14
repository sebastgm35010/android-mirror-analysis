package com.google.android.libraries.navigation.internal.kw;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q extends com.google.android.libraries.navigation.internal.kv.t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f28064b = new o();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.kv.y f28068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.kv.ac f28069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f28071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f28072i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f28066c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f28065a = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f28067d = new ArrayList();

    @Deprecated
    q() {
        new AtomicReference();
        this.f28070g = false;
        new p(Looper.getMainLooper());
        new WeakReference(null);
    }

    public static void h(@Nullable com.google.android.libraries.navigation.internal.kv.y yVar) {
        if (yVar instanceof com.google.android.libraries.navigation.internal.kv.v) {
            try {
                ((com.google.android.libraries.navigation.internal.kv.v) yVar).a();
            } catch (RuntimeException unused) {
            }
        }
    }

    @NonNull
    protected abstract com.google.android.libraries.navigation.internal.kv.y a(com.google.android.libraries.navigation.internal.kv.ac acVar);

    @Deprecated
    public final void g(com.google.android.libraries.navigation.internal.kv.ac acVar) {
        synchronized (this.f28066c) {
            try {
                if (!j()) {
                    i(a(acVar));
                    this.f28072i = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(com.google.android.libraries.navigation.internal.kv.y yVar) {
        synchronized (this.f28066c) {
            try {
                if (this.f28072i) {
                    h(yVar);
                    return;
                }
                j();
                com.google.android.libraries.navigation.internal.kz.ba.g(!j(), "Results have already been set");
                com.google.android.libraries.navigation.internal.kz.ba.g(true, "Result has already been consumed");
                this.f28068e = yVar;
                this.f28069f = yVar.a();
                this.f28065a.countDown();
                ArrayList arrayList = this.f28067d;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((s) arrayList.get(i7)).a();
                }
                this.f28067d.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j() {
        return this.f28065a.getCount() == 0;
    }

    @Deprecated
    protected q(Looper looper) {
        new AtomicReference();
        this.f28070g = false;
        new p(looper);
        new WeakReference(null);
    }

    protected q(@Nullable com.google.android.libraries.navigation.internal.kv.s sVar) {
        new AtomicReference();
        this.f28070g = false;
        new p(sVar.a());
        new WeakReference(sVar);
    }
}
