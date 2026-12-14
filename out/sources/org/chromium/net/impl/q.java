package org.chromium.net.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends e6.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f59459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f59461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f59462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f59463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f59464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicLong f59465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f59466h;

    public static final class a extends e6.r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f59467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f59468b;

        a(List list) {
            this.f59467a = list;
        }

        public List a() {
            return this.f59467a;
        }

        public Map b() {
            Map map = this.f59468b;
            if (map != null) {
                return map;
            }
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for (Map.Entry entry : this.f59467a) {
                ArrayList arrayList = new ArrayList();
                if (treeMap.containsKey(entry.getKey())) {
                    arrayList.addAll((Collection) treeMap.get(entry.getKey()));
                }
                arrayList.add((String) entry.getValue());
                treeMap.put((String) entry.getKey(), Collections.unmodifiableList(arrayList));
            }
            Map mapUnmodifiableMap = Collections.unmodifiableMap(treeMap);
            this.f59468b = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }
    }

    public q(List list, int i7, String str, List list2, boolean z6, String str2, String str3, long j7) {
        this.f59459a = Collections.unmodifiableList(list);
        this.f59460b = i7;
        this.f59461c = str;
        this.f59466h = new a(Collections.unmodifiableList(list2));
        this.f59462d = z6;
        this.f59463e = str2;
        this.f59464f = str3;
        this.f59465g = new AtomicLong(j7);
    }

    @Override // e6.r
    public Map a() {
        return this.f59466h.b();
    }

    @Override // e6.r
    public int b() {
        return this.f59460b;
    }

    public List c() {
        return this.f59466h.a();
    }

    public String d() {
        return this.f59461c;
    }

    public String e() {
        return this.f59463e;
    }

    public String f() {
        return this.f59464f;
    }

    public long g() {
        return this.f59465g.get();
    }

    public String h() {
        List list = this.f59459a;
        return (String) list.get(list.size() - 1);
    }

    public List i() {
        return this.f59459a;
    }

    public boolean j() {
        return this.f59462d;
    }

    public String toString() {
        return String.format(Locale.ROOT, "UrlResponseInfo@[%s][%s]: urlChain = %s, httpStatus = %d %s, headers = %s, wasCached = %b, negotiatedProtocol = %s, proxyServer= %s, receivedByteCount = %d", Integer.toHexString(System.identityHashCode(this)), h(), i().toString(), Integer.valueOf(b()), d(), c().toString(), Boolean.valueOf(j()), e(), f(), Long.valueOf(g()));
    }
}
