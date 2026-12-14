package com.huawei.hianalytics.mn.no.tu;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class mn {
    private static mn mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private volatile Map<String, no> f43008no = new HashMap();

    private mn() {
    }

    public static mn mn() {
        if (mn == null) {
            no();
        }
        return mn;
    }

    private no no(String str) {
        if (!this.f43008no.containsKey(str)) {
            this.f43008no.put(str, new no());
        }
        return this.f43008no.get(str);
    }

    private static synchronized void no() {
        if (mn == null) {
            mn = new mn();
        }
    }

    public final no mn(String str, long j7) {
        no noVarNo = no(str);
        noVarNo.mn(j7);
        return noVarNo;
    }

    public final void mn(String str) {
        no(str).op();
    }
}
