package com.huawei.hms.framework.network.grs.local.model;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, c> f43326b = new ConcurrentHashMap(16);

    public c a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.f43326b.get(str);
        }
        Logger.w("ApplicationBean", "In getServing(String serviceName), the serviceName is Empty or null");
        return null;
    }

    public String b() {
        return this.f43325a;
    }

    public void a() {
        Map<String, c> map = this.f43326b;
        if (map != null) {
            map.clear();
        }
    }

    public void b(String str) {
        this.f43325a = str;
    }

    public void a(long j7) {
    }

    public void a(String str, c cVar) {
        if (TextUtils.isEmpty(str) || cVar == null) {
            return;
        }
        this.f43326b.put(str, cVar);
    }
}
