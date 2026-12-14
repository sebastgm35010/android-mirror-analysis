package com.google.android.gms.maps;

import android.app.Activity;
import android.app.Fragment;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.lq.cr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class ae extends com.google.android.libraries.navigation.internal.lg.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3312d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.lg.a f3313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Fragment f3314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Activity f3315g;

    @VisibleForTesting
    public ae(Fragment fragment) {
        this.f3314f = fragment;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.i
    protected final void m(com.google.android.libraries.navigation.internal.lg.a aVar) {
        this.f3313e = aVar;
        n();
    }

    public final void n() {
        Activity activity = this.f3315g;
        if (activity == null || this.f3313e == null || this.f28296a != null) {
            return;
        }
        try {
            MapsInitializer.initialize(activity);
            this.f3313e.a(new ad(this.f3314f, cr.a(this.f3315g).b(new com.google.android.libraries.navigation.internal.lg.n(this.f3315g))));
            Iterator it = this.f3312d.iterator();
            while (it.hasNext()) {
                ((ad) this.f28296a).l((OnMapReadyCallback) it.next());
            }
            this.f3312d.clear();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        } catch (com.google.android.libraries.navigation.internal.ku.af unused) {
        }
    }

    public final void o(Activity activity) {
        this.f3315g = activity;
        n();
    }
}
