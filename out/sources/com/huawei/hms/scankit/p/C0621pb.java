package com.huawei.hms.scankit.p;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.config.AGConnectServicesConfig;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0621pb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44529a = "pb";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Bundle f44530b;

    public static Bundle a(Context context) {
        if (context == null) {
            return new Bundle();
        }
        if (f44530b == null) {
            Bundle bundle = new Bundle();
            try {
                String string = AGConnectServicesConfig.fromContext(context).getString("client/app_id");
                if (string == null) {
                    string = context.getPackageName();
                }
                bundle.putString("appid", string);
            } catch (RuntimeException unused) {
                Log.e(f44529a, "getAppInfo: RuntimeException");
            } catch (Exception unused2) {
                Log.e(f44529a, "getAppInfo: Exception");
            }
            f44530b = bundle;
        }
        return f44530b;
    }
}
