package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final Paint f7361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    static final Bitmap.Config f7362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static c f7363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private Bitmap f7364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Bitmap f7365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Bitmap f7366f;

    static {
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        f7361a = paint;
        f7362b = Bitmap.Config.ARGB_8888;
    }

    @VisibleForTesting
    public c() {
        synchronized (this) {
            this.f7364d = null;
            this.f7365e = null;
            this.f7366f = null;
        }
    }

    @NonNull
    public static synchronized c h() {
        try {
            if (f7363c == null) {
                f7363c = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7363c;
    }

    @NonNull
    @VisibleForTesting
    final synchronized Bitmap a() {
        int[] iArr;
        iArr = new int[512];
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr, 0, 257, ViewCompat.MEASURED_STATE_MASK);
        return Bitmap.createBitmap(iArr, 1, 512, f7362b);
    }

    @NonNull
    @VisibleForTesting
    final synchronized Bitmap b(@NonNull Canvas canvas) {
        Bitmap.Config config;
        Bitmap bitmapCreateBitmap;
        config = f7362b;
        bitmapCreateBitmap = Bitmap.createBitmap(512, 512, config);
        canvas.setBitmap(bitmapCreateBitmap);
        Paint paint = f7361a;
        canvas.drawRect(0.0f, 257.0f, 512.0f, 0.01f, paint);
        canvas.drawCircle(256.0f, 256.0f, 256.0f, paint);
        return bitmapCreateBitmap.copy(config, false);
    }

    @NonNull
    @VisibleForTesting
    final synchronized Bitmap c() {
        return Bitmap.createBitmap(new int[]{ViewCompat.MEASURED_STATE_MASK}, 1, 1, f7362b);
    }

    @NonNull
    public final synchronized Bitmap d() {
        try {
            if (this.f7365e == null) {
                Bitmap bitmapA = a();
                this.f7365e = bitmapA;
                bitmapA.isMutable();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7365e;
    }

    @NonNull
    public final Bitmap e(int i7) {
        if (i7 == 0) {
            return d();
        }
        if (i7 == 1) {
            return g();
        }
        if (i7 != 2) {
            return i7 != 3 ? d() : d();
        }
        return f();
    }

    @NonNull
    public final synchronized Bitmap f() {
        try {
            if (this.f7366f == null) {
                Bitmap bitmapB = b(new Canvas());
                this.f7366f = bitmapB;
                bitmapB.isMutable();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7366f;
    }

    @NonNull
    public final synchronized Bitmap g() {
        try {
            if (this.f7364d == null) {
                Bitmap bitmapC = c();
                this.f7364d = bitmapC;
                bitmapC.isMutable();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7364d;
    }
}
