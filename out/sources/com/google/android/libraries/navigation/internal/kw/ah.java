package com.google.android.libraries.navigation.internal.kw;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class ah implements com.google.android.libraries.navigation.internal.kz.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kv.i f27961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f27962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.kz.al f27963c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Set f27964d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27965e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ ai f27966f;

    public ah(ai aiVar, com.google.android.libraries.navigation.internal.kv.i iVar, i iVar2) {
        this.f27966f = aiVar;
        this.f27961a = iVar;
        this.f27962b = iVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.e
    public final void a(@NonNull com.google.android.libraries.navigation.internal.ku.a aVar) {
        this.f27966f.f27983p.post(new ag(this, aVar));
    }

    @WorkerThread
    public final void b(com.google.android.libraries.navigation.internal.ku.a aVar) {
        ae aeVar = (ae) this.f27966f.f27980m.get(this.f27962b);
        if (aeVar != null) {
            aeVar.l(aVar);
        }
    }

    @WorkerThread
    public final void c() {
        com.google.android.libraries.navigation.internal.kz.al alVar;
        if (!this.f27965e || (alVar = this.f27963c) == null) {
            return;
        }
        this.f27961a.k(alVar, this.f27964d);
    }
}
