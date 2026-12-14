package com.google.android.libraries.navigation.internal.aer;

import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SocketAddress f18307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InetSocketAddress f18308d;

    public final ac a() {
        return new ac(this.f18307c, this.f18308d, this.f18305a, this.f18306b);
    }

    public final void b(SocketAddress socketAddress) {
        com.google.android.libraries.navigation.internal.ya.ar.r(socketAddress, "proxyAddress");
        this.f18307c = socketAddress;
    }

    public final void c(InetSocketAddress inetSocketAddress) {
        com.google.android.libraries.navigation.internal.ya.ar.r(inetSocketAddress, "targetAddress");
        this.f18308d = inetSocketAddress;
    }
}
