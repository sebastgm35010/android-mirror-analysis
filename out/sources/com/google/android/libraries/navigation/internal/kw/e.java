package com.google.android.libraries.navigation.internal.kw;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bk f28050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.lw.r f28051b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f28052d;

    public e(int i7, bk bkVar, com.google.android.libraries.navigation.internal.lw.r rVar, h hVar) {
        super(i7);
        this.f28051b = rVar;
        this.f28050a = bkVar;
        this.f28052d = hVar;
        if (i7 == 2 && bkVar.f28045c) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.a
    public final boolean a(ae aeVar) {
        return this.f28050a.f28045c;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.a
    @Nullable
    public final com.google.android.libraries.navigation.internal.ku.d[] b(ae aeVar) {
        return this.f28050a.f28044b;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void d(@NonNull com.google.android.libraries.navigation.internal.kv.ac acVar) {
        this.f28051b.c(com.google.android.libraries.navigation.internal.kz.a.a(acVar));
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void e(@NonNull Exception exc) {
        this.f28051b.c(exc);
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void f(ae aeVar) throws DeadObjectException {
        try {
            bk bkVar = this.f28050a;
            ((bi) bkVar).f28039a.f28040a.a(aeVar.f27945b, this.f28051b);
        } catch (DeadObjectException e7) {
            throw e7;
        } catch (RemoteException e8) {
            d(g.h(e8));
        } catch (RuntimeException e9) {
            e(e9);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void g(@NonNull u uVar, boolean z6) {
        Map map = uVar.f28078b;
        com.google.android.libraries.navigation.internal.lw.r rVar = this.f28051b;
        map.put(rVar, Boolean.valueOf(z6));
        rVar.f28592a.e(com.google.android.libraries.navigation.internal.lw.t.f28594a, new t(uVar, rVar));
    }
}
