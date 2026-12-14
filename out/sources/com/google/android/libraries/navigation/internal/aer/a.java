package com.google.android.libraries.navigation.internal.aer;

import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f18303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IdentityHashMap f18304b;

    public a(c cVar) {
        this.f18303a = cVar;
    }

    public final c a() {
        if (this.f18304b != null) {
            c cVar = this.f18303a;
            c cVar2 = c.f18396a;
            for (Map.Entry entry : cVar.f18398b.entrySet()) {
                if (!this.f18304b.containsKey(entry.getKey())) {
                    this.f18304b.put((b) entry.getKey(), entry.getValue());
                }
            }
            this.f18303a = new c(this.f18304b);
            this.f18304b = null;
        }
        return this.f18303a;
    }

    public final void b(b bVar, Object obj) {
        if (this.f18304b == null) {
            this.f18304b = new IdentityHashMap(1);
        }
        this.f18304b.put(bVar, obj);
    }
}
