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
final class ah extends com.google.android.libraries.navigation.internal.lg.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3320d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.lg.a f3321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewGroup f3322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f3323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final GoogleMapOptions f3324h;

    @VisibleForTesting
    public ah(ViewGroup viewGroup, Context context, GoogleMapOptions googleMapOptions) {
        this.f3322f = viewGroup;
        this.f3323g = context;
        this.f3324h = googleMapOptions;
    }

    @Override // com.google.android.libraries.navigation.internal.lg.i
    protected final void m(com.google.android.libraries.navigation.internal.lg.a aVar) {
        this.f3321e = aVar;
        if (aVar == null || this.f28296a != null) {
            return;
        }
        try {
            MapsInitializer.initialize(this.f3323g);
            this.f3321e.a(new ag(this.f3322f, cr.a(this.f3323g).c(new com.google.android.libraries.navigation.internal.lg.n(this.f3323g), this.f3324h)));
            Iterator it = this.f3320d.iterator();
            while (it.hasNext()) {
                ((ag) this.f28296a).l((OnMapReadyCallback) it.next());
            }
            this.f3320d.clear();
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        } catch (com.google.android.libraries.navigation.internal.ku.af unused) {
        }
    }
}
