package com.google.android.libraries.navigation.internal.xl;

import android.net.Uri;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.xi.ad;
import com.google.android.libraries.navigation.internal.xi.ae;
import com.google.android.libraries.navigation.internal.xi.c;
import com.google.android.libraries.navigation.internal.xt.ak;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bc;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.j;
import com.google.android.libraries.navigation.internal.ze.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cy f39294a;

    public b(cy cyVar) {
        this.f39294a = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.xi.c
    public final bh a(final IOException iOException, ad adVar) {
        if (!(iOException.getCause() instanceof cc)) {
            return ax.f(iOException);
        }
        cy cyVar = this.f39294a;
        final ae aeVar = adVar.f39200a;
        return com.google.android.libraries.navigation.internal.ze.c.i(j.i(ax.g(cyVar), ak.d(new t() { // from class: com.google.android.libraries.navigation.internal.xi.t
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) throws IOException {
                ae aeVar2 = aeVar;
                aeVar2.c((Uri) ax.l(aeVar2.f39202b), obj);
                return bc.f42320a;
            }
        }), aeVar.f39203c), IOException.class, new t() { // from class: com.google.android.libraries.navigation.internal.xl.a
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) throws IOException {
                IOException iOException2 = iOException;
                iOException2.addSuppressed((IOException) obj);
                throw iOException2;
            }
        }, ac.INSTANCE);
    }
}
