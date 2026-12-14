package com.google.android.libraries.navigation.internal.aaf;

/* JADX INFO: loaded from: classes4.dex */
public final class ch extends com.google.android.libraries.navigation.internal.lq.co {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cl f6401a;

    public ch(cl clVar) {
        this.f6401a = clVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cp
    public final void as(boolean z6) {
        cl clVar = this.f6401a;
        try {
            clVar.f6417g.a();
            clVar.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_ALL_GESTURES : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_ALL_GESTURES);
            clVar.aC(z6);
            clVar.aE(z6);
            clVar.aD(z6);
            clVar.aB(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cp
    public final void at(boolean z6) {
        cl clVar = this.f6401a;
        try {
            clVar.f6417g.a();
            clVar.f6418h.c(z6 ? com.google.android.libraries.navigation.internal.aav.b.MAP_ENABLE_MY_LOCATION_BUTTON : com.google.android.libraries.navigation.internal.aav.b.MAP_DISABLE_MY_LOCATION_BUTTON);
            clVar.aA(z6);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cp
    public final boolean au() {
        try {
            return this.f6401a.f6412b.N();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }
}
