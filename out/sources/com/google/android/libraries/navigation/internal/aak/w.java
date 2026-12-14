package com.google.android.libraries.navigation.internal.aak;

import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.eb;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements com.google.android.libraries.geo.mapcore.renderer.bx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final eb f7642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.no.i f7643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.aal.z f7644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.aal.bl f7645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.aaf.bv f7646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lq.bt f7647f;

    public w(@NonNull eb ebVar) {
        this.f7642a = ebVar;
        synchronized (this) {
            this.f7643b = null;
            this.f7644c = null;
            this.f7645d = null;
            this.f7647f = null;
            this.f7646e = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002e A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000d, B:12:0x0018, B:14:0x001c, B:36:0x0051, B:37:0x0056, B:41:0x005c, B:45:0x0062, B:46:0x0067, B:51:0x006c, B:21:0x002e, B:23:0x0032, B:27:0x003f, B:29:0x0043, B:38:0x0057, B:39:0x0059), top: B:56:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x003e  */
    /* JADX WARN: Code duplicated, block: B:32:0x004b  */
    @Override // com.google.android.libraries.geo.mapcore.renderer.bx
    public final synchronized void a() {
        com.google.android.libraries.navigation.internal.no.i iVar;
        boolean z6;
        com.google.android.libraries.navigation.internal.aal.z zVar;
        boolean z7;
        com.google.android.libraries.navigation.internal.lq.bt btVar;
        try {
            com.google.android.libraries.navigation.internal.aaf.bv bvVar = this.f7646e;
            boolean z8 = false;
            if (bvVar == null || !(bvVar.b() || this.f7646e.f6378d.f6692f)) {
                iVar = this.f7643b;
                if (iVar == null && iVar.b().K()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zVar = this.f7644c;
                if (zVar == null && zVar.e()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (!z6 && z7) {
                    z8 = true;
                }
                throw th;
            }
            com.google.android.libraries.navigation.internal.no.i iVar2 = this.f7643b;
            if (iVar2 != null) {
                int iM = iVar2.b().M();
                if (iM == 1 || iM == 6 || iM == 5) {
                    z8 = true;
                }
            } else {
                iVar = this.f7643b;
                if (iVar == null) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                zVar = this.f7644c;
                if (zVar == null) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (!z6) {
                }
            }
            this.f7642a.b(z8);
            synchronized (this) {
                btVar = this.f7647f;
            }
        } catch (Throwable th) {
            throw th;
        }
        if (btVar != null) {
            try {
                btVar.a();
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bx
    public final void b() {
        synchronized (this) {
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bx
    public final void c() {
        this.f7642a.b(false);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bx
    public final void d() {
        final com.google.android.libraries.navigation.internal.aal.bl blVar;
        synchronized (this) {
            blVar = this.f7645d;
        }
        if (blVar != null) {
            blVar.f7811g.b();
            if (!com.google.android.libraries.navigation.internal.aeo.d.g()) {
                blVar.f7808d.s();
            }
            blVar.f7810f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aal.bg
                @Override // java.lang.Runnable
                public final void run() {
                    bl blVar2 = blVar;
                    blVar2.f7811g.a();
                    View viewA = blVar2.f7805a.a();
                    if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
                        blVar2.f7809e.w(viewA.getWidth(), viewA.getHeight());
                        blVar2.f7809e.s();
                    } else {
                        blVar2.f7807c.w(viewA.getWidth(), viewA.getHeight());
                        blVar2.f7807c.s();
                    }
                }
            });
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bx
    public final void e() {
    }

    public final synchronized void f(@NonNull com.google.android.libraries.navigation.internal.no.i iVar, @NonNull com.google.android.libraries.navigation.internal.aal.z zVar, @NonNull com.google.android.libraries.navigation.internal.aal.bl blVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(iVar, "mapContainer");
        this.f7643b = iVar;
        this.f7644c = zVar;
        this.f7645d = blVar;
    }

    public final synchronized void g(@NonNull com.google.android.libraries.navigation.internal.aaf.bv bvVar) {
        this.f7646e = bvVar;
    }

    public final synchronized void h(@Nullable com.google.android.libraries.navigation.internal.lq.bt btVar) {
        this.f7647f = btVar;
    }
}
