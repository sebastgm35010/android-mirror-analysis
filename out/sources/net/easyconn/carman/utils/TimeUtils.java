package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes8.dex */
public class TimeUtils {
    public static final long MILLIS_IN_DAY = 86400000;
    private static long ONE_DAY = 3600000 * 24;
    private static long ONE_HOUR = 3600000;
    public static final int SECONDS_IN_DAY = 86400;
    static String TAG = "TimeUtils";

    public static long dataToStamp(String str) {
        new Date();
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(str).getTime();
        } catch (ParseException e7) {
            e7.printStackTrace();
            return -1L;
        }
    }

    public static String dateFormatConversion(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new SimpleDateFormat(EasyDriveProp.DATEFORMATE).parse(str));
        } catch (ParseException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static String dateFormatConversion_2(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault()).format(new SimpleDateFormat(EasyDriveProp.DATEFORMATE).parse(str));
        } catch (ParseException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static String dateFormatReserveTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new SimpleDateFormat(EasyDriveProp.DATEFORMATE).parse(str));
        } catch (ParseException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static String formatDateTime(long j7) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j7));
    }

    public static long formatStringTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return new SimpleDateFormat(EasyDriveProp.DATEFORMATE).parse(str).getTime();
        } catch (ParseException e7) {
            L.e(TAG, e7);
            return 0L;
        }
    }

    @SuppressLint({"SimpleDateFormat"})
    public static String formatTime(long j7) {
        return j7 == 0 ? "0" : new SimpleDateFormat(EasyDriveProp.DATEFORMATE).format(new Date(j7));
    }

    @SuppressLint({"SimpleDateFormat"})
    public static String formatTimeStamp(long j7) {
        return j7 == 0 ? "0" : new SimpleDateFormat("dd.MM.yyyy HH:mm:ss.zzz").format(new Date(j7));
    }

    public static String getBeforeDay() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        return new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
    }

    public static Calendar getBeforeDayCal() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        return calendar;
    }

    public static String getBeforeDays(int i7) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -i7);
        return new SimpleDateFormat(EasyDriveProp.DATEFORMATE).format(calendar.getTime());
    }

    public static String getFormatActivityTime(long j7, long j8) {
        Object objValueOf;
        Object objValueOf2;
        if (j7 <= 0 || j8 <= 0) {
            return null;
        }
        Calendar calendar = Calendar.getInstance(Locale.getDefault());
        calendar.setTimeInMillis(j7);
        int i7 = calendar.get(2) + 1;
        int i8 = calendar.get(5);
        int i9 = calendar.get(11);
        int i10 = calendar.get(12);
        calendar.setTimeInMillis(j8);
        int i11 = calendar.get(2) + 1;
        int i12 = calendar.get(5);
        int i13 = calendar.get(11);
        int i14 = calendar.get(12);
        Object[] objArr = new Object[8];
        objArr[0] = Integer.valueOf(i7);
        objArr[1] = Integer.valueOf(i8);
        objArr[2] = Integer.valueOf(i9);
        if (i10 < 10) {
            objValueOf = "0" + i10;
        } else {
            objValueOf = Integer.valueOf(i10);
        }
        objArr[3] = objValueOf;
        objArr[4] = Integer.valueOf(i11);
        objArr[5] = Integer.valueOf(i12);
        objArr[6] = Integer.valueOf(i13);
        if (i14 < 10) {
            objValueOf2 = "0" + i14;
        } else {
            objValueOf2 = Integer.valueOf(i14);
        }
        objArr[7] = objValueOf2;
        return String.format("%s月%s日 %s:%s - %s月%s日 %s:%s", objArr);
    }

    public static String getPartyItemDisplayTime(long j7) {
        if (j7 <= 0) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j7;
        long j8 = ONE_HOUR;
        if (jCurrentTimeMillis <= j8) {
            return "刚刚";
        }
        long j9 = ONE_DAY;
        return jCurrentTimeMillis < j9 ? String.format("%s小时前", Integer.valueOf((int) (jCurrentTimeMillis / j8))) : String.format("%s天前", Integer.valueOf((int) (jCurrentTimeMillis / j9)));
    }

    public static long getTimesMorning() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static long getTimesNight() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 24);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static Calendar getToDayCal() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 0);
        return calendar;
    }

    public static String getToday() {
        return new SimpleDateFormat("yyyy-MM-dd").format(Long.valueOf(System.currentTimeMillis()));
    }

    public static Date getTodayMorningDate() {
        return new Date(getTimesMorning());
    }

    public static Date getTodayNightDate() {
        return new Date(getTimesNight());
    }

    public static boolean isAfter(long j7, long j8) {
        return !isSameDayOfMillis(j7, j8) && j8 > j7;
    }

    public static boolean isSameDayOfMillis(long j7, long j8) {
        long j9 = j7 - j8;
        return j9 < 86400000 && j9 > -86400000 && toDay(j7) == toDay(j8);
    }

    public static boolean isToday(String str) {
        Date date;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            date = simpleDateFormat.parse(str);
        } catch (ParseException e7) {
            e7.printStackTrace();
            date = null;
        }
        return date != null && simpleDateFormat.format(new Date()).equals(simpleDateFormat.format(date));
    }

    public static long toDay(long j7) {
        return (j7 + ((long) TimeZone.getDefault().getOffset(j7))) / 86400000;
    }
}
