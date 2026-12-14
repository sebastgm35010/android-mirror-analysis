package com.google.android.libraries.navigation.internal.aer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f18428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final cl f18429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cl f18430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final cl f18431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final cl f18432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final cl f18433f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final bn f18434j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ci f18435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f18436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Throwable f18437i;

    static {
        TreeMap treeMap = new TreeMap();
        for (ci ciVar : ci.values()) {
            cl clVar = (cl) treeMap.put(Integer.valueOf(ciVar.f18427r), new cl(ciVar, null, null));
            if (clVar != null) {
                throw new IllegalStateException("Code value duplication between " + clVar.f18435g.name() + " & " + ciVar.name());
            }
        }
        f18428a = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f18429b = ci.OK.a();
        ci.CANCELLED.a();
        f18430c = ci.UNKNOWN.a();
        ci.INVALID_ARGUMENT.a();
        ci.DEADLINE_EXCEEDED.a();
        ci.NOT_FOUND.a();
        ci.ALREADY_EXISTS.a();
        ci.PERMISSION_DENIED.a();
        ci.UNAUTHENTICATED.a();
        ci.RESOURCE_EXHAUSTED.a();
        f18431d = ci.FAILED_PRECONDITION.a();
        ci.ABORTED.a();
        ci.OUT_OF_RANGE.a();
        ci.UNIMPLEMENTED.a();
        f18432e = ci.INTERNAL.a();
        f18433f = ci.UNAVAILABLE.a();
        ci.DATA_LOSS.a();
        new bm("grpc-status", false, new cj());
        ck ckVar = new ck();
        f18434j = ckVar;
        new bm("grpc-message", false, ckVar);
    }

    private cl(ci ciVar, String str, Throwable th) {
        com.google.android.libraries.navigation.internal.ya.ar.r(ciVar, "code");
        this.f18435g = ciVar;
        this.f18436h = str;
        this.f18437i = th;
    }

    public final cl a(Throwable th) {
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f18437i, th) ? this : new cl(this.f18435g, this.f18436h, th);
    }

    public final cl b(String str) {
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f18436h, str) ? this : new cl(this.f18435g, str, this.f18437i);
    }

    public final boolean c() {
        return ci.OK == this.f18435g;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("code", this.f18435g.name());
        akVarB.g("description", this.f18436h);
        Throwable th = this.f18437i;
        Object objA = th;
        if (th != null) {
            objA = com.google.android.libraries.navigation.internal.ya.bx.a(th);
        }
        akVarB.g("cause", objA);
        return akVarB.toString();
    }
}
