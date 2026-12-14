package com.google.android.libraries.navigation.internal.aeu;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f18609a = TimeUnit.SECONDS.toNanos(1);

    public static Boolean a(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    public static Double b(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
        }
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
        }
    }

    public static Integer c(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
        }
        Double d7 = (Double) obj;
        int iIntValue = d7.intValue();
        if (iIntValue == d7.doubleValue()) {
            return Integer.valueOf(iIntValue);
        }
        throw new ClassCastException("Number expected to be integer: ".concat(String.valueOf(d7)));
    }

    public static Long d(Map map, String str) {
        boolean z6;
        int iCharAt;
        String strE = e(map, str);
        if (strE == null) {
            return null;
        }
        try {
            if (strE.isEmpty() || strE.charAt(strE.length() - 1) != 's') {
                throw new ParseException("Invalid duration string: ".concat(strE), 0);
            }
            if (strE.charAt(0) == '-') {
                strE = strE.substring(1);
                z6 = true;
            } else {
                z6 = false;
            }
            String strSubstring = strE.substring(0, strE.length() - 1);
            String strSubstring2 = "";
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf != -1) {
                strSubstring2 = strSubstring.substring(iIndexOf + 1);
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            long jB = Long.parseLong(strSubstring);
            if (strSubstring2.isEmpty()) {
                iCharAt = 0;
            } else {
                iCharAt = 0;
                for (int i7 = 0; i7 < 9; i7++) {
                    iCharAt *= 10;
                    if (i7 < strSubstring2.length()) {
                        if (strSubstring2.charAt(i7) < '0' || strSubstring2.charAt(i7) > '9') {
                            throw new ParseException("Invalid nanoseconds.", 0);
                        }
                        iCharAt += strSubstring2.charAt(i7) - '0';
                    }
                }
            }
            if (jB < 0) {
                throw new ParseException("Invalid duration string: ".concat(strE), 0);
            }
            if (z6) {
                jB = -jB;
                iCharAt = -iCharAt;
            }
            long j7 = iCharAt;
            try {
                long j8 = f18609a;
                if (j7 <= (-j8) || j7 >= j8) {
                    jB = com.google.android.libraries.navigation.internal.yy.g.b(jB, j7 / j8);
                    iCharAt = (int) (j7 % j8);
                }
                if (jB > 0 && iCharAt < 0) {
                    jB--;
                    iCharAt = (int) (((long) iCharAt) + j8);
                }
                if (jB < 0 && iCharAt > 0) {
                    jB++;
                    iCharAt = (int) (((long) iCharAt) - j8);
                }
                if (jB >= -315576000000L && jB <= 315576000000L) {
                    long j9 = iCharAt;
                    if (j9 >= -999999999 && j9 < j8 && ((jB >= 0 && iCharAt >= 0) || (jB <= 0 && iCharAt <= 0))) {
                        long nanos = TimeUnit.SECONDS.toNanos(jB);
                        long j10 = nanos + j9;
                        if (!(((j9 ^ nanos) < 0) | ((nanos ^ j10) >= 0))) {
                            j10 = ((j10 >>> 63) ^ 1) + Long.MAX_VALUE;
                        }
                        return Long.valueOf(j10);
                    }
                }
                throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(jB), Integer.valueOf(iCharAt)));
            } catch (IllegalArgumentException unused) {
                throw new ParseException("Duration value is out of range.", 0);
            }
        } catch (ParseException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static String e(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    public static List f(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    public static List g(Map map, String str) {
        List listF = f(map, str);
        if (listF == null) {
            return null;
        }
        j(listF);
        return listF;
    }

    public static List h(Map map, String str) {
        List listF = f(map, str);
        if (listF == null) {
            return null;
        }
        for (int i7 = 0; i7 < listF.size(); i7++) {
            if (!(listF.get(i7) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listF.get(i7), Integer.valueOf(i7), listF));
            }
        }
        return listF;
    }

    public static Map i(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    public static void j(List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (!(list.get(i7) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i7), Integer.valueOf(i7), list));
            }
        }
    }
}
