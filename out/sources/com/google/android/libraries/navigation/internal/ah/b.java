package com.google.android.libraries.navigation.internal.ah;

import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.w;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ys.cf;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static w a(ab abVar) {
        return ch.e(c.UE3_PARAMS, abVar);
    }

    public static w b(dd ddVar) {
        return ch.d(c.UE3_PARAMS, ddVar);
    }

    @Deprecated
    public static w c(final dd ddVar, final dd ddVar2) {
        return ch.d(c.UE3_PARAMS_WITH_CLIENT_LEAF_VE, new dd() { // from class: com.google.android.libraries.navigation.internal.ah.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return new ao((ab) ddVar.a(csVar), (cf) ddVar2.a(csVar));
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
    }
}
