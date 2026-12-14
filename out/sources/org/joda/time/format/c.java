package org.joda.time.format;

import androidx.work.WorkRequest;
import com.blankj.utilcode.constant.TimeConstants;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.MediaPeriodQueue;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.internal.connection.RealConnection;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f59617a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f59618b;

    static class a implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f59619b;

        a(char c7) {
            this.f59619b = c7;
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            char upperCase;
            char upperCase2;
            if (i7 >= charSequence.length()) {
                return ~i7;
            }
            char cCharAt = charSequence.charAt(i7);
            char c7 = this.f59619b;
            return (cCharAt == c7 || (upperCase = Character.toUpperCase(cCharAt)) == (upperCase2 = Character.toUpperCase(c7)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) ? i7 + 1 : ~i7;
        }

        @Override // org.joda.time.format.k
        public int f() {
            return 1;
        }

        @Override // org.joda.time.format.m
        public int g() {
            return 1;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(this.f59619b);
        }
    }

    static class b implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.joda.time.format.m[] f59620b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final org.joda.time.format.k[] f59621f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final int f59622g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final int f59623h0;

        b(List list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            c(list, arrayList, arrayList2);
            if (arrayList.contains(null) || arrayList.isEmpty()) {
                this.f59620b = null;
                this.f59622g0 = 0;
            } else {
                int size = arrayList.size();
                this.f59620b = new org.joda.time.format.m[size];
                int iG = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    org.joda.time.format.m mVar = (org.joda.time.format.m) arrayList.get(i7);
                    iG += mVar.g();
                    this.f59620b[i7] = mVar;
                }
                this.f59622g0 = iG;
            }
            if (arrayList2.contains(null) || arrayList2.isEmpty()) {
                this.f59621f0 = null;
                this.f59623h0 = 0;
                return;
            }
            int size2 = arrayList2.size();
            this.f59621f0 = new org.joda.time.format.k[size2];
            int iF = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                org.joda.time.format.k kVar = (org.joda.time.format.k) arrayList2.get(i8);
                iF += kVar.f();
                this.f59621f0[i8] = kVar;
            }
            this.f59623h0 = iF;
        }

        private void b(List list, Object[] objArr) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        private void c(List list, List list2, List list3) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7 += 2) {
                Object obj = list.get(i7);
                if (obj instanceof b) {
                    b(list2, ((b) obj).f59620b);
                } else {
                    list2.add(obj);
                }
                Object obj2 = list.get(i7 + 1);
                if (obj2 instanceof b) {
                    b(list3, ((b) obj2).f59621f0);
                } else {
                    list3.add(obj2);
                }
            }
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            org.joda.time.format.k[] kVarArr = this.f59621f0;
            if (kVarArr == null) {
                throw new UnsupportedOperationException();
            }
            int length = kVarArr.length;
            for (int i8 = 0; i8 < length && i7 >= 0; i8++) {
                i7 = kVarArr[i8].a(eVar, charSequence, i7);
            }
            return i7;
        }

        boolean d() {
            return this.f59621f0 != null;
        }

        boolean e() {
            return this.f59620b != null;
        }

        @Override // org.joda.time.format.k
        public int f() {
            return this.f59623h0;
        }

        @Override // org.joda.time.format.m
        public int g() {
            return this.f59622g0;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) {
            org.joda.time.format.m[] mVarArr = this.f59620b;
            if (mVarArr == null) {
                throw new UnsupportedOperationException();
            }
            Locale locale2 = locale == null ? Locale.getDefault() : locale;
            for (org.joda.time.format.m mVar : mVarArr) {
                mVar.i(appendable, j7, aVar, i7, dateTimeZone, locale2);
            }
        }
    }

    /* JADX INFO: renamed from: org.joda.time.format.c$c, reason: collision with other inner class name */
    static class C0325c extends g {
        protected C0325c(org.joda.time.d dVar, int i7, boolean z6) {
            super(dVar, i7, z6, i7);
        }

        @Override // org.joda.time.format.c.f, org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            int i8;
            char cCharAt;
            int iA = super.a(eVar, charSequence, i7);
            if (iA < 0 || iA == (i8 = this.f59630f0 + i7)) {
                return iA;
            }
            if (this.f59631g0 && ((cCharAt = charSequence.charAt(i7)) == '-' || cCharAt == '+')) {
                i8++;
            }
            if (iA > i8) {
                return ~(i8 + 1);
            }
            return iA < i8 ? ~iA : iA;
        }
    }

    static class d implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.joda.time.d f59624b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        protected int f59625f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        protected int f59626g0;

        protected d(org.joda.time.d dVar, int i7, int i8) {
            this.f59624b = dVar;
            i8 = i8 > 18 ? 18 : i8;
            this.f59625f0 = i7;
            this.f59626g0 = i8;
        }

        private long[] b(long j7, org.joda.time.c cVar) {
            long j8;
            long jG = cVar.g().g();
            int i7 = this.f59626g0;
            while (true) {
                switch (i7) {
                    case 1:
                        j8 = 10;
                        break;
                    case 2:
                        j8 = 100;
                        break;
                    case 3:
                        j8 = 1000;
                        break;
                    case 4:
                        j8 = WorkRequest.MIN_BACKOFF_MILLIS;
                        break;
                    case 5:
                        j8 = 100000;
                        break;
                    case 6:
                        j8 = 1000000;
                        break;
                    case 7:
                        j8 = 10000000;
                        break;
                    case 8:
                        j8 = 100000000;
                        break;
                    case 9:
                        j8 = C.NANOS_PER_SECOND;
                        break;
                    case 10:
                        j8 = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
                        break;
                    case 11:
                        j8 = 100000000000L;
                        break;
                    case 12:
                        j8 = MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US;
                        break;
                    case 13:
                        j8 = 10000000000000L;
                        break;
                    case 14:
                        j8 = 100000000000000L;
                        break;
                    case 15:
                        j8 = 1000000000000000L;
                        break;
                    case 16:
                        j8 = 10000000000000000L;
                        break;
                    case 17:
                        j8 = 100000000000000000L;
                        break;
                    case 18:
                        j8 = 1000000000000000000L;
                        break;
                    default:
                        j8 = 1;
                        break;
                }
                if ((jG * j8) / j8 == jG) {
                    return new long[]{(j7 * j8) / jG, i7};
                }
                i7--;
            }
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            org.joda.time.c cVarK = this.f59624b.K(eVar.m());
            int iMin = Math.min(this.f59626g0, charSequence.length() - i7);
            long jG = cVarK.g().g() * 10;
            long j7 = 0;
            int i8 = 0;
            while (i8 < iMin) {
                char cCharAt = charSequence.charAt(i7 + i8);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i8++;
                jG /= 10;
                j7 += ((long) (cCharAt - '0')) * jG;
            }
            long j8 = j7 / 10;
            if (i8 == 0) {
                return ~i7;
            }
            if (j8 > 2147483647L) {
                return ~i7;
            }
            eVar.r(new g6.k(org.joda.time.d.Q(), g6.i.f47748b, cVarK.g()), (int) j8);
            return i7 + i8;
        }

        protected void c(Appendable appendable, long j7, org.joda.time.a aVar) throws IOException {
            org.joda.time.c cVarK = this.f59624b.K(aVar);
            int i7 = this.f59625f0;
            try {
                long jR = cVarK.r(j7);
                if (jR != 0) {
                    long[] jArrB = b(jR, cVarK);
                    long j8 = jArrB[0];
                    int i8 = (int) jArrB[1];
                    String string = (2147483647L & j8) == j8 ? Integer.toString((int) j8) : Long.toString(j8);
                    int length = string.length();
                    while (length < i8) {
                        appendable.append('0');
                        i7--;
                        i8--;
                    }
                    if (i7 < i8) {
                        while (i7 < i8 && length > 1 && string.charAt(length - 1) == '0') {
                            i8--;
                            length--;
                        }
                        if (length < string.length()) {
                            for (int i9 = 0; i9 < length; i9++) {
                                appendable.append(string.charAt(i9));
                            }
                            return;
                        }
                    }
                    appendable.append(string);
                    return;
                }
                while (true) {
                    i7--;
                    if (i7 < 0) {
                        return;
                    } else {
                        appendable.append('0');
                    }
                }
            } catch (RuntimeException unused) {
                c.P(appendable, i7);
            }
        }

        @Override // org.joda.time.format.k
        public int f() {
            return this.f59626g0;
        }

        @Override // org.joda.time.format.m
        public int g() {
            return this.f59626g0;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            c(appendable, j7, aVar);
        }
    }

    static class e implements org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.joda.time.format.k[] f59627b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f59628f0;

        e(org.joda.time.format.k[] kVarArr) {
            int iF;
            this.f59627b = kVarArr;
            int length = kVarArr.length;
            int i7 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    this.f59628f0 = i7;
                    return;
                }
                org.joda.time.format.k kVar = kVarArr[length];
                if (kVar != null && (iF = kVar.f()) > i7) {
                    i7 = iF;
                }
            }
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            int i8;
            int i9;
            org.joda.time.format.k[] kVarArr = this.f59627b;
            int length = kVarArr.length;
            Object objU = eVar.u();
            boolean z6 = false;
            Object objU2 = null;
            int i10 = i7;
            int i11 = i10;
            for (int i12 = 0; i12 < length; i12++) {
                org.joda.time.format.k kVar = kVarArr[i12];
                if (kVar == null) {
                    if (i10 > i7) {
                        z6 = true;
                        break;
                    }
                    return i7;
                }
                int iA = kVar.a(eVar, charSequence, i7);
                if (iA >= i7) {
                    if (iA <= i10) {
                        continue;
                    } else {
                        if (iA >= charSequence.length() || (i9 = i12 + 1) >= length || kVarArr[i9] == null) {
                            return iA;
                        }
                        objU2 = eVar.u();
                        i10 = iA;
                    }
                } else if (iA < 0 && (i8 = ~iA) > i11) {
                    i11 = i8;
                }
                eVar.q(objU);
            }
            if (i10 <= i7 && (i10 != i7 || !z6)) {
                return ~i11;
            }
            if (objU2 != null) {
                eVar.q(objU2);
            }
            return i10;
        }

        @Override // org.joda.time.format.k
        public int f() {
            return this.f59628f0;
        }
    }

    static abstract class f implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final org.joda.time.d f59629b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        protected final int f59630f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        protected final boolean f59631g0;

        f(org.joda.time.d dVar, int i7, boolean z6) {
            this.f59629b = dVar;
            this.f59630f0 = i7;
            this.f59631g0 = z6;
        }

        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            int i8;
            int i9;
            char cCharAt;
            int iMin = Math.min(this.f59630f0, charSequence.length() - i7);
            int i10 = 0;
            boolean z6 = false;
            boolean z7 = false;
            while (i10 < iMin) {
                int i11 = i7 + i10;
                char cCharAt2 = charSequence.charAt(i11);
                if (i10 == 0 && ((cCharAt2 == '-' || cCharAt2 == '+') && this.f59631g0)) {
                    boolean z8 = cCharAt2 == '-';
                    boolean z9 = cCharAt2 == '+';
                    int i12 = i10 + 1;
                    if (i12 >= iMin || (cCharAt = charSequence.charAt(i11 + 1)) < '0' || cCharAt > '9') {
                        boolean z10 = z8;
                        z7 = z9;
                        z6 = z10;
                        break;
                    }
                    iMin = Math.min(iMin + 1, charSequence.length() - i7);
                    i10 = i12;
                    boolean z11 = z8;
                    z7 = z9;
                    z6 = z11;
                } else {
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        break;
                    }
                    i10++;
                }
            }
            if (i10 == 0) {
                return ~i7;
            }
            if (i10 < 9) {
                int i13 = (z6 || z7) ? i7 + 1 : i7;
                int i14 = i13 + 1;
                try {
                    int iCharAt = charSequence.charAt(i13) - '0';
                    i8 = i7 + i10;
                    while (i14 < i8) {
                        int i15 = (iCharAt << 3) + (iCharAt << 1);
                        int i16 = i14 + 1;
                        int iCharAt2 = (i15 + charSequence.charAt(i14)) - 48;
                        i14 = i16;
                        iCharAt = iCharAt2;
                    }
                    i9 = z6 ? -iCharAt : iCharAt;
                } catch (StringIndexOutOfBoundsException unused) {
                    return ~i7;
                }
            } else if (z7) {
                i8 = i7 + i10;
                i9 = Integer.parseInt(charSequence.subSequence(i7 + 1, i8).toString());
            } else {
                int i17 = i7 + i10;
                i9 = Integer.parseInt(charSequence.subSequence(i7, i17).toString());
                i8 = i17;
            }
            eVar.s(this.f59629b, i9);
            return i8;
        }

        @Override // org.joda.time.format.k
        public int f() {
            return this.f59630f0;
        }
    }

    static class g extends f {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        protected final int f59632h0;

        protected g(org.joda.time.d dVar, int i7, boolean z6, int i8) {
            super(dVar, i7, z6);
            this.f59632h0 = i8;
        }

        @Override // org.joda.time.format.m
        public int g() {
            return this.f59630f0;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                org.joda.time.format.i.a(appendable, this.f59629b.K(aVar).b(j7), this.f59632h0);
            } catch (RuntimeException unused) {
                c.P(appendable, this.f59632h0);
            }
        }
    }

    static class h implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f59633b;

        h(String str) {
            this.f59633b = str;
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            return c.X(charSequence, i7, this.f59633b) ? i7 + this.f59633b.length() : ~i7;
        }

        @Override // org.joda.time.format.k
        public int f() {
            return this.f59633b.length();
        }

        @Override // org.joda.time.format.m
        public int g() {
            return this.f59633b.length();
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(this.f59633b);
        }
    }

    static class i implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private static Map f59634g0 = new ConcurrentHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.joda.time.d f59635b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final boolean f59636f0;

        i(org.joda.time.d dVar, boolean z6) {
            this.f59635b = dVar;
            this.f59636f0 = z6;
        }

        private String b(long j7, org.joda.time.a aVar, Locale locale) {
            org.joda.time.c cVarK = this.f59635b.K(aVar);
            return this.f59636f0 ? cVarK.d(j7, locale) : cVarK.f(j7, locale);
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            int iIntValue;
            Map concurrentHashMap;
            Locale localeN = eVar.n();
            Map concurrentHashMap2 = (Map) f59634g0.get(localeN);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap();
                f59634g0.put(localeN, concurrentHashMap2);
            }
            Object[] objArr = (Object[]) concurrentHashMap2.get(this.f59635b);
            if (objArr == null) {
                concurrentHashMap = new ConcurrentHashMap(32);
                org.joda.time.n.a aVarO = new org.joda.time.n(0L, DateTimeZone.UTC).o(this.f59635b);
                int iO = aVarO.o();
                int iM = aVarO.m();
                if (iM - iO > 32) {
                    return ~i7;
                }
                iIntValue = aVarO.l(localeN);
                while (iO <= iM) {
                    aVarO.q(iO);
                    String strG = aVarO.g(localeN);
                    Boolean bool = Boolean.TRUE;
                    concurrentHashMap.put(strG, bool);
                    concurrentHashMap.put(aVarO.g(localeN).toLowerCase(localeN), bool);
                    concurrentHashMap.put(aVarO.g(localeN).toUpperCase(localeN), bool);
                    concurrentHashMap.put(aVarO.h(localeN), bool);
                    concurrentHashMap.put(aVarO.h(localeN).toLowerCase(localeN), bool);
                    concurrentHashMap.put(aVarO.h(localeN).toUpperCase(localeN), bool);
                    iO++;
                }
                if ("en".equals(localeN.getLanguage()) && this.f59635b == org.joda.time.d.I()) {
                    Boolean bool2 = Boolean.TRUE;
                    concurrentHashMap.put("BCE", bool2);
                    concurrentHashMap.put("bce", bool2);
                    concurrentHashMap.put("CE", bool2);
                    concurrentHashMap.put("ce", bool2);
                    iIntValue = 3;
                }
                concurrentHashMap2.put(this.f59635b, new Object[]{concurrentHashMap, Integer.valueOf(iIntValue)});
            } else {
                Map map = (Map) objArr[0];
                iIntValue = ((Integer) objArr[1]).intValue();
                concurrentHashMap = map;
            }
            for (int iMin = Math.min(charSequence.length(), iIntValue + i7); iMin > i7; iMin--) {
                String string = charSequence.subSequence(i7, iMin).toString();
                if (concurrentHashMap.containsKey(string)) {
                    eVar.t(this.f59635b, string, localeN);
                    return iMin;
                }
            }
            return ~i7;
        }

        @Override // org.joda.time.format.k
        public int f() {
            return g();
        }

        @Override // org.joda.time.format.m
        public int g() {
            return this.f59636f0 ? 6 : 20;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                appendable.append(b(j7, aVar, locale));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }
    }

    enum j implements org.joda.time.format.m, org.joda.time.format.k {
        INSTANCE;

        private static final List<String> ALL_IDS;
        private static final List<String> BASE_GROUPED_IDS = new ArrayList();
        private static final Map<String, List<String>> GROUPED_IDS;
        static final int MAX_LENGTH;
        static final int MAX_PREFIX_LENGTH;

        static {
            ArrayList<String> arrayList = new ArrayList(DateTimeZone.getAvailableIDs());
            ALL_IDS = arrayList;
            Collections.sort(arrayList);
            GROUPED_IDS = new HashMap();
            int iMax = 0;
            int iMax2 = 0;
            for (String str : arrayList) {
                int iIndexOf = str.indexOf(47);
                if (iIndexOf >= 0) {
                    iIndexOf = iIndexOf < str.length() ? iIndexOf + 1 : iIndexOf;
                    iMax2 = Math.max(iMax2, iIndexOf);
                    String strSubstring = str.substring(0, iIndexOf + 1);
                    String strSubstring2 = str.substring(iIndexOf);
                    Map<String, List<String>> map = GROUPED_IDS;
                    if (!map.containsKey(strSubstring)) {
                        map.put(strSubstring, new ArrayList());
                    }
                    map.get(strSubstring).add(strSubstring2);
                } else {
                    BASE_GROUPED_IDS.add(str);
                }
                iMax = Math.max(iMax, str.length());
            }
            MAX_LENGTH = iMax;
            MAX_PREFIX_LENGTH = iMax2;
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            String string;
            int length;
            List<String> list = BASE_GROUPED_IDS;
            int length2 = charSequence.length();
            int iMin = Math.min(length2, MAX_PREFIX_LENGTH + i7);
            int i8 = i7;
            while (true) {
                if (i8 >= iMin) {
                    string = "";
                    length = i7;
                    break;
                }
                if (charSequence.charAt(i8) == '/') {
                    int i9 = i8 + 1;
                    string = charSequence.subSequence(i7, i9).toString();
                    length = string.length() + i7;
                    list = GROUPED_IDS.get(i8 < length2 ? string + charSequence.charAt(i9) : string);
                    if (list != null) {
                        break;
                    }
                    return ~i7;
                }
                i8++;
            }
            String str = null;
            for (int i10 = 0; i10 < list.size(); i10++) {
                String str2 = list.get(i10);
                if (c.W(charSequence, length, str2) && (str == null || str2.length() > str.length())) {
                    str = str2;
                }
            }
            if (str == null) {
                return ~i7;
            }
            eVar.w(DateTimeZone.forID(string + str));
            return length + str.length();
        }

        @Override // org.joda.time.format.k
        public int f() {
            return MAX_LENGTH;
        }

        @Override // org.joda.time.format.m
        public int g() {
            return MAX_LENGTH;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(dateTimeZone != null ? dateTimeZone.getID() : "");
        }
    }

    static class k implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f59637b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f59638f0;

        k(int i7, Map map) {
            this.f59638f0 = i7;
            this.f59637b = map;
        }

        private String b(long j7, DateTimeZone dateTimeZone, Locale locale) {
            if (dateTimeZone == null) {
                return "";
            }
            int i7 = this.f59638f0;
            if (i7 != 0) {
                return i7 != 1 ? "" : dateTimeZone.getShortName(j7, locale);
            }
            return dateTimeZone.getName(j7, locale);
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            Map mapE = this.f59637b;
            if (mapE == null) {
                mapE = org.joda.time.e.e();
            }
            String str = null;
            for (String str2 : mapE.keySet()) {
                if (c.W(charSequence, i7, str2) && (str == null || str2.length() > str.length())) {
                    str = str2;
                }
            }
            if (str == null) {
                return ~i7;
            }
            eVar.w((DateTimeZone) mapE.get(str));
            return i7 + str.length();
        }

        @Override // org.joda.time.format.k
        public int f() {
            return this.f59638f0 == 1 ? 4 : 20;
        }

        @Override // org.joda.time.format.m
        public int g() {
            return this.f59638f0 == 1 ? 4 : 20;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(b(j7 - ((long) i7), dateTimeZone, locale));
        }
    }

    static class l implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f59639b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final String f59640f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final boolean f59641g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private final int f59642h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private final int f59643i0;

        l(String str, String str2, boolean z6, int i7, int i8) {
            this.f59639b = str;
            this.f59640f0 = str2;
            this.f59641g0 = z6;
            if (i7 <= 0 || i8 < i7) {
                throw new IllegalArgumentException();
            }
            if (i7 > 4) {
                i7 = 4;
                i8 = 4;
            }
            this.f59642h0 = i7;
            this.f59643i0 = i8;
        }

        private int b(CharSequence charSequence, int i7, int i8) {
            int i9 = 0;
            for (int iMin = Math.min(charSequence.length() - i7, i8); iMin > 0; iMin--) {
                char cCharAt = charSequence.charAt(i7 + i9);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i9++;
            }
            return i9;
        }

        /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:82:0x00e7 A[PHI: r0 r6
  0x00e7: PHI (r0v4 int) = (r0v3 int), (r0v5 int), (r0v3 int) binds: [B:75:0x00d2, B:93:0x0105, B:81:0x00e5] A[DONT_GENERATE, DONT_INLINE]
  0x00e7: PHI (r6v8 int) = (r6v7 int), (r6v9 int), (r6v7 int) binds: [B:75:0x00d2, B:93:0x0105, B:81:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            boolean z6;
            char cCharAt;
            int length = charSequence.length() - i7;
            String str = this.f59640f0;
            boolean z7 = false;
            if (str != null) {
                if (str.length() == 0) {
                    if (length <= 0 || ((cCharAt = charSequence.charAt(i7)) != '-' && cCharAt != '+')) {
                        eVar.v(0);
                        return i7;
                    }
                } else if (c.X(charSequence, i7, this.f59640f0)) {
                    eVar.v(0);
                    return i7 + this.f59640f0.length();
                }
            }
            if (length <= 1) {
                return ~i7;
            }
            char cCharAt2 = charSequence.charAt(i7);
            if (cCharAt2 == '-') {
                z6 = true;
            } else {
                if (cCharAt2 != '+') {
                    return ~i7;
                }
                z6 = false;
            }
            int i8 = i7 + 1;
            if (b(charSequence, i8, 2) < 2) {
                return ~i8;
            }
            int iG = org.joda.time.format.i.g(charSequence, i8);
            if (iG > 23) {
                return ~i8;
            }
            int iCharAt = iG * TimeConstants.HOUR;
            int i9 = length - 3;
            int i10 = i7 + 3;
            if (i9 > 0) {
                char cCharAt3 = charSequence.charAt(i10);
                if (cCharAt3 == ':') {
                    i9 = length - 4;
                    i10 = i7 + 4;
                    z7 = true;
                } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                }
                int iB = b(charSequence, i10, 2);
                if (iB != 0 || z7) {
                    if (iB < 2) {
                        return ~i10;
                    }
                    int iG2 = org.joda.time.format.i.g(charSequence, i10);
                    if (iG2 > 59) {
                        return ~i10;
                    }
                    iCharAt += iG2 * 60000;
                    int i11 = i9 - 2;
                    int i12 = i10 + 2;
                    if (i11 > 0) {
                        if (!z7) {
                            i10 = i12;
                        } else if (charSequence.charAt(i12) != ':') {
                            i10 = i12;
                        } else {
                            i11 = i9 - 3;
                            i10 += 3;
                        }
                        int iB2 = b(charSequence, i10, 2);
                        if (iB2 != 0 || z7) {
                            if (iB2 < 2) {
                                return ~i10;
                            }
                            int iG3 = org.joda.time.format.i.g(charSequence, i10);
                            if (iG3 > 59) {
                                return ~i10;
                            }
                            iCharAt += iG3 * 1000;
                            int i13 = i10 + 2;
                            if (i11 - 2 > 0) {
                                if (!z7) {
                                    i10 = i13;
                                } else if (charSequence.charAt(i13) == '.' || charSequence.charAt(i13) == ',') {
                                    i10 += 3;
                                } else {
                                    i10 = i13;
                                }
                                int iB3 = b(charSequence, i10, 3);
                                if (iB3 != 0 || z7) {
                                    if (iB3 < 1) {
                                        return ~i10;
                                    }
                                    i13 = i10 + 1;
                                    iCharAt += (charSequence.charAt(i10) - '0') * 100;
                                    if (iB3 > 1) {
                                        int i14 = i10 + 2;
                                        iCharAt += (charSequence.charAt(i13) - '0') * 10;
                                        if (iB3 > 2) {
                                            i10 += 3;
                                            iCharAt += charSequence.charAt(i14) - '0';
                                        } else {
                                            i10 = i14;
                                        }
                                    } else {
                                        i10 = i13;
                                    }
                                }
                            } else {
                                i10 = i13;
                            }
                        }
                    } else {
                        i10 = i12;
                    }
                }
            }
            if (z6) {
                iCharAt = -iCharAt;
            }
            eVar.v(Integer.valueOf(iCharAt));
            return i10;
        }

        @Override // org.joda.time.format.k
        public int f() {
            return g();
        }

        @Override // org.joda.time.format.m
        public int g() {
            int i7 = this.f59642h0;
            int i8 = (i7 + 1) << 1;
            if (this.f59641g0) {
                i8 += i7 - 1;
            }
            String str = this.f59639b;
            return (str == null || str.length() <= i8) ? i8 : this.f59639b.length();
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            String str;
            if (dateTimeZone == null) {
                return;
            }
            if (i7 == 0 && (str = this.f59639b) != null) {
                appendable.append(str);
                return;
            }
            if (i7 >= 0) {
                appendable.append('+');
            } else {
                appendable.append('-');
                i7 = -i7;
            }
            int i8 = i7 / TimeConstants.HOUR;
            org.joda.time.format.i.a(appendable, i8, 2);
            if (this.f59643i0 == 1) {
                return;
            }
            int i9 = i7 - (i8 * TimeConstants.HOUR);
            if (i9 != 0 || this.f59642h0 > 1) {
                int i10 = i9 / 60000;
                if (this.f59641g0) {
                    appendable.append(':');
                }
                org.joda.time.format.i.a(appendable, i10, 2);
                if (this.f59643i0 == 2) {
                    return;
                }
                int i11 = i9 - (i10 * 60000);
                if (i11 != 0 || this.f59642h0 > 2) {
                    int i12 = i11 / 1000;
                    if (this.f59641g0) {
                        appendable.append(':');
                    }
                    org.joda.time.format.i.a(appendable, i12, 2);
                    if (this.f59643i0 == 3) {
                        return;
                    }
                    int i13 = i11 - (i12 * 1000);
                    if (i13 != 0 || this.f59642h0 > 3) {
                        if (this.f59641g0) {
                            appendable.append('.');
                        }
                        org.joda.time.format.i.a(appendable, i13, 3);
                    }
                }
            }
        }
    }

    static class m implements org.joda.time.format.m, org.joda.time.format.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.joda.time.d f59644b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f59645f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private final boolean f59646g0;

        m(org.joda.time.d dVar, int i7, boolean z6) {
            this.f59644b = dVar;
            this.f59645f0 = i7;
            this.f59646g0 = z6;
        }

        private int b(long j7, org.joda.time.a aVar) {
            try {
                int iB = this.f59644b.K(aVar).b(j7);
                if (iB < 0) {
                    iB = -iB;
                }
                return iB % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        @Override // org.joda.time.format.k
        public int a(org.joda.time.format.e eVar, CharSequence charSequence, int i7) {
            int i8;
            int i9;
            int length = charSequence.length() - i7;
            if (this.f59646g0) {
                int i10 = 0;
                boolean z6 = false;
                boolean z7 = false;
                while (i10 < length) {
                    char cCharAt = charSequence.charAt(i7 + i10);
                    if (i10 == 0 && (cCharAt == '-' || cCharAt == '+')) {
                        z7 = cCharAt == '-';
                        if (z7) {
                            i10++;
                        } else {
                            i7++;
                            length--;
                        }
                        z6 = true;
                    } else {
                        if (cCharAt < '0' || cCharAt > '9') {
                            break;
                        }
                        i10++;
                    }
                }
                if (i10 == 0) {
                    return ~i7;
                }
                if (z6 || i10 != 2) {
                    if (i10 >= 9) {
                        i8 = i10 + i7;
                        i9 = Integer.parseInt(charSequence.subSequence(i7, i8).toString());
                    } else {
                        int i11 = z7 ? i7 + 1 : i7;
                        int i12 = i11 + 1;
                        try {
                            int iCharAt = charSequence.charAt(i11) - '0';
                            i8 = i10 + i7;
                            while (i12 < i8) {
                                int iCharAt2 = (((iCharAt << 3) + (iCharAt << 1)) + charSequence.charAt(i12)) - 48;
                                i12++;
                                iCharAt = iCharAt2;
                            }
                            i9 = z7 ? -iCharAt : iCharAt;
                        } catch (StringIndexOutOfBoundsException unused) {
                            return ~i7;
                        }
                    }
                    eVar.s(this.f59644b, i9);
                    return i8;
                }
            } else if (Math.min(2, length) < 2) {
                return ~i7;
            }
            char cCharAt2 = charSequence.charAt(i7);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                return ~i7;
            }
            int i13 = cCharAt2 - '0';
            char cCharAt3 = charSequence.charAt(i7 + 1);
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                return ~i7;
            }
            int i14 = (((i13 << 3) + (i13 << 1)) + cCharAt3) - 48;
            int iIntValue = this.f59645f0;
            if (eVar.o() != null) {
                iIntValue = eVar.o().intValue();
            }
            int i15 = iIntValue - 50;
            int i16 = i15 >= 0 ? i15 % 100 : ((iIntValue - 49) % 100) + 99;
            eVar.s(this.f59644b, i14 + ((i15 + (i14 < i16 ? 100 : 0)) - i16));
            return i7 + 2;
        }

        @Override // org.joda.time.format.k
        public int f() {
            return this.f59646g0 ? 4 : 2;
        }

        @Override // org.joda.time.format.m
        public int g() {
            return 2;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            int iB = b(j7, aVar);
            if (iB >= 0) {
                org.joda.time.format.i.a(appendable, iB, 2);
            } else {
                appendable.append((char) 65533);
                appendable.append((char) 65533);
            }
        }
    }

    static class n extends f {
        protected n(org.joda.time.d dVar, int i7, boolean z6) {
            super(dVar, i7, z6);
        }

        @Override // org.joda.time.format.m
        public int g() {
            return this.f59630f0;
        }

        @Override // org.joda.time.format.m
        public void i(Appendable appendable, long j7, org.joda.time.a aVar, int i7, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                org.joda.time.format.i.c(appendable, this.f59629b.K(aVar).b(j7));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }
    }

    static void P(Appendable appendable, int i7) throws IOException {
        while (true) {
            i7--;
            if (i7 < 0) {
                return;
            } else {
                appendable.append((char) 65533);
            }
        }
    }

    private void U(org.joda.time.format.d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("No parser supplied");
        }
    }

    private void V(org.joda.time.format.g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("No printer supplied");
        }
    }

    static boolean W(CharSequence charSequence, int i7, String str) {
        int length = str.length();
        if (charSequence.length() - i7 < length) {
            return false;
        }
        for (int i8 = 0; i8 < length; i8++) {
            if (charSequence.charAt(i7 + i8) != str.charAt(i8)) {
                return false;
            }
        }
        return true;
    }

    static boolean X(CharSequence charSequence, int i7, String str) {
        char upperCase;
        char upperCase2;
        int length = str.length();
        if (charSequence.length() - i7 < length) {
            return false;
        }
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = charSequence.charAt(i7 + i8);
            char cCharAt2 = str.charAt(i8);
            if (cCharAt != cCharAt2 && (upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
        }
        return true;
    }

    private Object Y() {
        Object bVar = this.f59618b;
        if (bVar == null) {
            if (this.f59617a.size() == 2) {
                Object obj = this.f59617a.get(0);
                Object obj2 = this.f59617a.get(1);
                if (obj == null) {
                    bVar = obj2;
                } else if (obj == obj2 || obj2 == null) {
                    bVar = obj;
                }
            }
            if (bVar == null) {
                bVar = new b(this.f59617a);
            }
            this.f59618b = bVar;
        }
        return bVar;
    }

    private boolean Z(Object obj) {
        if (!(obj instanceof org.joda.time.format.k)) {
            return false;
        }
        if (obj instanceof b) {
            return ((b) obj).d();
        }
        return true;
    }

    private boolean a0(Object obj) {
        if (!(obj instanceof org.joda.time.format.m)) {
            return false;
        }
        if (obj instanceof b) {
            return ((b) obj).e();
        }
        return true;
    }

    private c d(Object obj) {
        this.f59618b = null;
        this.f59617a.add(obj);
        this.f59617a.add(obj);
        return this;
    }

    private c e(org.joda.time.format.m mVar, org.joda.time.format.k kVar) {
        this.f59618b = null;
        this.f59617a.add(mVar);
        this.f59617a.add(kVar);
        return this;
    }

    public c A(int i7) {
        return n(org.joda.time.d.T(), i7, 2);
    }

    public c B() {
        return F(org.joda.time.d.T());
    }

    public c C() {
        return H(org.joda.time.d.T());
    }

    public c D(org.joda.time.format.d dVar) {
        U(dVar);
        return e(null, new e(new org.joda.time.format.k[]{org.joda.time.format.f.c(dVar), null}));
    }

    public c E(int i7) {
        return n(org.joda.time.d.V(), i7, 2);
    }

    public c F(org.joda.time.d dVar) {
        if (dVar != null) {
            return d(new i(dVar, true));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public c G(org.joda.time.d dVar, int i7, int i8) {
        if (dVar == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i8 < i7) {
            i8 = i7;
        }
        if (i7 < 0 || i8 <= 0) {
            throw new IllegalArgumentException();
        }
        return i7 <= 1 ? d(new n(dVar, i8, true)) : d(new g(dVar, i8, true, i7));
    }

    public c H(org.joda.time.d dVar) {
        if (dVar != null) {
            return d(new i(dVar, false));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public c I() {
        j jVar = j.INSTANCE;
        return e(jVar, jVar);
    }

    public c J() {
        return e(new k(0, null), null);
    }

    public c K(String str, String str2, boolean z6, int i7, int i8) {
        return d(new l(str, str2, z6, i7, i8));
    }

    public c L(String str, boolean z6, int i7, int i8) {
        return d(new l(str, str, z6, i7, i8));
    }

    public c M(Map map) {
        k kVar = new k(1, map);
        return e(kVar, kVar);
    }

    public c N(int i7, boolean z6) {
        return d(new m(org.joda.time.d.X(), i7, z6));
    }

    public c O(int i7, boolean z6) {
        return d(new m(org.joda.time.d.Z(), i7, z6));
    }

    public c Q(int i7) {
        return n(org.joda.time.d.W(), i7, 2);
    }

    public c R(int i7, int i8) {
        return G(org.joda.time.d.X(), i7, i8);
    }

    public c S(int i7, int i8) {
        return G(org.joda.time.d.Z(), i7, i8);
    }

    public c T(int i7, int i8) {
        return n(org.joda.time.d.b0(), i7, i8);
    }

    public c a(org.joda.time.format.b bVar) {
        if (bVar != null) {
            return e(bVar.c(), bVar.b());
        }
        throw new IllegalArgumentException("No formatter supplied");
    }

    public c b(org.joda.time.format.d dVar) {
        U(dVar);
        return e(null, org.joda.time.format.f.c(dVar));
    }

    public org.joda.time.format.b b0() {
        Object objY = Y();
        org.joda.time.format.m mVar = a0(objY) ? (org.joda.time.format.m) objY : null;
        org.joda.time.format.k kVar = Z(objY) ? (org.joda.time.format.k) objY : null;
        if (mVar == null && kVar == null) {
            throw new UnsupportedOperationException("Both printing and parsing not supported");
        }
        return new org.joda.time.format.b(mVar, kVar);
    }

    public c c(org.joda.time.format.g gVar, org.joda.time.format.d[] dVarArr) {
        if (gVar != null) {
            V(gVar);
        }
        if (dVarArr == null) {
            throw new IllegalArgumentException("No parsers supplied");
        }
        int length = dVarArr.length;
        int i7 = 0;
        if (length == 1) {
            if (dVarArr[0] != null) {
                return e(org.joda.time.format.h.a(gVar), org.joda.time.format.f.c(dVarArr[0]));
            }
            throw new IllegalArgumentException("No parser supplied");
        }
        org.joda.time.format.k[] kVarArr = new org.joda.time.format.k[length];
        while (i7 < length - 1) {
            org.joda.time.format.k kVarC = org.joda.time.format.f.c(dVarArr[i7]);
            kVarArr[i7] = kVarC;
            if (kVarC == null) {
                throw new IllegalArgumentException("Incomplete parser array");
            }
            i7++;
        }
        kVarArr[i7] = org.joda.time.format.f.c(dVarArr[i7]);
        return e(org.joda.time.format.h.a(gVar), new e(kVarArr));
    }

    public org.joda.time.format.d c0() {
        Object objY = Y();
        if (Z(objY)) {
            return org.joda.time.format.l.b((org.joda.time.format.k) objY);
        }
        throw new UnsupportedOperationException("Parsing is not supported");
    }

    public c f(int i7, int i8) {
        return G(org.joda.time.d.C(), i7, i8);
    }

    public c g(int i7) {
        return n(org.joda.time.d.D(), i7, 2);
    }

    public c h(int i7) {
        return n(org.joda.time.d.E(), i7, 2);
    }

    public c i(int i7) {
        return n(org.joda.time.d.F(), i7, 2);
    }

    public c j(int i7) {
        return n(org.joda.time.d.G(), i7, 1);
    }

    public c k() {
        return F(org.joda.time.d.G());
    }

    public c l() {
        return H(org.joda.time.d.G());
    }

    public c m(int i7) {
        return n(org.joda.time.d.H(), i7, 3);
    }

    public c n(org.joda.time.d dVar, int i7, int i8) {
        if (dVar == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i8 < i7) {
            i8 = i7;
        }
        if (i7 < 0 || i8 <= 0) {
            throw new IllegalArgumentException();
        }
        return i7 <= 1 ? d(new n(dVar, i8, false)) : d(new g(dVar, i8, false, i7));
    }

    public c o() {
        return H(org.joda.time.d.I());
    }

    public c p(org.joda.time.d dVar, int i7) {
        if (dVar == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i7 > 0) {
            return d(new C0325c(dVar, i7, false));
        }
        throw new IllegalArgumentException("Illegal number of digits: " + i7);
    }

    public c q(org.joda.time.d dVar, int i7, int i8) {
        if (dVar == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i8 < i7) {
            i8 = i7;
        }
        if (i7 < 0 || i8 <= 0) {
            throw new IllegalArgumentException();
        }
        return d(new d(dVar, i7, i8));
    }

    public c r(int i7, int i8) {
        return q(org.joda.time.d.N(), i7, i8);
    }

    public c s(int i7, int i8) {
        return q(org.joda.time.d.R(), i7, i8);
    }

    public c t(int i7, int i8) {
        return q(org.joda.time.d.U(), i7, i8);
    }

    public c u() {
        return H(org.joda.time.d.M());
    }

    public c v(int i7) {
        return n(org.joda.time.d.N(), i7, 2);
    }

    public c w(int i7) {
        return n(org.joda.time.d.O(), i7, 2);
    }

    public c x(char c7) {
        return d(new a(c7));
    }

    public c y(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Literal must not be null");
        }
        int length = str.length();
        if (length != 0) {
            return length != 1 ? d(new h(str)) : d(new a(str.charAt(0)));
        }
        return this;
    }

    public c z(int i7) {
        return n(org.joda.time.d.S(), i7, 2);
    }
}
