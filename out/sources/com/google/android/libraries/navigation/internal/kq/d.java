package com.google.android.libraries.navigation.internal.kq;

import android.content.Context;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f27746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f27747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected l f27748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final br f27749d = new br() { // from class: com.google.android.libraries.navigation.internal.kq.c
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            return Boolean.FALSE;
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ar f27750e = ar.f27736a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f27751f;

    protected d(Context context, String str) {
        ba.j(context);
        this.f27746a = context;
        ba.h(str);
        this.f27747b = str;
    }

    public final d a(l lVar) {
        ba.j(lVar);
        this.f27748c = lVar;
        return this;
    }

    public final d b(ar arVar) {
        ba.j(arVar);
        this.f27750e = arVar;
        e.b(arVar);
        return this;
    }
}
