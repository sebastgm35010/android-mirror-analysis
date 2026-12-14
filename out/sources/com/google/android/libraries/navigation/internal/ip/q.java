package com.google.android.libraries.navigation.internal.ip;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.br;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements com.google.android.libraries.navigation.internal.ael.f {
    public static bl b() {
        bl blVarA = br.a(Executors.newSingleThreadScheduledExecutor(new com.google.android.libraries.navigation.internal.io.w(ap.LABELING_THREAD)));
        com.google.android.libraries.navigation.internal.ael.j.d(blVarA);
        return blVarA;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* synthetic */ Object a() {
        return b();
    }
}
