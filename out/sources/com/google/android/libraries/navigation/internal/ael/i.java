package com.google.android.libraries.navigation.internal.ael;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f18184b = g.b(Collections.emptyMap());

    public i(Map map) {
        super(map);
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Map a() {
        LinkedHashMap linkedHashMapB = c.b(this.f18177a.size());
        for (Map.Entry entry : this.f18177a.entrySet()) {
            linkedHashMapB.put(entry.getKey(), ((k) entry.getValue()).a());
        }
        return Collections.unmodifiableMap(linkedHashMapB);
    }
}
