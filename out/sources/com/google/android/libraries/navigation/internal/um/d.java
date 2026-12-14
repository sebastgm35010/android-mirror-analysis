package com.google.android.libraries.navigation.internal.um;

import android.content.Context;
import android.view.View;
import com.google.android.libraries.navigation.internal.mk.be;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.mk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f37629a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.um.d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f37630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final be f37631c;

    public d(Context context, be beVar) {
        this.f37630b = context;
        this.f37631c = beVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.c
    public final void a(View view, boolean z6) {
        View viewA = be.a(view, j.f37634c);
        if (viewA == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f37629a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1887)).p("TextView not found. Cannot perform animation.");
            return;
        }
        View viewA2 = be.a(view, j.f37633b);
        if (viewA2 == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f37629a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1886)).p("IconView not found. Cannot perform animation.");
        } else {
            viewA.setTranslationX(((viewA2.getWidth() / 2) + j.f37640j.d(this.f37630b)) * (true != com.google.android.libraries.navigation.internal.hp.s.a(this.f37630b) ? -1 : 1));
        }
    }
}
