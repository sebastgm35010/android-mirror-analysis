package com.google.android.libraries.navigation.internal.sf;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
final class t implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final er f35393a;

    public t(er erVar) {
        this.f35393a = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        int i7 = 0;
        while (true) {
            er erVar = this.f35393a;
            if (i7 >= ((lr) erVar).f40144c) {
                return;
            }
            ((com.google.android.libraries.navigation.internal.ru.b) erVar.get(i7)).a(cVar);
            i7++;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        int i7 = 0;
        while (true) {
            er erVar = this.f35393a;
            if (i7 >= ((lr) erVar).f40144c) {
                return;
            }
            ((com.google.android.libraries.navigation.internal.ru.b) erVar.get(i7)).b(z6);
            i7++;
        }
    }
}
