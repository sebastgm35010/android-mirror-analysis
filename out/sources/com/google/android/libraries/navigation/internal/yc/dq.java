package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class dq extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f39816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ dz f39818c;

    public dq(dz dzVar, int i7) {
        this.f39818c = dzVar;
        this.f39816a = dzVar.f39833a[i7];
        this.f39817b = i7;
    }

    final void a() {
        int i7 = this.f39817b;
        if (i7 != -1) {
            dz dzVar = this.f39818c;
            if (i7 <= dzVar.f39835c && com.google.android.libraries.navigation.internal.ya.am.a(dzVar.f39833a[i7], this.f39816a)) {
                return;
            }
        }
        this.f39817b = this.f39818c.b(this.f39816a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getKey() {
        return this.f39816a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getValue() {
        a();
        int i7 = this.f39817b;
        if (i7 == -1) {
            return null;
        }
        return this.f39818c.f39834b[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        int i7 = this.f39817b;
        if (i7 == -1) {
            this.f39818c.put(this.f39816a, obj);
            return null;
        }
        Object obj2 = this.f39818c.f39834b[i7];
        if (com.google.android.libraries.navigation.internal.ya.am.a(obj2, obj)) {
            return obj;
        }
        this.f39818c.n(this.f39817b, obj);
        return obj2;
    }
}
