package com.google.android.libraries.navigation.internal.pa;

import com.google.android.libraries.navigation.internal.ps.bx;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.geo.mapcore.renderer.x f30952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f30953b;

    public a(b bVar, com.google.android.libraries.geo.mapcore.renderer.x xVar) {
        this.f30952a = xVar;
        this.f30953b = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pa.f
    public final void a(bx bxVar, int i7, Collection collection) {
        boolean zContains;
        if (this.f30952a == this.f30953b.f30962g && i7 == 0 && collection != null) {
            synchronized (this.f30953b) {
                try {
                    zContains = this.f30953b.f30959d.contains(bxVar);
                    if (zContains) {
                        this.f30953b.f30958c.put(bxVar, collection);
                        this.f30953b.f30961f = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zContains) {
                this.f30953b.b(this.f30952a);
            }
        }
    }
}
