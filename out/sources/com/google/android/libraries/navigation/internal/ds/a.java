package com.google.android.libraries.navigation.internal.ds;

import android.content.SharedPreferences;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adm.c;
import com.google.android.libraries.navigation.internal.fz.h;
import com.google.android.libraries.navigation.internal.hi.d;
import com.google.android.libraries.navigation.internal.hi.t;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aw;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.dq.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f23137a = h.f24611d.f24613f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f23138b = {"zb", "current_account_id", "current_account_name", "signout_reason", "bk_zb"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f23139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f23140d = new Object();

    public a(d dVar) {
        this.f23139c = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:49:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151  */
    @Override // com.google.android.libraries.navigation.internal.dq.a
    public final com.google.android.libraries.navigation.internal.adm.d a() {
        com.google.android.libraries.navigation.internal.adm.d dVar;
        synchronized (this.f23140d) {
            try {
                d dVar2 = this.f23139c;
                t tVar = y.f25901w;
                dVar = com.google.android.libraries.navigation.internal.adm.d.f15400a;
                SharedPreferences.Editor editorEdit = null;
                com.google.android.libraries.navigation.internal.adm.d dVar3 = (com.google.android.libraries.navigation.internal.adm.d) dVar2.f(tVar, (dg) dVar.H(7), null);
                SharedPreferences sharedPreferencesC = this.f23139c.c();
                String string = sharedPreferencesC.getString("zb", "");
                String string2 = sharedPreferencesC.getString("current_account_id", "");
                if (string2.equals("*")) {
                    string2 = f23137a;
                }
                if (dVar3 != null) {
                    com.google.android.libraries.navigation.internal.adm.b bVar = dVar3.f15403c;
                    if (bVar == null) {
                        bVar = com.google.android.libraries.navigation.internal.adm.b.f15394a;
                    }
                    if (bVar.f15398d.isEmpty() && !string.isEmpty()) {
                        bb bbVar = (bb) dVar3.H(5);
                        bbVar.z(dVar3);
                        c cVar = (c) bbVar;
                        com.google.android.libraries.navigation.internal.adm.b bVar2 = dVar3.f15403c;
                        if (bVar2 == null) {
                            bVar2 = com.google.android.libraries.navigation.internal.adm.b.f15394a;
                        }
                        bb bbVar2 = (bb) bVar2.H(5);
                        bbVar2.z(bVar2);
                        com.google.android.libraries.navigation.internal.adm.a aVar = (com.google.android.libraries.navigation.internal.adm.a) bbVar2;
                        if (!aVar.f15117b.G()) {
                            aVar.x();
                        }
                        com.google.android.libraries.navigation.internal.adm.b bVar3 = (com.google.android.libraries.navigation.internal.adm.b) aVar.f15117b;
                        bVar3.f15396b |= 2;
                        bVar3.f15398d = string;
                        if (!cVar.f15117b.G()) {
                            cVar.x();
                        }
                        com.google.android.libraries.navigation.internal.adm.d dVar4 = (com.google.android.libraries.navigation.internal.adm.d) cVar.f15117b;
                        com.google.android.libraries.navigation.internal.adm.b bVar4 = (com.google.android.libraries.navigation.internal.adm.b) aVar.v();
                        bVar4.getClass();
                        dVar4.f15403c = bVar4;
                        dVar4.f15402b |= 1;
                        dVar = (com.google.android.libraries.navigation.internal.adm.d) cVar.v();
                        editorEdit = sharedPreferencesC.edit();
                        editorEdit.putString(tVar.toString(), this.f23139c.h(dVar));
                    } else if (dVar3 != null) {
                        if (dVar3 != null) {
                            dVar = dVar3;
                        }
                    } else if (dVar3 != null) {
                        dVar = dVar3;
                    }
                } else if (dVar3 != null && (!string.isEmpty() || !string2.isEmpty())) {
                    com.google.android.libraries.navigation.internal.adm.a aVar2 = (com.google.android.libraries.navigation.internal.adm.a) com.google.android.libraries.navigation.internal.adm.b.f15394a.q();
                    if (!string.isEmpty()) {
                        if (!aVar2.f15117b.G()) {
                            aVar2.x();
                        }
                        com.google.android.libraries.navigation.internal.adm.b bVar5 = (com.google.android.libraries.navigation.internal.adm.b) aVar2.f15117b;
                        bVar5.f15396b |= 2;
                        bVar5.f15398d = string;
                    }
                    if (!string2.isEmpty()) {
                        if (!aVar2.f15117b.G()) {
                            aVar2.x();
                        }
                        com.google.android.libraries.navigation.internal.adm.b bVar6 = (com.google.android.libraries.navigation.internal.adm.b) aVar2.f15117b;
                        bVar6.f15396b |= 1;
                        bVar6.f15397c = string2;
                    }
                    c cVar2 = (c) dVar.q();
                    if (!cVar2.f15117b.G()) {
                        cVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.adm.d dVar5 = (com.google.android.libraries.navigation.internal.adm.d) cVar2.f15117b;
                    com.google.android.libraries.navigation.internal.adm.b bVar7 = (com.google.android.libraries.navigation.internal.adm.b) aVar2.v();
                    bVar7.getClass();
                    dVar5.f15403c = bVar7;
                    dVar5.f15402b |= 1;
                    dVar = (com.google.android.libraries.navigation.internal.adm.d) cVar2.v();
                    editorEdit = sharedPreferencesC.edit();
                    editorEdit.putString(tVar.toString(), this.f23139c.h(dVar));
                } else if (dVar3 != null) {
                    dVar = dVar3;
                }
                String[] strArr = f23138b;
                int length = strArr.length;
                for (int i7 = 0; i7 < 5; i7++) {
                    String str = strArr[i7];
                    if (sharedPreferencesC.contains(str)) {
                        if (editorEdit == null) {
                            editorEdit = sharedPreferencesC.edit();
                        }
                        editorEdit.remove(str);
                    }
                }
                if (editorEdit != null) {
                    editorEdit.commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.dq.a
    public final boolean b(an anVar, com.google.android.libraries.navigation.internal.adm.d dVar) {
        synchronized (this.f23140d) {
            try {
                com.google.android.libraries.navigation.internal.adm.d dVarA = a();
                if (!((bi) ((aw) anVar).f39454a).equals(dVarA)) {
                    return false;
                }
                if (dVar.equals(dVarA)) {
                    return true;
                }
                this.f23139c.r(y.f25901w, dVar);
                return this.f23139c.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
