package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationTransactionRecorder;
import com.google.android.libraries.navigation.Waypoint;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class be implements bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Waypoint f38301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f38302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavigationTransactionRecorder f38303c;

    public be(NavigationTransactionRecorder navigationTransactionRecorder, Waypoint waypoint, List list) {
        this.f38303c = navigationTransactionRecorder;
        this.f38301a = waypoint;
        this.f38302b = list;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.bd
    public final void a() throws NavigationTransactionRecorder.TransactionException {
        this.f38303c.dropoff(this.f38301a, this.f38302b);
    }
}
