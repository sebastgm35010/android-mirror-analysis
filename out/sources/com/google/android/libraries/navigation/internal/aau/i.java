package com.google.android.libraries.navigation.internal.aau;

import androidx.annotation.NonNull;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends LinkedHashMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aaq.c f8356b;

    public i(int i7, @NonNull com.google.android.libraries.navigation.internal.aaq.c cVar) {
        super(16, 0.75f, true);
        this.f8355a = 16;
        this.f8356b = cVar;
    }

    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry entry) {
        if (size() <= this.f8355a) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aaq.c cVar = this.f8356b;
        entry.getKey();
        cVar.b(entry.getValue());
        return true;
    }
}
