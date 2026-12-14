package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationTransactionRecorder;
import com.google.android.libraries.navigation.Waypoint;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bf implements bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Waypoint f38304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f38305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavigationTransactionRecorder f38306c;

    public bf(NavigationTransactionRecorder navigationTransactionRecorder, Waypoint waypoint, List list) {
        this.f38306c = navigationTransactionRecorder;
        this.f38304a = waypoint;
        this.f38305b = list;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.bd
    public final void a() throws NavigationTransactionRecorder.TransactionException {
        this.f38306c.pickup(this.f38304a, this.f38305b);
    }
}
