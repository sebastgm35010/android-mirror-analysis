package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bo f34315a;

    public be(bo boVar) {
        this.f34315a = boVar;
    }

    public final void a() {
        if (this.f34315a.f34343o.get() != 0) {
            bo boVar = this.f34315a;
            int streamVolume = boVar.f34331c.getStreamVolume(3) + boVar.f34343o.get();
            this.f34315a.f34331c.setStreamVolume(3, Math.min(Math.max(streamVolume, 0), this.f34315a.f34331c.getStreamMaxVolume(3)), 1);
            this.f34315a.f34343o.set(0);
        }
        this.f34315a.g(am.READY_TO_PLAY_ALERT);
        an anVar = this.f34315a.f34337i;
        if (anVar != null) {
            anVar.r();
        }
    }

    public final void b() {
        this.f34315a.f();
        an anVar = this.f34315a.f34337i;
        if (anVar != null) {
            anVar.q();
        }
    }
}
