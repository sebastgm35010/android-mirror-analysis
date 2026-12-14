package com.google.android.libraries.navigation.internal.kw;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends com.google.android.libraries.navigation.internal.lv.c implements com.google.android.libraries.navigation.internal.kv.q, com.google.android.libraries.navigation.internal.kv.r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.kv.a f28031h = com.google.android.libraries.navigation.internal.lu.d.f28542c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f28033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kv.a f28034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f28035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kz.p f28036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lu.e f28037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ah f28038g;

    @WorkerThread
    public bg(Context context, Handler handler, @NonNull com.google.android.libraries.navigation.internal.kz.p pVar) {
        com.google.android.libraries.navigation.internal.kv.a aVar = f28031h;
        this.f28032a = context;
        this.f28033b = handler;
        this.f28036e = pVar;
        this.f28035d = pVar.f28213b;
        this.f28034c = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.r
    @WorkerThread
    public final void a(int i7) {
        ah ahVar = this.f28038g;
        ae aeVar = (ae) ahVar.f27966f.f27980m.get(ahVar.f27962b);
        if (aeVar != null) {
            if (aeVar.f27949f) {
                aeVar.l(new com.google.android.libraries.navigation.internal.ku.a(17));
            } else {
                aeVar.a(i7);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.r
    @WorkerThread
    public final void b() {
        this.f28037f.s(this);
    }

    @Override // com.google.android.libraries.navigation.internal.lv.c, com.google.android.libraries.navigation.internal.lv.e
    @BinderThread
    public final void c(com.google.android.libraries.navigation.internal.lv.m mVar) {
        this.f28033b.post(new bf(this, mVar));
    }

    @Override // com.google.android.libraries.navigation.internal.kw.au
    @WorkerThread
    public final void i(@NonNull com.google.android.libraries.navigation.internal.ku.a aVar) {
        this.f28038g.b(aVar);
    }
}
