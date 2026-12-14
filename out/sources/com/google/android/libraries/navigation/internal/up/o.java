package com.google.android.libraries.navigation.internal.up;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mk.be;
import com.google.android.libraries.navigation.internal.mk.cs;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class o implements com.google.android.libraries.navigation.internal.uq.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final at f37716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ab f37717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mu.t f37718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f37719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mk.c f37720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mk.c f37721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.uq.c.a f37722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f37723h = Boolean.FALSE;

    public interface a {
    }

    public interface b {
    }

    public o(at atVar, Context context, ab abVar, a aVar, com.google.android.libraries.navigation.internal.mu.t tVar, int i7, int i8, com.google.android.libraries.navigation.internal.uq.c.a aVar2, final b bVar) {
        this.f37716a = atVar;
        this.f37717b = abVar;
        this.f37719d = aVar;
        this.f37718c = tVar;
        this.f37722g = aVar2;
        be beVar = new be();
        this.f37720e = new com.google.android.libraries.navigation.internal.um.d(context, beVar);
        Handler handler = new Handler(Looper.getMainLooper());
        AnimatedVectorDrawableCompat animatedVectorDrawableCompatCreate = AnimatedVectorDrawableCompat.create(context, i7);
        AnimatedVectorDrawableCompat animatedVectorDrawableCompatCreate2 = AnimatedVectorDrawableCompat.create(context, i8);
        Objects.requireNonNull(bVar);
        this.f37721f = new com.google.android.libraries.navigation.internal.um.c(handler, context, beVar, animatedVectorDrawableCompatCreate, animatedVectorDrawableCompatCreate2, new Runnable() { // from class: com.google.android.libraries.navigation.internal.up.n
            @Override // java.lang.Runnable
            public final void run() {
                ((r) bVar).f37729a.K();
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.uq.c
    public ab a() {
        return this.f37717b;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.c
    public com.google.android.libraries.navigation.internal.mk.c b() {
        return this.f37721f;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.c
    public com.google.android.libraries.navigation.internal.mk.c c() {
        return this.f37720e;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.c
    public cs.a d() {
        t tVar;
        com.google.android.libraries.navigation.internal.rt.a aVar;
        if (!this.f37723h.booleanValue() && ((aVar = (tVar = ((p) this.f37719d).f37724a).A) == null || !aVar.e(tVar.f37735z))) {
            this.f37723h = Boolean.TRUE;
            this.f37722g.a();
        }
        this.f37716a.a(this);
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.c
    public com.google.android.libraries.navigation.internal.mu.t e() {
        return this.f37718c;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.c
    public Boolean f() {
        return this.f37723h;
    }
}
