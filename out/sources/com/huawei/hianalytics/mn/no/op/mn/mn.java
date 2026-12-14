package com.huawei.hianalytics.mn.no.op.mn;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class mn {
    static Map<String, qr> mn = new HashMap();
    private static mn op;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private pq f42972no = new pq();

    private mn() {
    }

    public static mn mn() {
        if (op == null) {
            pq();
        }
        return op;
    }

    private static synchronized void pq() {
        if (op == null) {
            op = new mn();
        }
    }

    public final Set<String> no() {
        return mn.keySet();
    }

    public final pq op() {
        return this.f42972no;
    }

    public final qr mn(String str) {
        return mn.get(str);
    }

    public final void mn(String str, qr qrVar) {
        mn.put(str, qrVar);
    }
}
