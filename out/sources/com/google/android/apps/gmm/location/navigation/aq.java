package com.google.android.apps.gmm.location.navigation;

import androidx.work.WorkRequest;
import com.google.android.libraries.navigation.internal.afc.de;
import com.google.android.libraries.navigation.internal.afc.du;

/* JADX INFO: loaded from: classes3.dex */
public final class aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f2540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final de f2541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final de f2542c;

    public aq(com.google.android.libraries.navigation.internal.mb.b bVar) {
        du duVar = new du(4);
        this.f2541b = duVar;
        this.f2542c = new du(new String[]{"Car-GPS", "geoa", "Any GPS", "bluewave"}, new long[]{5000, 4000, WorkRequest.MIN_BACKOFF_MILLIS, 1500});
        this.f2540a = bVar;
        duVar.f19828a = Long.MIN_VALUE;
    }

    public final void a(String str) {
        this.f2541b.b(str, this.f2540a.c());
    }

    public final boolean b(String str) {
        de deVar = this.f2541b;
        long jQ = this.f2542c.q(str);
        long jQ2 = deVar.q(str);
        return jQ2 == Long.MIN_VALUE || this.f2540a.c() - jQ2 > jQ;
    }
}
