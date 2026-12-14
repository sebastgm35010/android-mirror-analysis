package com.google.android.libraries.navigation.internal.iu;

import android.content.Context;
import androidx.tracing.Trace;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.j;
import com.google.android.libraries.navigation.internal.nk.d;
import com.google.android.libraries.navigation.internal.nk.e;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26744a;

    public b(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26744a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f26744a.a();
        d dVarB = e.b("RequestManagerFactory.getRequestManager");
        try {
            RequestManager requestManagerWith = Glide.with(context);
            if (dVarB != null) {
                Trace.endSection();
            }
            j.d(requestManagerWith);
            return requestManagerWith;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
