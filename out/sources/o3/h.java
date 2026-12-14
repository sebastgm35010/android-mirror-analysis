package o3;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.util.UUID;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f59108a = "https://api.carbit.com.cn";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f59109b = "https://wxlink.sinaapp.com";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f59110c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f59111d;

    public static String a() {
        return f59108a;
    }

    public static String b(Context context) {
        synchronized (f59110c) {
            try {
                String str = f59111d;
                if (str != null && str.length() > 0) {
                    return f59111d;
                }
                String strB = t3.k.b(context, "imei");
                f59111d = strB;
                if (strB != null && strB.length() > 0) {
                    return f59111d;
                }
                String strC = c(context);
                f59111d = strC;
                if (strC == null || strC.length() == 0) {
                    f59111d = UUID.randomUUID().toString();
                }
                t3.k.d(context, "imei", f59111d);
                return f59111d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String c(Context context) {
        if (Build.VERSION.SDK_INT >= 29 || context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(PalaceGridItemLocal.KEY_PHONE);
            if (telephonyManager != null) {
                return telephonyManager.getDeviceId();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "";
    }

    public static String d() {
        return f59109b;
    }

    static JSONObject e(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("package_name", t3.a.d(context));
            jSONObject.put("version_name", t3.a.b(context));
            jSONObject.put("version_code", t3.a.a(context));
            jSONObject.put("channel", 0);
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    static JSONObject f(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("imei", b(context));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    static String g(Context context) {
        return context.getPackageName();
    }

    public static void h(String str) {
        if (str == null) {
            return;
        }
        t3.h.a("setCachedIMEI = " + str);
        f59111d = str;
    }
}
