package com.google.android.libraries.navigation.internal.ft;

import android.util.Xml;
import androidx.core.app.NotificationCompat;
import com.google.android.libraries.navigation.internal.afc.dv;
import com.google.android.libraries.navigation.internal.afc.dy;
import com.google.android.libraries.navigation.internal.p002do.ad;
import com.google.android.libraries.navigation.internal.p002do.ai;
import com.google.android.libraries.navigation.internal.p002do.ar;
import com.google.android.libraries.navigation.internal.yc.fu;
import j$.time.Duration;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.ir.b, com.google.android.libraries.navigation.internal.gb.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f24468a = {"<!-- Event track created by EventTrackRecorder. -->\n", "<!-- NOTE: The location information and serialized requests and responses in -->\n", "<!-- this event-track may contain sensitive or personal information. -->\n", "<!-- This information should only be used to debug issues or to make general -->\n", "<!-- product improvements (e.g. to improve the road-snapping location algorithm), -->\n", "<!-- but not to track any additional information about the reporter. -->\n"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String[] f24469b = {"<!-- This file contains a trace of recent location, sensor and route data in XML format. -->\n"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f24470c = Duration.ofMinutes(10).toMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final fu f24471d = fu.s(com.google.android.libraries.navigation.internal.p002do.a.class, com.google.android.libraries.navigation.internal.p002do.g.class, com.google.android.libraries.navigation.internal.p002do.i.class, com.google.android.libraries.navigation.internal.au.b.class, com.google.android.libraries.navigation.internal.au.c.class, com.google.android.libraries.navigation.internal.au.d.class, com.google.android.libraries.navigation.internal.df.a.class, com.google.android.libraries.navigation.internal.p002do.q.class, com.google.android.libraries.navigation.internal.au.f.class, com.google.android.libraries.navigation.internal.au.g.class, com.google.android.libraries.navigation.internal.hp.e.class, com.google.android.libraries.navigation.internal.p002do.r.class, com.google.android.libraries.navigation.internal.p002do.s.class, com.google.android.libraries.navigation.internal.au.i.class, com.google.android.libraries.navigation.internal.p002do.y.class, com.google.android.libraries.navigation.internal.gh.y.class, com.google.android.libraries.navigation.internal.dh.h.class, ad.class, com.google.android.libraries.navigation.internal.sb.f.class, ai.class, ar.class, com.google.android.libraries.navigation.internal.fv.a.class, com.google.android.libraries.navigation.internal.aw.a.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f24472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i f24473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f24474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f24475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile int f24476i;

    private j(String str, int i7, com.google.android.libraries.navigation.internal.mb.b bVar, i iVar, i iVar2) {
        this.f24476i = 1;
        this.f24475h = str == null ? "Unknown" : str;
        this.f24476i = i7;
        this.f24474g = bVar;
        this.f24472e = iVar;
        this.f24473f = iVar2;
    }

    public static j f(String str, int i7, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.a aVar) {
        if (i7 == 2 && !aVar.a()) {
            aVar = com.google.android.libraries.navigation.internal.ir.a.EXTERNAL;
            String str2 = aVar.f26708h;
        }
        int i8 = aVar.f26711k;
        int i9 = aVar.f26709i;
        return new j(str, i7, bVar, new i(i8, i9, i9), new i(aVar.f26712l, aVar.f26709i, aVar.f26710j));
    }

    private final boolean i() {
        return this.f24476i != 1;
    }

    private final boolean j() {
        return this.f24476i == 2;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final String a() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final String b() {
        ArrayList<com.google.android.libraries.navigation.internal.kh.a> arrayList;
        if (!i()) {
            return null;
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            if (i()) {
                for (String str : j() ? f24469b : f24468a) {
                    printWriter.write("");
                    printWriter.write(str);
                }
                printWriter.write("");
                printWriter.write("<!-- ");
                printWriter.write("Version: ");
                printWriter.write(this.f24475h);
                printWriter.write(" -->\n");
                printWriter.write("");
                printWriter.write("<event-track>\n");
                long jC = this.f24474g.c();
                synchronized (this) {
                    try {
                        if (j()) {
                            this.f24472e.f(jC);
                            this.f24473f.f(jC);
                        }
                        arrayList = new ArrayList(this.f24472e.a() + this.f24473f.a());
                        this.f24472e.c(arrayList, jC);
                        this.f24473f.c(arrayList, jC);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Collections.sort(arrayList);
                try {
                    XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                    for (com.google.android.libraries.navigation.internal.kh.a aVar : arrayList) {
                        printWriter.write("");
                        com.google.android.libraries.navigation.internal.kh.f fVarM = aVar.m();
                        xmlSerializerNewSerializer.setOutput(printWriter);
                        xmlSerializerNewSerializer.startTag(null, NotificationCompat.CATEGORY_EVENT);
                        xmlSerializerNewSerializer.attribute(null, "time", Long.toString(fVarM.f27662c));
                        xmlSerializerNewSerializer.startTag(null, fVarM.f27660a);
                        dv dvVar = new dv((dy) fVarM.f27661b.d());
                        while (dvVar.hasNext()) {
                            Map.Entry entry = (Map.Entry) dvVar.next();
                            xmlSerializerNewSerializer.attribute(null, (String) entry.getKey(), (String) entry.getValue());
                        }
                        xmlSerializerNewSerializer.endTag(null, fVarM.f27660a);
                        xmlSerializerNewSerializer.endTag(null, NotificationCompat.CATEGORY_EVENT);
                        xmlSerializerNewSerializer.endDocument();
                        printWriter.write("\n");
                    }
                    printWriter.write("");
                    printWriter.write("</event-track>\n");
                } catch (IOException e7) {
                    throw new RuntimeException(e7);
                }
            }
            printWriter.close();
            return stringWriter.toString();
        } catch (Throwable th2) {
            try {
                printWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final void c(com.google.android.libraries.navigation.internal.it.a aVar) {
        if (aVar instanceof com.google.android.libraries.navigation.internal.kh.e) {
            com.google.android.libraries.navigation.internal.kh.e eVar = (com.google.android.libraries.navigation.internal.kh.e) aVar;
            if (eVar.j() && i()) {
                if (!j() || f24471d.contains(eVar.getClass())) {
                    com.google.android.libraries.navigation.internal.kh.a aVarP = eVar.p(this.f24474g.c());
                    synchronized (this) {
                        try {
                            if (aVarP instanceof com.google.android.libraries.navigation.internal.kh.d) {
                                this.f24473f.b(aVarP);
                            } else {
                                this.f24472e.b(aVarP);
                            }
                            aVarP.e();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final void d(com.google.android.libraries.navigation.internal.ir.a aVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
        if (!j() || aVar.a()) {
            synchronized (this) {
                i iVar = this.f24472e;
                int i7 = aVar.f26711k;
                int i8 = aVar.f26709i;
                iVar.e(i7, i8, i8);
                this.f24473f.e(aVar.f26712l, aVar.f26709i, aVar.f26710j);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final boolean e() {
        return this.f24476i != 1;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.b
    public final synchronized void g(int i7) {
        if (i7 == this.f24476i) {
            return;
        }
        this.f24473f.d();
        this.f24472e.d();
        this.f24476i = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final void h(float f7) {
        com.google.android.libraries.navigation.internal.fv.a aVar = new com.google.android.libraries.navigation.internal.fv.a("cache-trimmed", Float.toString(f7));
        long jC = this.f24474g.c();
        synchronized (this) {
            this.f24473f.g(f7, jC, null);
            this.f24472e.g(f7, jC, aVar);
        }
    }
}
