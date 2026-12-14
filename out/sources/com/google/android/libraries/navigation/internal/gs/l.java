package com.google.android.libraries.navigation.internal.gs;

import com.google.android.libraries.navigation.internal.ya.al;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {
    public static l y(k kVar) {
        AtomicLong atomicLong = kVar.f25181w;
        AtomicLong atomicLong2 = kVar.f25180v;
        AtomicLong atomicLong3 = kVar.f25179u;
        return new a(kVar.f25160b, kVar.f25161c, kVar.f25162d, kVar.f25163e, kVar.f25164f, kVar.f25165g, kVar.f25166h, kVar.f25167i, kVar.f25168j, kVar.f25169k, kVar.f25170l, kVar.f25171m, kVar.f25174p, kVar.f25175q, kVar.f25172n, kVar.f25173o, kVar.f25176r, kVar.f25177s, kVar.f25178t.get(), atomicLong3.get(), atomicLong2.get(), atomicLong.get(), kVar.f25182x, kVar.f25183y);
    }

    public abstract long a();

    public abstract long b();

    public abstract long c();

    public abstract long d();

    public abstract long e();

    public abstract long f();

    public abstract long g();

    public abstract long h();

    public abstract long i();

    public abstract long j();

    public abstract long k();

    public abstract long l();

    public abstract long m();

    public abstract long n();

    public abstract long o();

    public abstract long p();

    public abstract long q();

    public abstract long r();

    public abstract long s();

    public abstract long t();

    public final String toString() {
        return al.b(this).d("REQUIREMENT_START", r()).d("REQUIREMENT_SATISFIED", q()).d("NETWORK_STACK_READY_REQUIREMENT_START", n()).d("NETWORK_STACK_READY_REQUIREMENT_SATISFIED", m()).d("CONNECTIVITY_REQUIREMENT_START", f()).d("CONNECTIVITY_REQUIREMENT_SATISFIED", e()).d("ZWIEBACK_COOKIE_REQUIREMENT_START", w()).d("ZWIEBACK_COOKIE_REQUIREMENT_SATISFIED", v()).d("ZWIEBACK_COOKIE_PRESENT_REQUIREMENT_START", u()).d("ZWIEBACK_COOKIE_PRESENT_REQUIREMENT_SATISFIED", t()).d("AUTH_REQUIREMENT_START", d()).d("AUTH_REQUIREMENT_SATISFIED", c()).d("API_TOKEN_REQUIREMENT_START", b()).d("API_TOKEN_REQUIREMENT_SATISFIED", a()).d("NON_DEFAULT_CLIENTPARAMETERS_REQUIREMENT_START", p()).d("NON_DEFAULT_CLIENTPARAMETERS_REQUIREMENT_SATISFIED", o()).d("LOCATION_REQUIREMENT_START", l()).d("LOCATION_REQUIREMENT_SATISFIED", k()).d("FIRST_BYTE_WRITTEN_TO_WIRE", h()).d("LAST_BYTE_WRITTEN_TO_WIRE", j()).d("FIRST_BYTE_READ_FROM_WIRE", g()).d("LAST_BYTE_READ_FROM_WIRE", i()).toString();
    }

    public abstract long u();

    public abstract long v();

    public abstract long w();

    public abstract m x();
}
