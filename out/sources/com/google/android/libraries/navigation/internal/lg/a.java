package com.google.android.libraries.navigation.internal.lg;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f28280a;

    public a(i iVar) {
        this.f28280a = iVar;
    }

    public final void a(m mVar) {
        i iVar = this.f28280a;
        iVar.f28296a = mVar;
        Iterator it = iVar.f28298c.iterator();
        while (it.hasNext()) {
            ((h) it.next()).b();
        }
        this.f28280a.f28298c.clear();
        this.f28280a.f28297b = null;
    }
}
