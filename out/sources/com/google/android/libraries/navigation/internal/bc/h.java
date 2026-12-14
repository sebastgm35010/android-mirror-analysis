package com.google.android.libraries.navigation.internal.bc;

import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.ya.am;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class h implements Parcelable {
    public static h b(ej ejVar) {
        return new c(new com.google.android.libraries.navigation.internal.adi.b(null, ejVar));
    }

    protected abstract com.google.android.libraries.navigation.internal.adi.c a();

    public final ej c() {
        com.google.android.libraries.navigation.internal.adi.c cVarA = a();
        ej ejVar = ej.f13728a;
        ar arVar = ar.f15069a;
        di diVar = di.f15213a;
        return (ej) cVarA.a(ejVar, ar.f15069a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return am.a(c(), ((h) obj).c());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{c(), null});
    }
}
