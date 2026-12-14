package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class el implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ em f18823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ en f18824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f18825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ eo f18826d;

    public el(eo eoVar, em emVar, en enVar, Object obj) {
        this.f18823a = emVar;
        this.f18824b = enVar;
        this.f18825c = obj;
        this.f18826d = eoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f18826d) {
            try {
                if (this.f18823a.f18828b == 0) {
                    try {
                        this.f18824b.b(this.f18825c);
                        this.f18826d.f18831a.remove(this.f18824b);
                        if (this.f18826d.f18831a.isEmpty()) {
                            this.f18826d.f18832b.shutdown();
                            this.f18826d.f18832b = null;
                        }
                    } catch (Throwable th) {
                        this.f18826d.f18831a.remove(this.f18824b);
                        if (this.f18826d.f18831a.isEmpty()) {
                            this.f18826d.f18832b.shutdown();
                            this.f18826d.f18832b = null;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
