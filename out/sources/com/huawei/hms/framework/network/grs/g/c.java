package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f43255n = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GrsBaseInfo f43256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f43257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.huawei.hms.framework.network.grs.e.a f43258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f43259d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.huawei.hms.framework.network.grs.g.k.c f43265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.g.k.d f43266k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Future<d>> f43260e = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<d> f43261f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONArray f43262g = new JSONArray();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<String> f43263h = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<String> f43264i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f43267l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f43268m = 1;

    class a implements Callable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExecutorService f43269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.huawei.hms.framework.network.grs.e.c f43271c;

        a(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
            this.f43269a = executorService;
            this.f43270b = str;
            this.f43271c = cVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d call() {
            return c.this.b(this.f43269a, this.f43270b, this.f43271c);
        }
    }

    public c(com.huawei.hms.framework.network.grs.g.k.c cVar, com.huawei.hms.framework.network.grs.e.a aVar) {
        this.f43265j = cVar;
        this.f43256a = cVar.b();
        this.f43257b = cVar.a();
        this.f43258c = aVar;
        c();
        d();
    }

    private d b(d dVar) throws ExecutionException, InterruptedException, TimeoutException {
        String str;
        String str2;
        for (Map.Entry<String, Future<d>> entry : this.f43260e.entrySet()) {
            if (dVar != null && (dVar.o() || dVar.m())) {
                break;
            }
            try {
                dVar = entry.getValue().get(40000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e7) {
                e = e7;
                str = f43255n;
                str2 = "{checkResponse} when check result, find InterruptedException, check others";
                Logger.w(str, str2, e);
            } catch (CancellationException unused) {
                Logger.i(f43255n, "{checkResponse} when check result, find CancellationException, check others");
            } catch (ExecutionException e8) {
                e = e8;
                str = f43255n;
                str2 = "{checkResponse} when check result, find ExecutionException, check others";
                Logger.w(str, str2, e);
            } catch (TimeoutException unused2) {
                Logger.w(f43255n, "{checkResponse} when check result, find TimeoutException, cancel current request task");
                if (!entry.getValue().isCancelled()) {
                    entry.getValue().cancel(true);
                }
            }
        }
        return dVar;
    }

    private void c() {
        com.huawei.hms.framework.network.grs.g.k.d dVarA = com.huawei.hms.framework.network.grs.g.j.a.a(this.f43257b);
        if (dVarA == null) {
            Logger.w(f43255n, "g*s***_se****er_conf*** maybe has a big error");
            return;
        }
        a(dVarA);
        List<String> listA = dVarA.a();
        if (listA == null || listA.size() <= 0) {
            Logger.v(f43255n, "maybe grs_base_url config with [],please check.");
            return;
        }
        if (listA.size() > 10) {
            throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
        }
        String strC = dVarA.c();
        String strB = dVarA.b();
        if (listA.size() > 0) {
            for (String str : listA) {
                if (str.startsWith("https://")) {
                    b(strC, str);
                    a(strB, str);
                } else {
                    Logger.w(f43255n, "grs server just support https scheme url,please check.");
                }
            }
        }
        Logger.v(f43255n, "request to GRS server url is{%s} and {%s}", this.f43263h, this.f43264i);
    }

    private void d() {
        String grsParasKey = this.f43256a.getGrsParasKey(true, true, this.f43257b);
        this.f43267l = this.f43258c.a().a(grsParasKey + HttpHeaders.ETAG, "");
    }

    private String e() {
        com.huawei.hms.framework.network.grs.f.b bVarA = com.huawei.hms.framework.network.grs.f.b.a(this.f43257b.getPackageName(), this.f43256a);
        com.huawei.hms.framework.network.grs.local.model.a aVarA = bVarA != null ? bVarA.a() : null;
        if (aVarA == null) {
            return "";
        }
        String strB = aVarA.b();
        Logger.v(f43255n, "get appName from local assets is{%s}", strB);
        return strB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d b(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        d dVarA = a(executorService, this.f43264i, str, cVar);
        int iB = dVarA == null ? 0 : dVarA.b();
        String str2 = f43255n;
        Logger.v(str2, "use 2.0 interface return http's code is：{%s}", Integer.valueOf(iB));
        if (iB == 404 || iB == 401) {
            if (TextUtils.isEmpty(e()) && TextUtils.isEmpty(this.f43256a.getAppName())) {
                Logger.i(str2, "request grs server use 1.0 API must set appName,please check.");
                return null;
            }
            this.f43260e.clear();
            Logger.i(str2, "this env has not deploy new interface,so use old interface.");
            dVarA = a(executorService, this.f43263h, str, cVar);
        }
        e.a(new ArrayList(this.f43261f), SystemClock.elapsedRealtime() - jElapsedRealtime, this.f43262g, this.f43257b);
        this.f43261f.clear();
        return dVarA;
    }

    public d a(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
        String str2;
        String str3;
        if (this.f43263h.isEmpty() && this.f43264i.isEmpty()) {
            return null;
        }
        try {
            com.huawei.hms.framework.network.grs.g.k.d dVarB = b();
            return (d) executorService.submit(new a(executorService, str, cVar)).get(dVarB != null ? dVarB.d() : 10, TimeUnit.SECONDS);
        } catch (InterruptedException e7) {
            e = e7;
            str2 = f43255n;
            str3 = "{submitExcutorTaskWithTimeout} the current thread was interrupted while waiting";
            Logger.w(str2, str3, e);
            return null;
        } catch (CancellationException unused) {
            Logger.i(f43255n, "{submitExcutorTaskWithTimeout} the computation was cancelled");
            return null;
        } catch (ExecutionException e8) {
            e = e8;
            str2 = f43255n;
            str3 = "{submitExcutorTaskWithTimeout} the computation threw an ExecutionException";
            Logger.w(str2, str3, e);
            return null;
        } catch (TimeoutException unused2) {
            Logger.w(f43255n, "{submitExcutorTaskWithTimeout} the wait timed out");
            return null;
        } catch (Exception e9) {
            e = e9;
            str2 = f43255n;
            str3 = "{submitExcutorTaskWithTimeout} catch Exception";
            Logger.w(str2, str3, e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009b A[LOOP:0: B:3:0x0005->B:36:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0093 A[SYNTHETIC] */
    private d a(ExecutorService executorService, List<String> list, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
        boolean z6;
        d dVar = null;
        for (int i7 = 0; i7 < list.size(); i7++) {
            String str2 = list.get(i7);
            if (!TextUtils.isEmpty(str2)) {
                Future<d> futureSubmit = executorService.submit(new com.huawei.hms.framework.network.grs.g.a(str2, i7, this, this.f43257b, str, this.f43256a, cVar).g());
                this.f43260e.put(str2, futureSubmit);
                z6 = true;
                try {
                    d dVar2 = futureSubmit.get(this.f43268m, TimeUnit.SECONDS);
                    if (dVar2 != null) {
                        try {
                            if (dVar2.o() || dVar2.m()) {
                                Logger.i(f43255n, "grs request return body is not null and is OK.");
                                dVar = dVar2;
                            }
                        } catch (InterruptedException e7) {
                            e = e7;
                            dVar = dVar2;
                            Logger.w(f43255n, "the current thread was interrupted while waiting", e);
                        } catch (CancellationException unused) {
                            dVar = dVar2;
                            Logger.i(f43255n, "{requestServer} the computation was cancelled");
                        } catch (ExecutionException e8) {
                            e = e8;
                            dVar = dVar2;
                            Logger.w(f43255n, "the computation threw an ExecutionException", e);
                        } catch (TimeoutException unused2) {
                            dVar = dVar2;
                            Logger.w(f43255n, "the wait timed out");
                        }
                        if (z6) {
                            Logger.v(f43255n, "needBreak is true so need break current circulation");
                            break;
                        }
                    }
                    dVar = dVar2;
                } catch (InterruptedException e9) {
                    e = e9;
                } catch (CancellationException unused3) {
                } catch (ExecutionException e10) {
                    e = e10;
                } catch (TimeoutException unused4) {
                }
            }
            z6 = false;
            if (z6) {
                Logger.v(f43255n, "needBreak is true so need break current circulation");
                break;
            }
        }
        return b(dVar);
    }

    public com.huawei.hms.framework.network.grs.g.k.d b() {
        return this.f43266k;
    }

    private void b(String str, String str2) {
        if (TextUtils.isEmpty(this.f43256a.getAppName()) && TextUtils.isEmpty(e())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(e()) ? this.f43256a.getAppName() : e();
        sb.append(String.format(locale, str, objArr));
        String grsReqParamJoint = this.f43256a.getGrsReqParamJoint(false, false, "1.0", this.f43257b);
        if (!TextUtils.isEmpty(grsReqParamJoint)) {
            sb.append("?");
            sb.append(grsReqParamJoint);
        }
        this.f43263h.add(sb.toString());
    }

    public String a() {
        return this.f43267l;
    }

    public synchronized void a(d dVar) {
        try {
            this.f43261f.add(dVar);
            d dVar2 = this.f43259d;
            if (dVar2 == null || (!dVar2.o() && !this.f43259d.m())) {
                if (dVar.n()) {
                    Logger.i(f43255n, "GRS server open 503 limiting strategy.");
                    com.huawei.hms.framework.network.grs.h.d.a(this.f43256a.getGrsParasKey(true, true, this.f43257b), new com.huawei.hms.framework.network.grs.h.d.a(dVar.k(), SystemClock.elapsedRealtime()));
                    return;
                }
                if (dVar.m()) {
                    Logger.i(f43255n, "GRS server open 304 Not Modified.");
                }
                if (!dVar.o() && !dVar.m()) {
                    Logger.v(f43255n, "grsResponseResult has exception so need return");
                    return;
                }
                this.f43259d = dVar;
                this.f43258c.a(this.f43256a, dVar, this.f43257b, this.f43265j);
                for (Map.Entry<String, Future<d>> entry : this.f43260e.entrySet()) {
                    if (!entry.getKey().equals(dVar.l()) && !entry.getValue().isCancelled()) {
                        Logger.i(f43255n, "future cancel");
                        entry.getValue().cancel(true);
                    }
                }
                return;
            }
            Logger.v(f43255n, "grsResponseResult is ok");
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(com.huawei.hms.framework.network.grs.g.k.d dVar) {
        this.f43266k = dVar;
    }

    private void a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(str);
        String grsReqParamJoint = this.f43256a.getGrsReqParamJoint(false, false, e(), this.f43257b);
        if (!TextUtils.isEmpty(grsReqParamJoint)) {
            sb.append("?");
            sb.append(grsReqParamJoint);
        }
        this.f43264i.add(sb.toString());
    }
}
