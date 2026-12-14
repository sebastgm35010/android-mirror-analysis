package com.huawei.hms.scankit.p;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.jmdns.impl.constants.DNSConstants;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0628rb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile C0628rb f44543a = new C0628rb();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f44546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile long f44547e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Timer f44544b = new Timer();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f44545c = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lock f44548f = new ReentrantLock();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<a> f44549g = new ArrayList(5);

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.rb$a */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LinkedHashMap<String, String> f44551b;

        /* synthetic */ a(C0628rb c0628rb, String str, LinkedHashMap linkedHashMap, C0625qb c0625qb) {
            this(str, linkedHashMap);
        }

        private a(String str, LinkedHashMap<String, String> linkedHashMap) {
            this.f44550a = str;
            this.f44551b = linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.rb$b */
    private class b extends TimerTask {
        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                C0628rb.this.f44545c = true;
                HmsHiAnalyticsUtils.onReport();
            } catch (Exception e7) {
                com.huawei.hms.scankit.util.a.b("ScanHiAnalytics", e7.getMessage());
            }
        }

        /* synthetic */ b(C0628rb c0628rb, C0625qb c0625qb) {
            this();
        }
    }

    private C0628rb() {
    }

    private synchronized void b(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (this.f44546d) {
            c(str, linkedHashMap);
        } else {
            if (this.f44549g.size() >= 100) {
                return;
            }
            this.f44549g.add(new a(this, str, linkedHashMap, null));
        }
    }

    private void c(String str, LinkedHashMap<String, String> linkedHashMap) {
        HmsHiAnalyticsUtils.onEvent(0, str, linkedHashMap);
        HmsHiAnalyticsUtils.onEvent(1, str, linkedHashMap);
        if (this.f44545c) {
            this.f44545c = false;
            this.f44544b.schedule(new b(this, null), 3000L);
        }
        com.huawei.hms.scankit.util.a.a("ScanHiAnalytics", linkedHashMap.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!this.f44548f.tryLock() || this.f44546d) {
            return;
        }
        try {
            Context context = DynamicModuleInitializer.getContext();
            if (context == null) {
                return;
            }
            String strA = a(context);
            if (strA != null && !strA.isEmpty()) {
                HmsHiAnalyticsUtils.init(context, false, false, false, strA, context.getPackageName());
                HmsHiAnalyticsUtils.enableLog();
                b();
            }
        } finally {
            this.f44548f.unlock();
        }
    }

    public static C0628rb a() {
        return f44543a;
    }

    public void a(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (this.f44546d) {
            c(str, linkedHashMap);
        } else {
            b(str, linkedHashMap);
            c();
        }
    }

    private synchronized void b() {
        try {
            this.f44546d = true;
            for (a aVar : this.f44549g) {
                c(aVar.f44550a, aVar.f44551b);
            }
            this.f44549g = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f44547e > DNSConstants.SERVICE_INFO_TIMEOUT) {
            this.f44547e = jCurrentTimeMillis;
            new C0625qb(this, "ScanHiAnalytics").start();
        }
    }

    private String a(Context context) {
        try {
            GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
            String strA = new C0561ab(context, false).a();
            StringBuilder sb = new StringBuilder();
            sb.append("getCollectURL:localCountryCode ");
            sb.append(strA);
            Log.i("ScanHiAnalytics", sb.toString());
            if (strA != null && !strA.isEmpty() && !GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(strA)) {
                grsBaseInfo.setSerCountry(strA.toUpperCase(Locale.ENGLISH));
            }
            GrsClient grsClient = new GrsClient(context, grsBaseInfo);
            String strSynGetGrsUrl = grsClient.synGetGrsUrl("com.huawei.cloud.mlkithianalytics", "ROOTNEW");
            if (TextUtils.isEmpty(strSynGetGrsUrl)) {
                strSynGetGrsUrl = grsClient.synGetGrsUrl("com.huawei.cloud.mlkithianalytics", "ROOT");
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("grs get url success: ");
            sb2.append(strSynGetGrsUrl);
            sb2.append("  countryCode = ");
            sb2.append(grsBaseInfo.getSerCountry());
            Log.i("ScanHiAnalytics", sb2.toString());
            return strSynGetGrsUrl;
        } catch (RuntimeException | Exception unused) {
            return null;
        }
    }
}
