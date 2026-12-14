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
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes7.dex */
public class e implements bq<e, EnumC0199e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<EnumC0199e, cc> f47132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f47133e = 7501688097813630241L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final cu f47134f = new cu("ImprintValue");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ck f47135g = new ck(EasyDriveProp.VALUE, (byte) 11, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ck f47136h = new ck("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ck f47137i = new ck("guid", (byte) 11, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f47138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f47139k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f47141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47142c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f47143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private EnumC0199e[] f47144m;

    private static class a extends cz<e> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, e eVar) throws bw {
            cpVar.j();
            while (true) {
                ck ckVarL = cpVar.l();
                byte b7 = ckVarL.f46237b;
                if (b7 == 0) {
                    cpVar.k();
                    eVar.k();
                    return;
                }
                short s6 = ckVarL.f46238c;
                if (s6 != 1) {
                    if (s6 != 2) {
                        if (s6 != 3) {
                            cs.a(cpVar, b7);
                        } else if (b7 == 11) {
                            eVar.f47142c = cpVar.z();
                            eVar.c(true);
                        } else {
                            cs.a(cpVar, b7);
                        }
                    } else if (b7 == 10) {
                        eVar.f47141b = cpVar.x();
                        eVar.b(true);
                    } else {
                        cs.a(cpVar, b7);
                    }
                } else if (b7 == 11) {
                    eVar.f47140a = cpVar.z();
                    eVar.a(true);
                } else {
                    cs.a(cpVar, b7);
                }
                cpVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, e eVar) throws bw {
            eVar.k();
            cpVar.a(e.f47134f);
            if (eVar.f47140a != null && eVar.d()) {
                cpVar.a(e.f47135g);
                cpVar.a(eVar.f47140a);
                cpVar.c();
            }
            if (eVar.g()) {
                cpVar.a(e.f47136h);
                cpVar.a(eVar.f47141b);
                cpVar.c();
            }
            if (eVar.f47142c != null && eVar.j()) {
                cpVar.a(e.f47137i);
                cpVar.a(eVar.f47142c);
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

    private static class c extends da<e> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, e eVar) throws bw {
            cv cvVar = (cv) cpVar;
            BitSet bitSet = new BitSet();
            if (eVar.d()) {
                bitSet.set(0);
            }
            if (eVar.g()) {
                bitSet.set(1);
            }
            if (eVar.j()) {
                bitSet.set(2);
            }
            cvVar.a(bitSet, 3);
            if (eVar.d()) {
                cvVar.a(eVar.f47140a);
            }
            if (eVar.g()) {
                cvVar.a(eVar.f47141b);
            }
            if (eVar.j()) {
                cvVar.a(eVar.f47142c);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, e eVar) throws bw {
            cv cvVar = (cv) cpVar;
            BitSet bitSetB = cvVar.b(3);
            if (bitSetB.get(0)) {
                eVar.f47140a = cvVar.z();
                eVar.a(true);
            }
            if (bitSetB.get(1)) {
                eVar.f47141b = cvVar.x();
                eVar.b(true);
            }
            if (bitSetB.get(2)) {
                eVar.f47142c = cvVar.z();
                eVar.c(true);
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
        f47138j = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(EnumC0199e.class);
        enumMap.put(EnumC0199e.VALUE, new cc(EasyDriveProp.VALUE, (byte) 2, new cd((byte) 11)));
        enumMap.put(EnumC0199e.TS, new cc("ts", (byte) 2, new cd((byte) 10)));
        enumMap.put(EnumC0199e.GUID, new cc("guid", (byte) 2, new cd((byte) 11)));
        Map<EnumC0199e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f47132d = mapUnmodifiableMap;
        cc.a(e.class, mapUnmodifiableMap);
    }

    public e() {
        this.f47143l = (byte) 0;
        this.f47144m = new EnumC0199e[]{EnumC0199e.VALUE, EnumC0199e.TS, EnumC0199e.GUID};
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e deepCopy() {
        return new e(this);
    }

    public String b() {
        return this.f47140a;
    }

    public void c() {
        this.f47140a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f47140a = null;
        b(false);
        this.f47141b = 0L;
        this.f47142c = null;
    }

    public boolean d() {
        return this.f47140a != null;
    }

    public long e() {
        return this.f47141b;
    }

    public void f() {
        this.f47143l = bn.b(this.f47143l, 0);
    }

    public boolean g() {
        return bn.a(this.f47143l, 0);
    }

    public String h() {
        return this.f47142c;
    }

    public void i() {
        this.f47142c = null;
    }

    public boolean j() {
        return this.f47142c != null;
    }

    public void k() throws bw {
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f47138j.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (d()) {
            sb.append("value:");
            String str = this.f47140a;
            if (str == null) {
                sb.append(BuildConfig.TRAVIS);
            } else {
                sb.append(str);
            }
            sb.append(SearchAddress.SEPARATOR);
        }
        sb.append("ts:");
        sb.append(this.f47141b);
        sb.append(SearchAddress.SEPARATOR);
        sb.append("guid:");
        String str2 = this.f47142c;
        if (str2 == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f47138j.get(cpVar.D()).b().a(cpVar, this);
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$e, reason: collision with other inner class name */
    public enum EnumC0199e implements bx {
        VALUE(1, EasyDriveProp.VALUE),
        TS(2, "ts"),
        GUID(3, "guid");


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, EnumC0199e> f47148d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f47150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f47151f;

        static {
            for (EnumC0199e enumC0199e : EnumSet.allOf(EnumC0199e.class)) {
                f47148d.put(enumC0199e.b(), enumC0199e);
            }
        }

        EnumC0199e(short s6, String str) {
            this.f47150e = s6;
            this.f47151f = str;
        }

        public static EnumC0199e a(int i7) {
            if (i7 == 1) {
                return VALUE;
            }
            if (i7 == 2) {
                return TS;
            }
            if (i7 != 3) {
                return null;
            }
            return GUID;
        }

        public static EnumC0199e b(int i7) {
            EnumC0199e enumC0199eA = a(i7);
            if (enumC0199eA != null) {
                return enumC0199eA;
            }
            throw new IllegalArgumentException("Field " + i7 + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.bx
        public String b() {
            return this.f47151f;
        }

        public static EnumC0199e a(String str) {
            return f47148d.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f47150e;
        }
    }

    public e a(String str) {
        this.f47140a = str;
        return this;
    }

    public void b(boolean z6) {
        this.f47143l = bn.a(this.f47143l, 0, z6);
    }

    public void c(boolean z6) {
        if (z6) {
            return;
        }
        this.f47142c = null;
    }

    public void a(boolean z6) {
        if (z6) {
            return;
        }
        this.f47140a = null;
    }

    public e b(String str) {
        this.f47142c = str;
        return this;
    }

    public e(long j7, String str) {
        this();
        this.f47141b = j7;
        b(true);
        this.f47142c = str;
    }

    public e a(long j7) {
        this.f47141b = j7;
        b(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EnumC0199e fieldForId(int i7) {
        return EnumC0199e.a(i7);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cj(new db(objectOutputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public e(e eVar) {
        this.f47143l = (byte) 0;
        this.f47144m = new EnumC0199e[]{EnumC0199e.VALUE, EnumC0199e.TS, EnumC0199e.GUID};
        this.f47143l = eVar.f47143l;
        if (eVar.d()) {
            this.f47140a = eVar.f47140a;
        }
        this.f47141b = eVar.f47141b;
        if (eVar.j()) {
            this.f47142c = eVar.f47142c;
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f47143l = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }
}
