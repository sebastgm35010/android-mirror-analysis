package com.google.android.libraries.navigation.internal.aaf;

import android.content.ComponentCallbacks2;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
final class h implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l f6862a;

    public h(l lVar) {
        this.f6862a = lVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().E();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
        if (i7 == 20) {
            l lVar = this.f6862a;
            synchronized (lVar) {
                lVar.f6994b = 0;
            }
            lVar.a();
            if (lVar.f6995c.a() != null) {
                final com.google.android.libraries.navigation.internal.nm.e eVar = (com.google.android.libraries.navigation.internal.nm.e) lVar.f6995c.a();
                if (eVar.f29344h != -1 && eVar.f29343g != null) {
                    eVar.f29340d.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.nm.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            e eVar2 = eVar;
                            SharedPreferences.Editor editorEdit = eVar2.f29343g.edit();
                            editorEdit.putLong("InitializedEventPreviousEventMsPrefKey", eVar2.f29344h);
                            editorEdit.apply();
                        }
                    });
                }
                ((com.google.android.libraries.navigation.internal.nm.e) lVar.f6995c.a()).a();
            }
            com.google.android.libraries.navigation.internal.vg.e eVar2 = lVar.f6996d;
            if (eVar2 != null) {
                eVar2.h();
            }
        }
    }
}
