package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.AssetsUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, b> f43235b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f43236c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f43237a;

    public b(Context context, GrsBaseInfo grsBaseInfo, boolean z6) {
        a(context, z6);
        f43235b.put(context.getPackageName() + grsBaseInfo.uniqueCode(), this);
    }

    public static b a(String str, GrsBaseInfo grsBaseInfo) {
        return f43235b.get(str + grsBaseInfo.uniqueCode());
    }

    public Set<String> b() {
        return this.f43237a.c();
    }

    public com.huawei.hms.framework.network.grs.local.model.a a() {
        return this.f43237a.b();
    }

    public String a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z6) {
        synchronized (f43236c) {
            try {
                String strA = this.f43237a.a(context, aVar, grsBaseInfo, str, str2, z6);
                if (!TextUtils.isEmpty(strA) || !this.f43237a.d()) {
                    return strA;
                }
                a(context, true);
                a(grsBaseInfo);
                f43235b.put(context.getPackageName() + grsBaseInfo.uniqueCode(), this);
                return this.f43237a.a(context, aVar, grsBaseInfo, str, str2, z6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Map<String, String> a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, boolean z6) {
        synchronized (f43236c) {
            try {
                Map<String, String> mapA = this.f43237a.a(context, aVar, grsBaseInfo, str, z6);
                if (mapA == null || mapA.isEmpty()) {
                    if (this.f43237a.d()) {
                        a(context, true);
                        a(grsBaseInfo);
                        f43235b.put(context.getPackageName() + grsBaseInfo.uniqueCode(), this);
                        return this.f43237a.a(context, aVar, grsBaseInfo, str, z6);
                    }
                }
                return mapA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(Context context, GrsBaseInfo grsBaseInfo) {
        b bVarA = a(context.getPackageName(), grsBaseInfo);
        if (bVarA != null) {
            Logger.i("LocalManagerProxy", "appGrs is not null and clear services.");
            synchronized (f43236c) {
                bVarA.f43237a.a();
            }
        }
    }

    public void a(Context context, boolean z6) {
        String[] list = AssetsUtil.list(context, GrsApp.getInstance().getBrand(""));
        List<String> arrayList = list == null ? new ArrayList<>() : Arrays.asList(list);
        String appConfigName = GrsApp.getInstance().getAppConfigName();
        Logger.i("LocalManagerProxy", "appConfigName is" + appConfigName);
        this.f43237a = new d(false, z6);
        if (arrayList.contains("grs_app_global_route_config.json") || !TextUtils.isEmpty(appConfigName)) {
            this.f43237a = new d(context, appConfigName, z6);
        }
        if (!this.f43237a.e() && arrayList.contains("grs_sdk_global_route_config.json")) {
            this.f43237a = new c(context, z6);
        }
        this.f43237a.a(context, arrayList);
    }

    public void a(GrsBaseInfo grsBaseInfo) {
        this.f43237a.a(grsBaseInfo);
    }
}
