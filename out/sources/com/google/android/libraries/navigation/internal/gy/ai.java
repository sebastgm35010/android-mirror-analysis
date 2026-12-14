package com.google.android.libraries.navigation.internal.gy;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.gt.b f25447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f25448b = new HashMap();

    public final com.google.android.libraries.navigation.internal.gt.b a(String str) {
        return (com.google.android.libraries.navigation.internal.gt.b) this.f25448b.get(str);
    }

    public final void b(com.google.android.libraries.navigation.internal.gt.b bVar) {
        this.f25448b.put(bVar.b(), bVar);
    }
}
