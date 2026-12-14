package com.google.android.libraries.navigation.internal.hi;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.bj;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements SharedPreferences.OnSharedPreferenceChangeListener, com.google.android.libraries.navigation.internal.iy.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f25872c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final fu f25873d = fu.s(y.bp, y.br, y.W, y.V, y.ag, y.al, y.at, y.au, y.am, y.bz, y.by, y.X, y.Y, y.ah, y.ai, y.aj, y.ak, y.an, y.ao, y.ap, y.aq, y.ar, y.bn, y.bo, y.bs, y.bt, y.bu, y.bv, y.bw, y.bx, y.bA, y.bB, y.bF, y.bO);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f25874e = new AtomicBoolean(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f25875b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f25876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.l f25877g = new com.google.android.libraries.navigation.internal.nh.l();

    static {
        Pattern.compile("^([^#$]+)([#$])(.*)$");
    }

    public l(Context context) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GmmSettings.ctor");
        try {
            this.f25875b = context.getSharedPreferences(d.f25857a, 0);
            this.f25876f = context;
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static l A(Context context) {
        l lVar = new l(context);
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GmmSettings.initialize");
        try {
            int iA = lVar.a(y.f25879a, 0);
            if (iA != 17) {
                SharedPreferences sharedPreferences = lVar.f25875b;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (iA < 4) {
                    editorEdit.clear();
                }
                if (iA < 5 && !lVar.j(y.S, al.class).isEmpty()) {
                    editorEdit.putBoolean(y.T.toString(), true);
                }
                if (iA >= 4 && iA < 6) {
                    editorEdit.putBoolean(y.aa.toString(), !sharedPreferences.getBoolean(y.Z.toString(), true));
                }
                if (iA < 8) {
                    editorEdit.remove(y.aV.toString());
                    editorEdit.remove(y.aW.toString());
                }
                if (iA < 9) {
                    editorEdit.remove(y.f25903y.toString());
                    editorEdit.remove(y.ac.toString());
                    editorEdit.remove(y.ad.toString());
                    editorEdit.remove(y.ae.toString());
                    editorEdit.remove(y.af.toString());
                }
                if (iA < 10) {
                    editorEdit.remove(y.bq.toString());
                }
                if (iA < 11) {
                    editorEdit.remove(y.av.toString());
                }
                if (iA < 12) {
                    editorEdit.remove(y.aX.toString());
                    editorEdit.remove(y.aY.toString());
                }
                if (iA < 13) {
                    editorEdit.remove(y.bE.toString());
                }
                if (iA < 14) {
                    nj njVarListIterator = f25873d.listIterator();
                    while (njVarListIterator.hasNext()) {
                        editorEdit.remove(((y) njVarListIterator.next()).toString());
                    }
                }
                if (iA < 15) {
                    editorEdit.remove(y.bm.toString());
                }
                if (iA < 16) {
                    editorEdit.remove(y.aD.toString());
                }
                if (iA < 17) {
                    editorEdit.remove(y.bV.toString());
                    editorEdit.remove(y.bW.toString());
                    editorEdit.remove(y.bX.toString());
                    editorEdit.remove(y.bY.toString());
                    editorEdit.remove(y.bZ.toString());
                }
                editorEdit.apply();
                sharedPreferences.edit().putInt(y.f25879a.toString(), 17).apply();
            }
            lVar.f25875b.registerOnSharedPreferenceChangeListener(lVar);
            if (dVarB != null) {
                Trace.endSection();
            }
            return lVar;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private final com.google.android.libraries.navigation.internal.nh.m D(y yVar, final br brVar) {
        final String str = yVar.cj;
        return yVar.a() ? this.f25877g.a(str, new br() { // from class: com.google.android.libraries.navigation.internal.hi.g
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return this.f25862a.f25875b.contains(str) ? an.h(brVar.a()) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
            }
        }) : this.f25877g.a(str, new br() { // from class: com.google.android.libraries.navigation.internal.hi.h
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return com.google.android.libraries.navigation.internal.ya.a.f39427a;
            }
        });
    }

    private static Enum E(Class cls, String str, Enum r6) {
        if (aq.c(str)) {
            return r6;
        }
        try {
            return Enum.valueOf(cls, str);
        } catch (ClassCastException | IllegalArgumentException unused) {
            return r6;
        }
    }

    private final String F(String str, String str2) {
        return B(str, str2);
    }

    final String B(String str, String str2) {
        if (y.b(str)) {
            try {
                return this.f25875b.getString(str, str2);
            } catch (ClassCastException unused) {
            }
        }
        return str2;
    }

    final void C(String str, String str2) {
        if (y.b(str)) {
            this.f25875b.edit().putString(str, str2).apply();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final int a(r rVar, int i7) {
        String str = rVar.cj;
        if (!y.b(str)) {
            return i7;
        }
        try {
            return this.f25875b.getInt(str, i7);
        } catch (ClassCastException unused) {
            return i7;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final long b(s sVar, long j7) {
        String str = sVar.cj;
        if (!y.b(str)) {
            return j7;
        }
        try {
            return this.f25875b.getLong(str, j7);
        } catch (ClassCastException unused) {
            return j7;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final SharedPreferences c() {
        return this.f25875b;
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final com.google.android.libraries.navigation.internal.nh.m d(final n nVar) {
        return D(nVar, new br() { // from class: com.google.android.libraries.navigation.internal.hi.j
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(this.f25867a.x(nVar, false));
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final com.google.android.libraries.navigation.internal.nh.m e(final o oVar, final Class cls) {
        return D(oVar, new br() { // from class: com.google.android.libraries.navigation.internal.hi.e
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return this.f25858a.g(oVar, cls, null);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final cy f(t tVar, dg dgVar, cy cyVar) {
        String str = tVar.cj;
        if (y.b(str)) {
            byte[] bArrDecode = null;
            String strB = B(str, null);
            if (strB != null) {
                try {
                    bArrDecode = Base64.decode(strB, 0);
                } catch (IllegalArgumentException unused) {
                }
            }
            cy cyVarA = com.google.android.libraries.navigation.internal.ht.a.a(bArrDecode, dgVar);
            if (cyVarA != null) {
                return cyVarA;
            }
        }
        return cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final Enum g(o oVar, Class cls, Enum r6) {
        return oVar.a() ? E(cls, F(oVar.cj, null), r6) : r6;
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final String h(cy cyVar) {
        if (cyVar == null) {
            return null;
        }
        return Base64.encodeToString(cyVar.m(), 0);
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final String i(u uVar, String str) {
        return F(uVar.cj, str);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final EnumSet j(p pVar, Class cls) {
        fu fuVarN;
        String str = pVar.cj;
        if (y.b(str)) {
            try {
                Set<String> stringSet = this.f25875b.getStringSet(str, null);
                if (stringSet != null) {
                    fuVarN = fu.n(stringSet);
                } else {
                    fuVarN = null;
                }
            } catch (ClassCastException unused) {
            }
        } else {
            fuVarN = null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(cls);
        if (fuVarN != null) {
            Iterator<E> it = fuVarN.iterator();
            while (it.hasNext()) {
                Enum enumE = E(cls, (String) it.next(), null);
                if (enumE != null) {
                    enumSetNoneOf.add(enumE);
                }
            }
        }
        return enumSetNoneOf;
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final List k(v vVar, List list) {
        try {
            String string = vVar.a() ? this.f25875b.getString(vVar.cj, null) : null;
            if (string == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = bj.b(',').g(string).iterator();
            while (it.hasNext()) {
                arrayList.add(new String(Base64.decode((String) it.next(), 0), StandardCharsets.UTF_8));
            }
            if (!arrayList.isEmpty()) {
                arrayList.remove(arrayList.size() - 1);
            }
            return arrayList;
        } catch (ClassCastException | IllegalArgumentException unused) {
            return list;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    @Deprecated
    public final void l(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f25875b.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void m(y yVar) {
        String str = yVar.cj;
        if (y.b(str)) {
            SharedPreferences sharedPreferences = this.f25875b;
            if (sharedPreferences.contains(str)) {
                sharedPreferences.edit().remove(str).apply();
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void n(n nVar, boolean z6) {
        String str = nVar.cj;
        if (y.b(str)) {
            this.f25875b.edit().putBoolean(str, z6).apply();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void o(p pVar, EnumSet enumSet) {
        fu fuVarI;
        if (enumSet == null) {
            fuVarI = null;
        } else {
            fs fsVar = new fs();
            Iterator it = enumSet.iterator();
            while (it.hasNext()) {
                fsVar.c(((Enum) it.next()).name());
            }
            fuVarI = fsVar.i();
        }
        String str = pVar.cj;
        if (y.b(str)) {
            this.f25875b.edit().putStringSet(str, fuVarI).apply();
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (f25874e.get() && str != null) {
            this.f25877g.b(str);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void p(r rVar, int i7) {
        String str = rVar.cj;
        if (y.b(str)) {
            this.f25875b.edit().putInt(str, i7).apply();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void q(s sVar, long j7) {
        String str = sVar.cj;
        if (y.b(str)) {
            this.f25875b.edit().putLong(str, j7).apply();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void r(t tVar, cy cyVar) {
        C(tVar.cj, h(cyVar));
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void s(u uVar, String str) {
        C(uVar.cj, str);
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void t(v vVar, List list) {
        String string;
        if (vVar.a()) {
            if (list != null) {
                StringBuilder sb = new StringBuilder();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sb.append(Base64.encodeToString(((String) it.next()).getBytes(StandardCharsets.UTF_8), 0));
                    sb.append(',');
                }
                string = sb.toString();
            } else {
                string = null;
            }
            SharedPreferences sharedPreferences = this.f25875b;
            sharedPreferences.edit().putString(vVar.cj, string).apply();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    @Deprecated
    public final void u(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f25875b.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final boolean v(y yVar) {
        return yVar.a() && this.f25875b.contains(yVar.cj);
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final boolean w() {
        return this.f25875b.edit().commit();
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final boolean x(n nVar, boolean z6) {
        String str = nVar.cj;
        try {
            return y.b(str) ? this.f25875b.getBoolean(str, z6) : z6;
        } catch (ClassCastException unused) {
            return z6;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void y() {
        new File(com.google.android.libraries.navigation.internal.hp.f.c(this.f25876f), "camera".concat(".xml"));
        this.f25876f.deleteSharedPreferences("camera");
    }

    @Override // com.google.android.libraries.navigation.internal.hi.d
    public final void z(y[] yVarArr) {
        i iVar = new i(yVarArr);
        if (new File(com.google.android.libraries.navigation.internal.hp.f.c(this.f25876f), "camera".concat(".xml")).exists()) {
            SharedPreferences sharedPreferences = this.f25876f.getSharedPreferences("camera", 0);
            if (!sharedPreferences.getAll().isEmpty()) {
                synchronized (this) {
                    try {
                        k kVar = new k(sharedPreferences, this.f25875b);
                        final String str = iVar.f25865a;
                        y[] yVarArr2 = iVar.f25866b;
                        aa aaVar = new aa(str) { // from class: com.google.android.libraries.navigation.internal.hi.f

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ String f25861a = "Camera_";

                            @Override // com.google.android.libraries.navigation.internal.ya.aa
                            public final Object a(Object obj) {
                                int i7 = l.f25872c;
                                return ((String) obj).substring(this.f25861a.length());
                            }
                        };
                        boolean z6 = false;
                        for (int i7 = 0; i7 < 7; i7++) {
                            y yVar = yVarArr2[i7];
                            ar.k(yVar.toString().startsWith(str));
                            String string = yVar.toString();
                            Object objA = aaVar.a(string);
                            boolean z7 = true;
                            if (kVar.f25869a.contains((String) objA)) {
                                if (yVar instanceof n) {
                                    kVar.f25871c.putBoolean(string, kVar.f25869a.getBoolean((String) objA, false));
                                } else if (yVar instanceof q) {
                                    kVar.f25871c.putFloat(string, kVar.f25869a.getFloat((String) objA, 0.0f));
                                } else if (yVar instanceof r) {
                                    kVar.f25871c.putInt(string, kVar.f25869a.getInt((String) objA, 0));
                                } else if (yVar instanceof s) {
                                    kVar.f25871c.putLong(string, kVar.f25869a.getLong((String) objA, 0L));
                                } else if (yVar instanceof u) {
                                    kVar.f25871c.putString(string, kVar.f25869a.getString((String) objA, null));
                                } else {
                                    if (!(yVar instanceof w)) {
                                        throw new IllegalArgumentException("Illegal key type.");
                                    }
                                    kVar.f25871c.putStringSet(string, kVar.f25869a.getStringSet((String) objA, null));
                                }
                            } else if (kVar.f25870b.contains(string)) {
                                kVar.f25871c.remove(string);
                            } else {
                                z7 = false;
                            }
                            z6 |= z7;
                        }
                        if (z6) {
                            kVar.f25871c.apply();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            y();
        }
    }
}
