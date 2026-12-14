package com.google.android.libraries.navigation.internal.ya;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class bd implements bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ v f39462a;

    public bd(v vVar) {
        this.f39462a = vVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.bi
    public final /* bridge */ /* synthetic */ Iterator a(bj bjVar, CharSequence charSequence) {
        return new bc(bjVar, charSequence, this.f39462a.a(charSequence));
    }
}
