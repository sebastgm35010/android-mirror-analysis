package com.google.android.libraries.places.internal;

import com.mapbox.search.result.SearchAddress;
import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbkg {
    private static final long zza = TimeUnit.SECONDS.toNanos(1);

    @Nullable
    public static Boolean zza(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    @Nullable
    public static Double zzb(Map map, String str) {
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

    @Nullable
    public static Integer zzc(Map map, String str) {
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

    public static Long zzd(Map map, String str) {
        boolean z6;
        int iCharAt;
        String strZze = zze(map, str);
        if (strZze == null) {
            return null;
        }
        try {
            if (strZze.isEmpty() || strZze.charAt(strZze.length() - 1) != 's') {
                throw new ParseException("Invalid duration string: ".concat(strZze), 0);
            }
            if (strZze.charAt(0) == '-') {
                strZze = strZze.substring(1);
                z6 = true;
            } else {
                z6 = false;
            }
            String strSubstring = strZze.substring(0, strZze.length() - 1);
            String strSubstring2 = "";
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf != -1) {
                strSubstring2 = strSubstring.substring(iIndexOf + 1);
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            long j7 = Long.parseLong(strSubstring);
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
            if (j7 < 0) {
                throw new ParseException("Invalid duration string: ".concat(strZze), 0);
            }
            if (z6) {
                j7 = -j7;
                iCharAt = -iCharAt;
            }
            long j8 = iCharAt;
            try {
                long j9 = zza;
                if (j8 <= (-j9) || j8 >= j9) {
                    long j10 = j8 / j9;
                    int i8 = zzajm.zza;
                    long j11 = j7 + j10;
                    if (!((j7 ^ j10) < 0) && !(((j7 ^ j11) > 0 ? 1 : ((j7 ^ j11) == 0 ? 0 : -1)) >= 0)) {
                        throw new ArithmeticException("overflow: checkedAdd(" + j7 + SearchAddress.SEPARATOR + j10 + ")");
                    }
                    iCharAt = (int) (j8 % j9);
                    j7 = j11;
                }
                if (j7 > 0 && iCharAt < 0) {
                    j7--;
                    iCharAt = (int) (((long) iCharAt) + j9);
                }
                if (j7 < 0 && iCharAt > 0) {
                    j7++;
                    iCharAt = (int) (((long) iCharAt) - j9);
                }
                if (j7 >= -315576000000L && j7 <= 315576000000L) {
                    long j12 = iCharAt;
                    if (j12 >= -999999999 && j12 < j9 && ((j7 >= 0 && iCharAt >= 0) || (j7 <= 0 && iCharAt <= 0))) {
                        long nanos = TimeUnit.SECONDS.toNanos(j7);
                        long j13 = nanos + j12;
                        if (!(((nanos ^ j13) >= 0) | ((nanos ^ j12) < 0))) {
                            j13 = ((j13 >>> 63) ^ 1) + Long.MAX_VALUE;
                        }
                        return Long.valueOf(j13);
                    }
                }
                throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(j7), Integer.valueOf(iCharAt)));
            } catch (IllegalArgumentException unused) {
                throw new ParseException("Duration value is out of range.", 0);
            }
        } catch (ParseException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Nullable
    public static String zze(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    public static List zzf(List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (!(list.get(i7) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i7), Integer.valueOf(i7), list));
            }
        }
        return list;
    }

    @Nullable
    public static List zzg(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    @Nullable
    public static List zzh(Map map, String str) {
        List listZzg = zzg(map, str);
        if (listZzg == null) {
            return null;
        }
        zzf(listZzg);
        return listZzg;
    }

    @Nullable
    public static List zzi(Map map, String str) {
        List listZzg = zzg(map, str);
        if (listZzg == null) {
            return null;
        }
        for (int i7 = 0; i7 < listZzg.size(); i7++) {
            if (!(listZzg.get(i7) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listZzg.get(i7), Integer.valueOf(i7), listZzg));
            }
        }
        return listZzg;
    }

    @Nullable
    public static Map zzj(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }
}
