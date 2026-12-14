package com.google.android.libraries.navigation.internal.wp;

import android.database.ContentObserver;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class c extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f38822a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(null);
        this.f38822a = dVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z6) {
        d dVar = this.f38822a;
        synchronized (dVar.f38827e) {
            dVar.f38828f = null;
            ag.e();
        }
        synchronized (dVar) {
            try {
                Iterator it = dVar.f38829g.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
