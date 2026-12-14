package com.google.android.libraries.navigation.internal.eg;

import com.google.android.libraries.navigation.internal.abd.ex;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.mu.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.bq.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ah f23881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f23882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.un.b f23883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bq.b f23884d;

    public c(h reportIncidentUtil, com.google.android.libraries.navigation.internal.un.b iconUrl) {
        Intrinsics.j(reportIncidentUtil, "reportIncidentUtil");
        Intrinsics.j(iconUrl, "iconUrl");
        this.f23882b = reportIncidentUtil;
        this.f23883c = iconUrl;
        ah ahVarC = ai.c();
        Intrinsics.i(ahVarC, "emptyDrawable(...)");
        this.f23881a = ahVarC;
    }

    @Override // com.google.android.libraries.navigation.internal.bq.b
    public final void a(ah icon) {
        Intrinsics.j(icon, "icon");
        this.f23881a = icon;
        com.google.android.libraries.navigation.internal.bq.b bVar = this.f23884d;
        if (bVar != null) {
            bVar.a(icon);
        }
    }

    public final void b(ex severity) {
        Intrinsics.j(severity, "severity");
        final h hVar = this.f23882b;
        final x xVarA = hVar.a(severity);
        final x xVarB = hVar.b(severity);
        com.google.android.libraries.navigation.internal.bq.d dVar = hVar.f23891a;
        com.google.android.libraries.navigation.internal.bq.b bVar = new com.google.android.libraries.navigation.internal.bq.b() { // from class: com.google.android.libraries.navigation.internal.eg.g
            @Override // com.google.android.libraries.navigation.internal.bq.b
            public final void a(ah ahVar) {
                this.a(hVar.c(ahVar, xVarA, xVarB));
            }
        };
        com.google.android.libraries.navigation.internal.un.a aVar = (com.google.android.libraries.navigation.internal.un.a) this.f23883c;
        this.f23881a = hVar.c(com.google.android.libraries.navigation.internal.cf.d.a(aVar.f37646a, aVar.f37647b, dVar, bVar), xVarA, xVarB);
    }

    public final void c(com.google.android.libraries.navigation.internal.bq.b iconListener) {
        Intrinsics.j(iconListener, "iconListener");
        this.f23884d = iconListener;
    }
}
