package com.umeng.commonsdk.statistics.proto;

import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bn;
import com.umeng.analytics.pro.bq;
import com.umeng.analytics.pro.bw;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.cj;
import com.umeng.analytics.pro.ck;
import com.umeng.analytics.pro.cp;
import com.umeng.analytics.pro.cq;
import com.umeng.analytics.pro.cs;
import com.umeng.analytics.pro.cu;
import com.umeng.analytics.pro.cv;
import com.umeng.analytics.pro.cx;
import com.umeng.analytics.pro.cy;
import com.umeng.analytics.pro.cz;
import com.umeng.analytics.pro.da;
import com.umeng.analytics.pro.db;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a implements bq<a, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map<e, cc> f47052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f47053f = 9132678615281394583L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final cu f47054g = new cu("IdJournal");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f47055h = new ck("domain", (byte) 11, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f47056i = new ck("old_id", (byte) 11, 2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ck f47057j = new ck("new_id", (byte) 11, 3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ck f47058k = new ck("ts", (byte) 10, 4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f47059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f47060m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f47062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f47064d;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f47065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e[] f47066o;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$a, reason: collision with other inner class name */
    private static class C0195a extends cz<a> {
        private C0195a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, a aVar) throws bw {
            cpVar.j();
            while (true) {
                ck ckVarL = cpVar.l();
                byte b7 = ckVarL.f46237b;
                if (b7 == 0) {
                    break;
                }
                short s6 = ckVarL.f46238c;
                if (s6 != 1) {
                    if (s6 != 2) {
                        if (s6 != 3) {
                            if (s6 != 4) {
                                cs.a(cpVar, b7);
                            } else if (b7 == 10) {
                                aVar.f47064d = cpVar.x();
                                aVar.d(true);
                            } else {
                                cs.a(cpVar, b7);
                            }
                        } else if (b7 == 11) {
                            aVar.f47063c = cpVar.z();
                            aVar.c(true);
                        } else {
                            cs.a(cpVar, b7);
                        }
                    } else if (b7 == 11) {
                        aVar.f47062b = cpVar.z();
                        aVar.b(true);
                    } else {
                        cs.a(cpVar, b7);
                    }
                } else if (b7 == 11) {
                    aVar.f47061a = cpVar.z();
                    aVar.a(true);
                } else {
                    cs.a(cpVar, b7);
                }
                cpVar.m();
            }
            cpVar.k();
            if (aVar.m()) {
                aVar.n();
                return;
            }
            throw new cq("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, a aVar) throws bw {
            aVar.n();
            cpVar.a(a.f47054g);
            if (aVar.f47061a != null) {
                cpVar.a(a.f47055h);
                cpVar.a(aVar.f47061a);
                cpVar.c();
            }
            if (aVar.f47062b != null && aVar.g()) {
                cpVar.a(a.f47056i);
                cpVar.a(aVar.f47062b);
                cpVar.c();
            }
            if (aVar.f47063c != null) {
                cpVar.a(a.f47057j);
                cpVar.a(aVar.f47063c);
                cpVar.c();
            }
            cpVar.a(a.f47058k);
            cpVar.a(aVar.f47064d);
            cpVar.c();
            cpVar.d();
            cpVar.b();
        }
    }

    private static class b implements cy {
        private b() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0195a b() {
            return new C0195a();
        }
    }

    private static class c extends da<a> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, a aVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(aVar.f47061a);
            cvVar.a(aVar.f47063c);
            cvVar.a(aVar.f47064d);
            BitSet bitSet = new BitSet();
            if (aVar.g()) {
                bitSet.set(0);
            }
            cvVar.a(bitSet, 1);
            if (aVar.g()) {
                cvVar.a(aVar.f47062b);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, a aVar) throws bw {
            cv cvVar = (cv) cpVar;
            aVar.f47061a = cvVar.z();
            aVar.a(true);
            aVar.f47063c = cvVar.z();
            aVar.c(true);
            aVar.f47064d = cvVar.x();
            aVar.d(true);
            if (cvVar.b(1).get(0)) {
                aVar.f47062b = cvVar.z();
                aVar.b(true);
            }
        }
    }

    private static class d implements cy {
        private d() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        f47059l = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.DOMAIN, new cc("domain", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.OLD_ID, new cc("old_id", (byte) 2, new cd((byte) 11)));
        enumMap.put(e.NEW_ID, new cc("new_id", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.TS, new cc("ts", (byte) 1, new cd((byte) 10)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f47052e = mapUnmodifiableMap;
        cc.a(a.class, mapUnmodifiableMap);
    }

    public a() {
        this.f47065n = (byte) 0;
        this.f47066o = new e[]{e.OLD_ID};
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a deepCopy() {
        return new a(this);
    }

    public String b() {
        return this.f47061a;
    }

    public void c() {
        this.f47061a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f47061a = null;
        this.f47062b = null;
        this.f47063c = null;
        d(false);
        this.f47064d = 0L;
    }

    public boolean d() {
        return this.f47061a != null;
    }

    public String e() {
        return this.f47062b;
    }

    public void f() {
        this.f47062b = null;
    }

    public boolean g() {
        return this.f47062b != null;
    }

    public String h() {
        return this.f47063c;
    }

    public void i() {
        this.f47063c = null;
    }

    public boolean j() {
        return this.f47063c != null;
    }

    public long k() {
        return this.f47064d;
    }

    public void l() {
        this.f47065n = bn.b(this.f47065n, 0);
    }

    public boolean m() {
        return bn.a(this.f47065n, 0);
    }

    public void n() throws bw {
        if (this.f47061a == null) {
            throw new cq("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.f47063c != null) {
            return;
        }
        throw new cq("Required field 'new_id' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f47059l.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f47061a;
        if (str == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str);
        }
        if (g()) {
            sb.append(SearchAddress.SEPARATOR);
            sb.append("old_id:");
            String str2 = this.f47062b;
            if (str2 == null) {
                sb.append(BuildConfig.TRAVIS);
            } else {
                sb.append(str2);
            }
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("new_id:");
        String str3 = this.f47063c;
        if (str3 == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str3);
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("ts:");
        sb.append(this.f47064d);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f47059l.get(cpVar.D()).b().a(cpVar, this);
    }

    public enum e implements bx {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, e> f47071e = new HashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final short f47073f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f47074g;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f47071e.put(eVar.b(), eVar);
            }
        }

        e(short s6, String str) {
            this.f47073f = s6;
            this.f47074g = str;
        }

        public static e a(int i7) {
            if (i7 == 1) {
                return DOMAIN;
            }
            if (i7 == 2) {
                return OLD_ID;
            }
            if (i7 == 3) {
                return NEW_ID;
            }
            if (i7 != 4) {
                return null;
            }
            return TS;
        }

        public static e b(int i7) {
            e eVarA = a(i7);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException("Field " + i7 + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.bx
        public String b() {
            return this.f47074g;
        }

        public static e a(String str) {
            return f47071e.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f47073f;
        }
    }

    public a a(String str) {
        this.f47061a = str;
        return this;
    }

    public a b(String str) {
        this.f47062b = str;
        return this;
    }

    public a c(String str) {
        this.f47063c = str;
        return this;
    }

    public void d(boolean z6) {
        this.f47065n = bn.a(this.f47065n, 0, z6);
    }

    public void a(boolean z6) {
        if (z6) {
            return;
        }
        this.f47061a = null;
    }

    public void b(boolean z6) {
        if (z6) {
            return;
        }
        this.f47062b = null;
    }

    public void c(boolean z6) {
        if (z6) {
            return;
        }
        this.f47063c = null;
    }

    public a(String str, String str2, long j7) {
        this();
        this.f47061a = str;
        this.f47063c = str2;
        this.f47064d = j7;
        d(true);
    }

    public a a(long j7) {
        this.f47064d = j7;
        d(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i7) {
        return e.a(i7);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public a(a aVar) {
        this.f47065n = (byte) 0;
        this.f47066o = new e[]{e.OLD_ID};
        this.f47065n = aVar.f47065n;
        if (aVar.d()) {
            this.f47061a = aVar.f47061a;
        }
        if (aVar.g()) {
            this.f47062b = aVar.f47062b;
        }
        if (aVar.j()) {
            this.f47063c = aVar.f47063c;
        }
        this.f47064d = aVar.f47064d;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f47065n = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
