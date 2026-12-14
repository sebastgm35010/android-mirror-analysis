package com.google.android.libraries.navigation.internal.kv;

import android.accounts.Account;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArraySet;
import androidx.core.content.ContextCompat;
import com.google.android.libraries.navigation.internal.kw.ai;
import com.google.android.libraries.navigation.internal.kw.aj;
import com.google.android.libraries.navigation.internal.kw.ao;
import com.google.android.libraries.navigation.internal.kw.av;
import com.google.android.libraries.navigation.internal.kw.aw;
import com.google.android.libraries.navigation.internal.kw.ax;
import com.google.android.libraries.navigation.internal.kw.bc;
import com.google.android.libraries.navigation.internal.kw.bk;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kw.h f27926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f27927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f27928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final com.google.android.libraries.navigation.internal.lf.a f27929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f27930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f27931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kw.i f27932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Looper f27933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f27934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f27935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final ai f27936k;

    public o(@NonNull Context context, k kVar, g gVar, n nVar) {
        ba.k(context, "Null context is not permitted.");
        ba.k(kVar, "Api must not be null.");
        ba.k(nVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        ba.k(applicationContext, "The provided context did not have an application context.");
        this.f27927b = applicationContext;
        int i7 = Build.VERSION.SDK_INT;
        String attributionTag = i7 >= 30 ? ContextCompat.getAttributionTag(context) : null;
        this.f27928c = attributionTag;
        this.f27929d = i7 >= 31 ? new com.google.android.libraries.navigation.internal.lf.a(context.getAttributionSource()) : null;
        this.f27930e = kVar;
        this.f27931f = gVar;
        this.f27933h = nVar.f27924b;
        this.f27932g = new com.google.android.libraries.navigation.internal.kw.i(kVar, gVar, attributionTag);
        this.f27935j = new aj(this);
        ai aiVarC = ai.c(applicationContext);
        this.f27936k = aiVarC;
        this.f27934i = aiVarC.f27978k.getAndIncrement();
        this.f27926a = nVar.f27925c;
        Handler handler = aiVarC.f27983p;
        handler.sendMessage(handler.obtainMessage(7, this));
    }

    private final com.google.android.libraries.navigation.internal.lw.o a(int i7, @NonNull bk bkVar) {
        com.google.android.libraries.navigation.internal.lw.r rVar = new com.google.android.libraries.navigation.internal.lw.r();
        int i8 = bkVar.f28046d;
        ai aiVar = this.f27936k;
        aiVar.d(rVar, i8, this);
        com.google.android.libraries.navigation.internal.kw.e eVar = new com.google.android.libraries.navigation.internal.kw.e(i7, bkVar, rVar, this.f27926a);
        Handler handler = aiVar.f27983p;
        handler.sendMessage(handler.obtainMessage(4, new av(eVar, aiVar.f27979l.get(), this)));
        return rVar.f28592a;
    }

    public final com.google.android.libraries.navigation.internal.kz.n c() {
        com.google.android.libraries.navigation.internal.ko.a aVarA;
        com.google.android.libraries.navigation.internal.ko.a aVarA2;
        com.google.android.libraries.navigation.internal.kz.n nVar = new com.google.android.libraries.navigation.internal.kz.n();
        g gVar = this.f27931f;
        Account accountA = null;
        if (!(gVar instanceof e) || (aVarA2 = ((e) gVar).a()) == null) {
            g gVar2 = this.f27931f;
            if (gVar2 instanceof d) {
                accountA = ((d) gVar2).a();
            }
        } else {
            String str = aVarA2.f27682c;
            if (str != null) {
                accountA = new Account(str, "com.google");
            }
        }
        nVar.f28206a = accountA;
        g gVar3 = this.f27931f;
        Set setEmptySet = (!(gVar3 instanceof e) || (aVarA = ((e) gVar3).a()) == null) ? Collections.emptySet() : aVarA.a();
        if (nVar.f28207b == null) {
            nVar.f28207b = new ArraySet();
        }
        nVar.f28207b.addAll(setEmptySet);
        Context context = this.f27927b;
        nVar.f28209d = context.getClass().getName();
        nVar.f28208c = context.getPackageName();
        return nVar;
    }

    public final com.google.android.libraries.navigation.internal.lw.o d(bk bkVar) {
        return a(2, bkVar);
    }

    public final com.google.android.libraries.navigation.internal.lw.o e(bk bkVar) {
        return a(0, bkVar);
    }

    public final com.google.android.libraries.navigation.internal.lw.o f(@NonNull bc bcVar) {
        ba.k(bcVar.f28025a.a(), "Listener has already been released.");
        ba.k(bcVar.f28026b.f28047b, "Listener has already been released.");
        com.google.android.libraries.navigation.internal.lw.r rVar = new com.google.android.libraries.navigation.internal.lw.r();
        ai aiVar = this.f27936k;
        aw awVar = bcVar.f28025a;
        aiVar.d(rVar, awVar.f28011d, this);
        com.google.android.libraries.navigation.internal.kw.d dVar = new com.google.android.libraries.navigation.internal.kw.d(new ax(awVar, bcVar.f28026b, bcVar.f28027c), rVar);
        Handler handler = aiVar.f27983p;
        handler.sendMessage(handler.obtainMessage(8, new av(dVar, aiVar.f27979l.get(), this)));
        return rVar.f28592a;
    }

    public final com.google.android.libraries.navigation.internal.lw.o g(@NonNull ao aoVar, int i7) {
        com.google.android.libraries.navigation.internal.lw.r rVar = new com.google.android.libraries.navigation.internal.lw.r();
        ai aiVar = this.f27936k;
        aiVar.d(rVar, i7, this);
        com.google.android.libraries.navigation.internal.kw.f fVar = new com.google.android.libraries.navigation.internal.kw.f(aoVar, rVar);
        Handler handler = aiVar.f27983p;
        handler.sendMessage(handler.obtainMessage(13, new av(fVar, aiVar.f27979l.get(), this)));
        return rVar.f28592a;
    }

    public final com.google.android.libraries.navigation.internal.lw.o h(bk bkVar) {
        return a(1, bkVar);
    }
}
