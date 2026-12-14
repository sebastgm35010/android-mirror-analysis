package com.google.android.libraries.navigation.internal.aer;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18471a = new b("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f18472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f18473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18474d;

    public z(SocketAddress socketAddress) {
        this(socketAddress, c.f18396a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (this.f18472b.size() != zVar.f18472b.size()) {
            return false;
        }
        for (int i7 = 0; i7 < this.f18472b.size(); i7++) {
            if (!((SocketAddress) this.f18472b.get(i7)).equals(zVar.f18472b.get(i7))) {
                return false;
            }
        }
        return this.f18473c.equals(zVar.f18473c);
    }

    public final int hashCode() {
        return this.f18474d;
    }

    public final String toString() {
        c cVar = this.f18473c;
        return "[" + String.valueOf(this.f18472b) + "/" + String.valueOf(cVar) + "]";
    }

    public z(SocketAddress socketAddress, c cVar) {
        this(Collections.singletonList(socketAddress), cVar);
    }

    public z(List list, c cVar) {
        com.google.android.libraries.navigation.internal.ya.ar.b(!list.isEmpty(), "addrs is empty");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f18472b = listUnmodifiableList;
        com.google.android.libraries.navigation.internal.ya.ar.r(cVar, "attrs");
        this.f18473c = cVar;
        this.f18474d = listUnmodifiableList.hashCode();
    }
}
