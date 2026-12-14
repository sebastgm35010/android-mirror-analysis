package com.google.android.libraries.navigation.internal.kz;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.os.ConfigurationCompat;
import java.util.Locale;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SimpleArrayMap f28220a = new SimpleArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Locale f28221b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            com.google.android.libraries.navigation.internal.lf.c cVarB = com.google.android.libraries.navigation.internal.lf.d.b(context);
            return cVarB.f28277a.getPackageManager().getApplicationLabel(cVarB.f28277a.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    @NonNull
    public static String b(Context context, int i7) {
        Resources resources = context.getResources();
        if (i7 == 1) {
            return resources.getString(R.integer.cpv_default_max_progress);
        }
        if (i7 != 2) {
            return i7 != 3 ? resources.getString(android.R.string.ok) : resources.getString(R.integer.cpv_default_anim_steps);
        }
        return resources.getString(R.integer.m3_btn_anim_duration_ms);
    }

    @NonNull
    public static String c(Context context, int i7) {
        Resources resources = context.getResources();
        String strA = a(context);
        if (i7 == 1) {
            return resources.getString(R.integer.cpv_default_progress, strA);
        }
        if (i7 == 2) {
            return com.google.android.libraries.navigation.internal.ld.e.c(context) ? resources.getString(R.integer.m3_sys_motion_duration_long1) : resources.getString(R.integer.m3_card_anim_delay_ms, strA);
        }
        if (i7 == 3) {
            return resources.getString(R.integer.cpv_default_anim_swoop_duration, strA);
        }
        if (i7 == 5) {
            return e(context, "common_google_play_services_invalid_account_text", strA);
        }
        if (i7 == 7) {
            return e(context, "common_google_play_services_network_error_text", strA);
        }
        if (i7 == 9) {
            return resources.getString(R.integer.m3_btn_anim_delay_ms, strA);
        }
        if (i7 == 20) {
            return e(context, "common_google_play_services_restricted_profile_text", strA);
        }
        switch (i7) {
            case 16:
                return e(context, "common_google_play_services_api_unavailable_text", strA);
            case 17:
                return e(context, "common_google_play_services_sign_in_failed_text", strA);
            case 18:
                return resources.getString(R.integer.m3_chip_anim_duration, strA);
            default:
                return resources.getString(R.integer.cpv_default_anim_steps, strA);
        }
    }

    @Nullable
    public static String d(Context context, int i7) {
        Resources resources = context.getResources();
        if (i7 == 1) {
            return resources.getString(R.integer.design_snackbar_text_max_lines);
        }
        if (i7 == 2) {
            return resources.getString(R.integer.m3_card_anim_duration_ms);
        }
        if (i7 == 3) {
            return resources.getString(R.integer.cpv_default_anim_sync_duration);
        }
        if (i7 == 5) {
            return f(context, "common_google_play_services_invalid_account_title");
        }
        if (i7 == 7) {
            return f(context, "common_google_play_services_network_error_title");
        }
        if (i7 == 17) {
            return f(context, "common_google_play_services_sign_in_failed_title");
        }
        if (i7 != 20) {
            return null;
        }
        return f(context, "common_google_play_services_restricted_profile_title");
    }

    public static String e(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strF = f(context, str);
        if (strF == null) {
            strF = resources.getString(R.integer.cpv_default_anim_steps);
        }
        return String.format(resources.getConfiguration().locale, strF, str2);
    }

    @Nullable
    public static String f(Context context, String str) {
        Resources resourcesForApplication;
        SimpleArrayMap simpleArrayMap = f28220a;
        synchronized (simpleArrayMap) {
            try {
                Locale locale = ConfigurationCompat.getLocales(context.getResources().getConfiguration()).get(0);
                if (!locale.equals(f28221b)) {
                    simpleArrayMap.clear();
                    f28221b = locale;
                }
                String str2 = (String) simpleArrayMap.get(str);
                if (str2 != null) {
                    return str2;
                }
                int i7 = com.google.android.libraries.navigation.internal.ku.ah.f27851a;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication == null) {
                    return null;
                }
                int identifier = resourcesForApplication.getIdentifier(str, TypedValues.Custom.S_STRING, "com.google.android.gms");
                if (identifier == 0) {
                    return null;
                }
                String string = resourcesForApplication.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                f28220a.put(str, string);
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
