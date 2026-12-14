package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.location.Location;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aaf.be;
import com.google.android.libraries.navigation.internal.aaf.fh;
import com.google.android.libraries.navigation.internal.aaf.fj;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements fj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final be f7189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7190b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f7191c = new Paint();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Location f7192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f7193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f7194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public fh f7195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Point f7196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l f7198j;

    public o(l lVar, be beVar) {
        this.f7198j = lVar;
        com.google.android.libraries.navigation.internal.aad.s.k(beVar, "contextManager");
        this.f7189a = beVar;
        this.f7195g = null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void a() {
        if (this.f7190b) {
            this.f7198j.invalidate();
        }
        this.f7190b = false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void b() {
        if (!this.f7190b) {
            this.f7198j.invalidate();
        }
        this.f7190b = true;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void c(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void e(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void f(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void g(@Nullable fh fhVar) {
        this.f7195g = fhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void h(Location location) {
        if (location != this.f7192d) {
            this.f7198j.invalidate();
        }
        this.f7192d = location;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final boolean i() {
        return this.f7190b;
    }
}
