package com.google.android.libraries.navigation.internal.ow;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class dh {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f30580d = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f30577a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f30578b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f30579c = new HashMap();

    public final com.google.android.libraries.navigation.internal.nu.ba a(com.google.android.libraries.navigation.internal.ace.ed edVar) {
        return edVar != com.google.android.libraries.navigation.internal.ace.ed.f11866a ? (com.google.android.libraries.navigation.internal.nu.ba) this.f30580d.get(edVar) : com.google.android.libraries.navigation.internal.nu.ba.f29482a;
    }

    final void b(bc bcVar, com.google.android.libraries.navigation.internal.nu.ba baVar) {
        com.google.android.libraries.navigation.internal.ace.ed edVarR = bcVar.r();
        if (edVarR != com.google.android.libraries.navigation.internal.ace.ed.f11866a) {
            this.f30580d.put(edVarR, baVar);
        }
    }

    public final void c(bc bcVar) {
        com.google.android.libraries.navigation.internal.ace.ed edVarR = bcVar.r();
        if (edVarR != com.google.android.libraries.navigation.internal.ace.ed.f11866a) {
            this.f30580d.remove(edVarR);
        }
    }
}
