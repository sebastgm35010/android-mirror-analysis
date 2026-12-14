package com.google.android.libraries.navigation.internal.wf;

/* JADX INFO: loaded from: classes4.dex */
public final class bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f38318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bp f38319b;

    public bl(bp bpVar, long j7) {
        this.f38318a = j7;
        this.f38319b = bpVar;
    }

    public final boolean a() {
        com.google.android.libraries.navigation.internal.sx.d dVar = this.f38319b.f38337n;
        if (dVar != null) {
            return ((com.google.android.libraries.navigation.internal.sx.b) dVar).f36216a == this.f38318a;
        }
        return false;
    }
}
