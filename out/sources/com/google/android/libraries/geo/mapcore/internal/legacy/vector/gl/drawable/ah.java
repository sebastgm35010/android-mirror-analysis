package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4066a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4067b;

    public ah(int i7) {
        this.f4067b = i7;
    }

    public final byte a(af afVar) {
        if (this.f4066a.containsKey(afVar)) {
            return ((Byte) this.f4066a.get(afVar)).byteValue();
        }
        return (byte) 0;
    }

    public final Set b() {
        return this.f4066a.keySet();
    }

    public final int c(af afVar) {
        if (this.f4066a.containsKey(afVar)) {
            return 2;
        }
        Map map = this.f4066a;
        if (map.size() >= this.f4067b) {
            return 3;
        }
        this.f4066a.put(afVar, Byte.valueOf((byte) this.f4066a.size()));
        return 1;
    }
}
