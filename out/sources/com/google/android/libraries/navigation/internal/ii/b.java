package com.google.android.libraries.navigation.internal.ii;

import com.google.android.libraries.navigation.internal.aef.bx;
import com.google.android.libraries.navigation.internal.aef.bz;
import com.google.android.libraries.navigation.internal.aef.ca;
import com.google.android.libraries.navigation.internal.na.m;
import com.google.android.libraries.navigation.internal.na.o;
import com.google.android.libraries.navigation.internal.na.p;
import java.util.function.Function;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
class b implements Function {
    public static final p a(ca caVar) {
        com.google.android.libraries.navigation.internal.na.k kVar = (com.google.android.libraries.navigation.internal.na.k) p.f29209a.q();
        if ((caVar.f16544e & NTLMConstants.FLAG_UNIDENTIFIED_8) != 0) {
            boolean z6 = caVar.f16559t;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar = (p) kVar.f15117b;
            pVar.f29211b |= 4;
            pVar.f29214e = z6;
        }
        if ((caVar.f16544e & 16384) != 0) {
            boolean z7 = caVar.f16557r;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar2 = (p) kVar.f15117b;
            pVar2.f29211b |= 8;
            pVar2.f29215f = z7;
        }
        if ((caVar.f16544e & 32768) != 0) {
            Function function = h.f26339a;
            bx bxVarB = bx.b(caVar.f16558s);
            if (bxVarB == null) {
                bxVarB = bx.UNKNOWN_UE3_REPORTER_FLUSH_STRATEGY;
            }
            m mVar = (m) function.apply(bxVarB);
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar3 = (p) kVar.f15117b;
            pVar3.f29216g = mVar.f29200e;
            pVar3.f29211b |= 16;
        }
        if ((caVar.f16543d & 2) != 0) {
            boolean z8 = caVar.f16552m;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar4 = (p) kVar.f15117b;
            pVar4.f29211b |= 32;
            pVar4.f29217h = z8;
        }
        if ((caVar.f16543d & 256) != 0) {
            boolean z9 = caVar.f16553n;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar5 = (p) kVar.f15117b;
            pVar5.f29211b |= 64;
            pVar5.f29218i = z9;
        }
        if ((caVar.f16541b & 262144) != 0) {
            Function function2 = h.f26340b;
            bz bzVarB = bz.b(caVar.f16548i);
            if (bzVarB == null) {
                bzVarB = bz.GMM_SERVER_ONLY;
            }
            o oVar = (o) function2.apply(bzVarB);
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar6 = (p) kVar.f15117b;
            pVar6.f29219j = oVar.f29208f;
            pVar6.f29211b |= 128;
        }
        if ((caVar.f16541b & 8) != 0) {
            int i7 = caVar.f16546g;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar7 = (p) kVar.f15117b;
            pVar7.f29211b |= 256;
            pVar7.f29220k = i7;
        }
        if ((caVar.f16541b & 4) != 0) {
            int i8 = caVar.f16545f;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar8 = (p) kVar.f15117b;
            pVar8.f29211b |= 512;
            pVar8.f29221l = i8;
        }
        if ((caVar.f16542c & 32768) != 0) {
            int i9 = caVar.f16549j;
            if (!kVar.f15117b.G()) {
                kVar.x();
            }
            p pVar9 = (p) kVar.f15117b;
            pVar9.f29211b |= 1024;
            pVar9.f29222m = i9;
        }
        return (p) kVar.v();
    }

    @Override // java.util.function.Function
    public final /* bridge */ /* synthetic */ Object apply(Object obj) {
        throw null;
    }
}
