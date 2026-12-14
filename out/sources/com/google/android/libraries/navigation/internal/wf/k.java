package com.google.android.libraries.navigation.internal.wf;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GoogleMap f38623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f38624b = new HashSet();

    public final synchronized void a(final OnMapReadyCallback onMapReadyCallback) {
        if (this.f38623a != null) {
            com.google.android.libraries.navigation.internal.uv.c.f37796a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.i
                @Override // java.lang.Runnable
                public final void run() {
                    onMapReadyCallback.onMapReady(this.f38619a.f38623a);
                }
            });
        } else {
            this.f38624b.add(onMapReadyCallback);
        }
    }

    public final synchronized void b(final GoogleMap googleMap) {
        try {
            this.f38623a = googleMap;
            for (final OnMapReadyCallback onMapReadyCallback : this.f38624b) {
                com.google.android.libraries.navigation.internal.uv.c.f37796a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        onMapReadyCallback.onMapReady(googleMap);
                    }
                });
            }
            this.f38624b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
