package l2;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c0 {
    private static SharedPreferences a(Context context) {
        if (context == null) {
            context = net.easyconn.carman.common.base.x.a();
        }
        return context.getSharedPreferences("share_ota_data", 0);
    }

    private static SharedPreferences.Editor b(Context context) {
        return context.getSharedPreferences("share_ota_data", 0).edit();
    }

    public static String c(Context context, String str, String str2) {
        return a(context).getString(str, str2);
    }

    public static void d(Context context, String str, String str2) {
        SharedPreferences.Editor editorB = b(context);
        editorB.putString(str, str2);
        editorB.commit();
    }
}
