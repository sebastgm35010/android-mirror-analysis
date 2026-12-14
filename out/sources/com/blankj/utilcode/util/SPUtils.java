package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ApplySharedPref"})
public final class SPUtils {
    private static final Map<String, SPUtils> SP_UTILS_MAP = new HashMap();
    private SharedPreferences sp;

    private SPUtils(String str) {
        this.sp = Utils.getApp().getSharedPreferences(str, 0);
    }

    public static SPUtils getInstance() {
        return getInstance("", 0);
    }

    private static boolean isSpace(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isWhitespace(str.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public void clear() {
        clear(false);
    }

    public boolean contains(@NonNull String str) {
        return this.sp.contains(str);
    }

    public Map<String, ?> getAll() {
        return this.sp.getAll();
    }

    public boolean getBoolean(@NonNull String str) {
        return getBoolean(str, false);
    }

    public float getFloat(@NonNull String str) {
        return getFloat(str, -1.0f);
    }

    public int getInt(@NonNull String str) {
        return getInt(str, -1);
    }

    public long getLong(@NonNull String str) {
        return getLong(str, -1L);
    }

    public String getString(@NonNull String str) {
        return getString(str, "");
    }

    public Set<String> getStringSet(@NonNull String str) {
        return getStringSet(str, Collections.emptySet());
    }

    public void put(@NonNull String str, String str2) {
        put(str, str2, false);
    }

    public void remove(@NonNull String str) {
        remove(str, false);
    }

    public static SPUtils getInstance(int i7) {
        return getInstance("", i7);
    }

    public void clear(boolean z6) {
        if (z6) {
            this.sp.edit().clear().commit();
        } else {
            this.sp.edit().clear().apply();
        }
    }

    public boolean getBoolean(@NonNull String str, boolean z6) {
        return this.sp.getBoolean(str, z6);
    }

    public float getFloat(@NonNull String str, float f7) {
        return this.sp.getFloat(str, f7);
    }

    public int getInt(@NonNull String str, int i7) {
        return this.sp.getInt(str, i7);
    }

    public long getLong(@NonNull String str, long j7) {
        return this.sp.getLong(str, j7);
    }

    public String getString(@NonNull String str, String str2) {
        return this.sp.getString(str, str2);
    }

    public Set<String> getStringSet(@NonNull String str, Set<String> set) {
        return this.sp.getStringSet(str, set);
    }

    public void put(@NonNull String str, String str2, boolean z6) {
        if (z6) {
            this.sp.edit().putString(str, str2).commit();
        } else {
            this.sp.edit().putString(str, str2).apply();
        }
    }

    public void remove(@NonNull String str, boolean z6) {
        if (z6) {
            this.sp.edit().remove(str).commit();
        } else {
            this.sp.edit().remove(str).apply();
        }
    }

    private SPUtils(String str, int i7) {
        this.sp = Utils.getApp().getSharedPreferences(str, i7);
    }

    public static SPUtils getInstance(String str) {
        return getInstance(str, 0);
    }

    public static SPUtils getInstance(String str, int i7) {
        if (isSpace(str)) {
            str = "spUtils";
        }
        Map<String, SPUtils> map = SP_UTILS_MAP;
        SPUtils sPUtils = map.get(str);
        if (sPUtils == null) {
            synchronized (SPUtils.class) {
                try {
                    sPUtils = map.get(str);
                    if (sPUtils == null) {
                        sPUtils = new SPUtils(str, i7);
                        map.put(str, sPUtils);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sPUtils;
    }

    public void put(@NonNull String str, int i7) {
        put(str, i7, false);
    }

    public void put(@NonNull String str, int i7, boolean z6) {
        if (z6) {
            this.sp.edit().putInt(str, i7).commit();
        } else {
            this.sp.edit().putInt(str, i7).apply();
        }
    }

    public void put(@NonNull String str, long j7) {
        put(str, j7, false);
    }

    public void put(@NonNull String str, long j7, boolean z6) {
        if (z6) {
            this.sp.edit().putLong(str, j7).commit();
        } else {
            this.sp.edit().putLong(str, j7).apply();
        }
    }

    public void put(@NonNull String str, float f7) {
        put(str, f7, false);
    }

    public void put(@NonNull String str, float f7, boolean z6) {
        if (z6) {
            this.sp.edit().putFloat(str, f7).commit();
        } else {
            this.sp.edit().putFloat(str, f7).apply();
        }
    }

    public void put(@NonNull String str, boolean z6) {
        put(str, z6, false);
    }

    public void put(@NonNull String str, boolean z6, boolean z7) {
        if (z7) {
            this.sp.edit().putBoolean(str, z6).commit();
        } else {
            this.sp.edit().putBoolean(str, z6).apply();
        }
    }

    public void put(@NonNull String str, Set<String> set) {
        put(str, set, false);
    }

    public void put(@NonNull String str, Set<String> set, boolean z6) {
        if (z6) {
            this.sp.edit().putStringSet(str, set).commit();
        } else {
            this.sp.edit().putStringSet(str, set).apply();
        }
    }
}
