package com.google.android.libraries.navigation.internal.ax;

import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deque f20357a = new ArrayDeque(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f20358b;

    public d(com.google.android.libraries.navigation.internal.mb.b bVar) {
        ar.q(bVar);
        this.f20358b = bVar;
    }

    public final synchronized void a(Object obj) {
        if (this.f20357a.isEmpty() || !am.a(obj, ((c) this.f20357a.getLast()).f20356a)) {
            if (this.f20357a.size() == 12) {
                this.f20357a.removeFirst();
            }
            Deque deque = this.f20357a;
            this.f20358b.g();
            deque.addLast(new c(obj));
        }
    }
}
