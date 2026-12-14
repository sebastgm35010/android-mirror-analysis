package com.google.android.libraries.navigation.internal.ss;

import android.app.PendingIntent;
import androidx.annotation.UiThread;
import com.google.android.libraries.navigation.internal.st.f;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.vu.c f36142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f36143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f36144c;

    public b(com.google.android.libraries.navigation.internal.vu.c cVar, com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f36142a = cVar;
        this.f36143b = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    @UiThread
    public final void a() {
        this.f36142a.f();
        a aVar = this.f36144c;
        if (aVar != null) {
            aVar.f36138a.b();
            this.f36144c = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    public final void b() {
        this.f36144c = null;
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    @UiThread
    public final void c(boolean z6, long j7, boolean z7, PendingIntent pendingIntent) {
        a aVar = this.f36144c;
        if (aVar != null) {
            aVar.a(pendingIntent);
        }
    }
}
