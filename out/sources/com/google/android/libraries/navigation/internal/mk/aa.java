package com.google.android.libraries.navigation.internal.mk;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class aa implements dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dd f28709a;

    @Override // com.google.android.libraries.navigation.internal.mk.dd
    public final Object a(final cs csVar) {
        final dd ddVar = this.f28709a;
        return new View.OnClickListener() { // from class: com.google.android.libraries.navigation.internal.mk.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ddVar.a(csVar);
            }
        };
    }

    @Override // com.google.android.libraries.navigation.internal.mk.dd
    public final /* synthetic */ boolean b() {
        return false;
    }
}
