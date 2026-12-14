package com.umeng.commonsdk.statistics.proto;

import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bq;
import com.umeng.analytics.pro.bw;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.ce;
import com.umeng.analytics.pro.cf;
import com.umeng.analytics.pro.ch;
import com.umeng.analytics.pro.cj;
import com.umeng.analytics.pro.ck;
import com.umeng.analytics.pro.cl;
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
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class c implements bq<c, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<e, cc> f47095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f47096e = -5764118265293965743L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final cu f47097f = new cu("IdTracking");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ck f47098g = new ck("snapshots", (byte) 13, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f47099h = new ck("journals", (byte) 15, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f47100i = new ck("checksum", (byte) 11, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f47101j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.umeng.commonsdk.statistics.proto.b> f47102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<com.umeng.commonsdk.statistics.proto.a> f47103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47104c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e[] f47105k;

    private static class a extends cz<c> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, c cVar) throws bw {
            cpVar.j();
            while (true) {
                ck ckVarL = cpVar.l();
                byte b7 = ckVarL.f46237b;
                if (b7 == 0) {
                    cpVar.k();
                    cVar.n();
                    return;
                }
                short s6 = ckVarL.f46238c;
                int i7 = 0;
                if (s6 != 1) {
                    if (s6 != 2) {
                        if (s6 != 3) {
                            cs.a(cpVar, b7);
                        } else if (b7 == 11) {
                            cVar.f47104c = cpVar.z();
                            cVar.c(true);
                        } else {
                            cs.a(cpVar, b7);
                        }
                    } else if (b7 == 15) {
                        cl clVarP = cpVar.p();
                        cVar.f47103b = new ArrayList(clVarP.f46240b);
                        while (i7 < clVarP.f46240b) {
                            com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                            aVar.read(cpVar);
                            cVar.f47103b.add(aVar);
                            i7++;
                        }
                        cpVar.q();
                        cVar.b(true);
                    } else {
                        cs.a(cpVar, b7);
                    }
                } else if (b7 == 13) {
                    cm cmVarN = cpVar.n();
                    cVar.f47102a = new HashMap(cmVarN.f46243c * 2);
                    while (i7 < cmVarN.f46243c) {
                        String strZ = cpVar.z();
                        com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                        bVar.read(cpVar);
                        cVar.f47102a.put(strZ, bVar);
                        i7++;
                    }
                    cpVar.o();
                    cVar.a(true);
                } else {
                    cs.a(cpVar, b7);
                }
                cpVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, c cVar) throws bw {
            cVar.n();
            cpVar.a(c.f47097f);
            if (cVar.f47102a != null) {
                cpVar.a(c.f47098g);
                cpVar.a(new cm((byte) 11, (byte) 12, cVar.f47102a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f47102a.entrySet()) {
                    cpVar.a(entry.getKey());
                    entry.getValue().write(cpVar);
                }
                cpVar.e();
                cpVar.c();
            }
            if (cVar.f47103b != null && cVar.j()) {
                cpVar.a(c.f47099h);
                cpVar.a(new cl((byte) 12, cVar.f47103b.size()));
                Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f47103b.iterator();
                while (it.hasNext()) {
                    it.next().write(cpVar);
                }
                cpVar.f();
                cpVar.c();
            }
            if (cVar.f47104c != null && cVar.m()) {
                cpVar.a(c.f47100i);
                cpVar.a(cVar.f47104c);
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

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$c, reason: collision with other inner class name */
    private static class C0197c extends da<c> {
        private C0197c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, c cVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(cVar.f47102a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f47102a.entrySet()) {
                cvVar.a(entry.getKey());
                entry.getValue().write(cvVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.j()) {
                bitSet.set(0);
            }
            if (cVar.m()) {
                bitSet.set(1);
            }
            cvVar.a(bitSet, 2);
            if (cVar.j()) {
                cvVar.a(cVar.f47103b.size());
                Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f47103b.iterator();
                while (it.hasNext()) {
                    it.next().write(cvVar);
                }
            }
            if (cVar.m()) {
                cvVar.a(cVar.f47104c);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, c cVar) throws bw {
            cv cvVar = (cv) cpVar;
            cm cmVar = new cm((byte) 11, (byte) 12, cvVar.w());
            cVar.f47102a = new HashMap(cmVar.f46243c * 2);
            for (int i7 = 0; i7 < cmVar.f46243c; i7++) {
                String strZ = cvVar.z();
                com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                bVar.read(cvVar);
                cVar.f47102a.put(strZ, bVar);
            }
            cVar.a(true);
            BitSet bitSetB = cvVar.b(2);
            if (bitSetB.get(0)) {
                cl clVar = new cl((byte) 12, cvVar.w());
                cVar.f47103b = new ArrayList(clVar.f46240b);
                for (int i8 = 0; i8 < clVar.f46240b; i8++) {
                    com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                    aVar.read(cvVar);
                    cVar.f47103b.add(aVar);
                }
                cVar.b(true);
            }
            if (bitSetB.get(1)) {
                cVar.f47104c = cvVar.z();
                cVar.c(true);
            }
        }
    }

    private static class d implements cy {
        private d() {
        }

        @Override // com.umeng.analytics.pro.cy
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0197c b() {
            return new C0197c();
        }
    }

    static {
        HashMap map = new HashMap();
        f47101j = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.SNAPSHOTS, new cc("snapshots", (byte) 1, new cf((byte) 13, new cd((byte) 11), new ch((byte) 12, com.umeng.commonsdk.statistics.proto.b.class))));
        enumMap.put(e.JOURNALS, new cc("journals", (byte) 2, new ce((byte) 15, new ch((byte) 12, com.umeng.commonsdk.statistics.proto.a.class))));
        enumMap.put(e.CHECKSUM, new cc("checksum", (byte) 2, new cd((byte) 11)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f47095d = mapUnmodifiableMap;
        cc.a(c.class, mapUnmodifiableMap);
    }

    public c() {
        this.f47105k = new e[]{e.JOURNALS, e.CHECKSUM};
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c deepCopy() {
        return new c(this);
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f47102a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.b> c() {
        return this.f47102a;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f47102a = null;
        this.f47103b = null;
        this.f47104c = null;
    }

    public void d() {
        this.f47102a = null;
    }

    public boolean e() {
        return this.f47102a != null;
    }

    public int f() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f47103b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Iterator<com.umeng.commonsdk.statistics.proto.a> g() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f47103b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    public List<com.umeng.commonsdk.statistics.proto.a> h() {
        return this.f47103b;
    }

    public void i() {
        this.f47103b = null;
    }

    public boolean j() {
        return this.f47103b != null;
    }

    public String k() {
        return this.f47104c;
    }

    public void l() {
        this.f47104c = null;
    }

    public boolean m() {
        return this.f47104c != null;
    }

    public void n() throws bw {
        if (this.f47102a != null) {
            return;
        }
        throw new cq("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f47101j.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f47102a;
        if (map == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(map);
        }
        if (j()) {
            sb.append(SearchAddress.SEPARATOR);
            sb.append("journals:");
            List<com.umeng.commonsdk.statistics.proto.a> list = this.f47103b;
            if (list == null) {
                sb.append(BuildConfig.TRAVIS);
            } else {
                sb.append(list);
            }
        }
        if (m()) {
            sb.append(SearchAddress.SEPARATOR);
            sb.append("checksum:");
            String str = this.f47104c;
            if (str == null) {
                sb.append(BuildConfig.TRAVIS);
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f47101j.get(cpVar.D()).b().a(cpVar, this);
    }

    public enum e implements bx {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f47109d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f47111e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f47112f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f47109d.put(eVar.b(), eVar);
            }
        }

        e(short s6, String str) {
            this.f47111e = s6;
            this.f47112f = str;
        }

        public static e a(int i7) {
            if (i7 == 1) {
                return SNAPSHOTS;
            }
            if (i7 == 2) {
                return JOURNALS;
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
            return this.f47112f;
        }

        public static e a(String str) {
            return f47109d.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f47111e;
        }
    }

    public void a(String str, com.umeng.commonsdk.statistics.proto.b bVar) {
        if (this.f47102a == null) {
            this.f47102a = new HashMap();
        }
        this.f47102a.put(str, bVar);
    }

    public void b(boolean z6) {
        if (z6) {
            return;
        }
        this.f47103b = null;
    }

    public void c(boolean z6) {
        if (z6) {
            return;
        }
        this.f47104c = null;
    }

    public c(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this();
        this.f47102a = map;
    }

    public c(c cVar) {
        this.f47105k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (cVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f47102a.entrySet()) {
                map.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.b(entry.getValue()));
            }
            this.f47102a = map;
        }
        if (cVar.j()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f47103b.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.umeng.commonsdk.statistics.proto.a(it.next()));
            }
            this.f47103b = arrayList;
        }
        if (cVar.m()) {
            this.f47104c = cVar.f47104c;
        }
    }

    public c a(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this.f47102a = map;
        return this;
    }

    public void a(boolean z6) {
        if (z6) {
            return;
        }
        this.f47102a = null;
    }

    public void a(com.umeng.commonsdk.statistics.proto.a aVar) {
        if (this.f47103b == null) {
            this.f47103b = new ArrayList();
        }
        this.f47103b.add(aVar);
    }

    public c a(List<com.umeng.commonsdk.statistics.proto.a> list) {
        this.f47103b = list;
        return this;
    }

    public c a(String str) {
        this.f47104c = str;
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

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
