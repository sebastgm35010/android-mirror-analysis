package com.google.android.libraries.navigation.internal.aeu;

import java.net.SocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
final class cq extends com.google.android.libraries.navigation.internal.aer.bz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SocketAddress f18683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f18684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Collection f18685c;

    public cq(SocketAddress socketAddress, String str) {
        this.f18683a = socketAddress;
        this.f18684b = str;
        this.f18685c = Collections.singleton(socketAddress.getClass());
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bt
    public final com.google.android.libraries.navigation.internal.aer.by a(URI uri, com.google.android.libraries.navigation.internal.aer.br brVar) {
        return new cp(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bt
    public final String b() {
        return "directaddress";
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bz
    public final Collection c() {
        return this.f18685c;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bz
    protected final void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bz
    protected final void e() {
    }
}
