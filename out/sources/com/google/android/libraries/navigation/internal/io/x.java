package com.google.android.libraries.navigation.internal.io;

import android.os.Process;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends Thread implements ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f26655a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.io.x");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ap f26656b;

    public x(final Runnable runnable, final ap apVar, final String str) {
        super(new Runnable() { // from class: com.google.android.libraries.navigation.internal.io.v
            @Override // java.lang.Runnable
            public final void run() {
                int iB = apVar.b();
                try {
                    Process.setThreadPriority(iB);
                } catch (SecurityException unused) {
                    x.b("Hey, you don't have permission to set thread " + str + " to " + iB);
                }
                runnable.run();
            }
        }, str);
        this.f26656b = apVar;
        try {
            ah.a(str, null);
        } catch (IllegalArgumentException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f26655a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 704)).o();
        }
        if (apVar == ap.CURRENT) {
            b("Cannot start a GmmThread as Threads.CURRENT");
        }
        if (apVar.b() < 0) {
            b(com.google.android.libraries.navigation.internal.b.b.g(str, "Hey, don't create a thread (", ") with an android thread priority having a lower number than the UI thread's priority of 0"));
        }
    }

    public static void b(String str) {
        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f26655a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalArgumentException(str))).F((char) 705)).o();
    }

    @Override // com.google.android.libraries.navigation.internal.io.ao
    public final ap a() {
        return this.f26656b;
    }
}
