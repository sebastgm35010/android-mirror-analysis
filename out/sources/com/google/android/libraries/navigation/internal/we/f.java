package com.google.android.libraries.navigation.internal.we;

import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.kq.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ez f38216a;

    public f(ez ezVar) {
        this.f38216a = ezVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kq.l
    public final com.google.android.libraries.navigation.internal.kv.t a(com.google.android.libraries.navigation.internal.kq.j jVar) {
        if (!this.f38216a.containsKey(jVar.f27775h)) {
            return com.google.android.libraries.navigation.internal.kv.u.a(com.google.android.libraries.navigation.internal.kv.ac.f27908b);
        }
        ((Transport) this.f38216a.get(jVar.f27775h)).schedule(Event.ofData(jVar.f27781m.k()), new TransportScheduleCallback() { // from class: com.google.android.libraries.navigation.internal.we.e
            @Override // com.google.android.datatransport.TransportScheduleCallback
            public final void onSchedule(Exception exc) {
            }
        });
        return com.google.android.libraries.navigation.internal.kv.u.a(com.google.android.libraries.navigation.internal.kv.ac.f27907a);
    }

    public final void b(com.google.android.libraries.navigation.internal.adr.h hVar) {
        ((Transport) this.f38216a.get("NAVIGATION_API")).send(Event.ofData(hVar));
    }
}
