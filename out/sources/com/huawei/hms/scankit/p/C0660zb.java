package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0660zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f44636a = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})T(\\d{2})(\\d{2})(\\d{2})Z");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f44637b = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})T(\\d{2})(\\d{2})(\\d{2})");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f44638c = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f44639d = Pattern.compile("(\\d{4})(\\d{2})(\\d{2})\\d{6}Z");

    static void a(String str, HmsScan.EventTime eventTime) {
        Matcher matcher = f44636a.matcher(str);
        Matcher matcher2 = f44637b.matcher(str);
        Matcher matcher3 = f44638c.matcher(str);
        Matcher matcher4 = f44639d.matcher(str);
        try {
            if (matcher.matches()) {
                a(eventTime, Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)));
                b(eventTime, Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                eventTime.isUTCTime = true;
                eventTime.originalValue = str;
            } else if (matcher2.matches()) {
                a(eventTime, Integer.parseInt(matcher2.group(1)), Integer.parseInt(matcher2.group(2)), Integer.parseInt(matcher2.group(3)));
                b(eventTime, Integer.parseInt(matcher2.group(4)), Integer.parseInt(matcher2.group(5)), Integer.parseInt(matcher2.group(6)));
                eventTime.originalValue = str;
            } else if (matcher3.matches()) {
                a(eventTime, Integer.parseInt(matcher3.group(1)), Integer.parseInt(matcher3.group(2)), Integer.parseInt(matcher3.group(3)));
                eventTime.originalValue = str;
            } else if (matcher4.matches()) {
                a(eventTime, Integer.parseInt(matcher4.group(1)), Integer.parseInt(matcher4.group(2)), Integer.parseInt(matcher4.group(3)));
            }
        } catch (NullPointerException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "NullPointerException");
        }
    }

    private static void b(HmsScan.EventTime eventTime, int i7, int i8, int i9) {
        eventTime.hours = i7;
        eventTime.minutes = i8;
        eventTime.seconds = i9;
    }

    private static void a(HmsScan.EventTime eventTime, int i7, int i8, int i9) {
        eventTime.year = i7;
        eventTime.month = i8;
        eventTime.day = i9;
    }
}
