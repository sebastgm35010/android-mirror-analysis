package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.ar f18618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.az f18619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.ba f18620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ h f18621d;

    public c(h hVar, com.google.android.libraries.navigation.internal.aer.ar arVar) {
        this.f18621d = hVar;
        this.f18618a = arVar;
        com.google.android.libraries.navigation.internal.aer.ba baVarA = hVar.f18838a.a(hVar.f18839b);
        this.f18620c = baVarA;
        if (baVarA != null) {
            this.f18619b = baVarA.a(arVar);
            return;
        }
        throw new IllegalStateException("Could not find policy '" + hVar.f18839b + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
    }
}
