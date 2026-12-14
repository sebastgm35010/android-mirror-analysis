package com.google.android.libraries.navigation.internal.lw;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28595a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f28596b = new q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f28598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Object f28599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Exception f28600f;

    private final void l() {
        boolean z6;
        String strConcat;
        if (this.f28597c) {
            synchronized (this.f28595a) {
                z6 = this.f28597c;
            }
            if (!z6) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excB = b();
            if (excB != null) {
                strConcat = "failure";
            } else if (d()) {
                strConcat = "result ".concat(String.valueOf(c()));
            } else {
                strConcat = this.f28598d ? "cancellation" : "unknown issue";
            }
        }
    }

    private final void m() {
        synchronized (this.f28595a) {
            try {
                if (this.f28597c) {
                    this.f28596b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    @NonNull
    public final o a(@NonNull Executor executor, @NonNull a aVar) {
        u uVar = new u();
        this.f28596b.a(new c(w.a(executor), aVar, uVar));
        m();
        return uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    @Nullable
    public final Exception b() {
        Exception exc;
        synchronized (this.f28595a) {
            exc = this.f28600f;
        }
        return exc;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    public final Object c() {
        Object obj;
        synchronized (this.f28595a) {
            try {
                ba.g(this.f28597c, "Task is not yet complete");
                if (this.f28598d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f28600f;
                if (exc != null) {
                    throw new n(exc);
                }
                obj = this.f28599e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    public final boolean d() {
        boolean z6;
        synchronized (this.f28595a) {
            try {
                z6 = false;
                if (this.f28597c && !this.f28598d && this.f28600f == null) {
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    @NonNull
    public final void e(@NonNull Executor executor, @NonNull g gVar) {
        this.f28596b.a(new f(w.a(executor), gVar));
        m();
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    @NonNull
    public final void f(@NonNull j jVar) {
        g(t.f28594a, jVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    @NonNull
    public final void g(@NonNull Executor executor, @NonNull j jVar) {
        this.f28596b.a(new i(w.a(executor), jVar));
        m();
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    @NonNull
    public final void h(@NonNull m mVar) {
        i(t.f28594a, mVar);
    }

    @Override // com.google.android.libraries.navigation.internal.lw.o
    @NonNull
    public final void i(@NonNull Executor executor, @NonNull m mVar) {
        this.f28596b.a(new l(w.a(executor), mVar));
        m();
    }

    public final void j(@NonNull Exception exc) {
        ba.k(exc, "Exception must not be null");
        synchronized (this.f28595a) {
            l();
            this.f28597c = true;
            this.f28600f = exc;
        }
        this.f28596b.b(this);
    }

    public final void k(@Nullable Object obj) {
        synchronized (this.f28595a) {
            l();
            this.f28597c = true;
            this.f28599e = obj;
        }
        this.f28596b.b(this);
    }
}
