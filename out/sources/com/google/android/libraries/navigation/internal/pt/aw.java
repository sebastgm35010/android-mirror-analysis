package com.google.android.libraries.navigation.internal.pt;

/* JADX INFO: loaded from: classes4.dex */
public final class aw extends ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final al f32849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ak f32850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.cz.b f32851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.cz.a f32852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32853e = false;

    public aw(al alVar, ak akVar, com.google.android.libraries.navigation.internal.cz.b bVar, com.google.android.libraries.navigation.internal.cz.a aVar) {
        this.f32849a = alVar;
        this.f32850b = akVar;
        this.f32851c = bVar;
        this.f32852d = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final com.google.android.libraries.navigation.internal.ny.f a() {
        return ((d) this.f32850b).f32868a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final r b() {
        return ((d) this.f32850b).f32869b;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final void c() {
        boolean z6;
        synchronized (this) {
            d();
            z6 = !this.f32853e;
            this.f32853e = true;
        }
        if (z6) {
            ((d) this.f32850b).f32868a.c();
            com.google.android.libraries.navigation.internal.cz.b bVar = this.f32851c;
            if (bVar != null) {
                com.google.android.libraries.navigation.internal.ny.e eVar = ((d) this.f32850b).f32868a;
                bVar.a();
            }
        }
    }

    public final synchronized void d() {
        if (!this.f32853e) {
            this.f32849a.a(((d) this.f32850b).f32868a.a());
            com.google.android.libraries.navigation.internal.cz.b bVar = this.f32851c;
            if (bVar != null) {
                com.google.android.libraries.navigation.internal.ny.e eVar = ((d) this.f32850b).f32868a;
                bVar.a();
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final synchronized void e(r rVar) {
        d();
        c cVar = new c(this.f32850b);
        cVar.f32860a = rVar;
        this.f32850b = cVar.i();
        f();
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ax
    public final synchronized void f() {
        try {
            if (this.f32853e) {
                return;
            }
            com.google.android.libraries.navigation.internal.cz.b bVar = this.f32851c;
            if (bVar != null && this.f32852d != null) {
                com.google.android.libraries.navigation.internal.ny.e eVar = ((d) this.f32850b).f32868a;
                bVar.b();
            }
            this.f32849a.b(this.f32850b);
        } catch (Throwable th) {
            throw th;
        }
    }
}
