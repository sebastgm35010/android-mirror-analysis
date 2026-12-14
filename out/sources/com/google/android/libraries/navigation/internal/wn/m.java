package com.google.android.libraries.navigation.internal.wn;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f38753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final br f38754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final br f38755c;

    public m(final Context context) {
        this.f38755c = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wn.j
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return context.getPackageName();
            }
        });
        this.f38753a = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wn.k
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return com.google.android.libraries.navigation.internal.gi.j.f25006a.c(context, this.f38749a.a());
            }
        });
        this.f38754b = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.wn.l
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return com.google.android.libraries.navigation.internal.gi.j.b(context.getPackageManager(), this.f38751a.a());
            }
        });
    }

    public final String a() {
        return (String) this.f38755c.a();
    }
}
