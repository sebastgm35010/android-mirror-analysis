package com.google.android.libraries.navigation.internal.aat;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aae.q;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.google.android.libraries.navigation.internal.aar.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8322a = "m";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aau.h f8323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    public final Map f8324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    public final Queue f8325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aar.l f8326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final q f8328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final f f8329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final Bitmap.Config f8330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final l f8331j;

    public m(@NonNull q qVar, @NonNull f fVar, @NonNull com.google.android.libraries.navigation.internal.aau.h hVar, @NonNull Bitmap.Config config) {
        l lVar = l.f8319b;
        s.k(qVar, "drd");
        this.f8328g = qVar;
        s.k(fVar, "diskCache");
        this.f8329h = fVar;
        s.k(hVar, "frameRequestor");
        this.f8323b = hVar;
        s.k(config, "bitmapConfig");
        this.f8330i = config;
        s.k(lVar, "streetViewProtoDefaults");
        this.f8331j = lVar;
        synchronized (this) {
            this.f8324c = new HashMap();
            this.f8325d = new LinkedList();
            this.f8326e = null;
            this.f8327f = false;
        }
    }

    @VisibleForTesting
    static final Bitmap d(byte[] bArr, @NonNull Bitmap.Config config, @NonNull com.google.android.libraries.navigation.internal.aar.d dVar) {
        if (bArr == null) {
            return null;
        }
        try {
            int length = bArr.length;
            s.a(length > 0, "Empty jpeg array.");
            s.k(config, "bitmapConfig");
            s.k(dVar, "keyForDebugging");
            if (bArr[0] == 67) {
                p.f(l.f8318a, 4);
                bArr = com.google.android.libraries.navigation.internal.aaa.c.b(bArr, 0, length);
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = config;
            options.inDither = true;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } catch (Throwable th) {
            if (p.f(f8322a, 6)) {
                th.getMessage();
            }
            return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aar.m
    public final void a(@NonNull com.google.android.libraries.navigation.internal.aar.d dVar) {
        s.k(dVar, "key");
        String str = f8322a;
        p.f(str, 3);
        synchronized (this) {
            try {
                if (this.f8327f) {
                    p.f(str, 5);
                    return;
                }
                Bitmap bitmapD = d(this.f8329h.d(dVar), this.f8330i, dVar);
                if (bitmapD != null) {
                    p.f(str, 4);
                    this.f8325d.add(new com.google.android.libraries.navigation.internal.aad.q(dVar, bitmapD));
                    this.f8323b.b();
                } else {
                    if (this.f8324c.containsKey(dVar)) {
                        p.f(str, 3);
                        return;
                    }
                    n nVar = new n(dVar, this);
                    this.f8324c.put(dVar, nVar);
                    p.f(str, 4);
                    this.f8328g.j(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aar.m
    public final synchronized void b(com.google.android.libraries.navigation.internal.aar.l lVar) {
        this.f8326e = lVar;
    }

    public final void c(@NonNull com.google.android.libraries.navigation.internal.aar.d dVar, boolean z6, boolean z7, @NonNull Map map) {
        s.k(dVar, "requestKey");
        if (p.f(f8322a, 4)) {
            map.keySet();
        }
        n nVar = null;
        Bitmap bitmap = null;
        for (com.google.android.libraries.navigation.internal.aar.d dVar2 : map.keySet()) {
            byte[] bArr = (byte[]) map.get(dVar2);
            Bitmap bitmapD = d(bArr, this.f8330i, dVar2);
            if (bitmapD != null) {
                this.f8329h.b(dVar2, bArr);
                if (r.a(dVar2, dVar)) {
                    bitmap = bitmapD;
                }
            }
        }
        boolean z8 = false;
        if (bitmap == null && !z7 && !z6) {
            z8 = true;
        }
        synchronized (this) {
            try {
                if (this.f8327f) {
                    p.f(f8322a, 5);
                    return;
                }
                if (this.f8324c.containsKey(dVar)) {
                    if (z8) {
                        nVar = (n) this.f8324c.get(dVar);
                    } else {
                        this.f8324c.remove(dVar);
                        this.f8325d.add(new com.google.android.libraries.navigation.internal.aad.q(dVar, bitmap));
                    }
                }
                p.f(f8322a, 3);
                if (nVar != null) {
                    this.f8328g.j(nVar);
                } else {
                    this.f8323b.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
