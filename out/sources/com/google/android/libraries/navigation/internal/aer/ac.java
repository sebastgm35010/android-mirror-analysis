package com.google.android.libraries.navigation.internal.aer;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends cc {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InetSocketAddress f18309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SocketAddress f18310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18312d;

    public ac(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        com.google.android.libraries.navigation.internal.ya.ar.r(socketAddress, "proxyAddress");
        com.google.android.libraries.navigation.internal.ya.ar.r(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            com.google.android.libraries.navigation.internal.ya.ar.o(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.f18310b = socketAddress;
        this.f18309a = inetSocketAddress;
        this.f18311c = str;
        this.f18312d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f18310b, acVar.f18310b) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18309a, acVar.f18309a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18311c, acVar.f18311c) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18312d, acVar.f18312d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18310b, this.f18309a, this.f18311c, this.f18312d});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("proxyAddr", this.f18310b);
        akVarB.g("targetAddr", this.f18309a);
        akVarB.g("username", this.f18311c);
        return akVarB.e("hasPassword", this.f18312d != null).toString();
    }
}
