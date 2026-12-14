package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.geo.mapcore.renderer.bp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4061a = bp.a().f4644b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4062b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f4063c = new HashMap();

    public final short a(com.google.android.libraries.navigation.internal.pp.a aVar) {
        if (this.f4063c.containsKey(aVar)) {
            return ((Short) this.f4063c.get(aVar)).shortValue();
        }
        return (short) 0;
    }

    public final boolean b(com.google.android.libraries.navigation.internal.pp.a aVar) {
        return this.f4063c.containsKey(aVar);
    }

    final synchronized void c(com.google.android.libraries.navigation.internal.pp.a aVar) {
        if (this.f4063c.containsKey(aVar)) {
        } else {
            if (this.f4063c.size() >= f4061a) {
                return;
            }
            this.f4062b.add(aVar);
            this.f4063c.put(aVar, Short.valueOf((short) this.f4063c.size()));
        }
    }
}
