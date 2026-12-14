package com.google.android.libraries.navigation.internal.mk;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import android.view.ViewGroup;
import androidx.tracing.Trace;
import com.mapbox.search.result.SearchAddress;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bg f28764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f28765b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cx f28766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final co f28767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ax f28768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MessageQueue f28769f;

    public bb(ax axVar, bg bgVar, cx cxVar, co coVar) {
        this.f28768e = axVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(cxVar);
        this.f28766c = cxVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(coVar);
        this.f28767d = coVar;
        this.f28764a = bgVar;
        Looper mainLooper = Looper.getMainLooper();
        this.f28769f = mainLooper.getQueue();
        new Handler(mainLooper);
    }

    private final void b(ba baVar, ck ckVar) {
        for (com.google.android.libraries.navigation.internal.mp.w wVar : baVar.f28759a) {
            if (wVar != null && wVar.c()) {
                wVar.b(this.f28766c, ckVar);
            }
        }
    }

    private final void c(az azVar) {
        azVar.f28757k = null;
        azVar.f28747a.b();
        azVar.f28748b = null;
        azVar.f28749c.b();
        azVar.f28750d.clear();
        azVar.f28751e = 0;
        azVar.f28752f = null;
        azVar.f28753g = null;
        azVar.f28754h = 0;
        azVar.f28755i = 0;
        azVar.f28756j = null;
        synchronized (this.f28765b) {
            this.f28765b.add(azVar);
        }
    }

    private static final bx d(ba baVar) {
        int i7 = baVar.f28763e;
        return new bx(i7 > 0 ? new bw[i7] : bw.f28803a, null);
    }

    private static final void e(List list, bx bxVar, ck ckVar) {
        Iterator it = list.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.mp.w wVar = (com.google.android.libraries.navigation.internal.mp.w) it.next();
            if (wVar != null && !wVar.c()) {
                bxVar.f28805b[i7] = wVar.d(ckVar);
                i7++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0237 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0279  */
    /* JADX WARN: Code duplicated, block: B:136:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0260 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e A[Catch: all -> 0x00c2, TRY_ENTER, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0120  */
    /* JADX WARN: Code duplicated, block: B:59:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x012a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x0176 A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #3 {all -> 0x0169, blocks: (B:68:0x0158, B:75:0x0176), top: B:133:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x018e A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01bc A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01c7 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01cd A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d2 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e5 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f1 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0206 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x020c A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:40:0x00b7, B:42:0x00bb, B:48:0x00c7, B:50:0x00d5, B:51:0x00df, B:60:0x0123, B:64:0x012b, B:79:0x01a2, B:81:0x01bc, B:82:0x01c1, B:84:0x01c7, B:87:0x01cd, B:89:0x01d6, B:88:0x01d2, B:90:0x01dc, B:92:0x01e5, B:94:0x01f1, B:101:0x022f, B:103:0x0237, B:106:0x023c, B:107:0x025f, B:108:0x0260, B:95:0x0206, B:98:0x020c, B:100:0x021c, B:109:0x0263, B:110:0x0272, B:77:0x018a, B:78:0x018e, B:56:0x010e), top: B:128:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0219  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.google.android.libraries.navigation.internal.mk.az] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.google.android.libraries.navigation.internal.mk.bb] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.google.android.libraries.navigation.internal.mp.g, com.google.android.libraries.navigation.internal.mp.i] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final ck a(bt btVar, com.google.android.libraries.navigation.internal.mp.g gVar, ViewGroup viewGroup, boolean z6, View view, bk bkVar, boolean z7, com.google.android.libraries.navigation.internal.mp.j jVar) {
        cd cdVarB;
        az azVar;
        com.google.android.libraries.navigation.internal.mp.y yVar;
        ?? r14;
        Throwable th;
        ?? r6;
        View viewA;
        boolean z8;
        bx bxVarD;
        by byVar;
        int i7;
        ck ckVar;
        az azVar2;
        boolean z9;
        int size;
        ?? r7;
        ?? r12;
        ck ckVarA;
        com.google.android.libraries.navigation.internal.mp.i iVar;
        int i8;
        View childAt;
        ck ckVarA2;
        ?? r8;
        int id;
        List list;
        int size2;
        Object[] objArr;
        ay ayVar = new ay(btVar, gVar);
        if (ce.c()) {
            bt btVar2 = ayVar.f28745a;
            com.google.android.libraries.navigation.internal.mp.g gVar2 = ayVar.f28746b;
            com.google.android.libraries.navigation.internal.wo.b bVarC = com.google.android.libraries.navigation.internal.wo.b.c("CurvularInflater.inflateInternal ", btVar2.f28802e.f28771a);
            if (gVar2 instanceof com.google.android.libraries.navigation.internal.mp.e) {
                bVarC = com.google.android.libraries.navigation.internal.wo.b.a(bVarC, com.google.android.libraries.navigation.internal.wo.b.c(SearchAddress.SEPARATOR, ((com.google.android.libraries.navigation.internal.mp.e) gVar2).f28964a));
            }
            cdVarB = ce.b(bVarC.f38794a);
        } else {
            cdVarB = null;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new IllegalStateException("Curvular inflation must only be done from the UI Thread. The current thread is " + String.valueOf(Thread.currentThread()));
            }
            synchronized (this.f28765b) {
                try {
                    if (this.f28765b.isEmpty()) {
                        azVar = new az();
                    } else {
                        List list2 = this.f28765b;
                        azVar = (az) list2.remove(list2.size() - 1);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            az azVar3 = azVar;
            azVar3.f28757k = gVar;
            azVar3.f28751e = gVar.b();
            azVar3.f28748b = jVar == null ? null : jVar.f28973b;
            azVar3.b(gVar.f28970c, false);
            boolean z10 = true;
            if (jVar != null) {
                azVar3.b(jVar.f28970c, true);
            }
            if (azVar3.f28756j != null) {
                azVar3.f28747a.a();
                if (azVar3.c()) {
                    azVar3.f28749c.a();
                }
            }
            if (view != null || bkVar != null) {
                yVar = null;
                if (yVar != null) {
                    list = azVar3.f28747a.f28761c;
                    com.google.android.libraries.navigation.internal.mp.m[] mVarArr = yVar.f28994b;
                    size2 = list.size();
                    objArr = mVarArr;
                    if (size2 != 0) {
                        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) com.google.android.libraries.navigation.internal.mp.m.class, size2);
                        list.toArray(objArr2);
                        objArr = objArr2;
                    }
                    by byVar2 = yVar.f28993a;
                    com.google.android.libraries.navigation.internal.mp.h hVar = new com.google.android.libraries.navigation.internal.mp.h(gVar, z7, jVar, (com.google.android.libraries.navigation.internal.mp.m[]) objArr);
                    hVar.f(ch.c(e.VIEW_STUB_STUB_IF, byVar2));
                    ckVarA = a(btVar, hVar, viewGroup, z6, null, null, z7, jVar);
                    c(azVar3);
                } else {
                    if (view != null) {
                        viewA = view;
                    } else {
                        r6 = z6;
                        viewA = gVar.a(this.f28767d, azVar3.f28755i, azVar3.f28753g, viewGroup, r6);
                    }
                    if (view != null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (ck.j(viewA) == null) {
                        z10 = false;
                    }
                    com.google.android.libraries.navigation.internal.ya.ar.k(z10);
                    bxVarD = d(azVar3.f28747a);
                    byVar = azVar3.f28748b;
                    try {
                        if (byVar != null) {
                            try {
                                az azVar4 = azVar3;
                                an anVar = new an(viewA, this.f28768e, d(azVar3.f28749c), byVar, bxVarD, azVar3.a(), btVar, azVar3.f28751e, z8);
                                e(azVar4.f28749c.f28759a, anVar.f28732a, anVar);
                                i7 = -1;
                                ckVar = anVar;
                                azVar2 = azVar4;
                                z9 = false;
                                r6 = azVar4;
                            } catch (Throwable th3) {
                                th = th3;
                                r14 = azVar3;
                            }
                        } else {
                            if (z7) {
                                ax axVar = this.f28768e;
                                cc ccVarA = azVar3.a();
                                int i9 = azVar3.f28751e;
                                i7 = -1;
                                azVar2 = azVar3;
                                cc ccVar = ccVarA;
                                z9 = false;
                                ckVar = new cb(viewA, axVar, bxVarD, ccVar, btVar, i9, z8);
                                r6 = ccVar;
                            } else {
                                i7 = -1;
                                azVar2 = azVar3;
                                z9 = false;
                                ckVar = new ck(viewA, this.f28768e, bxVarD, azVar2.a(), btVar, z8);
                            }
                            e(azVar2.f28747a.f28759a, ckVar.f28818d, ckVar);
                            viewA.setTag(R.drawable.background_mutcd_outer_layout, ckVar);
                            b(azVar2.f28747a, ckVar);
                            if (azVar2.c()) {
                                b(azVar2.f28749c, ckVar);
                            }
                            if (viewA.getId() == i7 && azVar2.f28752f == null) {
                                if (bkVar == null) {
                                    id = View.generateViewId();
                                } else {
                                    id = bkVar.getId();
                                }
                                viewA.setId(id);
                                viewA.setSaveEnabled(z9);
                            }
                            size = azVar2.f28750d.size();
                            r7 = z9;
                            for (r12 = z9; r12 < size; r12++) {
                                iVar = (com.google.android.libraries.navigation.internal.mp.i) azVar2.f28750d.get(r12);
                                if (iVar instanceof com.google.android.libraries.navigation.internal.mp.j) {
                                    com.google.android.libraries.navigation.internal.mp.j jVar2 = (com.google.android.libraries.navigation.internal.mp.j) iVar;
                                    ckVarA2 = this.f28768e.l().a(jVar2.f28972a, (ViewGroup) viewA, true, false, jVar2);
                                    r8 = r7;
                                } else {
                                    if (iVar instanceof com.google.android.libraries.navigation.internal.mp.g) {
                                        throw new com.google.android.libraries.navigation.internal.ya.cb("Internal error, child type not supported: ".concat(String.valueOf(iVar)));
                                    }
                                    if (view != null) {
                                        int i10 = (r7 == true ? 1 : 0) + 1;
                                        childAt = ((ViewGroup) view).getChildAt(r7 == true ? 1 : 0);
                                        i8 = i10;
                                    } else {
                                        i8 = r7 == true ? 1 : 0;
                                        childAt = null;
                                    }
                                    ckVarA2 = a(btVar, (com.google.android.libraries.navigation.internal.mp.g) iVar, (ViewGroup) viewA, true, childAt, null, false, null);
                                    r8 = i8;
                                }
                                if (ckVarA2.f28817c.getParent() == null && !(viewA instanceof ViewGroup)) {
                                    throw new com.google.android.libraries.navigation.internal.mn.a("Could not add child View to View of type " + viewA.getClass().getName() + " - this is not a ViewGroup. Check your brackets. You may be including a member of a ViewGroup in a previous member.");
                                }
                                r7 = r8;
                            }
                            c(azVar2);
                            ckVarA = ckVar;
                        }
                        e(azVar2.f28747a.f28759a, ckVar.f28818d, ckVar);
                        viewA.setTag(R.drawable.background_mutcd_outer_layout, ckVar);
                        b(azVar2.f28747a, ckVar);
                        if (azVar2.c()) {
                            b(azVar2.f28749c, ckVar);
                        }
                        if (viewA.getId() == i7) {
                            if (bkVar == null) {
                                id = View.generateViewId();
                            } else {
                                id = bkVar.getId();
                            }
                            viewA.setId(id);
                            viewA.setSaveEnabled(z9);
                        }
                        size = azVar2.f28750d.size();
                        r7 = z9;
                        while (r12 < size) {
                            iVar = (com.google.android.libraries.navigation.internal.mp.i) azVar2.f28750d.get(r12);
                            if (iVar instanceof com.google.android.libraries.navigation.internal.mp.j) {
                                com.google.android.libraries.navigation.internal.mp.j jVar3 = (com.google.android.libraries.navigation.internal.mp.j) iVar;
                                ckVarA2 = this.f28768e.l().a(jVar3.f28972a, (ViewGroup) viewA, true, false, jVar3);
                                r8 = r7;
                            } else {
                                if (iVar instanceof com.google.android.libraries.navigation.internal.mp.g) {
                                    throw new com.google.android.libraries.navigation.internal.ya.cb("Internal error, child type not supported: ".concat(String.valueOf(iVar)));
                                }
                                if (view != null) {
                                    int i11 = (r7 == true ? 1 : 0) + 1;
                                    childAt = ((ViewGroup) view).getChildAt(r7 == true ? 1 : 0);
                                    i8 = i11;
                                } else {
                                    i8 = r7 == true ? 1 : 0;
                                    childAt = null;
                                }
                                ckVarA2 = a(btVar, (com.google.android.libraries.navigation.internal.mp.g) iVar, (ViewGroup) viewA, true, childAt, null, false, null);
                                r8 = i8;
                            }
                            if (ckVarA2.f28817c.getParent() == null) {
                                throw new com.google.android.libraries.navigation.internal.mn.a("Could not add child View to View of type " + viewA.getClass().getName() + " - this is not a ViewGroup. Check your brackets. You may be including a member of a ViewGroup in a previous member.");
                            }
                            r7 = r8;
                        }
                        c(azVar2);
                        ckVarA = ckVar;
                    } catch (Throwable th4) {
                        th = th4;
                        r14 = r6;
                    }
                }
                if (cdVarB != null) {
                    Trace.endSection();
                }
                return ckVarA;
            }
            try {
                if ((gVar instanceof com.google.android.libraries.navigation.internal.mp.h) || (yVar = azVar3.f28756j) == null) {
                    yVar = null;
                }
                if (yVar != null) {
                    list = azVar3.f28747a.f28761c;
                    com.google.android.libraries.navigation.internal.mp.m[] mVarArr2 = yVar.f28994b;
                    size2 = list.size();
                    objArr = mVarArr2;
                    if (size2 != 0) {
                        Object[] objArr3 = (Object[]) Array.newInstance((Class<?>) com.google.android.libraries.navigation.internal.mp.m.class, size2);
                        list.toArray(objArr3);
                        objArr = objArr3;
                    }
                    by byVar3 = yVar.f28993a;
                    com.google.android.libraries.navigation.internal.mp.h hVar2 = new com.google.android.libraries.navigation.internal.mp.h(gVar, z7, jVar, (com.google.android.libraries.navigation.internal.mp.m[]) objArr);
                    hVar2.f(ch.c(e.VIEW_STUB_STUB_IF, byVar3));
                    ckVarA = a(btVar, hVar2, viewGroup, z6, null, null, z7, jVar);
                    c(azVar3);
                } else {
                    if (view != null) {
                        viewA = view;
                    } else {
                        r6 = z6;
                        viewA = gVar.a(this.f28767d, azVar3.f28755i, azVar3.f28753g, viewGroup, r6);
                    }
                    if (view != null) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (ck.j(viewA) == null) {
                        z10 = false;
                    }
                    com.google.android.libraries.navigation.internal.ya.ar.k(z10);
                    bxVarD = d(azVar3.f28747a);
                    byVar = azVar3.f28748b;
                    if (byVar != null) {
                        az azVar5 = azVar3;
                        an anVar2 = new an(viewA, this.f28768e, d(azVar3.f28749c), byVar, bxVarD, azVar3.a(), btVar, azVar3.f28751e, z8);
                        e(azVar5.f28749c.f28759a, anVar2.f28732a, anVar2);
                        i7 = -1;
                        ckVar = anVar2;
                        azVar2 = azVar5;
                        z9 = false;
                        r6 = azVar5;
                    } else {
                        if (z7) {
                            ax axVar2 = this.f28768e;
                            cc ccVarA2 = azVar3.a();
                            int i12 = azVar3.f28751e;
                            i7 = -1;
                            azVar2 = azVar3;
                            cc ccVar2 = ccVarA2;
                            z9 = false;
                            ckVar = new cb(viewA, axVar2, bxVarD, ccVar2, btVar, i12, z8);
                            r6 = ccVar2;
                        } else {
                            i7 = -1;
                            azVar2 = azVar3;
                            z9 = false;
                            ckVar = new ck(viewA, this.f28768e, bxVarD, azVar2.a(), btVar, z8);
                        }
                        e(azVar2.f28747a.f28759a, ckVar.f28818d, ckVar);
                        viewA.setTag(R.drawable.background_mutcd_outer_layout, ckVar);
                        b(azVar2.f28747a, ckVar);
                        if (azVar2.c()) {
                            b(azVar2.f28749c, ckVar);
                        }
                        if (viewA.getId() == i7) {
                            if (bkVar == null) {
                                id = View.generateViewId();
                            } else {
                                id = bkVar.getId();
                            }
                            viewA.setId(id);
                            viewA.setSaveEnabled(z9);
                        }
                        size = azVar2.f28750d.size();
                        r7 = z9;
                        while (r12 < size) {
                            iVar = (com.google.android.libraries.navigation.internal.mp.i) azVar2.f28750d.get(r12);
                            if (iVar instanceof com.google.android.libraries.navigation.internal.mp.j) {
                                com.google.android.libraries.navigation.internal.mp.j jVar4 = (com.google.android.libraries.navigation.internal.mp.j) iVar;
                                ckVarA2 = this.f28768e.l().a(jVar4.f28972a, (ViewGroup) viewA, true, false, jVar4);
                                r8 = r7;
                            } else {
                                if (iVar instanceof com.google.android.libraries.navigation.internal.mp.g) {
                                    throw new com.google.android.libraries.navigation.internal.ya.cb("Internal error, child type not supported: ".concat(String.valueOf(iVar)));
                                }
                                if (view != null) {
                                    int i13 = (r7 == true ? 1 : 0) + 1;
                                    childAt = ((ViewGroup) view).getChildAt(r7 == true ? 1 : 0);
                                    i8 = i13;
                                } else {
                                    i8 = r7 == true ? 1 : 0;
                                    childAt = null;
                                }
                                ckVarA2 = a(btVar, (com.google.android.libraries.navigation.internal.mp.g) iVar, (ViewGroup) viewA, true, childAt, null, false, null);
                                r8 = i8;
                            }
                            if (ckVarA2.f28817c.getParent() == null) {
                                throw new com.google.android.libraries.navigation.internal.mn.a("Could not add child View to View of type " + viewA.getClass().getName() + " - this is not a ViewGroup. Check your brackets. You may be including a member of a ViewGroup in a previous member.");
                            }
                            r7 = r8;
                        }
                        c(azVar2);
                        ckVarA = ckVar;
                    }
                    e(azVar2.f28747a.f28759a, ckVar.f28818d, ckVar);
                    viewA.setTag(R.drawable.background_mutcd_outer_layout, ckVar);
                    b(azVar2.f28747a, ckVar);
                    if (azVar2.c()) {
                        b(azVar2.f28749c, ckVar);
                    }
                    if (viewA.getId() == i7) {
                        if (bkVar == null) {
                            id = View.generateViewId();
                        } else {
                            id = bkVar.getId();
                        }
                        viewA.setId(id);
                        viewA.setSaveEnabled(z9);
                    }
                    size = azVar2.f28750d.size();
                    r7 = z9;
                    while (r12 < size) {
                        iVar = (com.google.android.libraries.navigation.internal.mp.i) azVar2.f28750d.get(r12);
                        if (iVar instanceof com.google.android.libraries.navigation.internal.mp.j) {
                            com.google.android.libraries.navigation.internal.mp.j jVar5 = (com.google.android.libraries.navigation.internal.mp.j) iVar;
                            ckVarA2 = this.f28768e.l().a(jVar5.f28972a, (ViewGroup) viewA, true, false, jVar5);
                            r8 = r7;
                        } else {
                            if (iVar instanceof com.google.android.libraries.navigation.internal.mp.g) {
                                throw new com.google.android.libraries.navigation.internal.ya.cb("Internal error, child type not supported: ".concat(String.valueOf(iVar)));
                            }
                            if (view != null) {
                                int i14 = (r7 == true ? 1 : 0) + 1;
                                childAt = ((ViewGroup) view).getChildAt(r7 == true ? 1 : 0);
                                i8 = i14;
                            } else {
                                i8 = r7 == true ? 1 : 0;
                                childAt = null;
                            }
                            ckVarA2 = a(btVar, (com.google.android.libraries.navigation.internal.mp.g) iVar, (ViewGroup) viewA, true, childAt, null, false, null);
                            r8 = i8;
                        }
                        if (ckVarA2.f28817c.getParent() == null) {
                            throw new com.google.android.libraries.navigation.internal.mn.a("Could not add child View to View of type " + viewA.getClass().getName() + " - this is not a ViewGroup. Check your brackets. You may be including a member of a ViewGroup in a previous member.");
                        }
                        r7 = r8;
                    }
                    c(azVar2);
                    ckVarA = ckVar;
                }
                if (cdVarB != null) {
                    Trace.endSection();
                }
                return ckVarA;
            } catch (Throwable th5) {
                th = th5;
                r14 = azVar3;
            }
            c(r14);
            throw th;
        } catch (Throwable th6) {
            if (cdVarB == null) {
                throw th6;
            }
            try {
                Trace.endSection();
                throw th6;
            } catch (Throwable th7) {
                th6.addSuppressed(th7);
                throw th6;
            }
        }
    }
}
