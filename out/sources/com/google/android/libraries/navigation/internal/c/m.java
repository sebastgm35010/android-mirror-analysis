package com.google.android.libraries.navigation.internal.c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.b.ag;
import com.google.android.libraries.navigation.internal.b.t;
import com.google.android.libraries.navigation.internal.b.x;
import com.google.android.libraries.navigation.internal.b.y;
import com.google.android.libraries.navigation.internal.b.z;

/* JADX INFO: loaded from: classes4.dex */
public class m extends t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f21477n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f21478o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    @GuardedBy("mLock")
    private y f21479p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Bitmap.Config f21480q;

    @Deprecated
    public m(String str, y yVar, Bitmap.Config config, x xVar) {
        super(0, str, xVar);
        this.f21478o = new Object();
        this.f20431m = new com.google.android.libraries.navigation.internal.b.g(1000, 2, 2.0f);
        this.f21479p = yVar;
        this.f21480q = config;
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    protected final z b(com.google.android.libraries.navigation.internal.b.o oVar) {
        z zVar;
        synchronized (f21477n) {
            try {
                try {
                    byte[] bArr = oVar.f20412b;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = this.f21480q;
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    zVar = bitmapDecodeByteArray == null ? new z(new com.google.android.libraries.navigation.internal.b.q(oVar)) : new z(bitmapDecodeByteArray, i.b(oVar));
                } catch (OutOfMemoryError e7) {
                    ag.b("Caught OOM for %d byte image, url=%s", Integer.valueOf(oVar.f20412b.length), this.f20421c);
                    return new z(new com.google.android.libraries.navigation.internal.b.q(e7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zVar;
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    public final void g() {
        super.g();
        synchronized (this.f21478o) {
            this.f21479p = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    protected final /* bridge */ /* synthetic */ void h(Object obj) {
        y yVar;
        Bitmap bitmap = (Bitmap) obj;
        synchronized (this.f21478o) {
            yVar = this.f21479p;
        }
        if (yVar != null) {
            yVar.b(bitmap);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    public final int p() {
        return 1;
    }
}
