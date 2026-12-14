package org.joda.time.chrono;

import java.text.DateFormatSymbols;
import java.util.Comparator;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes8.dex */
class m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static ConcurrentMap f59552p = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f59553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f59554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f59555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f59556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f59557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f59558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TreeMap f59559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TreeMap f59560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TreeMap f59561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f59562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f59563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f59564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f59565m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f59566n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f59567o;

    private m(Locale locale) {
        DateFormatSymbols dateFormatSymbolsD = org.joda.time.e.d(locale);
        this.f59553a = dateFormatSymbolsD.getEras();
        this.f59554b = s(dateFormatSymbolsD.getWeekdays());
        this.f59555c = s(dateFormatSymbolsD.getShortWeekdays());
        this.f59556d = t(dateFormatSymbolsD.getMonths());
        this.f59557e = t(dateFormatSymbolsD.getShortMonths());
        this.f59558f = dateFormatSymbolsD.getAmPmStrings();
        Integer[] numArr = new Integer[13];
        for (int i7 = 0; i7 < 13; i7++) {
            numArr[i7] = Integer.valueOf(i7);
        }
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap treeMap = new TreeMap(comparator);
        this.f59559g = treeMap;
        b(treeMap, this.f59553a, numArr);
        if ("en".equals(locale.getLanguage())) {
            treeMap.put("BCE", numArr[0]);
            treeMap.put("CE", numArr[1]);
        }
        TreeMap treeMap2 = new TreeMap(comparator);
        this.f59560h = treeMap2;
        b(treeMap2, this.f59554b, numArr);
        b(treeMap2, this.f59555c, numArr);
        a(treeMap2, 1, 7, numArr);
        TreeMap treeMap3 = new TreeMap(comparator);
        this.f59561i = treeMap3;
        b(treeMap3, this.f59556d, numArr);
        b(treeMap3, this.f59557e, numArr);
        a(treeMap3, 1, 12, numArr);
        this.f59562j = o(this.f59553a);
        this.f59563k = o(this.f59554b);
        this.f59564l = o(this.f59555c);
        this.f59565m = o(this.f59556d);
        this.f59566n = o(this.f59557e);
        this.f59567o = o(this.f59558f);
    }

    private static void a(TreeMap treeMap, int i7, int i8, Integer[] numArr) {
        while (i7 <= i8) {
            treeMap.put(String.valueOf(i7).intern(), numArr[i7]);
            i7++;
        }
    }

    private static void b(TreeMap treeMap, String[] strArr, Integer[] numArr) {
        int length = strArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            String str = strArr[length];
            if (str != null) {
                treeMap.put(str, numArr[length]);
            }
        }
    }

    static m h(Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        m mVar = (m) f59552p.get(locale);
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(locale);
        m mVar3 = (m) f59552p.putIfAbsent(locale, mVar2);
        return mVar3 != null ? mVar3 : mVar2;
    }

    private static int o(String[] strArr) {
        int length;
        int length2 = strArr.length;
        int i7 = 0;
        while (true) {
            length2--;
            if (length2 < 0) {
                return i7;
            }
            String str = strArr[length2];
            if (str != null && (length = str.length()) > i7) {
                i7 = length;
            }
        }
    }

    private static String[] s(String[] strArr) {
        String[] strArr2 = new String[8];
        int i7 = 1;
        while (i7 < 8) {
            strArr2[i7] = strArr[i7 < 7 ? i7 + 1 : 1];
            i7++;
        }
        return strArr2;
    }

    private static String[] t(String[] strArr) {
        String[] strArr2 = new String[13];
        for (int i7 = 1; i7 < 13; i7++) {
            strArr2[i7] = strArr[i7 - 1];
        }
        return strArr2;
    }

    public int c(String str) {
        Integer num = (Integer) this.f59560h.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new org.joda.time.i(org.joda.time.d.G(), str);
    }

    public String d(int i7) {
        return this.f59555c[i7];
    }

    public String e(int i7) {
        return this.f59554b[i7];
    }

    public int f(String str) {
        Integer num = (Integer) this.f59559g.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new org.joda.time.i(org.joda.time.d.I(), str);
    }

    public String g(int i7) {
        return this.f59553a[i7];
    }

    public int i() {
        return this.f59563k;
    }

    public int j() {
        return this.f59562j;
    }

    public int k() {
        return this.f59567o;
    }

    public int l() {
        return this.f59565m;
    }

    public int m(String str) {
        String[] strArr = this.f59558f;
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                throw new org.joda.time.i(org.joda.time.d.M(), str);
            }
        } while (!strArr[length].equalsIgnoreCase(str));
        return length;
    }

    public String n(int i7) {
        return this.f59558f[i7];
    }

    public int p(String str) {
        Integer num = (Integer) this.f59561i.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new org.joda.time.i(org.joda.time.d.T(), str);
    }

    public String q(int i7) {
        return this.f59557e[i7];
    }

    public String r(int i7) {
        return this.f59556d[i7];
    }
}
