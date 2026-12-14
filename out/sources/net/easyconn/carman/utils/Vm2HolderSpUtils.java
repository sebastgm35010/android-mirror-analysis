package net.easyconn.carman.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class Vm2HolderSpUtils {
    public static final String FILE_NAME = "vm2_holder_data";
    public static String SP_VM2_THIRDAPP_POSITION = "vm1_sp_thirdapp_postiion";

    public static void clear(@NonNull Context context) {
        getSharedPreferencesEditor(context).clear().commit();
    }

    public static boolean contains(Context context, String str) {
        return getSharedPreferences(context).contains(str);
    }

    public static boolean getBoolean(Context context, String str, boolean z6) {
        return getSharedPreferences(context).getBoolean(str, z6);
    }

    public static float getFloat(Context context, String str, float f7) {
        return getSharedPreferences(context).getFloat(str, f7);
    }

    public static int getInt(Context context, String str, int i7) {
        return getSharedPreferences(context).getInt(str, i7);
    }

    public static long getLong(Context context, String str, long j7) {
        return getSharedPreferences(context).getLong(str, j7);
    }

    @NotNull
    private static SharedPreferences getSharedPreferences(@Nullable Context context) {
        if (context == null) {
            context = net.easyconn.carman.common.base.x.a();
        }
        return context.getSharedPreferences(FILE_NAME, 0);
    }

    private static SharedPreferences.Editor getSharedPreferencesEditor(@NonNull Context context) {
        return context.getSharedPreferences(FILE_NAME, 0).edit();
    }

    @NotNull
    public static String getString(Context context, String str, String str2) {
        String string = getSharedPreferences(context).getString(str, str2);
        return string == null ? "" : string;
    }

    public static void put(@NonNull Context context, String str, Object obj) {
        SharedPreferences.Editor sharedPreferencesEditor = getSharedPreferencesEditor(context);
        if (obj instanceof String) {
            sharedPreferencesEditor.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            sharedPreferencesEditor.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            sharedPreferencesEditor.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            sharedPreferencesEditor.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            sharedPreferencesEditor.putLong(str, ((Long) obj).longValue());
        } else {
            sharedPreferencesEditor.putString(str, obj.toString());
        }
        sharedPreferencesEditor.commit();
    }

    public static void remove(@NonNull Context context, String str) {
        getSharedPreferencesEditor(context).remove(str).commit();
    }
}
