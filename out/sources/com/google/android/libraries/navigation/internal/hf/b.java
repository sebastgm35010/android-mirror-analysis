package com.google.android.libraries.navigation.internal.hf;

import com.google.android.libraries.navigation.internal.gs.o;
import com.google.android.libraries.navigation.internal.gs.p;
import com.google.android.libraries.navigation.internal.ya.ar;
import e6.j;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static p a(e6.c cVar) {
        if (cVar instanceof j) {
            switch (((j) cVar).f()) {
                case 1:
                case 3:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    return new p(o.f25215c.c(cVar));
                case 2:
                    return new p(o.f25223k.c(cVar));
                case 4:
                    return new p(o.f25214b.c(cVar));
                default:
                    return new p(o.f25213a.c(cVar));
            }
        }
        if (cVar instanceof org.chromium.net.impl.b) {
            ar.q(cVar);
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(cVar);
            boolean z6 = false;
            Throwable cause = cVar;
            Throwable cause2 = cause;
            while (true) {
                cause = cause.getCause();
                if (cause == null) {
                    for (Throwable th : Collections.unmodifiableList(arrayList)) {
                        if ((th instanceof UnknownHostException) || (th instanceof ConnectException) || (th instanceof SSLException)) {
                            return new p(o.f25223k.c(cVar));
                        }
                    }
                    break;
                }
                arrayList.add(cause);
                if (cause == cause2) {
                    throw new IllegalArgumentException("Loop in causal chain detected.", cause);
                }
                if (z6) {
                    cause2 = cause2.getCause();
                }
                z6 = !z6;
            }
        }
        return new p(o.f25213a.c(cVar));
    }
}
