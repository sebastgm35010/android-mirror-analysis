package com.google.android.libraries.navigation.internal.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
final class ah implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f20374a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aa f20375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final e f20376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final BlockingQueue f20377d;

    public ah(@NonNull e eVar, @NonNull BlockingQueue blockingQueue, aa aaVar) {
        this.f20375b = aaVar;
        this.f20376c = eVar;
        this.f20377d = blockingQueue;
    }

    @Override // com.google.android.libraries.navigation.internal.b.s
    public final synchronized void a(t tVar) {
        try {
            Map map = this.f20374a;
            String strD = tVar.d();
            List list = (List) map.remove(strD);
            if (list == null || list.isEmpty()) {
                return;
            }
            if (ag.f20372b) {
                ag.a("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), strD);
            }
            t tVar2 = (t) list.remove(0);
            this.f20374a.put(strD, list);
            tVar2.m(this);
            try {
                this.f20377d.put(tVar2);
            } catch (InterruptedException e7) {
                ag.b("Couldn't add request to queue. %s", e7.toString());
                Thread.currentThread().interrupt();
                this.f20376c.a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean b(t tVar) {
        try {
            Map map = this.f20374a;
            String strD = tVar.d();
            if (!map.containsKey(strD)) {
                this.f20374a.put(strD, null);
                tVar.m(this);
                if (ag.f20372b) {
                    ag.b("new request, sending to network %s", strD);
                }
                return false;
            }
            List arrayList = (List) this.f20374a.get(strD);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            tVar.f("waiting-for-response");
            arrayList.add(tVar);
            this.f20374a.put(strD, arrayList);
            if (ag.f20372b) {
                ag.b("Request for cacheKey=%s is in flight, putting on hold.", strD);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
