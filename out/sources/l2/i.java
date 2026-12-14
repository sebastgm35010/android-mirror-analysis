package l2;

import android.content.Context;
import android.content.SharedPreferences;
import net.easyconn.carman.utils.HolderSPUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i {
    public static boolean a(Context context, String str, boolean z6) {
        return c(context).getBoolean(str, z6);
    }

    public static int b(Context context, String str, int i7) {
        return c(context).getInt(str, i7);
    }

    private static SharedPreferences c(Context context) {
        if (context == null) {
            context = net.easyconn.carman.common.base.x.a();
        }
        return context.getSharedPreferences(HolderSPUtils.FILE_NAME, 0);
    }

    private static SharedPreferences.Editor d(Context context) {
        return context.getSharedPreferences(HolderSPUtils.FILE_NAME, 0).edit();
    }

    public static String e(Context context, String str, String str2) {
        String string = c(context).getString(str, str2);
        return string == null ? "" : string;
    }

    public static void f(Context context, String str, Object obj) {
        SharedPreferences.Editor editorD = d(context);
        if (obj instanceof String) {
            editorD.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            editorD.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorD.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editorD.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            editorD.putLong(str, ((Long) obj).longValue());
        } else {
            editorD.putString(str, obj.toString());
        }
        editorD.commit();
    }
}
