package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ze.as;

/* JADX INFO: loaded from: classes4.dex */
final class m implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f35525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f35526b;

    public m(q qVar, p pVar) {
        this.f35525a = pVar;
        this.f35526b = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1656)).p("NAVLOG: Unable to get navlog logging eligibility.");
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Boolean bool = (Boolean) obj;
        ap.NAVIGATION_INTERNAL.f();
        int i7 = this.f35525a.f35531a;
        q qVar = this.f35526b;
        if (i7 != qVar.f35538b || qVar.f35537a == null) {
            qVar.hashCode();
        } else {
            if (!bool.booleanValue() || this.f35526b.f35537a.h()) {
                return;
            }
            this.f35526b.f35537a.e();
        }
    }
}
