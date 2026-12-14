package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map<String, m> f43366b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static i f43367c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f43368a = new l();

    public static i c() {
        if (f43367c == null) {
            d();
        }
        return f43367c;
    }

    public static synchronized void d() {
        if (f43367c == null) {
            f43367c = new i();
        }
    }

    public m a(String str) {
        return f43366b.get(str);
    }

    public l b() {
        return this.f43368a;
    }

    public Set<String> a() {
        return f43366b.keySet();
    }

    public void a(String str, m mVar) {
        f43366b.put(str, mVar);
    }
}
