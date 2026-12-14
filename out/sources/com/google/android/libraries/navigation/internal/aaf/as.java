package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.Cap;

/* JADX INFO: loaded from: classes4.dex */
public final class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Cap f6258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Bitmap f6259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final z f6260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final x f6261d;

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    @VisibleForTesting
    public as(@NonNull Cap cap, @NonNull z zVar, @Nullable Bitmap bitmap, @Nullable x xVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(cap, "clientCap");
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "bitmapManager");
        int i7 = cap.f3460a;
        boolean z6 = true;
        int i8 = 3;
        if (i7 != 3) {
            if (i7 == 3 && bitmap == null && xVar == null) {
                i8 = i7;
            } else {
                i8 = i7;
                z6 = false;
            }
        } else if (bitmap == null || xVar == null) {
            i7 = 3;
            if (i7 == 3) {
                i8 = i7;
                z6 = false;
            } else {
                i8 = i7;
                z6 = false;
            }
        }
        com.google.android.libraries.navigation.internal.aad.s.a(z6, String.format("type=%s bitmap=%s descriptor=%s", Integer.valueOf(i8), bitmap, xVar));
        this.f6258a = cap;
        this.f6260c = zVar;
        this.f6259b = bitmap;
        this.f6261d = xVar;
    }

    @NonNull
    public static as b(@NonNull Cap cap, @NonNull z zVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(cap, "clientCap");
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "bitmapManager");
        if (cap.f3460a != 3) {
            return new as(cap, zVar, null, null);
        }
        x xVar = (x) com.google.android.libraries.navigation.internal.lg.n.a(cap.f3461b.f3454a);
        zVar.b(xVar);
        return new as(cap, zVar, zVar.a(xVar), xVar);
    }

    public final int a() {
        return this.f6258a.f3460a;
    }

    @Nullable
    public final Float c() {
        return this.f6258a.f3462c;
    }

    public final void d() {
        x xVar = this.f6261d;
        if (xVar != null) {
            this.f6260c.c(xVar);
        }
    }
}
