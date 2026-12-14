package com.huawei.hms.scankit.p;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0559a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44310a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference<Context> f44311b;

    public C0559a(Context context) {
        this.f44311b = new WeakReference<>(context);
    }

    public Bundle a() {
        if (this.f44311b.get() == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("packageName", this.f44311b.get().getPackageName() == null ? "camera.cannot.get.package.name" : this.f44311b.get().getPackageName());
        bundle.putString("appid", "com.huawei.hms.ml.camera");
        bundle.putString("com.huawei.hms.client.service.name:ml-computer-vision", b());
        bundle.putString("appName", b(this.f44311b.get()));
        bundle.putBoolean("openHa", a(this.f44311b.get()));
        bundle.putString("countryCode", new C0611n(this.f44311b.get(), false).a());
        return bundle;
    }

    String b() {
        return "ml-computer-vision:2.8.0.300";
    }

    private String b(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(f44310a, "readManifest failed ");
            return "";
        }
    }

    private boolean a(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "hw_app_analytics_state", 0) == 1;
    }
}
