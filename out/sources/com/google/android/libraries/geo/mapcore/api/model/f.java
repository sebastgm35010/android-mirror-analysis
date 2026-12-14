package com.google.android.libraries.geo.mapcore.api.model;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ap f3751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3752b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ap f3753c = f3751a;

    static {
        z zVar = new z(Integer.MIN_VALUE, Integer.MIN_VALUE);
        f3751a = new ap(zVar, zVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.e
    public final ap a() {
        return this.f3753c;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.e
    public final boolean b(aq aqVar) {
        if (this.f3753c.b(aqVar)) {
            for (int i7 = 0; i7 < this.f3752b.size(); i7++) {
                if (((e) this.f3752b.get(i7)).b(aqVar)) {
                    return true;
                }
            }
        }
        return false;
    }
}
