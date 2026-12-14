package f2;

import android.content.SharedPreferences;
import javax.jmdns.BuildConfig;
import net.easyconn.carman.common.base.x;

/* JADX INFO: loaded from: classes7.dex */
abstract class e {
    static boolean a(String str) {
        return b(str, false);
    }

    static boolean b(String str, boolean z6) {
        return e().getBoolean(str, z6);
    }

    static float c(String str, float f7) {
        return e().getFloat(str, f7);
    }

    static int d(String str, int i7) {
        return e().getInt(str, i7);
    }

    private static SharedPreferences e() {
        return x.a().getSharedPreferences(BuildConfig.BUILD_TYPE, 0);
    }

    static String f(String str) {
        return g(str, "");
    }

    static String g(String str, String str2) {
        return e().getString(str, str2);
    }

    static void h(String str, Object obj) {
        SharedPreferences.Editor editorEdit = e().edit();
        if (obj instanceof String) {
            editorEdit.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editorEdit.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str, ((Long) obj).longValue());
        } else {
            editorEdit.putString(str, obj.toString());
        }
        editorEdit.apply();
    }
}
