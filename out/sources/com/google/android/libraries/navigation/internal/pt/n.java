package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f32899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f32900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f32901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.z f32902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f32903f;

    public n() {
        ArrayList arrayList = new ArrayList();
        this.f32903f = arrayList;
        this.f32898a = Collections.unmodifiableList(arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.f32899b = arrayList2;
        this.f32900c = Collections.unmodifiableList(arrayList2);
        this.f32901d = jy.h(af.class);
    }

    public final void a() {
        this.f32903f.clear();
        this.f32899b.clear();
        this.f32901d.clear();
    }

    public final void b(af afVar, com.google.android.libraries.navigation.internal.pi.a aVar) {
        this.f32903f.add(aVar);
        if (!this.f32901d.containsKey(afVar)) {
            this.f32901d.put(afVar, 1);
        } else {
            this.f32901d.put(afVar, Integer.valueOf(((Integer) this.f32901d.get(afVar)).intValue() + 1));
        }
    }
}
