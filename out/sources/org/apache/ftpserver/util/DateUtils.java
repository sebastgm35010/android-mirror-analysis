package org.apache.ftpserver.util;

import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class DateUtils {
    private static final TimeZone TIME_ZONE_UTC = DesugarTimeZone.getTimeZone("UTC");
    private static final String[] MONTHS = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    private static final ThreadLocal<DateFormat> FTP_DATE_FORMAT = new ThreadLocal<DateFormat>() { // from class: org.apache.ftpserver.util.DateUtils.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            return simpleDateFormat;
        }
    };

    public static final String getFtpDate(long j7) {
        StringBuilder sb = new StringBuilder(20);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TIME_ZONE_UTC);
        gregorianCalendar.setTimeInMillis(j7);
        sb.append(gregorianCalendar.get(1));
        int i7 = gregorianCalendar.get(2) + 1;
        if (i7 < 10) {
            sb.append('0');
        }
        sb.append(i7);
        int i8 = gregorianCalendar.get(5);
        if (i8 < 10) {
            sb.append('0');
        }
        sb.append(i8);
        int i9 = gregorianCalendar.get(11);
        if (i9 < 10) {
            sb.append('0');
        }
        sb.append(i9);
        int i10 = gregorianCalendar.get(12);
        if (i10 < 10) {
            sb.append('0');
        }
        sb.append(i10);
        int i11 = gregorianCalendar.get(13);
        if (i11 < 10) {
            sb.append('0');
        }
        sb.append(i11);
        sb.append('.');
        int i12 = gregorianCalendar.get(14);
        if (i12 < 100) {
            sb.append('0');
        }
        if (i12 < 10) {
            sb.append('0');
        }
        sb.append(i12);
        return sb.toString();
    }

    public static final String getISO8601Date(long j7) {
        StringBuilder sb = new StringBuilder(19);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j7);
        sb.append(gregorianCalendar.get(1));
        sb.append('-');
        int i7 = gregorianCalendar.get(2) + 1;
        if (i7 < 10) {
            sb.append('0');
        }
        sb.append(i7);
        sb.append('-');
        int i8 = gregorianCalendar.get(5);
        if (i8 < 10) {
            sb.append('0');
        }
        sb.append(i8);
        sb.append('T');
        int i9 = gregorianCalendar.get(11);
        if (i9 < 10) {
            sb.append('0');
        }
        sb.append(i9);
        sb.append(':');
        int i10 = gregorianCalendar.get(12);
        if (i10 < 10) {
            sb.append('0');
        }
        sb.append(i10);
        sb.append(':');
        int i11 = gregorianCalendar.get(13);
        if (i11 < 10) {
            sb.append('0');
        }
        sb.append(i11);
        return sb.toString();
    }

    public static final String getUnixDate(long j7) {
        if (j7 < 0) {
            return "------------";
        }
        StringBuilder sb = new StringBuilder(16);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j7);
        sb.append(MONTHS[gregorianCalendar.get(2)]);
        sb.append(' ');
        int i7 = gregorianCalendar.get(5);
        if (i7 < 10) {
            sb.append(' ');
        }
        sb.append(i7);
        sb.append(' ');
        if (Math.abs(System.currentTimeMillis() - j7) > 15811200000L) {
            int i8 = gregorianCalendar.get(1);
            sb.append(' ');
            sb.append(i8);
        } else {
            int i9 = gregorianCalendar.get(11);
            if (i9 < 10) {
                sb.append('0');
            }
            sb.append(i9);
            sb.append(':');
            int i10 = gregorianCalendar.get(12);
            if (i10 < 10) {
                sb.append('0');
            }
            sb.append(i10);
        }
        return sb.toString();
    }

    public static final Date parseFTPDate(String str) throws ParseException {
        return FTP_DATE_FORMAT.get().parse(str);
    }
}
