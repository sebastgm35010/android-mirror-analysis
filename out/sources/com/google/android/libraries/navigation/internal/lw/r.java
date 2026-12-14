package com.google.android.libraries.navigation.internal.lw;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f28592a = new u();

    public final void a(@NonNull Exception exc) {
        this.f28592a.j(exc);
    }

    public final void b(@Nullable Object obj) {
        this.f28592a.k(obj);
    }

    public final void c(@NonNull Exception exc) {
        ba.k(exc, "Exception must not be null");
        u uVar = this.f28592a;
        synchronized (uVar.f28595a) {
            try {
                if (uVar.f28597c) {
                    return;
                }
                uVar.f28597c = true;
                uVar.f28600f = exc;
                uVar.f28596b.b(uVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
