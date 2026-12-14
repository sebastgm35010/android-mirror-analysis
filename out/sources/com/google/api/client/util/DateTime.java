package com.google.api.client.util;

import j$.util.DesugarTimeZone;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class DateTime implements Serializable {
    private static final TimeZone GMT = DesugarTimeZone.getTimeZone("GMT");
    private static final Pattern RFC3339_PATTERN = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d+)?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");
    private static final long serialVersionUID = 1;
    private final boolean dateOnly;
    private final int tzShift;
    private final long value;

    public DateTime(Date date, TimeZone timeZone) {
        this(false, date.getTime(), timeZone == null ? null : Integer.valueOf(timeZone.getOffset(date.getTime()) / 60000));
    }

    private static void appendInt(StringBuilder sb, int i7, int i8) {
        if (i7 < 0) {
            sb.append('-');
            i7 = -i7;
        }
        int i9 = i7;
        while (i9 > 0) {
            i9 /= 10;
            i8--;
        }
        for (int i10 = 0; i10 < i8; i10++) {
            sb.append('0');
        }
        if (i7 != 0) {
            sb.append(i7);
        }
    }

    public static DateTime parseRfc3339(String str) throws NumberFormatException {
        int i7;
        int i8;
        int i9;
        int i10;
        Integer numValueOf;
        Matcher matcher = RFC3339_PATTERN.matcher(str);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(str);
            throw new NumberFormatException(strValueOf.length() != 0 ? "Invalid date/time format: ".concat(strValueOf) : new String("Invalid date/time format: "));
        }
        int i11 = Integer.parseInt(matcher.group(1));
        int i12 = Integer.parseInt(matcher.group(2)) - 1;
        int i13 = Integer.parseInt(matcher.group(3));
        int i14 = 0;
        boolean z6 = matcher.group(4) != null;
        String strGroup = matcher.group(9);
        boolean z7 = strGroup != null;
        if (z7 && !z6) {
            String strValueOf2 = String.valueOf(str);
            throw new NumberFormatException(strValueOf2.length() != 0 ? "Invalid date/time format, cannot specify time zone shift without specifying time: ".concat(strValueOf2) : new String("Invalid date/time format, cannot specify time zone shift without specifying time: "));
        }
        if (z6) {
            int i15 = Integer.parseInt(matcher.group(5));
            int i16 = Integer.parseInt(matcher.group(6));
            int i17 = Integer.parseInt(matcher.group(7));
            if (matcher.group(8) != null) {
                i10 = i17;
                i8 = i15;
                i7 = Integer.parseInt(matcher.group(8).substring(1));
                i9 = i16;
            } else {
                i9 = i16;
                i10 = i17;
                i8 = i15;
                i7 = 0;
            }
        } else {
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.set(i11, i12, i13, i8, i9, i10);
        gregorianCalendar.set(14, i7);
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        if (z6 && z7) {
            if (Character.toUpperCase(strGroup.charAt(0)) != 'Z') {
                int i18 = (Integer.parseInt(matcher.group(11)) * 60) + Integer.parseInt(matcher.group(12));
                if (matcher.group(10).charAt(0) == '-') {
                    i18 = -i18;
                }
                i14 = i18;
                timeInMillis -= ((long) i14) * 60000;
            }
            numValueOf = Integer.valueOf(i14);
        } else {
            numValueOf = null;
        }
        return new DateTime(true ^ z6, timeInMillis, numValueOf);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DateTime)) {
            return false;
        }
        DateTime dateTime = (DateTime) obj;
        return this.dateOnly == dateTime.dateOnly && this.value == dateTime.value && this.tzShift == dateTime.tzShift;
    }

    public int getTimeZoneShift() {
        return this.tzShift;
    }

    public long getValue() {
        return this.value;
    }

    public int hashCode() {
        long[] jArr = new long[3];
        jArr[0] = this.value;
        jArr[1] = this.dateOnly ? 1L : 0L;
        jArr[2] = this.tzShift;
        return Arrays.hashCode(jArr);
    }

    public boolean isDateOnly() {
        return this.dateOnly;
    }

    public String toString() {
        return toStringRfc3339();
    }

    public String toStringRfc3339() {
        StringBuilder sb = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.setTimeInMillis(this.value + (((long) this.tzShift) * 60000));
        appendInt(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        appendInt(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        appendInt(sb, gregorianCalendar.get(5), 2);
        if (!this.dateOnly) {
            sb.append('T');
            appendInt(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            appendInt(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            appendInt(sb, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                sb.append('.');
                appendInt(sb, gregorianCalendar.get(14), 3);
            }
            int i7 = this.tzShift;
            if (i7 == 0) {
                sb.append('Z');
            } else {
                if (i7 > 0) {
                    sb.append('+');
                } else {
                    sb.append('-');
                    i7 = -i7;
                }
                appendInt(sb, i7 / 60, 2);
                sb.append(':');
                appendInt(sb, i7 % 60, 2);
            }
        }
        return sb.toString();
    }

    public DateTime(long j7) {
        this(false, j7, null);
    }

    public DateTime(Date date) {
        this(date.getTime());
    }

    public DateTime(long j7, int i7) {
        this(false, j7, Integer.valueOf(i7));
    }

    public DateTime(boolean z6, long j7, Integer num) {
        int offset;
        this.dateOnly = z6;
        this.value = j7;
        if (z6) {
            offset = 0;
        } else {
            offset = num == null ? TimeZone.getDefault().getOffset(j7) / 60000 : num.intValue();
        }
        this.tzShift = offset;
    }

    public DateTime(String str) {
        DateTime rfc3339 = parseRfc3339(str);
        this.dateOnly = rfc3339.dateOnly;
        this.value = rfc3339.value;
        this.tzShift = rfc3339.tzShift;
    }
}
