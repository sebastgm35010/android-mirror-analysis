package com.google.android.libraries.navigation.internal.ku;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.PendingIntentCompat;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f27873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f27874d;

    static {
        int i7 = ai.f27855d;
        f27873c = 243125000;
        f27874d = new i();
    }

    @Nullable
    public PendingIntent c(Context context, int i7, @Nullable String str) {
        Intent intentG = g(context, i7, str);
        if (intentG == null) {
            return null;
        }
        return PendingIntentCompat.getActivity(context, 0, intentG, 134217728, false);
    }

    public final int e(Context context) {
        return f(context, f27873c);
    }

    public final int f(Context context, int i7) {
        int iB = ai.b(context, i7);
        if (iB == 1) {
            if (com.google.android.libraries.navigation.internal.ld.i.c()) {
                try {
                    Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                    while (it.hasNext()) {
                        if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                            return 18;
                        }
                    }
                } catch (PackageManager.NameNotFoundException | Exception unused) {
                }
            }
            if (context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled) {
                return 18;
            }
        }
        return iB;
    }

    @Nullable
    public final Intent g(@Nullable Context context, int i7, @Nullable String str) {
        if (i7 != 1 && i7 != 2) {
            if (i7 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts(WiseOpenHianalyticsData.UNION_PACKAGE, "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && com.google.android.libraries.navigation.internal.ld.e.c(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f27873c);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(com.google.android.libraries.navigation.internal.lf.d.b(context).b(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }
}
