package com.google.android.libraries.navigation.internal.pt;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f32846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f32847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32848c = false;

    public av(h hVar, g gVar) {
        this.f32846a = hVar;
        this.f32847b = gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final com.google.android.libraries.navigation.internal.ny.f a() {
        return ((b) this.f32847b).f32855a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final r b() {
        return ((b) this.f32847b).f32856b;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final void c() {
        boolean z6;
        synchronized (this) {
            d();
            z6 = !this.f32848c;
            this.f32848c = true;
        }
        if (z6) {
            ((b) this.f32847b).f32855a.l();
        }
    }

    public final synchronized void d() {
        if (this.f32848c) {
            return;
        }
        this.f32846a.a(((b) this.f32847b).f32855a);
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final synchronized void e(r rVar) {
        d();
        a aVar = new a(this.f32847b);
        aVar.f32783a = rVar;
        this.f32847b = aVar.f();
        f();
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final synchronized void f() {
        if (this.f32848c) {
            return;
        }
        this.f32846a.b(this.f32847b);
    }
}
