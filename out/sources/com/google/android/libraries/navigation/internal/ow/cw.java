package com.google.android.libraries.navigation.internal.ow;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
final class cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f30538a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f30539b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f30540c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f30541d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f30542e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f30543f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.ac f30544g = new cv(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ di f30545h;

    public cw(di diVar) {
        this.f30545h = diVar;
    }

    public final void a(Runnable runnable) {
        synchronized (this.f30538a) {
            this.f30539b.add(runnable);
        }
    }
}
