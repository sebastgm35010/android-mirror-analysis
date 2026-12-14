package com.google.android.libraries.navigation.internal.aeu;

import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f18743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18745c;

    public df(List list) {
        this.f18743a = list == null ? Collections.emptyList() : list;
    }

    public final int a() {
        List list = this.f18743a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final com.google.android.libraries.navigation.internal.aer.c b() {
        if (g()) {
            return ((com.google.android.libraries.navigation.internal.aer.z) this.f18743a.get(this.f18744b)).f18473c;
        }
        throw new IllegalStateException("Index is off the end of the address group list");
    }

    public final SocketAddress c() {
        if (g()) {
            return (SocketAddress) ((com.google.android.libraries.navigation.internal.aer.z) this.f18743a.get(this.f18744b)).f18472b.get(this.f18745c);
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public final void d() {
        this.f18744b = 0;
        this.f18745c = 0;
    }

    public final void e(com.google.android.libraries.navigation.internal.yc.er erVar) {
        List listEmptyList = erVar;
        if (erVar == null) {
            listEmptyList = Collections.emptyList();
        }
        this.f18743a = listEmptyList;
        d();
    }

    public final boolean f() {
        if (!g()) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aer.z zVar = (com.google.android.libraries.navigation.internal.aer.z) this.f18743a.get(this.f18744b);
        int i7 = this.f18745c + 1;
        this.f18745c = i7;
        if (i7 < zVar.f18472b.size()) {
            return true;
        }
        int i8 = this.f18744b + 1;
        this.f18744b = i8;
        this.f18745c = 0;
        return i8 < this.f18743a.size();
    }

    public final boolean g() {
        return this.f18744b < this.f18743a.size();
    }

    public final boolean h(SocketAddress socketAddress) {
        for (int i7 = 0; i7 < this.f18743a.size(); i7++) {
            int iIndexOf = ((com.google.android.libraries.navigation.internal.aer.z) this.f18743a.get(i7)).f18472b.indexOf(socketAddress);
            if (iIndexOf != -1) {
                this.f18744b = i7;
                this.f18745c = iIndexOf;
                return true;
            }
        }
        return false;
    }
}
