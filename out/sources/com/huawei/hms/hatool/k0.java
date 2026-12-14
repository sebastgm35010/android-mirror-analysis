package com.huawei.hms.hatool;

import android.content.Context;
import android.util.Pair;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class k0 implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43413a = b.i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43416d;

    public k0(String str, String str2, String str3) {
        this.f43414b = str;
        this.f43415c = str2;
        this.f43416d = str3;
    }

    public final void a(String str, List<q> list) {
        Pair<String, String> pairA = u0.a(str);
        new t(list, (String) pairA.first, (String) pairA.second, this.f43416d).a();
    }

    @Override // java.lang.Runnable
    public void run() {
        y.c("hmsSdk", "eventReportTask is running");
        boolean zA = q0.a(this.f43413a);
        if (zA) {
            y.c("hmsSdk", "workKey is refresh,begin report all data");
            this.f43415c = "alltype";
        }
        try {
            try {
                try {
                    Map<String, List<q>> mapA = w.a(this.f43413a, this.f43414b, this.f43415c);
                    if (mapA.size() == 0) {
                        y.b("hmsSdk", "no have events to report: tag:%s : type:%s", this.f43414b, this.f43415c);
                        if ("alltype".equals(this.f43415c)) {
                            g0.a(this.f43413a, "stat_v2_1", new String[0]);
                            g0.a(this.f43413a, "cached_v2_1", new String[0]);
                            return;
                        } else {
                            String strA = u0.a(this.f43414b, this.f43415c);
                            g0.a(this.f43413a, "stat_v2_1", strA);
                            g0.a(this.f43413a, "cached_v2_1", strA);
                            return;
                        }
                    }
                    for (Map.Entry<String, List<q>> entry : mapA.entrySet()) {
                        a(entry.getKey(), entry.getValue());
                    }
                    if ("alltype".equals(this.f43415c)) {
                        g0.a(this.f43413a, "stat_v2_1", new String[0]);
                        g0.a(this.f43413a, "cached_v2_1", new String[0]);
                    } else {
                        String strA2 = u0.a(this.f43414b, this.f43415c);
                        g0.a(this.f43413a, "stat_v2_1", strA2);
                        g0.a(this.f43413a, "cached_v2_1", strA2);
                    }
                    if (zA) {
                        y.c("hmsSdk", "refresh local key");
                        d0.f().b();
                    }
                } catch (IllegalArgumentException e7) {
                    y.e("hmsSdk", "readEventRecords handData IllegalArgumentException:" + e7.getMessage());
                    if ("alltype".equals(this.f43415c)) {
                        g0.a(this.f43413a, "stat_v2_1", new String[0]);
                        g0.a(this.f43413a, "cached_v2_1", new String[0]);
                    } else {
                        String strA3 = u0.a(this.f43414b, this.f43415c);
                        g0.a(this.f43413a, "stat_v2_1", strA3);
                        g0.a(this.f43413a, "cached_v2_1", strA3);
                    }
                }
            } catch (Exception e8) {
                y.e("hmsSdk", "readEventRecords handData Exception:" + e8.getMessage());
                if ("alltype".equals(this.f43415c)) {
                    g0.a(this.f43413a, "stat_v2_1", new String[0]);
                    g0.a(this.f43413a, "cached_v2_1", new String[0]);
                } else {
                    String strA4 = u0.a(this.f43414b, this.f43415c);
                    g0.a(this.f43413a, "stat_v2_1", strA4);
                    g0.a(this.f43413a, "cached_v2_1", strA4);
                }
            }
        } catch (Throwable th) {
            if ("alltype".equals(this.f43415c)) {
                g0.a(this.f43413a, "stat_v2_1", new String[0]);
                g0.a(this.f43413a, "cached_v2_1", new String[0]);
            } else {
                String strA5 = u0.a(this.f43414b, this.f43415c);
                g0.a(this.f43413a, "stat_v2_1", strA5);
                g0.a(this.f43413a, "cached_v2_1", strA5);
            }
            throw th;
        }
    }
}
