package com.google.android.libraries.navigation.internal.jc;

import com.google.android.libraries.navigation.internal.qi.k;

/* JADX INFO: loaded from: classes4.dex */
final class c implements com.google.android.libraries.navigation.internal.qi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f26789a;

    public c(h hVar) {
        this.f26789a = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final void a(final k kVar) {
        if (this.f26789a.f26812s.a()) {
            h hVar = this.f26789a;
            hVar.f26796c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jc.b
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.f26787a;
                    cVar.f26789a.f26802i = com.google.android.libraries.navigation.internal.jd.a.a(kVar);
                    h hVar2 = cVar.f26789a;
                    hVar2.f26799f.a(hVar2);
                }
            });
        }
    }
}
