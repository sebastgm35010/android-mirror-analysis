package com.google.android.libraries.navigation.internal.sq;

import android.app.PendingIntent;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.st.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f36035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.vu.c f36036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f36037c = null;

    public c(e eVar, com.google.android.libraries.navigation.internal.vu.c cVar) {
        this.f36035a = eVar;
        this.f36036b = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    @UiThread
    public final void a() {
        this.f36036b.f();
        b bVar = this.f36037c;
        if (bVar != null) {
            bVar.f36030c.b();
            this.f36037c = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    public final void b() {
        this.f36037c = null;
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    @UiThread
    public final void c(boolean z6, long j7, boolean z7, PendingIntent pendingIntent) {
        b bVar = this.f36037c;
        if (bVar != null) {
            bVar.a(pendingIntent);
        }
    }
}
