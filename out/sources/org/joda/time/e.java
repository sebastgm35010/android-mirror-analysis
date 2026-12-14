package org.joda.time;

import java.text.DateFormatSymbols;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f59603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile a f59604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReference f59605c;

    public interface a {
        long G();
    }

    static class b implements a {
        b() {
        }

        @Override // org.joda.time.e.a
        public long G() {
            return System.currentTimeMillis();
        }
    }

    static {
        b bVar = new b();
        f59603a = bVar;
        f59604b = bVar;
        f59605c = new AtomicReference();
    }

    private static Map a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        linkedHashMap.put("UT", dateTimeZone);
        linkedHashMap.put("UTC", dateTimeZone);
        linkedHashMap.put("GMT", dateTimeZone);
        h(linkedHashMap, "EST", "America/New_York");
        h(linkedHashMap, "EDT", "America/New_York");
        h(linkedHashMap, "CST", "America/Chicago");
        h(linkedHashMap, "CDT", "America/Chicago");
        h(linkedHashMap, "MST", "America/Denver");
        h(linkedHashMap, "MDT", "America/Denver");
        h(linkedHashMap, "PST", "America/Los_Angeles");
        h(linkedHashMap, "PDT", "America/Los_Angeles");
        return Collections.unmodifiableMap(linkedHashMap);
    }

    public static final long b() {
        return f59604b.G();
    }

    public static final org.joda.time.a c(org.joda.time.a aVar) {
        return aVar == null ? ISOChronology.V() : aVar;
    }

    public static final DateFormatSymbols d(Locale locale) {
        try {
            return (DateFormatSymbols) DateFormatSymbols.class.getMethod("getInstance", Locale.class).invoke(null, locale);
        } catch (Exception unused) {
            return new DateFormatSymbols(locale);
        }
    }

    public static final Map e() {
        AtomicReference atomicReference = f59605c;
        Map map = (Map) atomicReference.get();
        if (map != null) {
            return map;
        }
        Map mapA = a();
        return !androidx.lifecycle.e.a(atomicReference, null, mapA) ? (Map) atomicReference.get() : mapA;
    }

    public static final org.joda.time.a f(p pVar) {
        if (pVar == null) {
            return ISOChronology.V();
        }
        org.joda.time.a aVarO = pVar.O();
        return aVarO == null ? ISOChronology.V() : aVarO;
    }

    public static final long g(p pVar) {
        return pVar == null ? b() : pVar.G();
    }

    private static void h(Map map, String str, String str2) {
        try {
            map.put(str, DateTimeZone.forID(str2));
        } catch (RuntimeException unused) {
        }
    }
}
