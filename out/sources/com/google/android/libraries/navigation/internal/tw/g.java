package com.google.android.libraries.navigation.internal.tw;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.GuardedBy;
import androidx.tracing.Trace;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.aco.bc;
import com.google.android.libraries.navigation.internal.aco.bg;
import com.google.android.libraries.navigation.internal.aco.bh;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bo;
import com.google.android.libraries.navigation.internal.bs.bw;
import com.google.android.libraries.navigation.internal.hp.s;
import com.google.android.libraries.navigation.internal.qi.k;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.bj;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.zp.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f36948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f36949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f36950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f36951d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j f36952f = j.e("com.google.android.libraries.navigation.internal.tw.g");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Application f36953e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f36954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet f36955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HashSet f36956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @GuardedBy("this")
    private Drawable f36957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("this")
    private bo f36958k;

    static {
        int i7 = com.google.android.libraries.navigation.internal.ef.h.J;
        f36948a = i7;
        int i8 = com.google.android.libraries.navigation.internal.ef.h.f23856k;
        f36949b = i8;
        int i9 = com.google.android.libraries.navigation.internal.ef.h.f23846a;
        f36950c = i9;
        f36951d = com.google.android.libraries.navigation.internal.ef.h.f23854i;
        ev evVar = new ev();
        evVar.e(bg.TYPE_TOWARD_NAME, Integer.valueOf(i7));
        evVar.e(bg.TYPE_TOWARD_ROAD_NAME, Integer.valueOf(i7));
        evVar.e(bg.TYPE_TO_ROAD_NAME, Integer.valueOf(i8));
        evVar.e(bg.TYPE_AT_ROAD_NAME, Integer.valueOf(i9));
        evVar.e(bg.TYPE_INTERSECTION, Integer.valueOf(i9));
        evVar.e(bg.TYPE_EXIT_NUMBER, Integer.valueOf(i8));
        evVar.e(bg.TYPE_EXIT_NAME, Integer.valueOf(i8));
        evVar.e(bg.TYPE_FOLLOW_ROAD_NAME, 0);
        evVar.e(bg.TYPE_FROM_ROAD_NAME, 0);
        evVar.e(bg.TYPE_TITLE, Integer.valueOf(i7));
        evVar.e(bg.TYPE_ADDRESS, Integer.valueOf(i7));
        evVar.e(bg.TYPE_TRANSIT_SIGNPOST, 0);
        evVar.e(bg.TYPE_TRANSIT_ENTRANCE_NAME, 0);
        evVar.e(bg.TYPE_TRANSIT_EXIT_NAME, 0);
        evVar.d();
    }

    public g(Application application, com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f36953e = application;
        this.f36954g = aVar;
        this.f36956i = i(application, com.google.android.libraries.navigation.internal.ef.h.f23858m);
        this.f36955h = i(application, com.google.android.libraries.navigation.internal.ef.h.f23859n);
    }

    static bo a(Context context, bn bnVar) {
        String strE;
        bo boVar = bnVar.f21053u;
        bo boVar2 = bnVar.f21054v;
        if (boVar2 != null && boVar != null) {
            String strE2 = boVar2.e();
            String strE3 = boVar.e();
            strE = s.a(context) ? String.format("%s %s", strE2, strE3) : String.format("%s %s", strE3, strE2);
        } else if (boVar != null) {
            strE = boVar.e();
        } else {
            if (boVar2 == null) {
                throw new IllegalArgumentException("The Step has no exit number or exit name");
            }
            strE = boVar2.e();
        }
        bc bcVar = (bc) bh.f13449a.q();
        if (!bcVar.f15117b.G()) {
            bcVar.x();
        }
        bh bhVar = (bh) bcVar.f15117b;
        strE.getClass();
        bhVar.f13451b |= 2;
        bhVar.f13453d = strE;
        bg bgVar = bnVar.e() ? bg.TYPE_EXIT_NUMBER : bg.TYPE_EXIT_NAME;
        if (!bcVar.f15117b.G()) {
            bcVar.x();
        }
        bh bhVar2 = (bh) bcVar.f15117b;
        bhVar2.f13452c = bgVar.f13448o;
        bhVar2.f13451b |= 1;
        bo boVarA = bo.a((bh) bcVar.v(), bnVar.f21037e);
        ar.q(boVarA);
        return boVarA;
    }

    static void b(bo boVar, f fVar, Drawable drawable, String str) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TextFormatter.makeCueWithIcon");
        try {
            String upperCase = aq.c(boVar.c()) ? "" : boVar.c().toUpperCase(Locale.getDefault());
            if (str != null) {
                fVar.n(boVar.e(), upperCase, drawable);
            } else {
                fVar.m(boVar.e(), upperCase, drawable);
            }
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

    public static e f(Context context, bn bnVar, int i7) {
        Collection collection;
        Collection collection2;
        int iH;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TextFormatter.getCuesToDisplay");
        try {
            HashSet hashSet = new HashSet();
            Collection collectionA = d.a(bnVar.f21057y, hashSet);
            ArrayList arrayList = new ArrayList();
            bo boVar = bnVar.f21053u;
            bo boVar2 = bnVar.f21054v;
            if (boVar != null || boVar2 != null) {
                if (boVar != null) {
                    hashSet.add(boVar.e());
                }
                if (boVar2 != null) {
                    hashSet.add(boVar2.e());
                }
                arrayList.add(a(context, bnVar));
            }
            arrayList.addAll(d.a(bnVar.f21055w, hashSet));
            Collection collectionA2 = d.a(bnVar.f21056x, hashSet);
            boolean z6 = true;
            boolean z7 = !collectionA.isEmpty();
            boolean zIsEmpty = arrayList.isEmpty();
            boolean z8 = !zIsEmpty;
            if (z7) {
                collection = true != zIsEmpty ? arrayList : collectionA2;
                collection2 = collectionA;
            } else if (z8) {
                collection = collectionA2;
                collection2 = arrayList;
            } else {
                collection = arrayList;
                collection2 = collectionA2;
            }
            int iH2 = 0;
            boolean z9 = collection2 == collectionA2;
            boolean z10 = collection2 == collectionA;
            boolean z11 = collection == collectionA2;
            Collection collection3 = collection;
            Collection collection4 = collection2;
            if (i7 == 3) {
                boolean zIsEmpty2 = collection2.isEmpty();
                Collection collectionQ = collection2;
                if (!zIsEmpty2) {
                    collectionQ = er.q((bo) collection2.iterator().next());
                }
                int i8 = er.f39868d;
                collection3 = lr.f40142a;
                collection4 = collectionQ;
            }
            if (!collection3.isEmpty()) {
                int iH3 = h(bnVar, false, false, false);
                if (i7 == 1) {
                    z6 = false;
                }
                iH = h(bnVar, z11, z6, z10);
                iH2 = iH3;
            } else if (collection4.isEmpty()) {
                iH = 0;
            } else {
                iH2 = h(bnVar, z9, false, false);
                iH = 0;
            }
            e eVar = new e(collection4, collection3, iH2, iH);
            if (dVarB != null) {
                Trace.endSection();
            }
            return eVar;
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

    private static int h(bn bnVar, boolean z6, boolean z7, boolean z8) {
        l lVar = bnVar.f21036d;
        if (z6) {
            if (lVar == l.DEPART || z8 || bw.d(lVar)) {
                return f36948a;
            }
        } else {
            if (lVar == l.UTURN) {
                return f36950c;
            }
            if (z8) {
                return f36949b;
            }
        }
        if (z7) {
            return f36951d;
        }
        return 0;
    }

    private static HashSet i(Context context, int i7) {
        Iterable iterableG = bj.b(',').g(context.getString(i7));
        HashSet hashSet = new HashSet();
        Iterator it = iterableG.iterator();
        while (it.hasNext()) {
            hashSet.add(((String) it.next()).trim());
        }
        return hashSet;
    }

    private static boolean j(bo boVar) {
        return boVar.d() != null || boVar.f();
    }

    public final void c(bn bnVar, f fVar) {
        bo boVarB = bnVar.b();
        if ((bnVar.e() || bnVar.f21054v != null) && (boVarB == null || boVarB.d() == null)) {
            boVarB = a(this.f36953e, bnVar);
        } else if (boVarB == null) {
            boVarB = null;
        }
        if (boVarB == null || !boVarB.f()) {
            fVar.h(com.google.android.libraries.navigation.internal.bo.d.f(bnVar));
            fVar.d(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        if (boVarB != null) {
            e(er.q(boVarB), bnVar.f21036d == l.UTURN ? f36950c : 0, true, null, fVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:154:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0076 A[Catch: all -> 0x007b, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x007b, blocks: (B:4:0x000b, B:6:0x0011, B:32:0x0076, B:76:0x00eb, B:77:0x00f0, B:79:0x00f7, B:88:0x0131, B:95:0x0140, B:94:0x013d, B:96:0x0141, B:135:0x01c6, B:145:0x01db, B:144:0x01d8, B:41:0x0088, B:40:0x0085, B:42:0x0089, B:44:0x008f, B:54:0x009d, B:63:0x00d5, B:64:0x00d9, B:70:0x00e2, B:60:0x00c4, B:61:0x00ca, B:62:0x00d0, B:72:0x00e4, B:65:0x00da, B:66:0x00de, B:80:0x0105, B:82:0x0109, B:86:0x011c, B:85:0x0114, B:37:0x0080, B:7:0x0017, B:9:0x0021, B:11:0x0044, B:13:0x004a, B:19:0x0056, B:22:0x0064, B:30:0x0073, B:29:0x0070, B:20:0x005c, B:26:0x006b, B:97:0x014b, B:99:0x0155, B:101:0x015b, B:116:0x0184, B:117:0x0188, B:120:0x0192, B:126:0x01a6, B:128:0x01ad, B:130:0x01b3, B:132:0x01b9, B:133:0x01bd, B:107:0x0168, B:110:0x0170, B:112:0x017c, B:141:0x01d3, B:45:0x0090, B:47:0x0094, B:49:0x0098, B:53:0x009c, B:91:0x0138), top: B:170:0x000b, inners: #0, #2, #3, #4, #5, #6, #8, #10 }] */
    final void d(bo boVar, boolean z6, com.google.android.libraries.navigation.internal.qi.g gVar, f fVar) {
        String strD;
        Drawable drawableA;
        int i7;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TextFormatter.makeStepCue");
        if (z6) {
            try {
                strD = boVar.d();
                if (strD != null) {
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("TextFormatter.makeRoadName-icon");
                    try {
                        com.google.android.libraries.navigation.internal.qh.h hVar = (com.google.android.libraries.navigation.internal.qh.h) this.f36954g.a();
                        if (hVar != null) {
                            k kVarD = hVar.d(strD, getClass().getName() + "#formatStepCue()", gVar);
                            if (kVarD.o() && (kVarD.a() == 3 || kVarD.a() == 6)) {
                                com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("TextFormatter.makeRoadName-drawable");
                                try {
                                    drawableA = kVarD.d(this.f36953e);
                                    if (dVarB3 != null) {
                                        Trace.endSection();
                                    }
                                } catch (Throwable th) {
                                    if (dVarB3 != null) {
                                        try {
                                            Trace.endSection();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            } else {
                                drawableA = null;
                            }
                            if (dVarB2 != null) {
                                Trace.endSection();
                            }
                        } else {
                            drawableA = null;
                            if (dVarB2 != null) {
                                Trace.endSection();
                            }
                        }
                    } catch (Throwable th3) {
                        if (dVarB2 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } else if (boVar.f()) {
                    synchronized (this) {
                        try {
                            drawableA = this.f36957j;
                            if (drawableA == null || this.f36958k != boVar) {
                                TextView textView = (TextView) ((LayoutInflater) this.f36953e.getSystemService("layout_inflater")).inflate(com.google.android.libraries.navigation.internal.ef.e.f23797d, (ViewGroup) null);
                                textView.setText(boVar.e());
                                int iOrdinal = boVar.f21060b.ordinal();
                                if (iOrdinal == 0) {
                                    textView.setBackgroundResource(com.google.android.libraries.navigation.internal.ef.c.f23746e);
                                } else if (iOrdinal == 1) {
                                    textView.setBackgroundResource(com.google.android.libraries.navigation.internal.ef.c.f23747f);
                                } else if (iOrdinal == 2) {
                                    textView.setBackgroundResource(com.google.android.libraries.navigation.internal.ef.c.f23748g);
                                }
                                drawableA = com.google.android.libraries.navigation.internal.ka.c.a(textView);
                                synchronized (this) {
                                    this.f36957j = drawableA;
                                    this.f36958k = boVar;
                                }
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                } else {
                    drawableA = null;
                }
            } catch (Throwable th6) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        } else {
            strD = null;
            drawableA = null;
        }
        if (drawableA != null) {
            b(boVar, fVar, drawableA, strD);
        } else if (boVar.f()) {
            bg bgVarB = boVar.b();
            String strE = boVar.e();
            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("TextFormatter.makeRoadName");
            try {
                String string = bgVarB == bg.TYPE_EXIT_NUMBER ? this.f36953e.getString(com.google.android.libraries.navigation.internal.ef.h.f23850e) : this.f36953e.getString(com.google.android.libraries.navigation.internal.ef.h.f23849d);
                int iIndexOf = string.indexOf("{0}");
                fVar.l(string.substring(0, iIndexOf), strE, string.substring(iIndexOf + 3));
                if (dVarB4 != null) {
                    Trace.endSection();
                }
            } catch (Throwable th8) {
                if (dVarB4 != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                }
                throw th8;
            }
        } else {
            String strE2 = boVar.e();
            com.google.android.libraries.navigation.internal.nk.d dVarB5 = com.google.android.libraries.navigation.internal.nk.e.b("TextFormatter.makeRoadName");
            try {
                if (strE2.length() < 4 || strE2.charAt(1) != ' ' || strE2.charAt(3) != ' ') {
                    i7 = 0;
                    while (true) {
                        int iIndexOf2 = strE2.indexOf(32, i7);
                        int i8 = (iIndexOf2 <= 0 || iIndexOf2 <= i7 || !this.f36956i.contains(strE2.substring(i7, iIndexOf2))) ? -1 : iIndexOf2 + 1;
                        if (i8 < 0) {
                            break;
                        } else {
                            i7 = i8;
                        }
                    }
                } else {
                    i7 = 0;
                }
                int length = strE2.length();
                while (true) {
                    int i9 = length - 1;
                    int iLastIndexOf = strE2.lastIndexOf(32, i9);
                    if (iLastIndexOf <= 0 || iLastIndexOf >= i9 || !this.f36955h.contains(strE2.substring(iLastIndexOf + 1, length))) {
                        iLastIndexOf = -1;
                    }
                    if (iLastIndexOf < 0) {
                        break;
                    } else {
                        length = iLastIndexOf;
                    }
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    throw th6;
                }
                if (length <= i7) {
                    length = strE2.length();
                    i7 = 0;
                }
                fVar.k(i7 > 0 ? strE2.substring(0, i7) : null, strE2.substring(i7, length), length < strE2.length() ? strE2.substring(length) : null);
                if (dVarB5 != null) {
                    Trace.endSection();
                }
            } catch (Throwable th10) {
                if (dVarB5 != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th11) {
                        th10.addSuppressed(th11);
                    }
                }
                throw th10;
            }
        }
        if (dVarB != null) {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, blocks: (B:3:0x0006, B:6:0x000e, B:8:0x0019, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:33:0x0068, B:35:0x006e, B:41:0x007e, B:37:0x0074, B:42:0x0081, B:44:0x0088, B:12:0x0021, B:15:0x0027, B:17:0x002b, B:22:0x003c, B:24:0x0044, B:25:0x004c, B:27:0x0052, B:21:0x0032), top: B:56:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0068 A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, blocks: (B:3:0x0006, B:6:0x000e, B:8:0x0019, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:33:0x0068, B:35:0x006e, B:41:0x007e, B:37:0x0074, B:42:0x0081, B:44:0x0088, B:12:0x0021, B:15:0x0027, B:17:0x002b, B:22:0x003c, B:24:0x0044, B:25:0x004c, B:27:0x0052, B:21:0x0032), top: B:56:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0088 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #1 {all -> 0x001e, blocks: (B:3:0x0006, B:6:0x000e, B:8:0x0019, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:33:0x0068, B:35:0x006e, B:41:0x007e, B:37:0x0074, B:42:0x0081, B:44:0x0088, B:12:0x0021, B:15:0x0027, B:17:0x002b, B:22:0x003c, B:24:0x0044, B:25:0x004c, B:27:0x0052, B:21:0x0032), top: B:56:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0081 A[SYNTHETIC] */
    public final void e(Collection collection, int i7, boolean z6, com.google.android.libraries.navigation.internal.qi.g gVar, f fVar) {
        String strSubstring;
        Iterator it;
        bo boVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TextFormatter.makeStepCues");
        try {
            if (!collection.isEmpty()) {
                Application application = this.f36953e;
                int i8 = f36951d;
                String string = application.getString(i8);
                bo boVar2 = null;
                if (i7 == i8) {
                    fVar.d(string);
                } else {
                    String string2 = (i7 == f36948a || i7 == f36949b || i7 == f36950c) ? this.f36953e.getResources().getString(i7) : "{0}";
                    int iIndexOf = string2.indexOf("{0}");
                    int i9 = iIndexOf + 3;
                    if (iIndexOf > 0) {
                        fVar.j(string2.substring(0, iIndexOf));
                    }
                    if (i9 < string2.length()) {
                        strSubstring = string2.substring(i9);
                    }
                    it = collection.iterator();
                    while (it.hasNext()) {
                        boVar = (bo) it.next();
                        if (boVar2 == null) {
                            fVar.d(((j(boVar2) || boVar2.c() != null) && !j(boVar)) ? string : MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                        }
                        d(boVar, z6, gVar, fVar);
                        boVar2 = boVar;
                    }
                    if (strSubstring != null) {
                        fVar.i(strSubstring);
                    }
                }
                strSubstring = null;
                it = collection.iterator();
                while (it.hasNext()) {
                    boVar = (bo) it.next();
                    if (boVar2 == null) {
                        fVar.d(((j(boVar2) || boVar2.c() != null) && !j(boVar)) ? string : MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    }
                    d(boVar, z6, gVar, fVar);
                    boVar2 = boVar;
                }
                if (strSubstring != null) {
                    fVar.i(strSubstring);
                }
            }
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

    public final void g(bo boVar, f fVar) {
        String string = this.f36953e.getResources().getString(com.google.android.libraries.navigation.internal.ef.h.G);
        int iIndexOf = string.indexOf("{0}");
        int i7 = iIndexOf + 3;
        if (iIndexOf > 0) {
            fVar.f(string.substring(0, iIndexOf));
        }
        if (boVar == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f36952f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1861)).p("The road name step cue for a long step is null");
        } else {
            d(boVar, true, null, fVar);
        }
        if (i7 < string.length()) {
            fVar.f(string.substring(i7));
        }
    }
}
