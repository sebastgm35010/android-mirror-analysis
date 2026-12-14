package com.google.android.libraries.navigation.internal.gs;

import com.google.android.libraries.navigation.internal.aer.ci;
import com.google.android.libraries.navigation.internal.kd.ao;
import com.google.android.libraries.navigation.internal.ya.ah;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.bx;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f25213a = new o(com.google.android.libraries.navigation.internal.gh.j.HTTP_UNKNOWN_STATUS_CODE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f25214b = new o(com.google.android.libraries.navigation.internal.gh.j.REQUEST_TIMEOUT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f25215c = new o(com.google.android.libraries.navigation.internal.gh.j.IO_ERROR);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f25216d = new o(com.google.android.libraries.navigation.internal.gh.j.CANCELED);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f25217e = new o(com.google.android.libraries.navigation.internal.gh.j.PROTOCOL_ERROR_INVALID_CONTENT_TYPE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f25218f = new o(com.google.android.libraries.navigation.internal.gh.j.PROTOCOL_ERROR_VERSION_MISMATCH);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o f25219g = new o(com.google.android.libraries.navigation.internal.gh.j.MALFORMED_MESSAGE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o f25220h = new o(com.google.android.libraries.navigation.internal.gh.j.HTTP_BAD_REQUEST);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o f25221i = new o(com.google.android.libraries.navigation.internal.gh.j.INVALID_API_TOKEN);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final o f25222j = new o(com.google.android.libraries.navigation.internal.gh.j.HTTP_SERVER_ERROR);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f25223k = new o(com.google.android.libraries.navigation.internal.gh.j.NO_CONNECTIVITY);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final o f25224l = new o(com.google.android.libraries.navigation.internal.gh.j.UNSUPPORTED_REQUEST_TYPE);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final o f25225m = new o(com.google.android.libraries.navigation.internal.gh.j.HTTP_NOT_FOUND);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final o f25226n = new o(com.google.android.libraries.navigation.internal.gh.j.INVALID_GAIA_AUTH_TOKEN);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final o f25227o = new o(com.google.android.libraries.navigation.internal.gh.j.CANNOT_CREATE_REQUEST);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ez f25228u;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gh.j f25229p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f25230q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Throwable f25231r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Integer f25232s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Map f25233t;

    static {
        ev evVar = new ev();
        evVar.e(3, ao.INVALID_ARGUMENT);
        evVar.e(9, ao.FAILED_PRECONDITION);
        evVar.e(11, ao.OUT_OF_RANGE);
        evVar.e(13, ao.INTERNAL);
        evVar.e(14, ao.UNAVAILABLE);
        evVar.e(4, ao.DEADLINE_EXCEEDED);
        evVar.e(7, ao.PERMISSION_DENIED);
        evVar.e(16, ao.UNAUTHENTICATED);
        f25228u = evVar.d();
    }

    private o(com.google.android.libraries.navigation.internal.gh.j jVar) {
        this(jVar, null, null, null, lw.f40155b);
    }

    public static o a(int i7) {
        if (i7 == 400) {
            return f25220h;
        }
        if (i7 == 401) {
            return f25226n;
        }
        if (i7 == 403) {
            return f25221i;
        }
        if (i7 == 404) {
            return f25225m;
        }
        if (i7 != 500) {
            if (i7 == 501) {
                return f25218f;
            }
            if (i7 != 503) {
                return f25213a;
            }
        }
        return f25222j;
    }

    public static o b(Throwable th) {
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof TimeoutException) {
                return f25214b.c(th);
            }
            if (cause instanceof p) {
                return ((p) cause).f25234a;
            }
            if (cause instanceof CancellationException) {
                return f25216d.c(th);
            }
            if (cause instanceof SecurityException) {
                return f25214b.c(th);
            }
        }
        return f25213a.c(th);
    }

    public final o c(Throwable th) {
        return am.a(this.f25231r, th) ? this : new o(this.f25229p, this.f25230q, th, this.f25232s, this.f25233t);
    }

    public final o d(String str) {
        return am.a(this.f25230q, str) ? this : new o(this.f25229p, str, this.f25231r, this.f25232s, this.f25233t);
    }

    public final ao e() {
        ez ezVar = f25228u;
        if (ezVar.containsKey(this.f25232s)) {
            return (ao) ezVar.get(this.f25232s);
        }
        ci ciVar = ci.OK;
        com.google.android.libraries.navigation.internal.gh.j jVar = com.google.android.libraries.navigation.internal.gh.j.PROTOCOL_ERROR_INVALID_CONTENT_TYPE;
        switch (this.f25229p) {
            case PROTOCOL_ERROR_INVALID_CONTENT_TYPE:
                return ao.PROTOCOL_ERROR_INVALID_CONTENT_TYPE;
            case PROTOCOL_ERROR_VERSION_MISMATCH:
                return ao.PROTOCOL_ERROR_VERSION_MISMATCH;
            case HTTP_BAD_REQUEST:
                return ao.HTTP_BAD_REQUEST;
            case HTTP_NOT_FOUND:
                return ao.HTTP_NOT_FOUND;
            case HTTP_SERVER_ERROR:
                return ao.HTTP_SERVER_ERROR;
            case HTTP_UNKNOWN_STATUS_CODE:
            case SINGLE_REQUEST_ERROR:
            case SINGLE_REQUEST_FATAL_ERROR:
            case CAPACITY_LIMIT_EXCEEDED:
            default:
                return ao.HTTP_UNKNOWN_STATUS_CODE;
            case IO_ERROR:
                return ao.IO_ERROR;
            case NO_CONNECTIVITY:
                return ao.NO_CONNECTIVITY;
            case INVALID_API_TOKEN:
                return ao.INVALID_API_TOKEN;
            case INVALID_GAIA_AUTH_TOKEN:
                return ao.INVALID_GAIA_AUTH_TOKEN;
            case MALFORMED_MESSAGE:
                return ao.MALFORMED_MESSAGE;
            case REQUEST_TIMEOUT:
                return ao.REQUEST_TIMEOUT;
            case CANCELED:
                return ao.CANCELED;
            case UNSUPPORTED_REQUEST_TYPE:
                return ao.UNSUPPORTED_REQUEST_TYPE;
            case CANNOT_CREATE_REQUEST:
                return ao.CANNOT_CREATE_REQUEST;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof o)) {
            return ((o) obj).f25229p.equals(this.f25229p);
        }
        return false;
    }

    public final int hashCode() {
        return this.f25229p.hashCode();
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("errorCode", this.f25229p);
        akVarB.g("description", this.f25230q);
        Throwable th = this.f25231r;
        akVarB.g("cause", th == null ? "" : bx.a(th));
        akVarB.g("errorDetails", ah.e(',').d(String.valueOf('=')).a(this.f25233t));
        return akVarB.toString();
    }

    public o(com.google.android.libraries.navigation.internal.gh.j jVar, String str, Throwable th, Integer num, Map map) {
        ar.q(jVar);
        this.f25229p = jVar;
        this.f25230q = str;
        this.f25231r = th;
        this.f25232s = num;
        this.f25233t = map;
    }
}
