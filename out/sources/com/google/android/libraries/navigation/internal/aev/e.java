package com.google.android.libraries.navigation.internal.aev;

import com.google.android.libraries.navigation.internal.aer.z;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String[] f18875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f18876b;

    public e(z zVar) {
        ar.r(zVar, "eag");
        this.f18875a = new String[zVar.f18472b.size()];
        Iterator it = zVar.f18472b.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            this.f18875a[i7] = ((SocketAddress) it.next()).toString();
            i7++;
        }
        Arrays.sort(this.f18875a);
        this.f18876b = Arrays.hashCode(this.f18875a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (eVar.f18876b == this.f18876b) {
            String[] strArr = eVar.f18875a;
            String[] strArr2 = this.f18875a;
            if (strArr.length == strArr2.length) {
                return Arrays.equals(strArr, strArr2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f18876b;
    }

    public final String toString() {
        return Arrays.toString(this.f18875a);
    }
}
