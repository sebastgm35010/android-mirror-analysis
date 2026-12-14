package com.google.android.libraries.navigation.internal.ya;

import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final aj f39441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private aj f39442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f39443d;

    public ak(String str) {
        aj ajVar = new aj();
        this.f39441b = ajVar;
        this.f39442c = ajVar;
        this.f39443d = false;
        ar.q(str);
        this.f39440a = str;
    }

    private final aj i() {
        aj ajVar = new aj();
        this.f39442c.f39439c = ajVar;
        this.f39442c = ajVar;
        return ajVar;
    }

    private final void j(String str, Object obj) {
        ai aiVar = new ai();
        this.f39442c.f39439c = aiVar;
        this.f39442c = aiVar;
        aiVar.f39438b = obj;
        aiVar.f39437a = str;
    }

    public final ak a(String str, double d7) {
        j(str, String.valueOf(d7));
        return this;
    }

    public final ak b(String str, float f7) {
        j(str, String.valueOf(f7));
        return this;
    }

    public final ak c(String str, int i7) {
        j(str, String.valueOf(i7));
        return this;
    }

    public final ak d(String str, long j7) {
        j(str, String.valueOf(j7));
        return this;
    }

    public final ak e(String str, boolean z6) {
        j(str, String.valueOf(z6));
        return this;
    }

    public final void f(Object obj) {
        i().f39438b = obj;
    }

    public final void g(String str, Object obj) {
        aj ajVarI = i();
        ajVarI.f39438b = obj;
        ar.q(str);
        ajVarI.f39437a = str;
    }

    public final void h() {
        this.f39443d = true;
    }

    public final String toString() {
        boolean z6 = this.f39443d;
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f39440a);
        sb.append('{');
        String str = "";
        for (aj ajVar = this.f39441b.f39439c; ajVar != null; ajVar = ajVar.f39439c) {
            boolean z7 = ajVar instanceof ai;
            Object obj = ajVar.f39438b;
            if (z7 || obj != null || !z6) {
                sb.append(str);
                String str2 = ajVar.f39437a;
                if (str2 != null) {
                    sb.append(str2);
                    sb.append('=');
                }
                if (obj == null || !obj.getClass().isArray()) {
                    sb.append(obj);
                } else {
                    String strDeepToString = Arrays.deepToString(new Object[]{obj});
                    sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                }
                str = SearchAddress.SEPARATOR;
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
