package t3;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f60217a = Pattern.compile("\\d+");

    private static SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("ble_cache", 0);
    }

    private static SharedPreferences.Editor b(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("ble_cache", 0).edit();
    }

    public static String c(Context context, String str, String str2) {
        String string;
        SharedPreferences sharedPreferencesA = a(context);
        return (sharedPreferencesA == null || (string = sharedPreferencesA.getString(str, str2)) == null) ? "" : string;
    }

    public static void d(Context context, String str, Object obj) {
        if (f60217a.matcher(str).matches()) {
            throw new AssertionError("key must not integer value!");
        }
        SharedPreferences.Editor editorB = b(context);
        if (editorB != null) {
            if (obj instanceof String) {
                editorB.putString(str, (String) obj);
            } else if (obj instanceof Integer) {
                editorB.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                editorB.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                editorB.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                editorB.putLong(str, ((Long) obj).longValue());
            } else if (obj == null) {
                editorB.putString(str, "");
            } else {
                editorB.putString(str, obj.toString());
            }
            editorB.commit();
        }
    }
}
