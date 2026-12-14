package com.blankj.utilcode.util;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class DebouncingUtils {
    private static final int CACHE_SIZE = 64;
    private static final long DEBOUNCING_DEFAULT_VALUE = 1000;
    private static final Map<String, Long> KEY_MILLIS_MAP = new ConcurrentHashMap(64);

    private DebouncingUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    private static void clearIfNecessary(long j7) {
        Map<String, Long> map = KEY_MILLIS_MAP;
        if (map.size() < 64) {
            return;
        }
        Iterator<Map.Entry<String, Long>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (j7 >= it.next().getValue().longValue()) {
                it.remove();
            }
        }
    }

    public static boolean isValid(@NonNull View view) {
        return isValid(view, 1000L);
    }

    public static boolean isValid(@NonNull View view, long j7) {
        return isValid(String.valueOf(view.hashCode()), j7);
    }

    public static boolean isValid(@NonNull String str, long j7) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("The key is null.");
        }
        if (j7 >= 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            clearIfNecessary(jElapsedRealtime);
            Map<String, Long> map = KEY_MILLIS_MAP;
            Long l6 = map.get(str);
            if (l6 != null && jElapsedRealtime < l6.longValue()) {
                return false;
            }
            map.put(str, Long.valueOf(jElapsedRealtime + j7));
            return true;
        }
        throw new IllegalArgumentException("The duration is less than 0.");
    }
}
