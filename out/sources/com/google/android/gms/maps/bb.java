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
final class bb extends com.google.android.libraries.navigation.internal.lg.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3432d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.lg.a f3433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Fragment f3434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Activity f3435g;

    @VisibleForTesting
    public bb(Fragment fragment) {
        this.f3434f = fragment;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.i
    protected final void m(com.google.android.libraries.navigation.internal.lg.a aVar) {
        this.f3433e = aVar;
        n();
    }

    public final void n() {
        Activity activity = this.f3435g;
        if (activity == null || this.f3433e == null || this.f28296a != null) {
            return;
        }
        try {
            MapsInitializer.initialize(activity);
            this.f3433e.a(new ba(this.f3434f, cr.a(this.f3435g).b(new com.google.android.libraries.navigation.internal.lg.n(this.f3435g))));
            Iterator it = this.f3432d.iterator();
            while (it.hasNext()) {
                ((ba) this.f28296a).l((OnMapReadyCallback) it.next());
            }
            this.f3432d.clear();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        } catch (com.google.android.libraries.navigation.internal.ku.af unused) {
        }
    }

    public final void o(Activity activity) {
        this.f3435g = activity;
        n();
    }
}
