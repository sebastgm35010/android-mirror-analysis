package com.umeng.analytics.pro;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.ca;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ca<T extends ca<?, ?>, F extends bx> implements bq<T, F> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Class<? extends cx>, cy> f46171c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f46172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected F f46173b;

    private static class a extends cz<ca> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, ca caVar) throws bw {
            caVar.f46173b = null;
            caVar.f46172a = null;
            cpVar.j();
            ck ckVarL = cpVar.l();
            Object objA = caVar.a(cpVar, ckVarL);
            caVar.f46172a = objA;
            if (objA != null) {
                caVar.f46173b = (F) caVar.a(ckVarL.f46238c);
            }
            cpVar.m();
            cpVar.l();
            cpVar.k();
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, ca caVar) throws bw {
            if (caVar.a() == null || caVar.b() == null) {
                throw new cq("Cannot write a TUnion with no set value!");
            }
            cpVar.a(caVar.d());
            cpVar.a(caVar.c(caVar.f46173b));
            caVar.a(cpVar);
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
        public a b() {
            return new a();
        }
    }

    private static class c extends da<ca> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cp cpVar, ca caVar) throws bw {
            caVar.f46173b = null;
            caVar.f46172a = null;
            short sV = cpVar.v();
            Object objA = caVar.a(cpVar, sV);
            caVar.f46172a = objA;
            if (objA != null) {
                caVar.f46173b = (F) caVar.a(sV);
            }
        }

        @Override // com.umeng.analytics.pro.cx
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cp cpVar, ca caVar) throws bw {
            if (caVar.a() == null || caVar.b() == null) {
                throw new cq("Cannot write a TUnion with no set value!");
            }
            cpVar.a(caVar.f46173b.a());
            caVar.b(cpVar);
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
        f46171c = map;
        map.put(cz.class, new b());
        map.put(da.class, new d());
    }

    protected ca() {
        this.f46173b = null;
        this.f46172a = null;
    }

    private static Object a(Object obj) {
        if (obj instanceof bq) {
            return ((bq) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return br.d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Set) {
            return a((Set) obj);
        }
        return obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    protected abstract F a(short s6);

    protected abstract Object a(cp cpVar, ck ckVar) throws bw;

    protected abstract Object a(cp cpVar, short s6) throws bw;

    protected abstract void a(cp cpVar) throws bw;

    public Object b() {
        return this.f46172a;
    }

    protected abstract void b(F f7, Object obj) throws ClassCastException;

    protected abstract void b(cp cpVar) throws bw;

    protected abstract ck c(F f7);

    public boolean c() {
        return this.f46173b != null;
    }

    @Override // com.umeng.analytics.pro.bq
    public final void clear() {
        this.f46173b = null;
        this.f46172a = null;
    }

    protected abstract cu d();

    @Override // com.umeng.analytics.pro.bq
    public void read(cp cpVar) throws bw {
        f46171c.get(cpVar.D()).b().b(cpVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        if (a() != null) {
            Object objB = b();
            sb.append(c(a()).f46236a);
            sb.append(":");
            if (objB instanceof ByteBuffer) {
                br.a((ByteBuffer) objB, sb);
            } else {
                sb.append(objB.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bq
    public void write(cp cpVar) throws bw {
        f46171c.get(cpVar.D()).b().a(cpVar, this);
    }

    public boolean b(F f7) {
        return this.f46173b == f7;
    }

    public boolean b(int i7) {
        return b(a((short) i7));
    }

    protected ca(F f7, Object obj) {
        a(f7, obj);
    }

    protected ca(ca<T, F> caVar) {
        if (caVar.getClass().equals(getClass())) {
            this.f46173b = caVar.f46173b;
            this.f46172a = a(caVar.f46172a);
            return;
        }
        throw new ClassCastException();
    }

    private static Map a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(a(entry.getKey()), a(entry.getValue()));
        }
        return map2;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.f46173b;
    }

    public Object a(F f7) {
        if (f7 == this.f46173b) {
            return b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f7 + " because union's set field is " + this.f46173b);
    }

    public Object a(int i7) {
        return a(a((short) i7));
    }

    public void a(F f7, Object obj) {
        b(f7, obj);
        this.f46173b = f7;
        this.f46172a = obj;
    }

    public void a(int i7, Object obj) {
        a(a((short) i7), obj);
    }
}
