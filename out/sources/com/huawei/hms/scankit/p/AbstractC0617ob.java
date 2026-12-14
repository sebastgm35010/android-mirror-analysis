package com.huawei.hms.scankit.p;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.LinkedHashMap;
import net.easyconn.carman.mirror.PalaceGridItemLocal;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractC0617ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f44519a = "FORMAT_UNKNOWN";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f44520b = "OTHER";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static SparseArray<String> f44521c = new C0565bb();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static SparseArray<String> f44522d = new C0569cb();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Context f44523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    LinkedHashMap<String, String> f44524f = new LinkedHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile long f44525g;

    AbstractC0617ob(Bundle bundle, Context context) {
        this.f44523e = context;
        b(bundle);
    }

    private void b(Bundle bundle) {
        try {
            String packageName = this.f44523e.getPackageName();
            this.f44524f.put(WiseOpenHianalyticsData.UNION_PACKAGE, packageName);
            if (bundle == null || !bundle.containsKey("appid")) {
                this.f44524f.put("appid", packageName);
            } else {
                this.f44524f.put("appid", bundle.getString("appid"));
            }
            PackageManager packageManager = this.f44523e.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 128);
            this.f44524f.put("appName", applicationInfo.loadLabel(packageManager).toString());
            this.f44524f.put(WiseOpenHianalyticsData.UNION_VERSION, a(applicationInfo.metaData));
            String strD = d();
            this.f44524f.put("hmscoreVersion", strD);
            this.f44524f.put("isHMSCore", "unknown".equals(strD) ? "0" : "1");
        } catch (PackageManager.NameNotFoundException unused) {
            com.huawei.hms.scankit.util.a.b("HaLog", "PackageManager.NameNotFoundException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("HaLog", "initValue Exception");
        }
        try {
            this.f44524f.put("sdkName", "scankit");
            this.f44524f.put("algopt", b());
            this.f44524f.put("isFullSdk", "FULLSDK");
            this.f44524f.put(WiseOpenHianalyticsData.UNION_APP_VERSION, c());
            if (f()) {
                this.f44524f.put("apkVersion", "unknown");
            } else {
                this.f44524f.put("apkVersion", "2.8.0.300");
            }
            this.f44524f.put("service", "com.huawei.hms.scankit");
            this.f44524f.put("operator", C0632sb.b(this.f44523e));
            this.f44524f.put("networkType", C0632sb.a(this.f44523e));
            this.f44524f.put("countryCode", C0632sb.a(this.f44523e, false));
            this.f44524f.put("deviceType", C0632sb.c());
            this.f44524f.put("emuiVersion", C0632sb.d());
            this.f44524f.put("androidVersion", C0632sb.a());
            this.f44524f.put("deviceCategory", C0632sb.b());
        } catch (RuntimeException unused3) {
            com.huawei.hms.scankit.util.a.b("HaLog", "initValue RuntimeException");
        } catch (Exception unused4) {
            com.huawei.hms.scankit.util.a.b("HaLog", "initValue Exception");
        }
    }

    private String c() {
        try {
            return this.f44523e.getPackageManager().getPackageInfo(this.f44523e.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "unknown";
        }
    }

    private String d() {
        try {
            return this.f44523e.getPackageManager().getPackageInfo("com.huawei.hwid", 0).versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "unknown";
        }
    }

    private boolean e() {
        try {
            String property = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN);
            TelephonyManager telephonyManager = (TelephonyManager) this.f44523e.getApplicationContext().getSystemService(PalaceGridItemLocal.KEY_PHONE);
            return "CN".equalsIgnoreCase(property) && "CN".equalsIgnoreCase(telephonyManager.getNetworkCountryIso()) && "CN".equalsIgnoreCase(telephonyManager.getSimCountryIso());
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    private boolean f() {
        return true;
    }

    boolean a() {
        if (com.huawei.hms.scankit.util.b.b(this.f44523e)) {
            Log.i("HaLog", "allowLog: forbidLog");
            return false;
        }
        try {
            return f() || e() || Settings.Secure.getInt(this.f44523e.getContentResolver(), "hw_app_analytics_state", 0) == 1;
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    static String a(int i7) {
        return f44521c.get(i7, f44519a);
    }

    private String a(Bundle bundle) {
        String[] strArr = {"huawei_module_scankit_sdk_version", "com.huawei.hms.client.service.name:scan", "com.huawei.hms.client.service.name:scanplus", "com.huawei.hms.client.service.name:scankit"};
        if (bundle == null) {
            return "scankit:1.0.2.300";
        }
        for (int i7 = 0; i7 < 4; i7++) {
            String str = strArr[i7];
            if (bundle.getString(str) != null) {
                return bundle.getString(str);
            }
        }
        return "scankit:1.0.2.300";
    }

    private String b() {
        if (Build.VERSION.SDK_INT == 24) {
            return "full-noso";
        }
        return DirectionsCriteria.OVERVIEW_FULL;
    }

    static String b(int i7) {
        return f44522d.get(i7, f44520b);
    }
}
