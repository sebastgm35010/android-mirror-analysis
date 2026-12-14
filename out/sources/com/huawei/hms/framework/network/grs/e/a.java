package com.huawei.hms.framework.network.grs.e;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.g.d;
import com.huawei.hms.framework.network.grs.g.h;
import com.huawei.hms.framework.network.grs.h.e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f43218f = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Map<String, Map<String, String>>> f43219a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Long> f43220b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f43221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f43222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f43223e;

    public a(c cVar, c cVar2, h hVar) {
        this.f43222d = cVar2;
        this.f43221c = cVar;
        this.f43223e = hVar;
        hVar.a(this);
    }

    public c a() {
        return this.f43221c;
    }

    public h b() {
        return this.f43223e;
    }

    public c c() {
        return this.f43222d;
    }

    public Map<String, String> a(GrsBaseInfo grsBaseInfo, String str, b bVar, Context context) {
        Map<String, Map<String, String>> map = this.f43219a.get(grsBaseInfo.getGrsParasKey(true, true, context));
        if (map == null || map.isEmpty()) {
            return new HashMap();
        }
        a(grsBaseInfo, bVar, context, str);
        return map.get(str);
    }

    public void b(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        String strA = this.f43221c.a(grsParasKey, "");
        String strA2 = this.f43221c.a(grsParasKey + "time", "0");
        long j7 = 0;
        if (!TextUtils.isEmpty(strA2) && strA2.matches("\\d+")) {
            try {
                j7 = Long.parseLong(strA2);
            } catch (NumberFormatException e7) {
                Logger.w(f43218f, "convert urlParamKey from String to Long catch NumberFormatException.", e7);
            }
        }
        this.f43219a.put(grsParasKey, com.huawei.hms.framework.network.grs.a.a(strA));
        this.f43220b.put(grsParasKey, Long.valueOf(j7));
        a(grsBaseInfo, grsParasKey, context);
    }

    public void a(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        this.f43221c.b(grsParasKey + "time", "0");
        this.f43220b.remove(grsParasKey + "time");
        this.f43219a.remove(grsParasKey);
        this.f43223e.a(grsParasKey);
    }

    private void a(GrsBaseInfo grsBaseInfo, b bVar, Context context, String str) {
        Long l6 = this.f43220b.get(grsBaseInfo.getGrsParasKey(true, true, context));
        if (e.a(l6)) {
            bVar.a(2);
            return;
        }
        if (e.a(l6, 300000L)) {
            this.f43223e.a(new com.huawei.hms.framework.network.grs.g.k.c(grsBaseInfo, context), null, str, this.f43222d);
        }
        bVar.a(1);
    }

    public void a(GrsBaseInfo grsBaseInfo, d dVar, Context context, com.huawei.hms.framework.network.grs.g.k.c cVar) {
        if (dVar.f() == 2) {
            Logger.w(f43218f, "update cache from server failed");
            return;
        }
        if (cVar.d().size() != 0) {
            this.f43221c.b("geoipCountryCode", dVar.j());
            this.f43221c.b("geoipCountryCodetime", dVar.a());
            return;
        }
        String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
        if (dVar.m()) {
            this.f43219a.put(grsParasKey, com.huawei.hms.framework.network.grs.a.a(this.f43221c.a(grsParasKey, "")));
        } else {
            this.f43221c.b(grsParasKey, dVar.j());
            this.f43219a.put(grsParasKey, com.huawei.hms.framework.network.grs.a.a(dVar.j()));
        }
        if (!TextUtils.isEmpty(dVar.e())) {
            this.f43221c.b(grsParasKey + HttpHeaders.ETAG, dVar.e());
        }
        this.f43221c.b(grsParasKey + "time", dVar.a());
        this.f43220b.put(grsParasKey, Long.valueOf(Long.parseLong(dVar.a())));
    }

    private void a(GrsBaseInfo grsBaseInfo, String str, Context context) {
        if (e.a(this.f43220b.get(str), 300000L)) {
            this.f43223e.a(new com.huawei.hms.framework.network.grs.g.k.c(grsBaseInfo, context), null, null, this.f43222d);
        }
    }
}
