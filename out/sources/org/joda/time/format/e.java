package org.joda.time.format;

import java.util.Arrays;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.joda.time.a f59647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f59648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f59649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f59650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DateTimeZone f59651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f59652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DateTimeZone f59653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Integer f59654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Integer f59655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a[] f59656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f59657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f59658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object f59659m;

    static class a implements Comparable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.joda.time.c f59660b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        int f59661f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        String f59662g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        Locale f59663h0;

        a() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            org.joda.time.c cVar = aVar.f59660b;
            int iJ = e.j(this.f59660b.m(), cVar.m());
            return iJ != 0 ? iJ : e.j(this.f59660b.g(), cVar.g());
        }

        void b(org.joda.time.c cVar, int i7) {
            this.f59660b = cVar;
            this.f59661f0 = i7;
            this.f59662g0 = null;
            this.f59663h0 = null;
        }

        void d(org.joda.time.c cVar, String str, Locale locale) {
            this.f59660b = cVar;
            this.f59661f0 = 0;
            this.f59662g0 = str;
            this.f59663h0 = locale;
        }

        long e(long j7, boolean z6) {
            String str = this.f59662g0;
            long jZ = str == null ? this.f59660b.z(j7, this.f59661f0) : this.f59660b.y(j7, str, this.f59663h0);
            return z6 ? this.f59660b.t(jZ) : jZ;
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DateTimeZone f59664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Integer f59665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a[] f59666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f59667d;

        b() {
            this.f59664a = e.this.f59653g;
            this.f59665b = e.this.f59654h;
            this.f59666c = e.this.f59656j;
            this.f59667d = e.this.f59657k;
        }

        boolean a(e eVar) {
            if (eVar != e.this) {
                return false;
            }
            eVar.f59653g = this.f59664a;
            eVar.f59654h = this.f59665b;
            eVar.f59656j = this.f59666c;
            if (this.f59667d < eVar.f59657k) {
                eVar.f59658l = true;
            }
            eVar.f59657k = this.f59667d;
            return true;
        }
    }

    public e(long j7, org.joda.time.a aVar, Locale locale, Integer num, int i7) {
        org.joda.time.a aVarC = org.joda.time.e.c(aVar);
        this.f59648b = j7;
        DateTimeZone dateTimeZoneP = aVarC.p();
        this.f59651e = dateTimeZoneP;
        this.f59647a = aVarC.L();
        this.f59649c = locale == null ? Locale.getDefault() : locale;
        this.f59650d = i7;
        this.f59652f = num;
        this.f59653g = dateTimeZoneP;
        this.f59655i = num;
        this.f59656j = new a[8];
    }

    static int j(org.joda.time.g gVar, org.joda.time.g gVar2) {
        if (gVar == null || !gVar.l()) {
            return (gVar2 == null || !gVar2.l()) ? 0 : -1;
        }
        if (gVar2 == null || !gVar2.l()) {
            return 1;
        }
        return -gVar.compareTo(gVar2);
    }

    private a p() {
        a[] aVarArr = this.f59656j;
        int i7 = this.f59657k;
        if (i7 == aVarArr.length || this.f59658l) {
            a[] aVarArr2 = new a[i7 == aVarArr.length ? i7 * 2 : aVarArr.length];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, i7);
            this.f59656j = aVarArr2;
            this.f59658l = false;
            aVarArr = aVarArr2;
        }
        this.f59659m = null;
        a aVar = aVarArr[i7];
        if (aVar == null) {
            aVar = new a();
            aVarArr[i7] = aVar;
        }
        this.f59657k = i7 + 1;
        return aVar;
    }

    private static void x(a[] aVarArr, int i7) {
        if (i7 > 10) {
            Arrays.sort(aVarArr, 0, i7);
            return;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            for (int i9 = i8; i9 > 0; i9--) {
                int i10 = i9 - 1;
                if (aVarArr[i10].compareTo(aVarArr[i9]) <= 0) {
                    break;
                }
                a aVar = aVarArr[i9];
                aVarArr[i9] = aVarArr[i10];
                aVarArr[i10] = aVar;
            }
        }
    }

    public long k(boolean z6, CharSequence charSequence) {
        a[] aVarArr = this.f59656j;
        int i7 = this.f59657k;
        if (this.f59658l) {
            aVarArr = (a[]) aVarArr.clone();
            this.f59656j = aVarArr;
            this.f59658l = false;
        }
        x(aVarArr, i7);
        if (i7 > 0) {
            org.joda.time.g gVarI = org.joda.time.h.o().i(this.f59647a);
            org.joda.time.g gVarI2 = org.joda.time.h.g().i(this.f59647a);
            org.joda.time.g gVarG = aVarArr[0].f59660b.g();
            if (j(gVarG, gVarI) >= 0 && j(gVarG, gVarI2) <= 0) {
                s(org.joda.time.d.Z(), this.f59650d);
                return k(z6, charSequence);
            }
        }
        long jE = this.f59648b;
        for (int i8 = 0; i8 < i7; i8++) {
            try {
                jE = aVarArr[i8].e(jE, z6);
            } catch (org.joda.time.i e7) {
                if (charSequence != null) {
                    e7.c("Cannot parse \"" + ((Object) charSequence) + '\"');
                }
                throw e7;
            }
        }
        if (z6) {
            int i9 = 0;
            while (i9 < i7) {
                if (!aVarArr[i9].f59660b.p()) {
                    jE = aVarArr[i9].e(jE, i9 == i7 + (-1));
                }
                i9++;
            }
        }
        Integer num = this.f59654h;
        if (num != null) {
            return jE - ((long) num.intValue());
        }
        DateTimeZone dateTimeZone = this.f59653g;
        if (dateTimeZone == null) {
            return jE;
        }
        int offsetFromLocal = dateTimeZone.getOffsetFromLocal(jE);
        long j7 = jE - ((long) offsetFromLocal);
        if (offsetFromLocal == this.f59653g.getOffset(j7)) {
            return j7;
        }
        String str = "Illegal instant due to time zone offset transition (" + this.f59653g + ')';
        if (charSequence != null) {
            str = "Cannot parse \"" + ((Object) charSequence) + "\": " + str;
        }
        throw new org.joda.time.j(str);
    }

    long l(k kVar, CharSequence charSequence) {
        int iA = kVar.a(this, charSequence, 0);
        if (iA < 0) {
            iA = ~iA;
        } else if (iA >= charSequence.length()) {
            return k(true, charSequence);
        }
        throw new IllegalArgumentException(i.f(charSequence.toString(), iA));
    }

    public org.joda.time.a m() {
        return this.f59647a;
    }

    public Locale n() {
        return this.f59649c;
    }

    public Integer o() {
        return this.f59655i;
    }

    public boolean q(Object obj) {
        if (!(obj instanceof b) || !((b) obj).a(this)) {
            return false;
        }
        this.f59659m = obj;
        return true;
    }

    public void r(org.joda.time.c cVar, int i7) {
        p().b(cVar, i7);
    }

    public void s(org.joda.time.d dVar, int i7) {
        p().b(dVar.K(this.f59647a), i7);
    }

    public void t(org.joda.time.d dVar, String str, Locale locale) {
        p().d(dVar.K(this.f59647a), str, locale);
    }

    public Object u() {
        if (this.f59659m == null) {
            this.f59659m = new b();
        }
        return this.f59659m;
    }

    public void v(Integer num) {
        this.f59659m = null;
        this.f59654h = num;
    }

    public void w(DateTimeZone dateTimeZone) {
        this.f59659m = null;
        this.f59653g = dateTimeZone;
    }
}
