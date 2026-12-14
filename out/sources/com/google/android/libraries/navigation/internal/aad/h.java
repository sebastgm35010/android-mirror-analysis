package com.google.android.libraries.navigation.internal.aad;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dg f6105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f6106c;

    public h(Context context, String str, dg dgVar) {
        g gVar = new g(context);
        this.f6104a = str;
        this.f6105b = dgVar;
        this.f6106c = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.libraries.navigation.internal.adh.cy] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Nullable
    public final synchronized cy a() {
        ?? G;
        byte[] bArrB = this.f6106c.b(this.f6104a);
        G = 0;
        G = 0;
        if (bArrB != null) {
            try {
                G = this.f6105b.g(bArrB);
            } catch (cc unused) {
                this.f6106c.a(this.f6104a, null);
            }
        }
        return G;
    }

    public final synchronized void b(cy cyVar) {
        try {
            if (cyVar == null) {
                this.f6106c.a(this.f6104a, null);
            } else {
                this.f6106c.a(this.f6104a, cyVar.m());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
