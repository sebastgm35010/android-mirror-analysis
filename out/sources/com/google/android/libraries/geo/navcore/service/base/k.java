package com.google.android.libraries.geo.navcore.service.base;

import com.google.android.libraries.navigation.internal.kd.ag;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f5400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kb.j f5401b;

    public k(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.kc.b bVar) {
        this.f5400a = aVar;
        this.f5401b = (com.google.android.libraries.navigation.internal.kb.j) bVar.a(ag.f27353w);
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        int i7;
        com.google.android.libraries.navigation.internal.dd.c cVarA = ((com.google.android.libraries.navigation.internal.dd.a) this.f5400a.a()).a();
        int i8 = cVarA.f22429b;
        int i9 = com.google.android.libraries.navigation.internal.dd.b.f22422a;
        if (i8 == i9 || cVarA.f22430c == i9 || cVarA.f22428a == i9) {
            com.google.android.libraries.navigation.internal.kb.j jVar = this.f5401b;
            int i10 = j.f5398i;
            int i11 = i10 - 1;
            if (i10 == 0) {
                throw null;
            }
            jVar.b(i11);
            return;
        }
        int i12 = cVarA.f22429b;
        int i13 = com.google.android.libraries.navigation.internal.dd.b.f22423b;
        int i14 = cVarA.f22430c;
        int i15 = cVarA.f22428a;
        if (i12 != i13) {
            if (i15 != i13) {
                i7 = i14 != i13 ? j.f5390a : j.f5391b;
            } else {
                i7 = i14 != i13 ? j.f5392c : j.f5394e;
            }
        } else if (i15 != i13) {
            i7 = i14 != i13 ? j.f5393d : j.f5395f;
        } else {
            i7 = i14 != i13 ? j.f5396g : j.f5397h;
        }
        com.google.android.libraries.navigation.internal.kb.j jVar2 = this.f5401b;
        int i16 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        jVar2.b(i16);
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
    }
}
