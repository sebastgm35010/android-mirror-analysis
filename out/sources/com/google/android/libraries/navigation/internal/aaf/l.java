package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* JADX INFO: loaded from: classes4.dex */
final class l implements LifecycleOwner {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f6992e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LifecycleRegistry f6993a = new LifecycleRegistry(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6994b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ya.br f6995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.vg.e f6996d;

    public final void a() {
        com.google.android.libraries.navigation.internal.aad.ah.a().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f6991a.f6993a.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            }
        });
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public final Lifecycle getLifecycle() {
        return this.f6993a;
    }
}
