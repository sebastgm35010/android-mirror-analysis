package com.umeng.commonsdk.statistics.proto;

import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class b implements bq<b, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, cc> f47075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f47076e = -6496538196005191531L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final cu f47077f = new cu("IdSnapshot");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ck f47078g = new ck("identity", (byte) 11, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f47079h = new ck("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f47080i = new ck(WiseOpenHianalyticsData.UNION_VERSION, (byte) 8, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f47081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f47082k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f47083l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f47085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47086c;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte f47087m;

    private static class a extends cz<b> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, b bVar) throws bw {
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
                            cs.a(cpVar, b7);
                        } else if (b7 == 8) {
                            bVar.f47086c = cpVar.w();
                            bVar.c(true);
                        } else {
                            cs.a(cpVar, b7);
                        }
                    } else if (b7 == 10) {
                        bVar.f47085b = cpVar.x();
                        bVar.b(true);
                    } else {
                        cs.a(cpVar, b7);
                    }
                } else if (b7 == 11) {
                    bVar.f47084a = cpVar.z();
                    bVar.a(true);
                } else {
                    cs.a(cpVar, b7);
                }
                cpVar.m();
            }
            cpVar.k();
            if (!bVar.g()) {
                throw new cq("Required field 'ts' was not found in serialized data! Struct: " + toString());
            }
            if (bVar.j()) {
                bVar.k();
                return;
            }
            throw new cq("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, b bVar) throws bw {
            bVar.k();
            cpVar.a(b.f47077f);
            if (bVar.f47084a != null) {
                cpVar.a(b.f47078g);
                cpVar.a(bVar.f47084a);
                cpVar.c();
            }
            cpVar.a(b.f47079h);
            cpVar.a(bVar.f47085b);
            cpVar.c();
            cpVar.a(b.f47080i);
            cpVar.a(bVar.f47086c);
            cpVar.c();
            cpVar.d();
            cpVar.b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$b, reason: collision with other inner class name */
    private static class C0196b implements cy {
        private C0196b() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    private static class c extends da<b> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, b bVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(bVar.f47084a);
            cvVar.a(bVar.f47085b);
            cvVar.a(bVar.f47086c);
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, b bVar) throws bw {
            cv cvVar = (cv) cpVar;
            bVar.f47084a = cvVar.z();
            bVar.a(true);
            bVar.f47085b = cvVar.x();
            bVar.b(true);
            bVar.f47086c = cvVar.w();
            bVar.c(true);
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
        f47081j = map;
        map.put(cz.class, new C0196b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.IDENTITY, new cc("identity", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.TS, new cc("ts", (byte) 1, new cd((byte) 10)));
        enumMap.put(e.VERSION, new cc(WiseOpenHianalyticsData.UNION_VERSION, (byte) 1, new cd((byte) 8)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f47075d = mapUnmodifiableMap;
        cc.a(b.class, mapUnmodifiableMap);
    }

    public b() {
        this.f47087m = (byte) 0;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b deepCopy() {
        return new b(this);
    }

    public String b() {
        return this.f47084a;
    }

    public void c() {
        this.f47084a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f47084a = null;
        b(false);
        this.f47085b = 0L;
        c(false);
        this.f47086c = 0;
    }

    public boolean d() {
        return this.f47084a != null;
    }

    public long e() {
        return this.f47085b;
    }

    public void f() {
        this.f47087m = bn.b(this.f47087m, 0);
    }

    public boolean g() {
        return bn.a(this.f47087m, 0);
    }

    public int h() {
        return this.f47086c;
    }

    public void i() {
        this.f47087m = bn.b(this.f47087m, 1);
    }

    public boolean j() {
        return bn.a(this.f47087m, 1);
    }

    public void k() throws bw {
        if (this.f47084a != null) {
            return;
        }
        throw new cq("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f47081j.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f47084a;
        if (str == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str);
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("ts:");
        sb.append(this.f47085b);
        sb.append(SearchAddress.SEPARATOR);
        sb.append("version:");
        sb.append(this.f47086c);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f47081j.get(cpVar.D()).b().a(cpVar, this);
    }

    public enum e implements bx {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, WiseOpenHianalyticsData.UNION_VERSION);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f47091d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f47093e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f47094f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f47091d.put(eVar.b(), eVar);
            }
        }

        e(short s6, String str) {
            this.f47093e = s6;
            this.f47094f = str;
        }

        public static e a(int i7) {
            if (i7 == 1) {
                return IDENTITY;
            }
            if (i7 == 2) {
                return TS;
            }
            if (i7 != 3) {
                return null;
            }
            return VERSION;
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
            return this.f47094f;
        }

        public static e a(String str) {
            return f47091d.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f47093e;
        }
    }

    public b a(String str) {
        this.f47084a = str;
        return this;
    }

    public void b(boolean z6) {
        this.f47087m = bn.a(this.f47087m, 0, z6);
    }

    public void c(boolean z6) {
        this.f47087m = bn.a(this.f47087m, 1, z6);
    }

    public b(String str, long j7, int i7) {
        this();
        this.f47084a = str;
        this.f47085b = j7;
        b(true);
        this.f47086c = i7;
        c(true);
    }

    public void a(boolean z6) {
        if (z6) {
            return;
        }
        this.f47084a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i7) {
        return e.a(i7);
    }

    public b a(long j7) {
        this.f47085b = j7;
        b(true);
        return this;
    }

    public b a(int i7) {
        this.f47086c = i7;
        c(true);
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public b(b bVar) {
        this.f47087m = (byte) 0;
        this.f47087m = bVar.f47087m;
        if (bVar.d()) {
            this.f47084a = bVar.f47084a;
        }
        this.f47085b = bVar.f47085b;
        this.f47086c = bVar.f47086c;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f47087m = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
