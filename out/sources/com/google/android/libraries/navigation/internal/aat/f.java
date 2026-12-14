package com.google.android.libraries.navigation.internal.aat;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.aeg.bd;
import java.io.FileFilter;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f8288a = TimeUnit.HOURS.toMillis(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FileFilter f8289b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FileFilter f8290c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FileFilter f8291d = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8292e = "f";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.aau.f f8293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.aau.f f8294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.aau.f f8295h;

    @VisibleForTesting
    public f(@Nullable com.google.android.libraries.navigation.internal.aau.f fVar, @Nullable com.google.android.libraries.navigation.internal.aau.f fVar2, @Nullable com.google.android.libraries.navigation.internal.aau.f fVar3) {
        synchronized (this) {
            this.f8293f = fVar;
            this.f8294g = fVar2;
            this.f8295h = fVar3;
        }
    }

    @NonNull
    private static String e(@NonNull String str) {
        s.k(str, "panoId");
        return String.format("%s_%s", "config", str);
    }

    @NonNull
    private static String f(@NonNull com.google.android.libraries.navigation.internal.aar.d dVar) {
        s.k(dVar, "StreetViewPanoramaTileKey");
        return String.format("%s_%s_%s_%s_%s", "tile", dVar.f8216a, Integer.valueOf(dVar.f8219d), Integer.valueOf(dVar.f8217b), Integer.valueOf(dVar.f8218c));
    }

    @Nullable
    public final synchronized bd a(@NonNull String str) {
        bd bdVar = null;
        if (this.f8293f == null) {
            return null;
        }
        String strE = e(str);
        byte[] bArrE = this.f8293f.e(strE);
        if (bArrE != null) {
            try {
                bd bdVar2 = bd.f17794a;
                int length = bArrE.length;
                ar arVar = ar.f15069a;
                di diVar = di.f15213a;
                bi biVarV = bi.v(bdVar2, bArrE, 0, length, ar.f15069a);
                bi.I(biVarV);
                bdVar = (bd) biVarV;
            } catch (cc unused) {
                p.f(f8292e, 6);
                this.f8293f.d(strE);
                return null;
            }
        }
        return bdVar;
    }

    public final synchronized void b(@NonNull com.google.android.libraries.navigation.internal.aar.d dVar, @NonNull byte[] bArr) {
        try {
            s.k(dVar, "key");
            s.k(bArr, "tileBytes");
            com.google.android.libraries.navigation.internal.aau.f fVar = dVar.a() ? this.f8294g : this.f8295h;
            if (fVar == null) {
                return;
            }
            fVar.c(f(dVar), bArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(@NonNull String str, @NonNull bd bdVar) {
        s.k(str, "panoId");
        com.google.android.libraries.navigation.internal.aau.f fVar = this.f8293f;
        if (fVar == null) {
            return;
        }
        fVar.c(e(str), bdVar.m());
    }

    @Nullable
    public final synchronized byte[] d(@NonNull com.google.android.libraries.navigation.internal.aar.d dVar) {
        try {
            s.k(dVar, "key");
            com.google.android.libraries.navigation.internal.aau.f fVar = dVar.a() ? this.f8294g : this.f8295h;
            if (fVar == null) {
                return null;
            }
            return fVar.e(f(dVar));
        } catch (Throwable th) {
            throw th;
        }
    }
}
