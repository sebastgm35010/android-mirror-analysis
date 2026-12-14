package net.easyconn.carman.utils;

import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes8.dex */
public class ResourcesUtil {
    private static final String TAG = "ResourcesUtil";

    @NonNull
    public static String getIdName(@IdRes int i7) {
        try {
            for (Field field : net.easyconn.carman.common.R.id.class.getDeclaredFields()) {
                if (((Integer) field.get(null)).intValue() == i7) {
                    return field.getName();
                }
            }
            return "";
        } catch (Exception e7) {
            L.e(TAG, e7);
            return "";
        }
    }
}
