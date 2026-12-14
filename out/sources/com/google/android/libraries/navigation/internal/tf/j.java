package com.google.android.libraries.navigation.internal.tf;

import androidx.annotation.UiThread;
import com.google.android.libraries.navigation.NightModeChangedEvent;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.wf.y;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.el.c f36509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f36510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.em.a f36511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f36512d = new i(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y f36513e;

    public j(Executor executor) {
        this.f36510b = executor;
    }

    public final void a(boolean z6) {
        y yVar = this.f36513e;
        if (yVar != null) {
            yVar.f38643a.onNightModeChanged(new NightModeChangedEvent(z6));
        }
    }

    public final void b(com.google.android.libraries.navigation.internal.em.a aVar) {
        this.f36511c = aVar;
        com.google.android.libraries.navigation.internal.el.c cVar = this.f36509a;
        if (cVar == null) {
            return;
        }
        cVar.f23992i = aVar;
        cVar.b();
    }

    @UiThread
    public final void c(y yVar) {
        this.f36513e = yVar;
        com.google.android.libraries.navigation.internal.el.c cVar = this.f36509a;
        if (cVar == null || yVar == null) {
            return;
        }
        a(cVar.c());
    }
}
