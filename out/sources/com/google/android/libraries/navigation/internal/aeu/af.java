package com.google.android.libraries.navigation.internal.aeu;

import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f18510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aer.bu f18511b;

    public af(ai aiVar, com.google.android.libraries.navigation.internal.aer.bu buVar) {
        this.f18510a = aiVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(buVar, "savedListener");
        this.f18511b = buVar;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0243 A[Catch: all -> 0x003d, IOException -> 0x0043, RuntimeException -> 0x020e, TryCatch #2 {RuntimeException -> 0x020e, blocks: (B:107:0x01ea, B:108:0x01f2, B:110:0x01f8, B:113:0x0212, B:115:0x021a, B:117:0x0220, B:118:0x0224, B:120:0x022a, B:124:0x023b, B:126:0x0243, B:131:0x0250, B:134:0x025c, B:136:0x0264, B:138:0x026a, B:139:0x026e, B:141:0x0274, B:143:0x0280, B:148:0x028a, B:149:0x029e), top: B:248:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:130:0x024f  */
    /* JADX WARN: Code duplicated, block: B:133:0x025b  */
    /* JADX WARN: Code duplicated, block: B:134:0x025c A[Catch: all -> 0x003d, IOException -> 0x0043, RuntimeException -> 0x020e, TryCatch #2 {RuntimeException -> 0x020e, blocks: (B:107:0x01ea, B:108:0x01f2, B:110:0x01f8, B:113:0x0212, B:115:0x021a, B:117:0x0220, B:118:0x0224, B:120:0x022a, B:124:0x023b, B:126:0x0243, B:131:0x0250, B:134:0x025c, B:136:0x0264, B:138:0x026a, B:139:0x026e, B:141:0x0274, B:143:0x0280, B:148:0x028a, B:149:0x029e), top: B:248:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0264 A[Catch: all -> 0x003d, IOException -> 0x0043, RuntimeException -> 0x020e, TryCatch #2 {RuntimeException -> 0x020e, blocks: (B:107:0x01ea, B:108:0x01f2, B:110:0x01f8, B:113:0x0212, B:115:0x021a, B:117:0x0220, B:118:0x0224, B:120:0x022a, B:124:0x023b, B:126:0x0243, B:131:0x0250, B:134:0x025c, B:136:0x0264, B:138:0x026a, B:139:0x026e, B:141:0x0274, B:143:0x0280, B:148:0x028a, B:149:0x029e), top: B:248:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0274 A[Catch: all -> 0x003d, IOException -> 0x0043, RuntimeException -> 0x020e, TryCatch #2 {RuntimeException -> 0x020e, blocks: (B:107:0x01ea, B:108:0x01f2, B:110:0x01f8, B:113:0x0212, B:115:0x021a, B:117:0x0220, B:118:0x0224, B:120:0x022a, B:124:0x023b, B:126:0x0243, B:131:0x0250, B:134:0x025c, B:136:0x0264, B:138:0x026a, B:139:0x026e, B:141:0x0274, B:143:0x0280, B:148:0x028a, B:149:0x029e), top: B:248:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0286  */
    /* JADX WARN: Code duplicated, block: B:200:0x034d A[Catch: all -> 0x0304, Exception -> 0x034b, TRY_LEAVE, TryCatch #14 {all -> 0x0304, blocks: (B:169:0x0300, B:168:0x02f8, B:201:0x034e, B:197:0x033d, B:200:0x034d), top: B:252:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0368 A[Catch: all -> 0x0381, IOException -> 0x0384, TRY_LEAVE, TryCatch #24 {IOException -> 0x0384, all -> 0x0381, blocks: (B:202:0x0364, B:204:0x0368, B:216:0x0387, B:218:0x038b, B:219:0x038d, B:221:0x0391), top: B:275:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0371  */
    /* JADX WARN: Code duplicated, block: B:208:0x0373  */
    /* JADX WARN: Code duplicated, block: B:216:0x0387 A[Catch: all -> 0x0381, IOException -> 0x0384, TRY_ENTER, TryCatch #24 {IOException -> 0x0384, all -> 0x0381, blocks: (B:202:0x0364, B:204:0x0368, B:216:0x0387, B:218:0x038b, B:219:0x038d, B:221:0x0391), top: B:275:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x038b A[Catch: all -> 0x0381, IOException -> 0x0384, TryCatch #24 {IOException -> 0x0384, all -> 0x0381, blocks: (B:202:0x0364, B:204:0x0368, B:216:0x0387, B:218:0x038b, B:219:0x038d, B:221:0x0391), top: B:275:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0391 A[Catch: all -> 0x0381, IOException -> 0x0384, TRY_LEAVE, TryCatch #24 {IOException -> 0x0384, all -> 0x0381, blocks: (B:202:0x0364, B:204:0x0368, B:216:0x0387, B:218:0x038b, B:219:0x038d, B:221:0x0391), top: B:275:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:235:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:238:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:241:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:244:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:264:0x033d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:? A[LOOP:5: B:139:0x026e->B:299:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x010e A[Catch: all -> 0x0312, IOException -> 0x0315, TRY_ENTER, TRY_LEAVE, TryCatch #15 {IOException -> 0x0315, blocks: (B:5:0x0025, B:14:0x004a, B:21:0x007a, B:31:0x00c6, B:33:0x00ca, B:70:0x0138, B:164:0x02e8, B:36:0x00d8, B:59:0x010e, B:40:0x00e3, B:44:0x00ee), top: B:262:0x0025 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ?? r6;
        Throwable th;
        ac acVar;
        IOException iOException;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r10;
        ae aeVar;
        com.google.android.libraries.navigation.internal.aer.cp cpVar;
        ?? r11;
        ?? r12;
        com.google.android.libraries.navigation.internal.aer.z zVar;
        boolean z6;
        Throwable th2;
        Exception exc;
        boolean z7;
        Exception exc2;
        boolean z8;
        com.google.android.libraries.navigation.internal.aer.cl clVar;
        List list;
        com.google.android.libraries.navigation.internal.aer.bs bsVar;
        ?? r13;
        boolean z9;
        ag agVarA;
        ah ahVar;
        com.google.android.libraries.navigation.internal.aer.bs bsVar2;
        boolean z10;
        com.google.android.libraries.navigation.internal.aer.bs bsVar3;
        boolean z11;
        Double dB;
        List listH;
        Map mapI;
        Iterator it;
        int iIntValue;
        boolean z12;
        ?? r14 = "serviceConfig";
        Logger logger = ai.f18512a;
        Level level = Level.FINER;
        String str = "run";
        if (logger.isLoggable(level)) {
            logger.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Attempting DNS resolution of ".concat(String.valueOf(this.f18510a.f18525j)));
        }
        try {
            try {
                ai aiVar = this.f18510a;
                com.google.android.libraries.navigation.internal.aer.cc ccVarA = aiVar.f18522g.a(InetSocketAddress.createUnresolved(aiVar.f18525j, aiVar.f18526k));
                if (ccVarA != null) {
                    try {
                        try {
                            zVar = new com.google.android.libraries.navigation.internal.aer.z(ccVarA);
                        } catch (IOException e7) {
                            iOException = e7;
                            r7 = 1;
                            str = null;
                            acVar = null;
                            r10 = r7;
                            this.f18511b.a(com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host " + this.f18510a.f18525j).a(iOException));
                            r11 = r10;
                            if (acVar == null) {
                                r12 = str;
                            } else {
                                r12 = str;
                            }
                            ai aiVar2 = this.f18510a;
                            aeVar = new ae(this, r12);
                            cpVar = aiVar2.f18528m;
                            cpVar.execute(aeVar);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r6 = 1;
                        str = null;
                        acVar = null;
                        r8 = r6;
                        if (acVar == null && acVar.f18503a == null) {
                            r9 = r8;
                        } else {
                            r9 = str;
                        }
                        this.f18510a.f18528m.execute(new ae(this, r9));
                        throw th;
                    }
                } else {
                    zVar = null;
                }
                com.google.android.libraries.navigation.internal.aer.bv bvVar = new com.google.android.libraries.navigation.internal.aer.bv();
                try {
                    try {
                        if (zVar == null) {
                            try {
                                try {
                                    ai aiVar3 = this.f18510a;
                                    ac acVar2 = new ac();
                                    try {
                                        int i7 = aiVar3.f18533r;
                                        List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(aiVar3.f18525j)));
                                        try {
                                            ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
                                            Iterator it2 = listUnmodifiableList.iterator();
                                            while (it2.hasNext()) {
                                                try {
                                                    arrayList.add(new com.google.android.libraries.navigation.internal.aer.z(new InetSocketAddress((InetAddress) it2.next(), aiVar3.f18526k)));
                                                } catch (Exception e8) {
                                                    exc2 = e8;
                                                    z9 = true;
                                                    str = null;
                                                    acVar2.f18503a = com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host ".concat(String.valueOf(aiVar3.f18525j))).a(exc2);
                                                    z8 = z9;
                                                    clVar = acVar2.f18503a;
                                                    if (clVar != null) {
                                                        this.f18511b.a(clVar);
                                                        if (acVar2.f18503a == null) {
                                                            r13 = z8 ? 1 : 0;
                                                        } else {
                                                            r13 = str;
                                                        }
                                                        ai aiVar4 = this.f18510a;
                                                        aeVar = new ae(this, r13);
                                                        cpVar = aiVar4.f18528m;
                                                    } else {
                                                        list = acVar2.f18504b;
                                                        if (list != null) {
                                                            bvVar.f18390a = list;
                                                        }
                                                        bsVar = acVar2.f18505c;
                                                        if (bsVar != null) {
                                                            bvVar.f18392c = bsVar;
                                                        }
                                                        acVar = acVar2;
                                                        r10 = z8;
                                                        this.f18511b.b(bvVar.a());
                                                        r11 = r10;
                                                        if (acVar == null) {
                                                            r12 = str;
                                                        } else {
                                                            r12 = str;
                                                        }
                                                        ai aiVar5 = this.f18510a;
                                                        aeVar = new ae(this, r12);
                                                        cpVar = aiVar5.f18528m;
                                                    }
                                                    cpVar.execute(aeVar);
                                                }
                                            }
                                            acVar2.f18504b = Collections.unmodifiableList(arrayList);
                                            if (ai.f18516e) {
                                                List<String> listEmptyList = Collections.emptyList();
                                                boolean z13 = ai.f18514c;
                                                boolean z14 = ai.f18515d;
                                                String str2 = aiVar3.f18525j;
                                                if (!z13) {
                                                    agVarA = null;
                                                } else if (!"localhost".equalsIgnoreCase(str2)) {
                                                    if (!str2.contains(":")) {
                                                        boolean z15 = true;
                                                        for (int i8 = 0; i8 < str2.length(); i8++) {
                                                            char cCharAt = str2.charAt(i8);
                                                            if (cCharAt != '.') {
                                                                z15 &= cCharAt >= '0' && cCharAt <= '9';
                                                            }
                                                        }
                                                        if (!z15) {
                                                            agVarA = (ag) aiVar3.f18524i.get();
                                                            if (agVarA == null) {
                                                                agVarA = ahVar.a();
                                                            }
                                                        }
                                                    }
                                                    agVarA = null;
                                                } else if (z14) {
                                                    agVarA = (ag) aiVar3.f18524i.get();
                                                    if (agVarA == null && (ahVar = ai.f18517f) != null) {
                                                        agVarA = ahVar.a();
                                                    }
                                                } else {
                                                    agVarA = null;
                                                }
                                                if (agVarA != null) {
                                                    try {
                                                        listEmptyList = agVarA.a();
                                                    } catch (Exception e9) {
                                                        ai.f18512a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "ServiceConfig resolution failure", (Throwable) e9);
                                                    }
                                                }
                                                if (listEmptyList.isEmpty()) {
                                                    Logger logger2 = ai.f18512a;
                                                    Level level2 = Level.FINE;
                                                    r14 = 1;
                                                    z10 = true;
                                                    r14 = 1;
                                                    try {
                                                        Object[] objArr = new Object[1];
                                                        str = null;
                                                        objArr[0] = aiVar3.f18525j;
                                                        logger2.logp(level2, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "No TXT records found for {0}", objArr);
                                                        bsVar2 = null;
                                                    } catch (IOException e10) {
                                                        e = e10;
                                                        str = null;
                                                        iOException = e;
                                                        r7 = r14;
                                                        acVar = null;
                                                        r10 = r7;
                                                        this.f18511b.a(com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host " + this.f18510a.f18525j).a(iOException));
                                                        r11 = r10;
                                                        if (acVar == null) {
                                                            r12 = str;
                                                        } else {
                                                            r12 = str;
                                                        }
                                                        ai aiVar6 = this.f18510a;
                                                        aeVar = new ae(this, r12);
                                                        cpVar = aiVar6.f18528m;
                                                        cpVar.execute(aeVar);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        str = null;
                                                        th = th;
                                                        r6 = r14;
                                                        acVar = null;
                                                        r8 = r6;
                                                        if (acVar == null) {
                                                            r9 = str;
                                                        } else {
                                                            r9 = str;
                                                        }
                                                        this.f18510a.f18528m.execute(new ae(this, r9));
                                                        throw th;
                                                    }
                                                } else {
                                                    Random random = aiVar3.f18523h;
                                                    String strE = ai.e();
                                                    try {
                                                        try {
                                                            ArrayList<Map> arrayList2 = new ArrayList();
                                                            for (String str3 : listEmptyList) {
                                                                if (str3.startsWith("grpc_config=")) {
                                                                    String strSubstring = str3.substring(12);
                                                                    Logger logger3 = bq.f18608a;
                                                                    JsonReader jsonReader = new JsonReader(new StringReader(strSubstring));
                                                                    try {
                                                                        Object objA = bq.a(jsonReader);
                                                                        try {
                                                                            jsonReader.close();
                                                                        } catch (IOException e11) {
                                                                            bq.f18608a.logp(Level.WARNING, "io.grpc.internal.JsonParser", "parse", "Failed to close", (Throwable) e11);
                                                                        }
                                                                        if (!(objA instanceof List)) {
                                                                            throw new ClassCastException("wrong type ".concat(String.valueOf(objA)));
                                                                        }
                                                                        List list2 = (List) objA;
                                                                        br.j(list2);
                                                                        arrayList2.addAll(list2);
                                                                    } catch (Throwable th5) {
                                                                        try {
                                                                            jsonReader.close();
                                                                            throw th5;
                                                                        } catch (IOException e12) {
                                                                            bq.f18608a.logp(Level.WARNING, "io.grpc.internal.JsonParser", "parse", "Failed to close", (Throwable) e12);
                                                                            throw th5;
                                                                        }
                                                                    }
                                                                } else {
                                                                    ai.f18512a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "parseTxtResults", "Ignoring non service config {0}", new Object[]{str3});
                                                                }
                                                            }
                                                            Map map = null;
                                                            for (Map map2 : arrayList2) {
                                                                try {
                                                                    for (Map.Entry entry : map2.entrySet()) {
                                                                        com.google.android.libraries.navigation.internal.ya.ca.b(ai.f18513b.contains(entry.getKey()), "Bad key: %s", entry);
                                                                    }
                                                                    List listH2 = br.h(map2, "clientLanguage");
                                                                    if (listH2 == null || listH2.isEmpty()) {
                                                                        dB = br.b(map2, "percentage");
                                                                        if (dB == null) {
                                                                            listH = br.h(map2, "clientHostname");
                                                                            if (listH != null && !listH.isEmpty()) {
                                                                                it = listH.iterator();
                                                                                while (true) {
                                                                                    if (!it.hasNext()) {
                                                                                        map = null;
                                                                                    } else if (((String) it.next()).equals(strE)) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            mapI = br.i(map2, "serviceConfig");
                                                                            if (mapI != null) {
                                                                                throw new com.google.android.libraries.navigation.internal.ya.cb(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                                                            }
                                                                            map = mapI;
                                                                        } else {
                                                                            iIntValue = dB.intValue();
                                                                            if (iIntValue >= 0 || iIntValue > 100) {
                                                                                z12 = false;
                                                                            } else {
                                                                                z12 = true;
                                                                            }
                                                                            com.google.android.libraries.navigation.internal.ya.ca.b(z12, "Bad percentage: %s", dB);
                                                                            if (random.nextInt(100) >= iIntValue) {
                                                                                listH = br.h(map2, "clientHostname");
                                                                                if (listH != null) {
                                                                                    it = listH.iterator();
                                                                                    while (true) {
                                                                                        if (!it.hasNext()) {
                                                                                            if (((String) it.next()).equals(strE)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                mapI = br.i(map2, "serviceConfig");
                                                                                if (mapI != null) {
                                                                                    throw new com.google.android.libraries.navigation.internal.ya.cb(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                                                                }
                                                                                map = mapI;
                                                                            }
                                                                            map = null;
                                                                        }
                                                                    } else {
                                                                        Iterator it3 = listH2.iterator();
                                                                        while (true) {
                                                                            if (it3.hasNext()) {
                                                                                if ("java".equalsIgnoreCase((String) it3.next())) {
                                                                                    dB = br.b(map2, "percentage");
                                                                                    if (dB == null) {
                                                                                        listH = br.h(map2, "clientHostname");
                                                                                        if (listH != null) {
                                                                                            it = listH.iterator();
                                                                                            while (true) {
                                                                                                if (!it.hasNext()) {
                                                                                                    if (((String) it.next()).equals(strE)) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        mapI = br.i(map2, "serviceConfig");
                                                                                        if (mapI != null) {
                                                                                            throw new com.google.android.libraries.navigation.internal.ya.cb(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                                                                        }
                                                                                        map = mapI;
                                                                                    } else {
                                                                                        iIntValue = dB.intValue();
                                                                                        if (iIntValue >= 0) {
                                                                                            z12 = false;
                                                                                        } else {
                                                                                            z12 = false;
                                                                                        }
                                                                                        com.google.android.libraries.navigation.internal.ya.ca.b(z12, "Bad percentage: %s", dB);
                                                                                        if (random.nextInt(100) >= iIntValue) {
                                                                                            listH = br.h(map2, "clientHostname");
                                                                                            if (listH != null) {
                                                                                                it = listH.iterator();
                                                                                                while (true) {
                                                                                                    if (!it.hasNext()) {
                                                                                                        if (((String) it.next()).equals(strE)) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            mapI = br.i(map2, "serviceConfig");
                                                                                            if (mapI != null) {
                                                                                                throw new com.google.android.libraries.navigation.internal.ya.cb(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                                                                            }
                                                                                            map = mapI;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            map = null;
                                                                        }
                                                                    }
                                                                    if (map != null) {
                                                                        break;
                                                                    }
                                                                } catch (RuntimeException e13) {
                                                                    bsVar3 = new com.google.android.libraries.navigation.internal.aer.bs(com.google.android.libraries.navigation.internal.aer.cl.f18430c.b("failed to pick service config choice").a(e13));
                                                                }
                                                            }
                                                            bsVar3 = map == null ? null : new com.google.android.libraries.navigation.internal.aer.bs(map);
                                                        } catch (IOException e14) {
                                                            e = e14;
                                                            bsVar3 = new com.google.android.libraries.navigation.internal.aer.bs(com.google.android.libraries.navigation.internal.aer.cl.f18430c.b("failed to parse TXT records").a(e));
                                                        }
                                                    } catch (RuntimeException e15) {
                                                        e = e15;
                                                        bsVar3 = new com.google.android.libraries.navigation.internal.aer.bs(com.google.android.libraries.navigation.internal.aer.cl.f18430c.b("failed to parse TXT records").a(e));
                                                    }
                                                    if (bsVar3 != null) {
                                                        com.google.android.libraries.navigation.internal.aer.cl clVar2 = bsVar3.f18388a;
                                                        bsVar2 = clVar2 != null ? new com.google.android.libraries.navigation.internal.aer.bs(clVar2) : aiVar3.f18531p.a((Map) bsVar3.f18389b);
                                                        z11 = true;
                                                    } else {
                                                        z11 = true;
                                                        bsVar2 = null;
                                                    }
                                                    str = null;
                                                    z10 = z11;
                                                }
                                                acVar2.f18505c = bsVar2;
                                                z8 = z10;
                                            } else {
                                                z8 = true;
                                                str = null;
                                            }
                                        } catch (Exception e16) {
                                            e = e16;
                                            z7 = true;
                                            str = null;
                                            exc2 = e;
                                            z9 = z7;
                                            acVar2.f18503a = com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host ".concat(String.valueOf(aiVar3.f18525j))).a(exc2);
                                            z8 = z9;
                                            clVar = acVar2.f18503a;
                                            if (clVar != null) {
                                                this.f18511b.a(clVar);
                                                if (acVar2.f18503a == null) {
                                                    r13 = z8 ? 1 : 0;
                                                } else {
                                                    r13 = str;
                                                }
                                                ai aiVar7 = this.f18510a;
                                                aeVar = new ae(this, r13);
                                                cpVar = aiVar7.f18528m;
                                            } else {
                                                list = acVar2.f18504b;
                                                if (list != null) {
                                                    bvVar.f18390a = list;
                                                }
                                                bsVar = acVar2.f18505c;
                                                if (bsVar != null) {
                                                    bvVar.f18392c = bsVar;
                                                }
                                                acVar = acVar2;
                                                r10 = z8;
                                                this.f18511b.b(bvVar.a());
                                                r11 = r10;
                                                if (acVar == null) {
                                                    r12 = str;
                                                } else {
                                                    r12 = str;
                                                }
                                                ai aiVar8 = this.f18510a;
                                                aeVar = new ae(this, r12);
                                                cpVar = aiVar8.f18528m;
                                            }
                                            cpVar.execute(aeVar);
                                        }
                                        try {
                                            clVar = acVar2.f18503a;
                                            if (clVar != null) {
                                                this.f18511b.a(clVar);
                                                if (acVar2.f18503a == null) {
                                                    r13 = z8 ? 1 : 0;
                                                } else {
                                                    r13 = str;
                                                }
                                                ai aiVar9 = this.f18510a;
                                                aeVar = new ae(this, r13);
                                                cpVar = aiVar9.f18528m;
                                            } else {
                                                list = acVar2.f18504b;
                                                if (list != null) {
                                                    bvVar.f18390a = list;
                                                }
                                                bsVar = acVar2.f18505c;
                                                if (bsVar != null) {
                                                    bvVar.f18392c = bsVar;
                                                }
                                                acVar = acVar2;
                                                r10 = z8;
                                            }
                                        } catch (IOException e17) {
                                            iOException = e17;
                                            acVar = acVar2;
                                            r10 = z8;
                                            this.f18511b.a(com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host " + this.f18510a.f18525j).a(iOException));
                                            r11 = r10;
                                            if (acVar == null) {
                                                r12 = str;
                                            } else {
                                                r12 = str;
                                            }
                                            ai aiVar10 = this.f18510a;
                                            aeVar = new ae(this, r12);
                                            cpVar = aiVar10.f18528m;
                                            cpVar.execute(aeVar);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            acVar = acVar2;
                                            r8 = z8;
                                            if (acVar == null) {
                                                r9 = str;
                                            } else {
                                                r9 = str;
                                            }
                                            this.f18510a.f18528m.execute(new ae(this, r9));
                                            throw th;
                                        }
                                        cpVar.execute(aeVar);
                                    } catch (Exception e18) {
                                        z6 = true;
                                        str = null;
                                        try {
                                            com.google.android.libraries.navigation.internal.ya.bx.c(e18);
                                            throw new RuntimeException(e18);
                                        } catch (Throwable th7) {
                                            exc = e18;
                                            th2 = th7;
                                            if (exc != null) {
                                                throw th2;
                                            }
                                            try {
                                                ai.f18512a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveAddresses", "Address resolution failure", (Throwable) exc);
                                                throw th2;
                                            } catch (Exception e19) {
                                                e = e19;
                                                z7 = z6;
                                                exc2 = e;
                                                z9 = z7;
                                                acVar2.f18503a = com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host ".concat(String.valueOf(aiVar3.f18525j))).a(exc2);
                                                z8 = z9;
                                                clVar = acVar2.f18503a;
                                                if (clVar != null) {
                                                    this.f18511b.a(clVar);
                                                    if (acVar2.f18503a == null) {
                                                        r13 = z8 ? 1 : 0;
                                                    } else {
                                                        r13 = str;
                                                    }
                                                    ai aiVar11 = this.f18510a;
                                                    aeVar = new ae(this, r13);
                                                    cpVar = aiVar11.f18528m;
                                                } else {
                                                    list = acVar2.f18504b;
                                                    if (list != null) {
                                                        bvVar.f18390a = list;
                                                    }
                                                    bsVar = acVar2.f18505c;
                                                    if (bsVar != null) {
                                                        bvVar.f18392c = bsVar;
                                                    }
                                                    acVar = acVar2;
                                                    r10 = z8;
                                                    this.f18511b.b(bvVar.a());
                                                    r11 = r10;
                                                    if (acVar == null) {
                                                        r12 = str;
                                                    } else {
                                                        r12 = str;
                                                    }
                                                    ai aiVar12 = this.f18510a;
                                                    aeVar = new ae(this, r12);
                                                    cpVar = aiVar12.f18528m;
                                                }
                                                cpVar.execute(aeVar);
                                            }
                                            e = e19;
                                            z7 = z6;
                                            exc2 = e;
                                            z9 = z7;
                                            acVar2.f18503a = com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host ".concat(String.valueOf(aiVar3.f18525j))).a(exc2);
                                            z8 = z9;
                                            clVar = acVar2.f18503a;
                                            if (clVar != null) {
                                                this.f18511b.a(clVar);
                                                if (acVar2.f18503a == null) {
                                                    r13 = z8 ? 1 : 0;
                                                } else {
                                                    r13 = str;
                                                }
                                                ai aiVar13 = this.f18510a;
                                                aeVar = new ae(this, r13);
                                                cpVar = aiVar13.f18528m;
                                            } else {
                                                list = acVar2.f18504b;
                                                if (list != null) {
                                                    bvVar.f18390a = list;
                                                }
                                                bsVar = acVar2.f18505c;
                                                if (bsVar != null) {
                                                    bvVar.f18392c = bsVar;
                                                }
                                                acVar = acVar2;
                                                r10 = z8;
                                                this.f18511b.b(bvVar.a());
                                                r11 = r10;
                                                if (acVar == null) {
                                                    r12 = str;
                                                } else {
                                                    r12 = str;
                                                }
                                                ai aiVar14 = this.f18510a;
                                                aeVar = new ae(this, r12);
                                                cpVar = aiVar14.f18528m;
                                            }
                                            cpVar.execute(aeVar);
                                        }
                                    } catch (Throwable th8) {
                                        z6 = true;
                                        str = null;
                                        th2 = th8;
                                        exc = null;
                                        if (exc != null) {
                                            throw th2;
                                        }
                                        ai.f18512a.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveAddresses", "Address resolution failure", (Throwable) exc);
                                        throw th2;
                                        e = e19;
                                        z7 = z6;
                                        exc2 = e;
                                        z9 = z7;
                                        acVar2.f18503a = com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host ".concat(String.valueOf(aiVar3.f18525j))).a(exc2);
                                        z8 = z9;
                                        clVar = acVar2.f18503a;
                                        if (clVar != null) {
                                            this.f18511b.a(clVar);
                                            if (acVar2.f18503a == null) {
                                                r13 = z8 ? 1 : 0;
                                            } else {
                                                r13 = str;
                                            }
                                            ai aiVar15 = this.f18510a;
                                            aeVar = new ae(this, r13);
                                            cpVar = aiVar15.f18528m;
                                        } else {
                                            list = acVar2.f18504b;
                                            if (list != null) {
                                                bvVar.f18390a = list;
                                            }
                                            bsVar = acVar2.f18505c;
                                            if (bsVar != null) {
                                                bvVar.f18392c = bsVar;
                                            }
                                            acVar = acVar2;
                                            r10 = z8;
                                            this.f18511b.b(bvVar.a());
                                            r11 = r10;
                                            if (acVar == null) {
                                                r12 = str;
                                            } else {
                                                r12 = str;
                                            }
                                            ai aiVar16 = this.f18510a;
                                            aeVar = new ae(this, r12);
                                            cpVar = aiVar16.f18528m;
                                        }
                                        cpVar.execute(aeVar);
                                    }
                                } catch (IOException e20) {
                                    e = e20;
                                    iOException = e;
                                    r7 = r14;
                                    acVar = null;
                                    r10 = r7;
                                    this.f18511b.a(com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host " + this.f18510a.f18525j).a(iOException));
                                    r11 = r10;
                                    if (acVar == null) {
                                        r12 = str;
                                    } else {
                                        r12 = str;
                                    }
                                    ai aiVar17 = this.f18510a;
                                    aeVar = new ae(this, r12);
                                    cpVar = aiVar17.f18528m;
                                    cpVar.execute(aeVar);
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                th = th;
                                r6 = r14;
                                acVar = null;
                                r8 = r6;
                                if (acVar == null) {
                                    r9 = str;
                                } else {
                                    r9 = str;
                                }
                                this.f18510a.f18528m.execute(new ae(this, r9));
                                throw th;
                            }
                        }
                        if (logger.isLoggable(level)) {
                            logger.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Using proxy address " + zVar.toString());
                        }
                        bvVar.f18390a = Collections.singletonList(zVar);
                        r10 = 1;
                        str = null;
                        acVar = null;
                        this.f18511b.b(bvVar.a());
                        r11 = r10;
                    } catch (IOException e21) {
                        iOException = e21;
                        r10 = r10;
                        this.f18511b.a(com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("Unable to resolve host " + this.f18510a.f18525j).a(iOException));
                        r11 = r10;
                    }
                    if (acVar == null && acVar.f18503a == null) {
                        r12 = r11;
                    } else {
                        r12 = str;
                    }
                    ai aiVar18 = this.f18510a;
                    aeVar = new ae(this, r12);
                    cpVar = aiVar18.f18528m;
                    cpVar.execute(aeVar);
                } catch (Throwable th10) {
                    th = th10;
                    r8 = r10;
                    if (acVar == null) {
                        r9 = str;
                    } else {
                        r9 = str;
                    }
                    this.f18510a.f18528m.execute(new ae(this, r9));
                    throw th;
                }
            } catch (IOException e22) {
                e = e22;
                r14 = 1;
            }
        } catch (Throwable th11) {
            th = th11;
            r14 = 1;
        }
    }
}
