package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.ArrivalEvent;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.Waypoint;

/* JADX INFO: loaded from: classes4.dex */
public final class ez {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Navigator.ArrivalListener f38481a;

    public ez(Navigator.ArrivalListener arrivalListener) {
        this.f38481a = arrivalListener;
    }

    public final void a(com.google.android.libraries.navigation.internal.bs.cg cgVar, boolean z6) {
        try {
            this.f38481a.onArrival(new ArrivalEvent(new Waypoint(cgVar), z6));
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
