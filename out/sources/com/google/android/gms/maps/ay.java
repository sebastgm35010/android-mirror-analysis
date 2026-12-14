package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.lq.cr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class ay extends com.google.android.libraries.navigation.internal.lg.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3423d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.lg.a f3424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewGroup f3425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f3426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final StreetViewPanoramaOptions f3427h;

    @VisibleForTesting
    public ay(ViewGroup viewGroup, Context context, StreetViewPanoramaOptions streetViewPanoramaOptions) {
        this.f3425f = viewGroup;
        this.f3426g = context;
        this.f3427h = streetViewPanoramaOptions;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.i
    protected final void m(com.google.android.libraries.navigation.internal.lg.a aVar) {
        this.f3424e = aVar;
        if (aVar == null || this.f28296a != null) {
            return;
        }
        try {
            MapsInitializer.initialize(this.f3426g);
            this.f3424e.a(new ax(this.f3425f, cr.a(this.f3426g).e(new com.google.android.libraries.navigation.internal.lg.n(this.f3426g), this.f3427h)));
            Iterator it = this.f3423d.iterator();
            while (it.hasNext()) {
                ((ax) this.f28296a).l((OnStreetViewPanoramaReadyCallback) it.next());
            }
            this.f3423d.clear();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        } catch (com.google.android.libraries.navigation.internal.ku.af unused) {
        }
    }
}
