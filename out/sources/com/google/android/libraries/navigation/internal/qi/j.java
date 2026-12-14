package com.google.android.libraries.navigation.internal.qi;

import android.graphics.Picture;
import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.ya.aa;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f33732a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f33733c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, byte[] bArr) {
        super(kVar);
        this.f33732a = kVar;
        this.f33733c = bArr;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.f
    protected final /* synthetic */ aa a(Object obj) {
        final Picture picture = (Picture) obj;
        return new aa() { // from class: com.google.android.libraries.navigation.internal.qi.h
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj2) {
                x xVar = (x) obj2;
                return new i(new Object[]{this.f33728a.f33732a.f33740g, xVar}, picture, xVar);
            }
        };
    }

    @Override // com.google.android.libraries.navigation.internal.qi.f
    protected final /* bridge */ /* synthetic */ Object b() {
        try {
            com.google.android.libraries.navigation.internal.aeh.e eVar = new com.google.android.libraries.navigation.internal.aeh.e();
            eVar.b();
            eVar.f18113a = new ByteArrayInputStream(this.f33733c);
            eVar.f18114b = true;
            return eVar.a().f18111a;
        } catch (com.google.android.libraries.navigation.internal.aeh.d e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) k.f33734a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1248)).p("Cannot parse SVG.");
            return null;
        }
    }
}
