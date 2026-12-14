package com.google.android.libraries.navigation.internal.dk;

import com.google.android.libraries.navigation.internal.ye.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f22767a = j.e("com.google.android.libraries.navigation.internal.dk.d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f22768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f22769c;

    public d(Executor executor) {
        this.f22769c = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(final com.google.android.libraries.navigation.internal.ru.c cVar) {
        this.f22769c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.dk.b
            @Override // java.lang.Runnable
            public final void run() {
                c cVar2 = this.f22765a.f22768b;
                if (cVar2 != null) {
                    cVar2.l();
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(final boolean z6) {
        this.f22769c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.dk.a
            @Override // java.lang.Runnable
            public final void run() {
                c cVar = this.f22763a.f22768b;
                if (cVar != null) {
                    cVar.m();
                }
            }
        });
    }
}
