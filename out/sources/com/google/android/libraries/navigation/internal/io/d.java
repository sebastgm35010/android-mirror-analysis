package com.google.android.libraries.navigation.internal.io;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f26631b;

    public d(int i7, Runnable runnable) {
        ar.a(i7 > 0);
        this.f26630a = i7;
        this.f26631b = runnable;
    }

    public final void a() {
        synchronized (this) {
            try {
                int i7 = this.f26630a;
                if (i7 <= 0) {
                    return;
                }
                int i8 = i7 - 1;
                this.f26630a = i8;
                if (i8 == 0) {
                    this.f26631b.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
