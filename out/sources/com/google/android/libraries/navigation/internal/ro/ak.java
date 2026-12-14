package com.google.android.libraries.navigation.internal.ro;

import androidx.mediarouter.media.MediaRouter;

/* JADX INFO: loaded from: classes4.dex */
final class ak extends MediaRouter.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ al f34271a;

    public ak(al alVar) {
        this.f34271a = alVar;
    }

    @Override // androidx.mediarouter.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, int i7) {
        al alVar = this.f34271a;
        int i8 = alVar.f34276e;
        int i9 = i8 - 1;
        if (i8 == 0) {
            throw null;
        }
        if (i9 == 1) {
            alVar.f34276e = 3;
            be beVar = alVar.f34277f;
            if (beVar != null) {
                beVar.a();
                return;
            }
            return;
        }
        if (i9 == 2) {
            alVar.f34274c = routeInfo;
            return;
        }
        if (i9 != 3) {
            return;
        }
        alVar.f34276e = 1;
        be beVar2 = alVar.f34277f;
        if (beVar2 != null) {
            beVar2.b();
        }
        alVar.f34274c = null;
    }
}
