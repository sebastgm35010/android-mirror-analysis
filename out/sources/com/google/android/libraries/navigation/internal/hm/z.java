package com.google.android.libraries.navigation.internal.hm;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Picture;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f26017a;

    public z(u uVar) {
        this.f26017a = uVar;
    }

    public final Picture a(final Resources resources, final int i7) {
        Object objA;
        br brVar = new br() { // from class: com.google.android.libraries.navigation.internal.hm.y
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                g gVar = new g(resources, i7);
                com.google.android.libraries.navigation.internal.aeh.e eVar = new com.google.android.libraries.navigation.internal.aeh.e();
                eVar.b();
                eVar.f18113a = gVar.f25981a.openRawResource(gVar.f25982b);
                eVar.f18114b = true;
                return eVar.a().f18111a;
            }
        };
        c cVar = new c(new Configuration(resources.getConfiguration()), i7);
        u uVar = this.f26017a;
        synchronized (uVar.f26008a) {
            try {
                objA = (Picture) uVar.f26008a.f(cVar);
                if (objA == null) {
                    objA = (Picture) uVar.f26010c.b(cVar);
                    if (objA == null) {
                        objA = brVar.a();
                    }
                    uVar.f26008a.m(cVar, objA);
                }
                uVar.f26010c.c(cVar, objA);
            } catch (Throwable th) {
                throw th;
            }
        }
        return (Picture) objA;
    }
}
