package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class cn implements cm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cn f6437a = new cn();

    private cn() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cm
    @NonNull
    public final bv c(af afVar, ac acVar, bq bqVar, fh fhVar) {
        return new bv(afVar, acVar, bqVar, fhVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cm
    @NonNull
    public final dn d(Context context, Cif cif) {
        com.google.android.libraries.navigation.internal.aad.s.k(context, "clientApplicationContext");
        com.google.android.libraries.navigation.internal.aad.s.k(cif, "versionManager");
        if (context.checkPermission("android.permission.ACCESS_FINE_LOCATION", Process.myPid(), Process.myUid()) == 0) {
            dp.f6517a.c(100);
        } else {
            dp.f6517a.c(102);
        }
        return new dp(new com.google.android.libraries.navigation.internal.ln.x(context), cif);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.cm
    @NonNull
    public final fh f(@NonNull be beVar, @NonNull ac acVar, @NonNull ff ffVar, @NonNull fj fjVar, @NonNull com.google.android.libraries.navigation.internal.lq.o oVar, @NonNull hw hwVar, @NonNull com.google.android.libraries.navigation.internal.ya.br brVar, @Nullable bq bqVar) {
        return new fi(beVar, acVar, ffVar, fjVar, oVar, hwVar, brVar, bqVar);
    }
}
