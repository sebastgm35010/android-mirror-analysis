package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e0 f43342b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Map<String, f0> f43343a = new HashMap();

    public static e0 a() {
        if (f43342b == null) {
            b();
        }
        return f43342b;
    }

    public static synchronized void b() {
        if (f43342b == null) {
            f43342b = new e0();
        }
    }

    public final f0 a(String str) {
        if (!this.f43343a.containsKey(str)) {
            this.f43343a.put(str, new f0());
        }
        return this.f43343a.get(str);
    }

    public f0 a(String str, long j7) {
        f0 f0VarA = a(str);
        f0VarA.a(j7);
        return f0VarA;
    }
}
