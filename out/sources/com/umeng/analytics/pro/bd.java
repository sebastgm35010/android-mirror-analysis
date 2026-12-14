package com.umeng.analytics.pro;

import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class bd implements bq<bd, e>, Serializable, Cloneable {
    private static final int A = 2;
    private static final int B = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Map<e, cc> f46046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f46047l = 420342210744516016L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final cu f46048m = new cu("UMEnvelope");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ck f46049n = new ck(WiseOpenHianalyticsData.UNION_VERSION, (byte) 11, 1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final ck f46050o = new ck("address", (byte) 11, 2);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final ck f46051p = new ck(com.umeng.ccg.a.f46640x, (byte) 11, 3);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ck f46052q = new ck("serial_num", (byte) 8, 4);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ck f46053r = new ck("ts_secs", (byte) 8, 5);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final ck f46054s = new ck("length", (byte) 8, 6);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final ck f46055t = new ck("entity", (byte) 11, 7);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ck f46056u = new ck("guid", (byte) 11, 8);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ck f46057v = new ck("checksum", (byte) 11, 9);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final ck f46058w = new ck("codex", (byte) 8, 10);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f46059x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f46060y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f46061z = 1;
    private byte C;
    private e[] D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f46062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f46063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f46064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f46066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f46067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f46068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f46069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f46070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f46071j;

    private static class a extends cz<bd> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, bd bdVar) throws bw {
            cpVar.j();
            while (true) {
                ck ckVarL = cpVar.l();
                byte b7 = ckVarL.f46237b;
                if (b7 == 0) {
                    cpVar.k();
                    if (!bdVar.m()) {
                        throw new cq("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    }
                    if (!bdVar.p()) {
                        throw new cq("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    }
                    if (bdVar.s()) {
                        bdVar.G();
                        return;
                    }
                    throw new cq("Required field 'length' was not found in serialized data! Struct: " + toString());
                }
                switch (ckVarL.f46238c) {
                    case 1:
                        if (b7 != 11) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46062a = cpVar.z();
                            bdVar.a(true);
                        }
                        break;
                    case 2:
                        if (b7 != 11) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46063b = cpVar.z();
                            bdVar.b(true);
                        }
                        break;
                    case 3:
                        if (b7 != 11) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46064c = cpVar.z();
                            bdVar.c(true);
                        }
                        break;
                    case 4:
                        if (b7 != 8) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46065d = cpVar.w();
                            bdVar.d(true);
                        }
                        break;
                    case 5:
                        if (b7 != 8) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46066e = cpVar.w();
                            bdVar.e(true);
                        }
                        break;
                    case 6:
                        if (b7 != 8) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46067f = cpVar.w();
                            bdVar.f(true);
                        }
                        break;
                    case 7:
                        if (b7 != 11) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46068g = cpVar.A();
                            bdVar.g(true);
                        }
                        break;
                    case 8:
                        if (b7 != 11) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46069h = cpVar.z();
                            bdVar.h(true);
                        }
                        break;
                    case 9:
                        if (b7 != 11) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46070i = cpVar.z();
                            bdVar.i(true);
                        }
                        break;
                    case 10:
                        if (b7 != 8) {
                            cs.a(cpVar, b7);
                        } else {
                            bdVar.f46071j = cpVar.w();
                            bdVar.j(true);
                        }
                        break;
                    default:
                        cs.a(cpVar, b7);
                        break;
                }
                cpVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, bd bdVar) throws bw {
            bdVar.G();
            cpVar.a(bd.f46048m);
            if (bdVar.f46062a != null) {
                cpVar.a(bd.f46049n);
                cpVar.a(bdVar.f46062a);
                cpVar.c();
            }
            if (bdVar.f46063b != null) {
                cpVar.a(bd.f46050o);
                cpVar.a(bdVar.f46063b);
                cpVar.c();
            }
            if (bdVar.f46064c != null) {
                cpVar.a(bd.f46051p);
                cpVar.a(bdVar.f46064c);
                cpVar.c();
            }
            cpVar.a(bd.f46052q);
            cpVar.a(bdVar.f46065d);
            cpVar.c();
            cpVar.a(bd.f46053r);
            cpVar.a(bdVar.f46066e);
            cpVar.c();
            cpVar.a(bd.f46054s);
            cpVar.a(bdVar.f46067f);
            cpVar.c();
            if (bdVar.f46068g != null) {
                cpVar.a(bd.f46055t);
                cpVar.a(bdVar.f46068g);
                cpVar.c();
            }
            if (bdVar.f46069h != null) {
                cpVar.a(bd.f46056u);
                cpVar.a(bdVar.f46069h);
                cpVar.c();
            }
            if (bdVar.f46070i != null) {
                cpVar.a(bd.f46057v);
                cpVar.a(bdVar.f46070i);
                cpVar.c();
            }
            if (bdVar.F()) {
                cpVar.a(bd.f46058w);
                cpVar.a(bdVar.f46071j);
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

    private static class c extends da<bd> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        public void a(cp cpVar, bd bdVar) throws bw {
            cv cvVar = (cv) cpVar;
            cvVar.a(bdVar.f46062a);
            cvVar.a(bdVar.f46063b);
            cvVar.a(bdVar.f46064c);
            cvVar.a(bdVar.f46065d);
            cvVar.a(bdVar.f46066e);
            cvVar.a(bdVar.f46067f);
            cvVar.a(bdVar.f46068g);
            cvVar.a(bdVar.f46069h);
            cvVar.a(bdVar.f46070i);
            BitSet bitSet = new BitSet();
            if (bdVar.F()) {
                bitSet.set(0);
            }
            cvVar.a(bitSet, 1);
            if (bdVar.F()) {
                cvVar.a(bdVar.f46071j);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        public void b(cp cpVar, bd bdVar) throws bw {
            cv cvVar = (cv) cpVar;
            bdVar.f46062a = cvVar.z();
            bdVar.a(true);
            bdVar.f46063b = cvVar.z();
            bdVar.b(true);
            bdVar.f46064c = cvVar.z();
            bdVar.c(true);
            bdVar.f46065d = cvVar.w();
            bdVar.d(true);
            bdVar.f46066e = cvVar.w();
            bdVar.e(true);
            bdVar.f46067f = cvVar.w();
            bdVar.f(true);
            bdVar.f46068g = cvVar.A();
            bdVar.g(true);
            bdVar.f46069h = cvVar.z();
            bdVar.h(true);
            bdVar.f46070i = cvVar.z();
            bdVar.i(true);
            if (cvVar.b(1).get(0)) {
                bdVar.f46071j = cvVar.w();
                bdVar.j(true);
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
        f46059x = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VERSION, new cc(WiseOpenHianalyticsData.UNION_VERSION, (byte) 1, new cd((byte) 11)));
        enumMap.put(e.ADDRESS, new cc("address", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.SIGNATURE, new cc(com.umeng.ccg.a.f46640x, (byte) 1, new cd((byte) 11)));
        enumMap.put(e.SERIAL_NUM, new cc("serial_num", (byte) 1, new cd((byte) 8)));
        enumMap.put(e.TS_SECS, new cc("ts_secs", (byte) 1, new cd((byte) 8)));
        enumMap.put(e.LENGTH, new cc("length", (byte) 1, new cd((byte) 8)));
        enumMap.put(e.ENTITY, new cc("entity", (byte) 1, new cd((byte) 11, true)));
        enumMap.put(e.GUID, new cc("guid", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.CHECKSUM, new cc("checksum", (byte) 1, new cd((byte) 11)));
        enumMap.put(e.CODEX, new cc("codex", (byte) 2, new cd((byte) 8)));
        Map<e, cc> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f46046k = mapUnmodifiableMap;
        cc.a(bd.class, mapUnmodifiableMap);
    }

    public bd() {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
    }

    public String A() {
        return this.f46070i;
    }

    public void B() {
        this.f46070i = null;
    }

    public boolean C() {
        return this.f46070i != null;
    }

    public int D() {
        return this.f46071j;
    }

    public void E() {
        this.C = bn.b(this.C, 3);
    }

    public boolean F() {
        return bn.a(this.C, 3);
    }

    public void G() throws bw {
        if (this.f46062a == null) {
            throw new cq("Required field 'version' was not present! Struct: " + toString());
        }
        if (this.f46063b == null) {
            throw new cq("Required field 'address' was not present! Struct: " + toString());
        }
        if (this.f46064c == null) {
            throw new cq("Required field 'signature' was not present! Struct: " + toString());
        }
        if (this.f46068g == null) {
            throw new cq("Required field 'entity' was not present! Struct: " + toString());
        }
        if (this.f46069h == null) {
            throw new cq("Required field 'guid' was not present! Struct: " + toString());
        }
        if (this.f46070i != null) {
            return;
        }
        throw new cq("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public bd deepCopy() {
        return new bd(this);
    }

    public String b() {
        return this.f46062a;
    }

    public void c() {
        this.f46062a = null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void clear() {
        this.f46062a = null;
        this.f46063b = null;
        this.f46064c = null;
        d(false);
        this.f46065d = 0;
        e(false);
        this.f46066e = 0;
        f(false);
        this.f46067f = 0;
        this.f46068g = null;
        this.f46069h = null;
        this.f46070i = null;
        j(false);
        this.f46071j = 0;
    }

    public boolean d() {
        return this.f46062a != null;
    }

    public String e() {
        return this.f46063b;
    }

    public void f() {
        this.f46063b = null;
    }

    public boolean g() {
        return this.f46063b != null;
    }

    public String h() {
        return this.f46064c;
    }

    public void i() {
        this.f46064c = null;
    }

    public boolean j() {
        return this.f46064c != null;
    }

    public int k() {
        return this.f46065d;
    }

    public void l() {
        this.C = bn.b(this.C, 0);
    }

    public boolean m() {
        return bn.a(this.C, 0);
    }

    public int n() {
        return this.f46066e;
    }

    public void o() {
        this.C = bn.b(this.C, 1);
    }

    public boolean p() {
        return bn.a(this.C, 1);
    }

    public int q() {
        return this.f46067f;
    }

    public void r() {
        this.C = bn.b(this.C, 2);
    }

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f46059x.get(cpVar.D()).b().b(cpVar, this);
    }

    public boolean s() {
        return bn.a(this.C, 2);
    }

    public byte[] t() {
        a(br.c(this.f46068g));
        ByteBuffer byteBuffer = this.f46068g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f46062a;
        if (str == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str);
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("address:");
        String str2 = this.f46063b;
        if (str2 == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str2);
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("signature:");
        String str3 = this.f46064c;
        if (str3 == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str3);
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("serial_num:");
        sb.append(this.f46065d);
        sb.append(SearchAddress.SEPARATOR);
        sb.append("ts_secs:");
        sb.append(this.f46066e);
        sb.append(SearchAddress.SEPARATOR);
        sb.append("length:");
        sb.append(this.f46067f);
        sb.append(SearchAddress.SEPARATOR);
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f46068g;
        if (byteBuffer == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            br.a(byteBuffer, sb);
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("guid:");
        String str4 = this.f46069h;
        if (str4 == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str4);
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append("checksum:");
        String str5 = this.f46070i;
        if (str5 == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append(str5);
        }
        if (F()) {
            sb.append(SearchAddress.SEPARATOR);
            sb.append("codex:");
            sb.append(this.f46071j);
        }
        sb.append(")");
        return sb.toString();
    }

    public ByteBuffer u() {
        return this.f46068g;
    }

    public void v() {
        this.f46068g = null;
    }

    public boolean w() {
        return this.f46068g != null;
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f46059x.get(cpVar.D()).b().a(cpVar, this);
    }

    public String x() {
        return this.f46069h;
    }

    public void y() {
        this.f46069h = null;
    }

    public boolean z() {
        return this.f46069h != null;
    }

    public enum e implements bx {
        VERSION(1, WiseOpenHianalyticsData.UNION_VERSION),
        ADDRESS(2, "address"),
        SIGNATURE(3, com.umeng.ccg.a.f46640x),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");


        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final Map<String, e> f46082k = new HashMap();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final short f46084l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f46085m;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f46082k.put(eVar.b(), eVar);
            }
        }

        e(short s6, String str) {
            this.f46084l = s6;
            this.f46085m = str;
        }

        public static e a(int i7) {
            switch (i7) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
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
            return this.f46085m;
        }

        public static e a(String str) {
            return f46082k.get(str);
        }

        @Override // com.umeng.analytics.pro.bx
        public short a() {
            return this.f46084l;
        }
    }

    public bd a(String str) {
        this.f46062a = str;
        return this;
    }

    public bd b(String str) {
        this.f46063b = str;
        return this;
    }

    public bd c(String str) {
        this.f46064c = str;
        return this;
    }

    public void d(boolean z6) {
        this.C = bn.a(this.C, 0, z6);
    }

    public void e(boolean z6) {
        this.C = bn.a(this.C, 1, z6);
    }

    public void f(boolean z6) {
        this.C = bn.a(this.C, 2, z6);
    }

    public void g(boolean z6) {
        if (z6) {
            return;
        }
        this.f46068g = null;
    }

    public void h(boolean z6) {
        if (z6) {
            return;
        }
        this.f46069h = null;
    }

    public void i(boolean z6) {
        if (z6) {
            return;
        }
        this.f46070i = null;
    }

    public void j(boolean z6) {
        this.C = bn.a(this.C, 3, z6);
    }

    public void a(boolean z6) {
        if (z6) {
            return;
        }
        this.f46062a = null;
    }

    public void b(boolean z6) {
        if (z6) {
            return;
        }
        this.f46063b = null;
    }

    public void c(boolean z6) {
        if (z6) {
            return;
        }
        this.f46064c = null;
    }

    public bd d(String str) {
        this.f46069h = str;
        return this;
    }

    public bd e(String str) {
        this.f46070i = str;
        return this;
    }

    public bd(String str, String str2, String str3, int i7, int i8, int i9, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f46062a = str;
        this.f46063b = str2;
        this.f46064c = str3;
        this.f46065d = i7;
        d(true);
        this.f46066e = i8;
        e(true);
        this.f46067f = i9;
        f(true);
        this.f46068g = byteBuffer;
        this.f46069h = str4;
        this.f46070i = str5;
    }

    public bd a(int i7) {
        this.f46065d = i7;
        d(true);
        return this;
    }

    public bd b(int i7) {
        this.f46066e = i7;
        e(true);
        return this;
    }

    public bd c(int i7) {
        this.f46067f = i7;
        f(true);
        return this;
    }

    public bd d(int i7) {
        this.f46071j = i7;
        j(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.bq
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i7) {
        return e.a(i7);
    }

    public bd a(byte[] bArr) {
        a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    public bd a(ByteBuffer byteBuffer) {
        this.f46068g = byteBuffer;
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
            this.C = (byte) 0;
            read(new cj(new db(objectInputStream)));
        } catch (bw e7) {
            throw new IOException(e7.getMessage());
        }
    }

    public bd(bd bdVar) {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
        this.C = bdVar.C;
        if (bdVar.d()) {
            this.f46062a = bdVar.f46062a;
        }
        if (bdVar.g()) {
            this.f46063b = bdVar.f46063b;
        }
        if (bdVar.j()) {
            this.f46064c = bdVar.f46064c;
        }
        this.f46065d = bdVar.f46065d;
        this.f46066e = bdVar.f46066e;
        this.f46067f = bdVar.f46067f;
        if (bdVar.w()) {
            this.f46068g = br.d(bdVar.f46068g);
        }
        if (bdVar.z()) {
            this.f46069h = bdVar.f46069h;
        }
        if (bdVar.C()) {
            this.f46070i = bdVar.f46070i;
        }
        this.f46071j = bdVar.f46071j;
    }
}
