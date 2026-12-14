package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f26988a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ju.k");

    public static com.google.android.libraries.navigation.internal.yw.b a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("0") || str.startsWith("2")) {
            String strSubstring = str.substring(1);
            try {
                byte[] bArrJ = com.google.android.libraries.navigation.internal.yq.g.f40602e.j(strSubstring);
                bi biVarV = bi.v(com.google.android.libraries.navigation.internal.yw.b.f42047a, bArrJ, 0, bArrJ.length, ar.b());
                bi.I(biVarV);
                return (com.google.android.libraries.navigation.internal.yw.b) biVarV;
            } catch (IllegalArgumentException e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f26988a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F(718)).s("Bad Base64 string: %s, see http://go/gmm-logging-errors#invalid-base64-ved.", strSubstring);
                return null;
            }
        }
        if (!str.startsWith("1")) {
            return null;
        }
        String strSubstring2 = str.substring(1);
        com.google.android.libraries.navigation.internal.yw.a aVar = (com.google.android.libraries.navigation.internal.yw.a) com.google.android.libraries.navigation.internal.yw.b.f42047a.q();
        for (String str2 : strSubstring2.split(",")) {
            if (str2.length() < 3 || str2.charAt(1) != ':') {
                return null;
            }
            char cCharAt = str2.charAt(0);
            String strSubstring3 = str2.substring(2);
            if (cCharAt == 'e') {
                int i7 = Integer.parseInt(strSubstring3);
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                com.google.android.libraries.navigation.internal.yw.b bVar = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                bVar.f42049b |= 32;
                bVar.f42054g = i7;
            } else if (cCharAt == 'i') {
                int i8 = Integer.parseInt(strSubstring3);
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                com.google.android.libraries.navigation.internal.yw.b bVar2 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                bVar2.f42049b |= 1;
                bVar2.f42050c = i8;
            } else if (cCharAt == 'p') {
                com.google.android.libraries.navigation.internal.yw.d dVarA = com.google.android.libraries.navigation.internal.js.a.a(strSubstring3);
                if (dVarA == null) {
                    return null;
                }
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                com.google.android.libraries.navigation.internal.yw.b bVar3 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                bVar3.f42057j = dVarA;
                bVar3.f42049b |= 2048;
            } else if (cCharAt != 'y') {
                switch (cCharAt) {
                    case 'r':
                        int i9 = Integer.parseInt(strSubstring3);
                        if (!aVar.f15117b.G()) {
                            aVar.x();
                        }
                        com.google.android.libraries.navigation.internal.yw.b bVar4 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                        bVar4.f42049b |= 64;
                        bVar4.f42055h = i9;
                        break;
                    case 's':
                        int i10 = Integer.parseInt(strSubstring3);
                        if (!aVar.f15117b.G()) {
                            aVar.x();
                        }
                        com.google.android.libraries.navigation.internal.yw.b bVar5 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                        bVar5.f42049b |= 128;
                        bVar5.f42056i = i10;
                        break;
                    case 't':
                        try {
                            int i11 = Integer.parseInt(strSubstring3);
                            if (!aVar.f15117b.G()) {
                                aVar.x();
                            }
                            com.google.android.libraries.navigation.internal.yw.b bVar6 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                            bVar6.f42049b |= 8;
                            bVar6.f42052e = i11;
                        } catch (cc | NumberFormatException unused) {
                            return null;
                        }
                        break;
                    default:
                        return null;
                }
            } else {
                int i12 = Integer.parseInt(strSubstring3);
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                com.google.android.libraries.navigation.internal.yw.b bVar7 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                bVar7.f42049b |= 16;
                bVar7.f42053f = i12;
            }
        }
        return (com.google.android.libraries.navigation.internal.yw.b) aVar.v();
    }
}
