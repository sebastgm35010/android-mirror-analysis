package com.google.android.libraries.geo.mapcore.renderer;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class eq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f5019c;

    public eq(List list) {
        this.f5017a = 0.0f;
        this.f5018b = 0.0f;
        this.f5019c = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eo eoVar = (eo) it.next();
            if (eoVar != null) {
                this.f5017a = Math.max(this.f5017a, eoVar.b());
                this.f5018b = Math.max(this.f5018b, eoVar.a());
            }
        }
    }

    public final int a() {
        return this.f5019c.size();
    }

    public final eo b(int i7) {
        if (i7 < 0 || i7 >= this.f5019c.size()) {
            return null;
        }
        return (eo) this.f5019c.get(i7);
    }

    public final void c() {
        int size = this.f5019c.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f5019c.get(i7) != null) {
                ((eo) this.f5019c.get(i7)).c();
            }
        }
    }
}
