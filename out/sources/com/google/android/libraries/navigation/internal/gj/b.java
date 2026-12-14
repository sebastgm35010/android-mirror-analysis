package com.google.android.libraries.navigation.internal.gj;

import com.google.android.libraries.navigation.internal.aer.be;
import com.google.android.libraries.navigation.internal.aer.bf;
import com.google.android.libraries.navigation.internal.aer.bz;
import com.google.android.libraries.navigation.internal.aer.q;
import com.google.android.libraries.navigation.internal.aeu.ak;
import com.google.android.libraries.navigation.internal.aeu.av;
import com.google.android.libraries.navigation.internal.aeu.co;
import com.google.android.libraries.navigation.internal.aeu.cr;
import com.google.android.libraries.navigation.internal.aeu.ct;
import com.google.android.libraries.navigation.internal.aeu.cu;
import com.google.android.libraries.navigation.internal.aeu.cw;
import com.google.android.libraries.navigation.internal.aeu.ep;
import com.google.android.libraries.navigation.internal.aeu.er;
import com.google.android.libraries.navigation.internal.aeu.s;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bv;
import com.google.android.libraries.navigation.internal.ya.bw;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements e {
    public b(e6.b bVar, URL url) {
        cr crVar;
        int port = url.getPort();
        bf bfVarA = new com.google.android.libraries.navigation.internal.aet.e(url.getHost(), port == -1 ? 80 : port, bVar).a();
        cu cuVar = (cu) bfVarA;
        s sVarA = cuVar.E.a();
        ct ctVarA = cu.a(cuVar.f18697i, cuVar.f18695g, sVarA.b());
        URI uri = ctVarA.f18687a;
        bz bzVar = ctVarA.f18688b;
        ak akVar = new ak();
        ep epVar = new ep(av.f18551b);
        br brVar = av.f18553d;
        ctVarA.f18687a.toString();
        ArrayList arrayList = new ArrayList(cuVar.f18694f);
        int i7 = 0;
        while (true) {
            cr crVar2 = null;
            if (i7 >= arrayList.size()) {
                q.a().c();
                if (cuVar.f18711w) {
                    Method method = cu.f18693e;
                    if (method != null) {
                        try {
                            crVar = (cr) method.invoke(null, Boolean.valueOf(((cu) bfVarA).f18712x), Boolean.valueOf(((cu) bfVarA).f18713y), Boolean.FALSE, Boolean.valueOf(((cu) bfVarA).f18714z));
                        } catch (IllegalAccessException e7) {
                            cu.f18689a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e7);
                            crVar = null;
                        } catch (InvocationTargetException e8) {
                            cu.f18689a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e8);
                            crVar = null;
                        }
                    } else {
                        crVar = null;
                    }
                    if (crVar != null) {
                        arrayList.add(0, crVar);
                    }
                }
                if (cuVar.A) {
                    try {
                        crVar2 = (cr) com.google.android.libraries.navigation.internal.aes.b.class.getDeclaredMethod("getClientInterceptor", new Class[0]).invoke(null, new Object[0]);
                    } catch (ClassNotFoundException e9) {
                        cu.f18689a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e9);
                    } catch (IllegalAccessException e10) {
                        cu.f18689a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e10);
                    } catch (NoSuchMethodException e11) {
                        cu.f18689a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e11);
                    } catch (InvocationTargetException e12) {
                        cu.f18689a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e12);
                    }
                    if (crVar2 != null) {
                        arrayList.add(0, crVar2);
                    }
                }
                bw.a(new bv(new cw(new co(cuVar, sVarA, uri, bzVar, akVar, epVar, brVar, arrayList, er.f18835a))));
                if (!url.getProtocol().equals("https")) {
                    throw new IllegalStateException("Insecure server URLs are not allowed: ".concat(url.toString()));
                }
                return;
            }
            if (arrayList.get(i7) instanceof cr) {
                be beVar = ((cr) arrayList.get(i7)).f18686a;
                throw null;
            }
            i7++;
        }
    }
}
