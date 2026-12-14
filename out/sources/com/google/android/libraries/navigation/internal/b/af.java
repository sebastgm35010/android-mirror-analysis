package com.google.android.libraries.navigation.internal.b;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f20368a = ag.f20372b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f20369b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20370c = false;

    public final synchronized void a(String str, long j7) {
        if (this.f20370c) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.f20369b.add(new ae(str, j7, SystemClock.elapsedRealtime()));
    }

    public final synchronized void b(String str) {
        long j7;
        this.f20370c = true;
        if (this.f20369b.size() == 0) {
            j7 = 0;
        } else {
            long j8 = ((ae) this.f20369b.get(0)).f20367c;
            List list = this.f20369b;
            j7 = ((ae) list.get(list.size() - 1)).f20367c - j8;
        }
        if (j7 > 0) {
            long j9 = ((ae) this.f20369b.get(0)).f20367c;
            ag.b("(%-4d ms) %s", Long.valueOf(j7), str);
            for (ae aeVar : this.f20369b) {
                long j10 = aeVar.f20367c;
                ag.b("(+%-4d) [%2d] %s", Long.valueOf(j10 - j9), Long.valueOf(aeVar.f20366b), aeVar.f20365a);
                j9 = j10;
            }
        }
    }

    protected final void finalize() throws Throwable {
        if (this.f20370c) {
            return;
        }
        b("Request on the loose");
        ag.b("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
