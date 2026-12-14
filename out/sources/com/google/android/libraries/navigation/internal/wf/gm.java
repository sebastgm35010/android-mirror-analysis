package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.TimeAndDistance;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class gm implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gn f38602a;

    public gm(gn gnVar) {
        this.f38602a = gnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        List list = (List) obj;
        this.f38602a.f38605b.g(list.isEmpty() ? 0 : Math.max(0, ((TimeAndDistance) com.google.android.libraries.navigation.internal.yc.go.d(list)).getMeters()));
    }
}
