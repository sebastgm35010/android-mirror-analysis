package com.google.android.libraries.navigation.internal.nv;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.acg.bo;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.fu;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f29658a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f29659b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fu f29660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final fu f29661d;

    public t(r rVar) {
        this.f29661d = rVar.f29653a;
        this.f29660c = rVar.f29654b;
    }

    public final String a(String str, an anVar) {
        return (String) d(str).get(anVar);
    }

    public final String b(String str, bo boVar) {
        if (!this.f29658a.containsKey(str)) {
            return null;
        }
        String str2 = (String) ((s) this.f29658a.get(str)).f29656b.get(boVar);
        if (aq.c(str2)) {
            return null;
        }
        com.google.android.libraries.navigation.internal.yo.m mVar = com.google.android.libraries.navigation.internal.yo.h.f40549a;
        return ((com.google.android.libraries.navigation.internal.yo.b) mVar).a(str2.toString().getBytes(com.google.android.libraries.navigation.internal.ya.t.f39545b)).toString();
    }

    public final Map c() {
        return new HashMap(this.f29658a);
    }

    public final Map d(String str) {
        return !this.f29658a.containsKey(str) ? new EnumMap(an.class) : ((s) this.f29658a.get(str)).f29655a;
    }

    public final boolean e(String str) {
        if (this.f29658a.containsKey(str)) {
            return ((s) this.f29658a.get(str)).a() || !((s) this.f29658a.get(str)).f29655a.isEmpty();
        }
        return false;
    }

    public final boolean f(bo boVar) {
        return this.f29661d.contains(boVar);
    }
}
