package com.google.android.libraries.navigation.internal.ks;

import androidx.collection.ArrayMap;
import androidx.core.util.Pair;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static t f27818a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27820c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f27819b = new ArrayMap();

    private t() {
    }

    static synchronized t b() {
        try {
            if (f27818a == null) {
                f27818a = new t();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f27818a;
    }

    final synchronized a a() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f27819b.values());
            int i7 = this.f27820c;
            if (i7 > 0) {
                arrayList.add(new r(GrsBaseInfo.CountryCodeSource.UNKNOWN, 1002, i7));
                this.f27820c = 0;
            }
            this.f27819b.clear();
        } catch (Throwable th) {
            throw th;
        }
        return new a(arrayList);
    }

    final synchronized void c(r rVar) {
        Pair pair = new Pair(rVar.f27815a, Integer.valueOf(rVar.f27816b));
        r rVar2 = (r) this.f27819b.get(pair);
        if (rVar2 != null) {
            rVar2.f27817c = com.google.android.libraries.navigation.internal.yy.e.b(rVar2.f27817c, rVar.f27817c);
        } else if (this.f27819b.size() >= 100) {
            this.f27820c = com.google.android.libraries.navigation.internal.yy.e.b(this.f27820c, rVar.f27817c);
        } else {
            this.f27819b.put(pair, rVar);
        }
    }
}
