package com.google.android.libraries.navigation.internal.oq;

import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;

/* JADX INFO: loaded from: classes4.dex */
public final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Deque f30149a = new ConcurrentLinkedDeque();

    public final String toString() {
        return "MapTapListenerCollection{listeners=" + this.f30149a.toString() + "}";
    }
}
