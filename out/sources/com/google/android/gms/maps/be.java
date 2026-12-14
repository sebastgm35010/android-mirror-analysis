package com.google.android.gms.maps;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.lq.cr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class be extends com.google.android.libraries.navigation.internal.lg.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3439d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.lg.a f3440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Fragment f3441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Activity f3442g;

    @VisibleForTesting
    public be(Fragment fragment) {
        this.f3441f = fragment;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.i
    protected final void m(com.google.android.libraries.navigation.internal.lg.a aVar) {
        this.f3440e = aVar;
        n();
    }

    public final void n() {
        Activity activity = this.f3442g;
        if (activity == null || this.f3440e == null || this.f28296a != null) {
            return;
        }
        try {
            MapsInitializer.initialize(activity);
            try {
                this.f3440e.a(new bd(this.f3441f, cr.a(this.f3442g).d(new com.google.android.libraries.navigation.internal.lg.n(this.f3442g))));
                Iterator it = this.f3439d.iterator();
                while (it.hasNext()) {
                    ((bd) this.f28296a).l((OnStreetViewPanoramaReadyCallback) it.next());
                }
                this.f3439d.clear();
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } catch (com.google.android.libraries.navigation.internal.ku.af unused) {
        }
    }

    public final void o(Activity activity) {
        this.f3442g = activity;
        n();
    }
}
