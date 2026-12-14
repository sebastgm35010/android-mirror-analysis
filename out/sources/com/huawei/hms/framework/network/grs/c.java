package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.g.h;
import com.huawei.hms.framework.network.grs.g.i;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f43202i = "c";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ExecutorService f43203j = ExecutorsUtils.newSingleThreadExecutor("GRS_GrsClient-Init");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static AtomicInteger f43204k = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GrsBaseInfo f43205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f43206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f43207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.a f43208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.c f43209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.c f43210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.a f43211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FutureTask<Boolean> f43212h;

    class a implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f43213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GrsBaseInfo f43214b;

        a(Context context, GrsBaseInfo grsBaseInfo) {
            this.f43213a = context;
            this.f43214b = grsBaseInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            c.this.f43207c = new h();
            c.this.f43209e = new com.huawei.hms.framework.network.grs.e.c(this.f43213a, GrsApp.getInstance().getBrand("_") + "share_pre_grs_conf_");
            c.this.f43210f = new com.huawei.hms.framework.network.grs.e.c(this.f43213a, GrsApp.getInstance().getBrand("_") + "share_pre_grs_services_");
            c cVar = c.this;
            cVar.f43208d = new com.huawei.hms.framework.network.grs.e.a(cVar.f43209e, c.this.f43210f, c.this.f43207c);
            c cVar2 = c.this;
            cVar2.f43211g = new com.huawei.hms.framework.network.grs.a(cVar2.f43205a, c.this.f43208d, c.this.f43207c, c.this.f43210f);
            if (c.f43204k.incrementAndGet() <= 2 || com.huawei.hms.framework.network.grs.f.b.a(this.f43213a.getPackageName(), c.this.f43205a) == null) {
                new com.huawei.hms.framework.network.grs.f.b(this.f43213a, this.f43214b, true).a(this.f43214b);
            }
            String strC = new com.huawei.hms.framework.network.grs.g.k.c(this.f43214b, this.f43213a).c();
            Logger.v(c.f43202i, "scan serviceSet is:" + strC);
            String strA = c.this.f43210f.a("services", "");
            String strA2 = i.a(strA, strC);
            if (!TextUtils.isEmpty(strA2)) {
                c.this.f43210f.b("services", strA2);
                Logger.i(c.f43202i, "postList is:" + StringUtils.anonymizeMessage(strA2));
                Logger.i(c.f43202i, "currentServices:" + StringUtils.anonymizeMessage(strA));
                if (!strA2.equals(strA)) {
                    c.this.f43207c.a(c.this.f43205a.getGrsParasKey(true, true, this.f43213a));
                    c.this.f43207c.a(new com.huawei.hms.framework.network.grs.g.k.c(this.f43214b, this.f43213a), (String) null, c.this.f43210f);
                }
            }
            c cVar3 = c.this;
            cVar3.a(cVar3.f43209e.a());
            c.this.f43208d.b(this.f43214b, this.f43213a);
            return Boolean.TRUE;
        }
    }

    c(Context context, GrsBaseInfo grsBaseInfo) {
        this.f43212h = null;
        this.f43206b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        a(grsBaseInfo);
        GrsBaseInfo grsBaseInfo2 = this.f43205a;
        FutureTask<Boolean> futureTask = new FutureTask<>(new a(this.f43206b, grsBaseInfo2));
        this.f43212h = futureTask;
        f43203j.execute(futureTask);
        Logger.i(f43202i, "GrsClient Instance is init, GRS SDK version: %s, GrsBaseInfoParam: app_name=%s, reg_country=%s, ser_country=%s, issue_country=%s", com.huawei.hms.framework.network.grs.h.a.a(), grsBaseInfo2.getAppName(), grsBaseInfo.getRegCountry(), grsBaseInfo.getSerCountry(), grsBaseInfo.getIssueCountry());
    }

    c(GrsBaseInfo grsBaseInfo) {
        this.f43212h = null;
        a(grsBaseInfo);
    }

    private boolean e() {
        String str;
        String str2;
        FutureTask<Boolean> futureTask = this.f43212h;
        if (futureTask == null) {
            return false;
        }
        try {
            return futureTask.get(8L, TimeUnit.SECONDS).booleanValue();
        } catch (InterruptedException e7) {
            e = e7;
            str = f43202i;
            str2 = "init compute task interrupted.";
            Logger.w(str, str2, e);
            return false;
        } catch (CancellationException unused) {
            Logger.i(f43202i, "init compute task canceled.");
            return false;
        } catch (ExecutionException e8) {
            e = e8;
            str = f43202i;
            str2 = "init compute task failed.";
            Logger.w(str, str2, e);
            return false;
        } catch (TimeoutException unused2) {
            Logger.w(f43202i, "init compute task timed out");
            return false;
        } catch (Exception e9) {
            e = e9;
            str = f43202i;
            str2 = "init compute task occur unknown Exception";
            Logger.w(str, str2, e);
            return false;
        }
    }

    boolean b() {
        GrsBaseInfo grsBaseInfo;
        Context context;
        if (!e() || (grsBaseInfo = this.f43205a) == null || (context = this.f43206b) == null) {
            return false;
        }
        this.f43208d.a(grsBaseInfo, context);
        return true;
    }

    String a(String str, String str2) {
        if (this.f43205a == null || str == null || str2 == null) {
            Logger.w(f43202i, "invalid para!");
            return null;
        }
        if (e()) {
            return this.f43211g.a(str, str2, this.f43206b);
        }
        return null;
    }

    Map<String, String> a(String str) {
        if (this.f43205a != null && str != null) {
            return e() ? this.f43211g.a(str, this.f43206b) : new HashMap();
        }
        Logger.w(f43202i, "invalid para!");
        return new HashMap();
    }

    void a() {
        if (e()) {
            String grsParasKey = this.f43205a.getGrsParasKey(true, true, this.f43206b);
            this.f43209e.a(grsParasKey);
            this.f43209e.a(grsParasKey + "time");
            this.f43209e.a(grsParasKey + HttpHeaders.ETAG);
            this.f43207c.a(grsParasKey);
        }
    }

    private void a(GrsBaseInfo grsBaseInfo) {
        try {
            this.f43205a = grsBaseInfo.m1769clone();
        } catch (CloneNotSupportedException e7) {
            Logger.w(f43202i, "GrsClient catch CloneNotSupportedException", e7);
            this.f43205a = grsBaseInfo.copy();
        }
    }

    void a(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        if (iQueryUrlsCallBack == null) {
            Logger.w(f43202i, "IQueryUrlsCallBack is must not null for process continue.");
            return;
        }
        if (this.f43205a == null || str == null) {
            iQueryUrlsCallBack.onCallBackFail(-6);
        } else if (e()) {
            this.f43211g.a(str, iQueryUrlsCallBack, this.f43206b);
        } else {
            Logger.i(f43202i, "grs init task has not completed.");
            iQueryUrlsCallBack.onCallBackFail(-7);
        }
    }

    void a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        if (iQueryUrlCallBack == null) {
            Logger.w(f43202i, "IQueryUrlCallBack is must not null for process continue.");
            return;
        }
        if (this.f43205a == null || str == null || str2 == null) {
            iQueryUrlCallBack.onCallBackFail(-6);
        } else if (e()) {
            this.f43211g.a(str, str2, iQueryUrlCallBack, this.f43206b);
        } else {
            Logger.i(f43202i, "grs init task has not completed.");
            iQueryUrlCallBack.onCallBackFail(-7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, ?> map) {
        if (map == null || map.isEmpty()) {
            Logger.v(f43202i, "sp's content is empty.");
            return;
        }
        for (String str : map.keySet()) {
            if (str.endsWith("time")) {
                String strA = this.f43209e.a(str, "");
                long j7 = 0;
                if (!TextUtils.isEmpty(strA) && strA.matches("\\d+")) {
                    try {
                        j7 = Long.parseLong(strA);
                    } catch (NumberFormatException e7) {
                        Logger.w(f43202i, "convert expire time from String to Long catch NumberFormatException.", e7);
                    }
                }
                if (!a(j7)) {
                    Logger.i(f43202i, "init interface auto clear some invalid sp's data.");
                    String strSubstring = str.substring(0, str.length() - 4);
                    String str2 = strSubstring + HttpHeaders.ETAG;
                    this.f43209e.a(strSubstring);
                    this.f43209e.a(str);
                    this.f43209e.a(str2);
                }
            }
        }
    }

    private boolean a(long j7) {
        return System.currentTimeMillis() - j7 <= 604800000;
    }

    boolean a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass() && (obj instanceof c)) {
            return this.f43205a.compare(((c) obj).f43205a);
        }
        return false;
    }
}
