package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f6308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final bd f6309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Context f6310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final Resources f6311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aad.y f6312e;

    public be(@NonNull Context context, @NonNull Resources resources) {
        com.google.android.libraries.navigation.internal.aad.y yVar = com.google.android.libraries.navigation.internal.aad.y.f6126b;
        bd bdVar = bd.f6307a;
        synchronized (this) {
            com.google.android.libraries.navigation.internal.aad.s.k(context, "clientRawContext");
            this.f6310c = context;
        }
        Context applicationContext = context.getApplicationContext();
        com.google.android.libraries.navigation.internal.aad.s.k(applicationContext, "getApplicationContext");
        this.f6308a = applicationContext;
        com.google.android.libraries.navigation.internal.aad.s.k(resources, "mapsApiContainerResources");
        this.f6311d = resources;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "systemUtil");
        this.f6312e = yVar;
        this.f6309b = bdVar;
        bp.a(context);
    }

    @VisibleForTesting
    static float r(float f7) {
        return Math.max(0.125f, Math.min(4.0f, f7));
    }

    public final synchronized float a(int i7) {
        float dimension;
        Configuration configuration = new Configuration(this.f6311d.getConfiguration());
        Configuration configuration2 = new Configuration(h().getResources().getConfiguration());
        try {
            Resources resources = this.f6311d;
            resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
            dimension = this.f6311d.getDimension(i7);
            Resources resources2 = this.f6311d;
            resources2.updateConfiguration(configuration, resources2.getDisplayMetrics());
        } catch (Throwable th) {
            Resources resources3 = this.f6311d;
            resources3.updateConfiguration(configuration, resources3.getDisplayMetrics());
            throw th;
        }
        return dimension;
    }

    public final float b() {
        return r(m().density);
    }

    public final float c() {
        return r(m().scaledDensity);
    }

    public final synchronized int d(int i7) {
        return this.f6311d.getColor(i7);
    }

    public final synchronized int e(int i7) {
        int dimensionPixelSize;
        Configuration configuration = new Configuration(this.f6311d.getConfiguration());
        Configuration configuration2 = new Configuration(h().getResources().getConfiguration());
        try {
            Resources resources = this.f6311d;
            resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
            dimensionPixelSize = this.f6311d.getDimensionPixelSize(i7);
            Resources resources2 = this.f6311d;
            resources2.updateConfiguration(configuration, resources2.getDisplayMetrics());
        } catch (Throwable th) {
            Resources resources3 = this.f6311d;
            resources3.updateConfiguration(configuration, resources3.getDisplayMetrics());
            throw th;
        }
        return dimensionPixelSize;
    }

    public final int f() {
        return m().heightPixels;
    }

    public final int g() {
        return m().widthPixels;
    }

    public final synchronized Context h() {
        Context context = this.f6310c;
        if (context != null) {
            return context;
        }
        return this.f6308a;
    }

    public final synchronized Context i() {
        return h();
    }

    @NonNull
    @Deprecated
    public final synchronized Resources j() {
        return this.f6311d;
    }

    public final synchronized Bitmap k(int i7) {
        Bitmap bitmapDecodeResource;
        Configuration configuration = new Configuration(this.f6311d.getConfiguration());
        Configuration configuration2 = new Configuration(h().getResources().getConfiguration());
        try {
            Resources resources = this.f6311d;
            resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
            bitmapDecodeResource = BitmapFactory.decodeResource(this.f6311d, i7);
            Resources resources2 = this.f6311d;
            resources2.updateConfiguration(configuration, resources2.getDisplayMetrics());
        } catch (Throwable th) {
            Resources resources3 = this.f6311d;
            resources3.updateConfiguration(configuration, resources3.getDisplayMetrics());
            throw th;
        }
        return bitmapDecodeResource;
    }

    public final synchronized Drawable l(int i7) {
        Drawable drawable;
        Configuration configuration = new Configuration(this.f6311d.getConfiguration());
        Configuration configuration2 = new Configuration(h().getResources().getConfiguration());
        try {
            Resources resources = this.f6311d;
            resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
            drawable = this.f6311d.getDrawable(i7);
            Resources resources2 = this.f6311d;
            resources2.updateConfiguration(configuration, resources2.getDisplayMetrics());
        } catch (Throwable th) {
            Resources resources3 = this.f6311d;
            resources3.updateConfiguration(configuration, resources3.getDisplayMetrics());
            throw th;
        }
        return drawable;
    }

    @VisibleForTesting
    final DisplayMetrics m() {
        return h().getResources().getDisplayMetrics();
    }

    public final synchronized String n(int i7) {
        return this.f6311d.getString(i7);
    }

    public final synchronized void o() {
        this.f6310c = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if ((r0.getPackageManager().getActivityInfo(r0.getComponentName(), 128).flags & 512) == 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean p() {
        /*
            r3 = this;
            monitor-enter(r3)
            android.content.Context r0 = r3.f6310c     // Catch: java.lang.Throwable -> L31
            boolean r1 = r0 instanceof android.app.Activity     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L39
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L31
            android.view.Window r1 = r0.getWindow()     // Catch: java.lang.Throwable -> L31
            android.view.WindowManager$LayoutParams r1 = r1.getAttributes()     // Catch: java.lang.Throwable -> L31
            int r1 = r1.flags     // Catch: java.lang.Throwable -> L31
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r2
            if (r1 == 0) goto L19
            goto L2e
        L19:
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L31 android.content.pm.PackageManager.NameNotFoundException -> L33
            android.content.ComponentName r0 = r0.getComponentName()     // Catch: java.lang.Throwable -> L31 android.content.pm.PackageManager.NameNotFoundException -> L33
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ActivityInfo r0 = r1.getActivityInfo(r0, r2)     // Catch: java.lang.Throwable -> L31 android.content.pm.PackageManager.NameNotFoundException -> L33
            int r0 = r0.flags     // Catch: java.lang.Throwable -> L31 android.content.pm.PackageManager.NameNotFoundException -> L33
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L2e
            goto L39
        L2e:
            monitor-exit(r3)
            r0 = 1
            return r0
        L31:
            r0 = move-exception
            goto L3c
        L33:
            java.lang.String r0 = com.google.android.libraries.navigation.internal.aad.y.f6125a     // Catch: java.lang.Throwable -> L31
            r1 = 3
            com.google.android.libraries.navigation.internal.aad.p.f(r0, r1)     // Catch: java.lang.Throwable -> L31
        L39:
            monitor-exit(r3)
            r0 = 0
            return r0
        L3c:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.aaf.be.p():boolean");
    }

    public final synchronized CharSequence[] q(int i7) {
        return this.f6311d.getTextArray(i7);
    }
}
