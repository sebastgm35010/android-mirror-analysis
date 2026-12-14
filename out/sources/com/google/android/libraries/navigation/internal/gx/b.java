package com.google.android.libraries.navigation.internal.gx;

import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.gs.k;
import com.google.android.libraries.navigation.internal.gt.e;
import com.google.android.libraries.navigation.internal.gy.ai;
import com.google.android.libraries.navigation.internal.gy.aj;
import com.google.android.libraries.navigation.internal.gz.l;
import com.google.android.libraries.navigation.internal.xt.at;
import com.google.android.libraries.navigation.internal.xt.au;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.i;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yz.n;
import com.google.android.libraries.navigation.internal.yz.q;
import com.google.android.libraries.navigation.internal.yz.r;
import com.google.android.libraries.navigation.internal.yz.s;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import com.google.api.client.http.HttpStatusCodes;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fu f25419a = fu.q(200, 202, Integer.valueOf(HttpStatusCodes.STATUS_CODE_NO_CONTENT));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f25420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cy f25421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final aj f25423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f25424f;

    public b(cy cyVar, e eVar, com.google.android.libraries.navigation.internal.aei.a aVar, aj ajVar, Executor executor) {
        this.f25421c = cyVar;
        this.f25420b = eVar;
        this.f25422d = aVar;
        this.f25423e = ajVar;
        this.f25424f = executor;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c9 A[Catch: IllegalArgumentException -> 0x0043, TryCatch #1 {IllegalArgumentException -> 0x0043, blocks: (B:7:0x001a, B:9:0x0029, B:11:0x002f, B:13:0x0037, B:43:0x00c3, B:45:0x00c9, B:47:0x00d1, B:51:0x00dc, B:52:0x00e1, B:58:0x00ef, B:59:0x00f5, B:60:0x0100, B:61:0x0101, B:21:0x0051, B:25:0x005c, B:30:0x0072, B:32:0x0084, B:42:0x00bd, B:33:0x008d, B:37:0x0096, B:38:0x009d, B:40:0x00a3, B:41:0x00b3), top: B:77:0x001a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 A[Catch: IllegalArgumentException -> 0x0043, TryCatch #1 {IllegalArgumentException -> 0x0043, blocks: (B:7:0x001a, B:9:0x0029, B:11:0x002f, B:13:0x0037, B:43:0x00c3, B:45:0x00c9, B:47:0x00d1, B:51:0x00dc, B:52:0x00e1, B:58:0x00ef, B:59:0x00f5, B:60:0x0100, B:61:0x0101, B:21:0x0051, B:25:0x005c, B:30:0x0072, B:32:0x0084, B:42:0x00bd, B:33:0x008d, B:37:0x0096, B:38:0x009d, B:40:0x00a3, B:41:0x00b3), top: B:77:0x001a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:64:0x011a  */
    public static boolean b(String str) {
        String[] strArr;
        String strSubstring;
        String strSubstring2;
        String str2;
        boolean z6;
        boolean z7;
        boolean z8;
        r rVarA = q.a(str);
        String strSubstring3 = rVarA.f42180b;
        if (aq.c(strSubstring3)) {
            throw new IllegalStateException("Uri has no authority: ".concat(rVarA.toString()));
        }
        int iIndexOf = strSubstring3.indexOf("@");
        if (iIndexOf >= 0) {
            strSubstring3 = strSubstring3.substring(iIndexOf + 1);
        }
        try {
            ar.q(strSubstring3);
            int i7 = -1;
            if (!strSubstring3.startsWith("[")) {
                int iIndexOf2 = strSubstring3.indexOf(58);
                if (iIndexOf2 >= 0) {
                    int i8 = iIndexOf2 + 1;
                    if (strSubstring3.indexOf(58, i8) == -1) {
                        strSubstring = strSubstring3.substring(0, iIndexOf2);
                        strSubstring2 = strSubstring3.substring(i8);
                    }
                    if (!aq.c(str2)) {
                        if (str2.startsWith("+") && i.f39531a.h(str2)) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        ar.f(z7, "Unparseable port number: %s", strSubstring3);
                        try {
                            i7 = Integer.parseInt(str2);
                            if (i7 >= 0 || i7 > 65535) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            ar.f(z8, "Port number out of range: %s", strSubstring3);
                        } catch (NumberFormatException unused) {
                            throw new IllegalArgumentException("Unparseable port number: ".concat(strSubstring3));
                        }
                    }
                    n nVar = new n(strSubstring, i7, z6);
                    ar.f(!nVar.f42172b, "Possible bracketless IPv6 literal: %s", nVar.f42171a);
                    String str3 = nVar.f42171a;
                    return !str3.equals("www.google.com") || str3.endsWith(".google.com") || str3.equals("www.googleadservices.com");
                }
                str2 = null;
                z6 = iIndexOf2 >= 0;
                strSubstring = strSubstring3;
                if (!aq.c(str2)) {
                    if (str2.startsWith("+")) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    ar.f(z7, "Unparseable port number: %s", strSubstring3);
                    i7 = Integer.parseInt(str2);
                    if (i7 >= 0) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    ar.f(z8, "Port number out of range: %s", strSubstring3);
                }
                n nVar2 = new n(strSubstring, i7, z6);
                ar.f(!nVar2.f42172b, "Possible bracketless IPv6 literal: %s", nVar2.f42171a);
                String str4 = nVar2.f42171a;
                if (str4.equals("www.google.com")) {
                }
            }
            ar.f(strSubstring3.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", strSubstring3);
            int iIndexOf3 = strSubstring3.indexOf(58);
            int iLastIndexOf = strSubstring3.lastIndexOf(93);
            ar.f(iIndexOf3 >= 0 && iLastIndexOf > iIndexOf3, "Invalid bracketed host/port: %s", strSubstring3);
            String strSubstring4 = strSubstring3.substring(1, iLastIndexOf);
            int i9 = iLastIndexOf + 1;
            if (i9 == strSubstring3.length()) {
                strArr = new String[]{strSubstring4, ""};
            } else {
                ar.f(strSubstring3.charAt(i9) == ':', "Only a colon may follow a close bracket: %s", strSubstring3);
                int i10 = iLastIndexOf + 2;
                for (int i11 = i10; i11 < strSubstring3.length(); i11++) {
                    ar.f(Character.isDigit(strSubstring3.charAt(i11)), "Port must be numeric: %s", strSubstring3);
                }
                strArr = new String[]{strSubstring4, strSubstring3.substring(i10)};
            }
            strSubstring = strArr[0];
            strSubstring2 = strArr[1];
            str2 = strSubstring2;
            z6 = false;
            if (!aq.c(str2)) {
                if (str2.startsWith("+")) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                ar.f(z7, "Unparseable port number: %s", strSubstring3);
                i7 = Integer.parseInt(str2);
                if (i7 >= 0) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                ar.f(z8, "Port number out of range: %s", strSubstring3);
            }
            n nVar3 = new n(strSubstring, i7, z6);
            ar.f(!nVar3.f42172b, "Possible bracketless IPv6 literal: %s", nVar3.f42171a);
            String str5 = nVar3.f42171a;
            if (str5.equals("www.google.com")) {
            }
        } catch (IllegalArgumentException e7) {
            throw new IllegalStateException("Invalid authority '" + rVarA.f42180b + "' found in URI '" + rVarA.toString() + "'", e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gz.l
    public final bh a(ai aiVar, k kVar) {
        String strA;
        by byVar = new by();
        if (!(this.f25421c instanceof com.google.android.libraries.navigation.internal.gv.d)) {
            byVar.an(new IllegalArgumentException("Expected request type HttpRequest"));
            return byVar;
        }
        com.google.android.libraries.navigation.internal.xv.a aVarA = com.google.android.libraries.navigation.internal.xv.d.a("HttpProtocolRpc.send");
        try {
            com.google.android.libraries.navigation.internal.gv.d dVar = (com.google.android.libraries.navigation.internal.gv.d) this.f25421c;
            r rVarA = q.a(this.f25420b.f25252d.f25068c);
            s sVar = new s(rVarA.f42183e);
            ar.i(sVar.f42187a.equals(rVarA.f42183e), "encoding mismatch; expected %s but was %s", sVar.f42187a, rVarA.f42183e);
            String str = rVarA.f42179a;
            if (str != null) {
                sVar.f42188b = str;
            }
            String str2 = rVarA.f42180b;
            if (str2 != null) {
                sVar.f42189c = str2;
            }
            String str3 = rVarA.f42181c;
            if (str3 != null) {
                sVar.f42190d = str3;
            }
            if (!rVarA.a().A()) {
                sVar.a().B(rVarA.a());
            }
            String str4 = rVarA.f42182d;
            if (str4 != null) {
                sVar.f42191e = str4;
            }
            for (com.google.android.libraries.navigation.internal.gv.c cVar : dVar.f25272b) {
                sVar.a().t(cVar.f25267b, cVar.f25268c);
            }
            String string = sVar.toString();
            e6.q.b aVar = new a(this, byVar);
            if (at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS)) {
                aVar = new com.google.android.libraries.navigation.internal.xu.a(aVar);
            }
            e6.q.a aVarB = ((e6.b) this.f25422d.a()).f(string, aVar, this.f25424f).b();
            com.google.android.libraries.navigation.internal.go.e eVar = this.f25420b.f25252d;
            if ((eVar.f25067b & 2) != 0) {
                int iB = com.google.android.libraries.navigation.internal.go.d.b(eVar.f25069d);
                if (iB == 0) {
                    iB = com.google.android.libraries.navigation.internal.go.d.f25062a;
                }
                strA = com.google.android.libraries.navigation.internal.go.d.a(iB);
                if (iB == 0) {
                    throw null;
                }
            } else {
                strA = "GET";
            }
            e6.q.a aVarD = aVarB.d(strA);
            this.f25423e.b(aiVar);
            boolean z6 = this.f25420b.f25249a.f25079c;
            com.google.android.libraries.navigation.internal.gt.b bVarA = aiVar.a("Authorization");
            if (z6 && b(string) && bVarA != null) {
                aVarD.a(bVarA.b(), "Bearer ".concat(String.valueOf((String) bVarA.a())));
            }
            com.google.android.libraries.navigation.internal.gt.b bVarA2 = aiVar.a("ZwiebackCookie");
            if (z6 && b(string) && bVarA2 != null) {
                aVarD.a(bVarA2.b(), (String) bVarA2.a());
            }
            aVarD.g().d();
            aVarA.close();
            return byVar;
        } catch (Throwable th) {
            try {
                aVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
