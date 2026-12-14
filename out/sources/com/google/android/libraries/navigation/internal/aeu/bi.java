package com.google.android.libraries.navigation.internal.aeu;

import java.net.SocketAddress;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f18572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18574c;

    public bi(List list) {
        this.f18572a = list;
    }

    public final SocketAddress a() {
        return (SocketAddress) ((com.google.android.libraries.navigation.internal.aer.z) this.f18572a.get(this.f18573b)).f18472b.get(this.f18574c);
    }

    public final void b() {
        this.f18573b = 0;
        this.f18574c = 0;
    }
}
