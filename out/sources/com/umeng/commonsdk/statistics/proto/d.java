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
import com.umeng.analytics.pro.cf;
import com.umeng.analytics.pro.ch;
import com.umeng.analytics.pro.cj;
import com.umeng.analytics.pro.ck;
import com.umeng.analytics.pro.cm;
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
public class d implements bq<d, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, cc> f47113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f47114e = 2846460275012375038L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final cu f47115f = new cu("Imprint");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ck f47116g = new ck("property", (byte) 13, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f47117h = new ck(WiseOpenHianalyticsData.UNION_VERSION, (byte) 8, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f47118i = new ck("checksum", (byte) 11, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f47119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f47120k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.umeng.commonsdk.statistics.proto.e> f47121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47123c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f47124l;

    private static class a extends cz<d> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, d dVar) throws bw {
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
                        } else if (b7 == 11) {
                            dVar.f47123c = cpVar.z();
                            dVar.c(true);
                        } else {
                            cs.a(cpVar, b7);
                        }
                    } else if (b7 == 8) {
                        dVar.f47122b = cpVar.w();
                        dVar.b(true);
                    } else {
                        cs.a(cpVar, b7);
                    }
                } else if (b7 == 13) {
                    cm cmVarN = cpVar.n();
                    dVar.f47121a = new HashMap(cmVarN.f46243c * 2);
                    for (int i7 = 0; i7 < cmVarN.f46243c; i7++) {
                        String strZ = cpVar.z();
                        com.umeng.commonsdk.statistics.proto.e eVar = new com.umeng.commonsdk.statistics.proto.e();
                        eVar.read(cpVar);
                        dVar.f47121a.put(strZ, eVar);
                    }
                    cpVar.o();
                    dVar.a(true);
                } else {
                    cs.a(cpVar, b7);
                }
                cpVar.m();
            }
            cpVar.k();
            if (dVar.h()) {
                dVar.l();
                return;
            }
            throw new cq("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, d dVar) throws bw {
            dVar.l();
            cpVar.a(d.f47115f);
            if (dVar.f47121a != null) {
                cpVar.a(d.f47116g);
                cpVar.a(new cm((byte) 11, (byte) 12, dVar.f47121a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f47121a.entrySet()) {
                    cpVar.a(entry.getKey());
                    entry.getValue().write(cpVar);
                }
                cpVar.e();
                cpVar.c();
            }
            cpVar.a(d.f47117h);
            cpVar.a(dVar.f47122b);
            cpVar.c();
            if (dVar.f47123c != null) {
                cpVar.a(d.f47118i);
                cpVar.a(dVar.f47123c);
                cpVar.c();
            }
            cpVar.d();
            cpVar.b();
        }
    }

    private static class b implements cy {
        private b() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    private static class c extends da<d> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, d dVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(dVar.f47121a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f47121a.entrySet()) {
                cvVar.a(entry.getKey());
                entry.getValue().write(cvVar);
            }
            cvVar.a(dVar.f47122b);
            cvVar.a(dVar.f47123c);
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, d dVar) throws bw {
            cv cvVar = (cv) cpVar;
            cm cmVar = new cm((byte) 11, (byte) 12, cvVar.w());
            dVar.f47121a = new HashMap(cmVar.f46243c * 2);
            for (int i7 = 0; i7 < cmVar.f46243c; i7++) {
                String strZ = cvVar.z();
                com.umeng.commonsdk.statistics.proto.e eVar = new com.umeng.commonsdk.statistics.proto.e();
                eVar.read(cvVar);
                dVar.f47121a.put(strZ, eVar);
            }
            dVar.a(true);
            dVar.f47122b = cvVar.w();
            dVar.b(true);
            dVar.f47123c = cvVar.z();
            dVar.c(true);
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d$d, reason: collision with other inner class name */
    private static class C0198d implements cy {
        private C0198d() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        f47119j = map;
        map.put(cz.class, new b());
        map.put(da.class, new C0198d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.PROPERTY, new cc("property", (byte) 1, new cf((byte) 13, new cd((byte) 11), new ch((byte) 12, com.umeng.commonsdk.statistics.proto.e.class))));
        enumMap.put(e.VERSION, new cc(WiseOpenHianalyticsData.UNION_VERSION, (byte) 1, new cd((byte) 8)));
        enumMap.put(e.CHECKSUM, new cc("checksum", (byte) 1, new cd((byte) 11)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f47113d = mapUnmodifiableMap;
        cc.a(d.class, mapUnmodifiableMap);
    }

    public d() {
        this.f47124l = (byte) 0;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d deepCopy() {
        return new d(this);
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.e> map = this.f47121a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.e> c() {
        return this.f47121a;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f47121a = null;
        b(false);
        this.f47122b = 0;
        this.f47123c = null;
    }

    public void d() {
        this.f47121a = null;
    }

    public boolean e() {
        return this.f47121a != null;
    }

    public int f() {
        return this.f47122b;
    }

    public void g() {
        this.f47124l = bn.b(this.f47124l, 0);
    }

    public boolean h() {
        return bn.a(this.f47124l, 0);
    }

    public String i() {
        return this.f47123c;
    }

    public void j() {
        this.f47123c = null;
    }

    public boolean k() {
        return this.f47123c != null;
    }

    public void l() throws bw {
        if (this.f47121a == null) {
            throw new cq("Required field 'property' was not present! Struct: " + toString());
        }
        if (this.f47123c != null) {
            return;
        }
        throw new cq("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f47119j.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, com.umeng.commonsdk.statistics.proto.e> map = this.f47121a;
        if (map == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(map);
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("version:");
        sb.append(this.f47122b);
        sb.append(SearchAddress.SEPARATOR);
        sb.append("checksum:");
        String str = this.f47123c;
        if (str == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f47119j.get(cpVar.D()).b().a(cpVar, this);
    }

    public enum e implements bx {
        PROPERTY(1, "property"),
        VERSION(2, WiseOpenHianalyticsData.UNION_VERSION),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f47128d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f47130e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f47131f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f47128d.put(eVar.b(), eVar);
            }
        }

        e(short s6, String str) {
            this.f47130e = s6;
            this.f47131f = str;
        }

        public static e a(int i7) {
            if (i7 == 1) {
                return PROPERTY;
            }
            if (i7 == 2) {
                return VERSION;
            }
            if (i7 != 3) {
                return null;
            }
            return CHECKSUM;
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
            return this.f47131f;
        }

        public static e a(String str) {
            return f47128d.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f47130e;
        }
    }

    public void a(String str, com.umeng.commonsdk.statistics.proto.e eVar) {
        if (this.f47121a == null) {
            this.f47121a = new HashMap();
        }
        this.f47121a.put(str, eVar);
    }

    public void b(boolean z6) {
        this.f47124l = bn.a(this.f47124l, 0, z6);
    }

    public void c(boolean z6) {
        if (z6) {
            return;
        }
        this.f47123c = null;
    }

    public d(Map<String, com.umeng.commonsdk.statistics.proto.e> map, int i7, String str) {
        this();
        this.f47121a = map;
        this.f47122b = i7;
        b(true);
        this.f47123c = str;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i7) {
        return e.a(i7);
    }

    public d a(Map<String, com.umeng.commonsdk.statistics.proto.e> map) {
        this.f47121a = map;
        return this;
    }

    public void a(boolean z6) {
        if (z6) {
            return;
        }
        this.f47121a = null;
    }

    public d a(int i7) {
        this.f47122b = i7;
        b(true);
        return this;
    }

    public d(d dVar) {
        this.f47124l = (byte) 0;
        this.f47124l = dVar.f47124l;
        if (dVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f47121a.entrySet()) {
                map.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.e(entry.getValue()));
            }
            this.f47121a = map;
        }
        this.f47122b = dVar.f47122b;
        if (dVar.k()) {
            this.f47123c = dVar.f47123c;
        }
    }

    public d a(String str) {
        this.f47123c = str;
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f47124l = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
