package com.huawei.hms.mlkit.common.ha;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.util.Pair;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsApi;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.mlkit.common.ha.annotation.KeepHa;
import com.huawei.hms.mlkit.common.ha.event.BaseInfoGatherEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class HianalyticsLogProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Map<String, Long> f43570d = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Map<String, Timer> f43571g = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile HianalyticsLogProvider f43572j = new HianalyticsLogProvider();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f43576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f43577f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private GrsBaseInfo f43578h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f43573a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f43574b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43575c = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Map<String, Long>> f43579i = new HashMap();

    private HianalyticsLogProvider() {
    }

    private static boolean a(String str, Context context) {
        try {
            if (context != null) {
                return (context.getPackageManager().getPackageInfo(str, 0).applicationInfo.flags & 1) != 0;
            }
            b.c("HaLogProvider", "Context not initialized");
            return false;
        } catch (Exception e7) {
            b.b("HaLogProvider", "isPackageInternal Exception e: ".concat(String.valueOf(e7)));
            return false;
        }
    }

    private boolean b() {
        if ("CN".equalsIgnoreCase(c())) {
            return false;
        }
        if (this.f43577f == null) {
            b.c("HaLogProvider", "forbiddenHiLog openHa is empty, appInfo is null");
            return true;
        }
        b.c("HaLogProvider", "forbiddenHiLog openHa = " + this.f43577f.f43584e);
        return !this.f43577f.f43584e;
    }

    private static String c() {
        String str = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        String property = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN);
        if (!"eu".equalsIgnoreCase(property) && !"la".equalsIgnoreCase(property)) {
            str = property;
        }
        b.c("HaLogProvider", "forbiddenHiLog.getVenderCountry=".concat(String.valueOf(str)));
        return str;
    }

    @KeepHa
    public static HianalyticsLogProvider getInstance() {
        return f43572j;
    }

    @KeepHa
    public String getTransId() {
        String str = this.f43575c;
        return str == null ? "" : str;
    }

    @KeepHa
    public void initTimer(String str) {
        if (this.f43575c == null) {
            this.f43575c = UUID.randomUUID().toString();
        }
        if (f43571g.get(str) == null) {
            Timer timer = new Timer();
            timer.schedule(new e(), 0L, 5000L);
            f43571g.put(str, timer);
            b.a("HaLogProvider", "init timer, timer=" + timer + ",moduleName=" + str);
        }
        a(str);
    }

    @KeepHa
    public HianalyticsLog logBegin(Context context, Bundle bundle) {
        this.f43576e = context.getApplicationContext();
        this.f43577f = d.a(context, bundle);
        HianalyticsLog hianalyticsLog = new HianalyticsLog();
        if (a() || !a(context)) {
            return hianalyticsLog;
        }
        hianalyticsLog.f43556h = String.valueOf(System.currentTimeMillis());
        return hianalyticsLog;
    }

    @KeepHa
    public void logEnd(HianalyticsLog hianalyticsLog) {
        if (a() || hianalyticsLog.f43556h == null) {
            return;
        }
        String str = hianalyticsLog.f43567s;
        Map<String, Long> map = this.f43579i.get(str);
        if (map == null) {
            map = new HashMap<>();
            map.put("allCnt", 0L);
            map.put("costTimeAll", 0L);
            this.f43579i.put(str, map);
        }
        map.put("allCnt", Long.valueOf((map.get("allCnt") == null ? 0L : map.get("allCnt").longValue()) + 1));
        long jLongValue = map.get("failCnt") == null ? 0L : map.get("failCnt").longValue();
        if (!hianalyticsLog.f43560l) {
            map.put("failCnt", Long.valueOf(jLongValue + 1));
        }
        map.put("costTimeAll", Long.valueOf((map.get("costTimeAll") == null ? 0L : map.get("costTimeAll").longValue()) + (System.currentTimeMillis() - Long.parseLong(hianalyticsLog.f43556h))));
        this.f43579i.put(str, map);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = hianalyticsLog.f43567s;
        Long l6 = f43570d.get(str2);
        if (l6 == null) {
            l6 = 0L;
            f43570d.put(str2, l6);
        }
        if (this.f43574b || jCurrentTimeMillis - l6.longValue() > 1000) {
            hianalyticsLog.f43555g = String.valueOf(jCurrentTimeMillis - Long.parseLong(hianalyticsLog.f43556h));
            a aVar = this.f43577f;
            hianalyticsLog.f43549a = aVar.f43580a;
            hianalyticsLog.f43550b = aVar.f43581b;
            hianalyticsLog.f43551c = aVar.f43582c;
            hianalyticsLog.f43562n = aVar.f43583d;
            hianalyticsLog.f43558j = d.a(this.f43576e);
            hianalyticsLog.f43564p = d.a();
            hianalyticsLog.f43565q = d.b();
            hianalyticsLog.f43566r = d.c();
            hianalyticsLog.f43569u = d.d();
            hianalyticsLog.f43552d = d.e();
            hianalyticsLog.f43563o = this.f43577f.f43585f;
            hianalyticsLog.f43568t = "";
            hianalyticsLog.f43557i = this.f43575c;
            hianalyticsLog.f43559k = d.b(this.f43576e);
            LinkedHashMap<String, String> linkedHashMapA = d.a(hianalyticsLog);
            Map<String, Long> map2 = this.f43579i.get(str2);
            long jLongValue2 = map2.get("allCnt") == null ? 0L : map2.get("allCnt").longValue();
            linkedHashMapA.put("allCnt", String.valueOf(jLongValue2));
            long jLongValue3 = map2.get("failCnt") == null ? 0L : map2.get("failCnt").longValue();
            linkedHashMapA.put("failCnt", String.valueOf(jLongValue3));
            linkedHashMapA.put(WiseOpenHianalyticsData.UNION_COSTTIME, String.valueOf(jLongValue2 != 0 ? (map2.get("costTimeAll") == null ? 0L : map2.get("costTimeAll").longValue()) / jLongValue2 : 0L));
            linkedHashMapA.put("lastCallTime", String.valueOf(System.currentTimeMillis()));
            linkedHashMapA.put("result", String.format("{0:%s}", String.valueOf(jLongValue2 - jLongValue3)));
            c.a(1, "60001", linkedHashMapA);
            c.a(0, "60001", linkedHashMapA);
            this.f43574b = false;
            b.c("HaLogProvider", linkedHashMapA.toString());
            f43570d.put(str2, Long.valueOf(jCurrentTimeMillis));
            a(str2);
        }
    }

    @KeepHa
    public void postEvent(Context context, int i7, BaseInfoGatherEvent baseInfoGatherEvent) {
        this.f43576e = context.getApplicationContext();
        if (this.f43575c == null) {
            this.f43575c = UUID.randomUUID().toString();
        }
        this.f43577f = d.a(context, baseInfoGatherEvent.getAppInfo());
        if (a()) {
            b.a("HaLogProvider", "HA is forbidden!");
            return;
        }
        if (!a(context)) {
            b.c("HaLogProvider", "HA initializ fail!");
            return;
        }
        if ((i7 & 1) == 1) {
            c cVar = c.f43587a;
            c.a(1, baseInfoGatherEvent.getEventId(), baseInfoGatherEvent.getEventData(context));
        }
        if ((i7 & 2) == 2) {
            c cVar2 = c.f43587a;
            c.a(0, baseInfoGatherEvent.getEventId(), baseInfoGatherEvent.getEventData(context));
        }
        if ((i7 & 4) == 4) {
            c cVar3 = c.f43587a;
            c.a(2, baseInfoGatherEvent.getEventId(), baseInfoGatherEvent.getEventData(context));
        }
    }

    @KeepHa
    public void reportAndCancelTimer() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    @KeepHa
    public boolean sdkForbiddenHiLog(Context context) {
        Pair pair;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
        if (listQueryIntentServices.size() != 0) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            if (it.hasNext()) {
                ResolveInfo next = it.next();
                pair = new Pair(next.serviceInfo.applicationInfo.packageName, next);
            } else {
                pair = null;
            }
        } else {
            pair = null;
        }
        if (pair == null || !a((String) pair.first, context) || this.f43577f == null) {
            return false;
        }
        b.c("HaLogProvider", "forbiddenHiLog openHa = " + this.f43577f.f43584e);
        return b();
    }

    @KeepHa
    public void reportAndCancelTimer(String str) {
        if (this.f43575c != null) {
            this.f43575c = null;
        }
        this.f43574b = true;
        f43570d.clear();
        Timer timer = f43571g.get(str);
        if (timer != null) {
            if (!a()) {
                c.a();
            }
            b.a("HaLogProvider", "cancel timer, timer=" + timer + ",moduleName=" + str);
            timer.cancel();
            f43571g.remove(str);
        }
    }

    private boolean a(Context context) {
        if (a() || this.f43573a) {
            return true;
        }
        b.c("HaLogProvider", "initlizeHaSdk APK mode,BUILD_MODE=APK");
        if (this.f43578h == null) {
            this.f43578h = new GrsBaseInfo();
            String str = this.f43577f.f43585f;
            b.a("HaLogProvider", "initGrsBaseInfo CountryCode = ".concat(String.valueOf(str)));
            if (str != null && !str.isEmpty() && !GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(str)) {
                this.f43578h.setSerCountry(str.toUpperCase(Locale.ENGLISH));
            }
        }
        GrsApi.grsSdkInit(context, this.f43578h);
        String strSynGetGrsUrl = GrsApi.synGetGrsUrl("com.huawei.cloud.mlkithianalytics", "ROOT");
        b.c("HaLogProvider", "GrsApi.synGetGrsUrl=" + strSynGetGrsUrl + ",BuildConfig.HIA_MODE=com.huawei.cloud.mlkithianalytics");
        this.f43573a = true;
        if (strSynGetGrsUrl != null && !strSynGetGrsUrl.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(strSynGetGrsUrl);
            return c.a(context, arrayList);
        }
        b.c("HaLogProvider", "grs get url is empty, countryCode=" + this.f43578h.getSerCountry());
        return false;
    }

    private boolean a() {
        return b();
    }

    private void a(String str) {
        if (this.f43579i.containsKey(str)) {
            this.f43579i.remove(str);
        }
    }
}
