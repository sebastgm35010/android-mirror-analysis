package org.wlf.filedownloader.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.wlf.filedownloader.base.WLFLog;

/* JADX INFO: loaded from: classes8.dex */
public class DateUtil {
    private static final Map<String, ThreadLocal<SimpleDateFormat>> DATE_FORMAT_MAP = new ConcurrentHashMap();
    static String TAG = "DateUtil";

    public static String date2String_yyyy_MM_dd_HH_mm_ss(Date date) {
        return getSimpleDateFormat(EasyDriveProp.DATEFORMATE).format(date);
    }

    private static SimpleDateFormat getSimpleDateFormat(@NonNull String str) {
        Map<String, ThreadLocal<SimpleDateFormat>> map = DATE_FORMAT_MAP;
        ThreadLocal<SimpleDateFormat> threadLocal = map.get(str);
        if (threadLocal == null) {
            threadLocal = new ThreadLocal<>();
            map.put(str, threadLocal);
        }
        SimpleDateFormat simpleDateFormat = threadLocal.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str, Locale.getDefault());
        threadLocal.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    public static Date string2Date_yyyy_MM_dd_HH_mm_ss(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return getSimpleDateFormat(EasyDriveProp.DATEFORMATE).parse(str);
        } catch (ParseException e7) {
            WLFLog.e(TAG, e7);
            return null;
        }
    }
}
