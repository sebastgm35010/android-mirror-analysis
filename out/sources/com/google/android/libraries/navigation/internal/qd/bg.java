package com.google.android.libraries.navigation.internal.qd;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AtomicInteger f33362a = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    AtomicInteger f33363b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    AtomicInteger f33364c = new AtomicInteger();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    AtomicInteger f33365d = new AtomicInteger();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    AtomicInteger f33366e = new AtomicInteger();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    AtomicInteger f33367f = new AtomicInteger();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    AtomicInteger f33368g = new AtomicInteger();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    AtomicInteger f33369h = new AtomicInteger();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    AtomicInteger f33370i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    AtomicInteger f33371j = new AtomicInteger();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    AtomicInteger f33372k = new AtomicInteger();

    public final String toString() {
        return "Items loaded from sql disk cache: " + this.f33362a.get() + ", items loaded from offroad: " + this.f33363b.get() + ", items requested from network: " + this.f33364c.get() + ", items from resourceManager's cache: " + this.f33365d.get() + ", items received from network: " + this.f33366e.get() + ", items failed from network: " + this.f33367f.get() + ", total items requested: " + this.f33368g.get() + ", items requested but had null url: " + this.f33369h.get() + ", total items notified: " + this.f33370i.get() + ", futures completed: " + this.f33371j.get() + ", futures failed: " + this.f33372k.get();
    }
}
