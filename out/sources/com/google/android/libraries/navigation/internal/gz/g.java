package com.google.android.libraries.navigation.internal.gz;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.aa;
import com.google.android.libraries.navigation.internal.aef.ad;
import com.google.android.libraries.navigation.internal.aef.af;
import com.google.android.libraries.navigation.internal.aef.aj;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.gh.ag;
import com.google.android.libraries.navigation.internal.gh.ah;
import com.google.android.libraries.navigation.internal.gh.r;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.kd.ar;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.yu.de;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gs.k f25587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f25588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dg f25589c;

    public g(i iVar, com.google.android.libraries.navigation.internal.gs.k kVar, dg dgVar) {
        this.f25588b = iVar;
        this.f25587a = kVar;
        this.f25589c = dgVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c4 A[Catch: all -> 0x002b, TryCatch #5 {all -> 0x002b, blocks: (B:4:0x000e, B:6:0x0012, B:12:0x0038, B:15:0x006c, B:18:0x0073, B:72:0x0176, B:74:0x017b, B:76:0x0184, B:78:0x0196, B:96:0x01b8, B:103:0x01cc, B:105:0x01d8, B:106:0x01e7, B:107:0x01f0, B:97:0x01bb, B:98:0x01be, B:99:0x01c1, B:100:0x01c4, B:101:0x01c7, B:102:0x01ca, B:108:0x01f1, B:110:0x020b, B:112:0x021a, B:113:0x0226, B:120:0x0248, B:121:0x024f, B:122:0x0250, B:123:0x025d, B:124:0x025e, B:125:0x0265, B:134:0x0286, B:133:0x0283, B:135:0x0287, B:136:0x028e, B:145:0x029c, B:144:0x0299, B:9:0x002f, B:11:0x0033, B:146:0x029d, B:147:0x02a4, B:129:0x027d, B:19:0x0079, B:21:0x0085, B:23:0x00a7, B:24:0x00a9, B:67:0x0162, B:70:0x0167, B:126:0x0266, B:127:0x027a, B:25:0x00aa, B:27:0x00af, B:28:0x00b3, B:38:0x00de, B:41:0x00e2, B:43:0x00e8, B:45:0x00ec, B:46:0x00ee, B:47:0x00f9, B:49:0x00ff, B:50:0x0108, B:52:0x010e, B:58:0x014e, B:60:0x0154, B:62:0x015a, B:63:0x015c, B:64:0x015f, B:53:0x012b, B:55:0x0144, B:57:0x0148, B:140:0x0293, B:13:0x0048), top: B:166:0x000e, outer: #6, inners: #0, #2, #3, #8 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x01c7 A[Catch: all -> 0x002b, TryCatch #5 {all -> 0x002b, blocks: (B:4:0x000e, B:6:0x0012, B:12:0x0038, B:15:0x006c, B:18:0x0073, B:72:0x0176, B:74:0x017b, B:76:0x0184, B:78:0x0196, B:96:0x01b8, B:103:0x01cc, B:105:0x01d8, B:106:0x01e7, B:107:0x01f0, B:97:0x01bb, B:98:0x01be, B:99:0x01c1, B:100:0x01c4, B:101:0x01c7, B:102:0x01ca, B:108:0x01f1, B:110:0x020b, B:112:0x021a, B:113:0x0226, B:120:0x0248, B:121:0x024f, B:122:0x0250, B:123:0x025d, B:124:0x025e, B:125:0x0265, B:134:0x0286, B:133:0x0283, B:135:0x0287, B:136:0x028e, B:145:0x029c, B:144:0x0299, B:9:0x002f, B:11:0x0033, B:146:0x029d, B:147:0x02a4, B:129:0x027d, B:19:0x0079, B:21:0x0085, B:23:0x00a7, B:24:0x00a9, B:67:0x0162, B:70:0x0167, B:126:0x0266, B:127:0x027a, B:25:0x00aa, B:27:0x00af, B:28:0x00b3, B:38:0x00de, B:41:0x00e2, B:43:0x00e8, B:45:0x00ec, B:46:0x00ee, B:47:0x00f9, B:49:0x00ff, B:50:0x0108, B:52:0x010e, B:58:0x014e, B:60:0x0154, B:62:0x015a, B:63:0x015c, B:64:0x015f, B:53:0x012b, B:55:0x0144, B:57:0x0148, B:140:0x0293, B:13:0x0048), top: B:166:0x000e, outer: #6, inners: #0, #2, #3, #8 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:? A[Catch: BufferUnderflowException -> 0x0245, SYNTHETIC, TRY_LEAVE, TryCatch #6 {BufferUnderflowException -> 0x0245, blocks: (B:3:0x0004, B:115:0x0241, B:154:0x02b0, B:153:0x02ad, B:149:0x02a7, B:4:0x000e, B:6:0x0012, B:12:0x0038, B:15:0x006c, B:18:0x0073, B:72:0x0176, B:74:0x017b, B:76:0x0184, B:78:0x0196, B:96:0x01b8, B:103:0x01cc, B:105:0x01d8, B:106:0x01e7, B:107:0x01f0, B:97:0x01bb, B:98:0x01be, B:99:0x01c1, B:100:0x01c4, B:101:0x01c7, B:102:0x01ca, B:108:0x01f1, B:110:0x020b, B:112:0x021a, B:113:0x0226, B:120:0x0248, B:121:0x024f, B:122:0x0250, B:123:0x025d, B:124:0x025e, B:125:0x0265, B:134:0x0286, B:133:0x0283, B:135:0x0287, B:136:0x028e, B:145:0x029c, B:144:0x0299, B:9:0x002f, B:11:0x0033, B:146:0x029d, B:147:0x02a4, B:129:0x027d, B:19:0x0079, B:21:0x0085, B:23:0x00a7, B:24:0x00a9, B:67:0x0162, B:70:0x0167, B:126:0x0266, B:127:0x027a, B:25:0x00aa, B:27:0x00af, B:28:0x00b3, B:38:0x00de, B:41:0x00e2, B:43:0x00e8, B:45:0x00ec, B:46:0x00ee, B:47:0x00f9, B:49:0x00ff, B:50:0x0108, B:52:0x010e, B:58:0x014e, B:60:0x0154, B:62:0x015a, B:63:0x015c, B:64:0x015f, B:53:0x012b, B:55:0x0144, B:57:0x0148, B:140:0x0293, B:13:0x0048), top: B:167:0x0004, inners: #4, #5 }] */
    final cy a(h hVar) throws IOException, com.google.android.libraries.navigation.internal.gs.p {
        ByteBuffer byteBufferAllocate;
        com.google.android.libraries.navigation.internal.gs.o oVar;
        String str;
        try {
            com.google.android.libraries.navigation.internal.nk.d dVarC = com.google.android.libraries.navigation.internal.nk.e.c("GmmServerResponseReader readResponseBody ", this.f25588b.f25603i);
            try {
                ByteArrayOutputStream byteArrayOutputStream = hVar.f25591b;
                if (byteArrayOutputStream != null) {
                    byteBufferAllocate = ByteBuffer.allocate(byteArrayOutputStream.size());
                    byteBufferAllocate.put(ByteBuffer.wrap(hVar.f25591b.toByteArray()));
                    byteBufferAllocate.flip();
                } else {
                    ByteBuffer byteBuffer = hVar.f25590a;
                    if (byteBuffer == null) {
                        throw new NullPointerException("Neither the ByteBuffer nor the ByteArrayOutputStreamis non-null!");
                    }
                    byteBuffer.flip();
                    byteBufferAllocate = hVar.f25590a;
                }
                int iPosition = byteBufferAllocate.position();
                r rVar = this.f25588b.f25599e;
                int i7 = ag.f24876a;
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("RequestUtil.readResponseHeader");
                try {
                    rVar.c(byteBufferAllocate.position());
                    int iA = ag.a(byteBufferAllocate);
                    long jPosition = ((long) byteBufferAllocate.position()) - rVar.f24927d;
                    rVar.f24929f = jPosition;
                    rVar.f24924a.f24959a += jPosition;
                    rVar.f24926c.c();
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    if (iA != 24) {
                        throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25218f);
                    }
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("AsyncGmmServerProtocolRpc.readClientPropertiesResponse");
                    try {
                        if (aj.b(ag.a(byteBufferAllocate)) != aj.CLIENT_PROPERTIES_2_REQUEST) {
                            this.f25588b.f25599e.b(byteBufferAllocate.position() - iPosition);
                            throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25219g);
                        }
                        com.google.android.libraries.navigation.internal.gh.e eVar = (com.google.android.libraries.navigation.internal.gh.e) this.f25588b.f25598d.a();
                        String str2 = this.f25588b.f25604j;
                        af afVar = (af) ag.b(byteBufferAllocate, (dg) af.f16317a.H(7));
                        if (afVar != null) {
                            synchronized (eVar.f24884e) {
                                try {
                                    if ((afVar.f16319b & 1) != 0) {
                                        String str3 = afVar.f16320c;
                                        synchronized (eVar.f24884e) {
                                            try {
                                                aa aaVar = eVar.f24884e;
                                                if (!aaVar.f15117b.G()) {
                                                    aaVar.x();
                                                }
                                                ad adVar = (ad) aaVar.f15117b;
                                                ad adVar2 = ad.f16291a;
                                                str3.getClass();
                                                adVar.f16292b |= 1;
                                                adVar.f16295e = str3;
                                                eVar.f24880a.s(y.O, str3);
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                    if ((afVar.f16319b & 256) != 0) {
                                        com.google.android.libraries.navigation.internal.abs.b bVar = afVar.f16327j;
                                        if (bVar == null) {
                                            bVar = com.google.android.libraries.navigation.internal.abs.b.f10833a;
                                        }
                                        ((com.google.android.libraries.navigation.internal.gp.b) eVar.f24882c.a()).b(bVar);
                                    }
                                    if ((afVar.f16319b & 32) != 0) {
                                        eVar.f24880a.s(y.N, afVar.f16323f);
                                    }
                                    if ((afVar.f16319b & 8) != 0) {
                                        eVar.b(str2, afVar.f16322e);
                                        ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) eVar.f24883d.a()).a(ar.f27470a)).b(ah.a(5));
                                    } else {
                                        ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) eVar.f24883d.a()).a(ar.f27470a)).b(ah.a(4));
                                        if (str2 == null && (str = eVar.f24886g) != null) {
                                            eVar.b(str, null);
                                            eVar.f24886g = null;
                                        }
                                    }
                                    if ((afVar.f16319b & 128) != 0) {
                                        com.google.android.libraries.navigation.internal.gq.b bVar2 = eVar.f24881b;
                                        de deVar = afVar.f16326i;
                                        if (deVar == null) {
                                            deVar = de.f41241a;
                                        }
                                        bVar2.a(deVar);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        this.f25588b.f25599e.b(byteBufferAllocate.position() - iPosition);
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                        if (afVar == null) {
                            throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25219g);
                        }
                        if (afVar.f16324g.size() != 2) {
                            throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25215c.d("Wrong number of status in ClientProperties"));
                        }
                        this.f25587a.f25182x = afVar.f16325h;
                        int i8 = ((com.google.android.libraries.navigation.internal.adf.b) afVar.f16324g.get(1)).f14993c;
                        if (i8 == 0) {
                            this.f25588b.f25599e.c(byteBufferAllocate.position());
                            aj ajVarB = aj.b(ag.a(byteBufferAllocate));
                            i iVar = this.f25588b;
                            if (ajVarB != iVar.f25603i) {
                                throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25219g);
                            }
                            iVar.f25601g.g();
                            cy cyVarB = ag.b(byteBufferAllocate, this.f25589c);
                            if (cyVarB instanceof ij) {
                            }
                            this.f25588b.f25599e.b(byteBufferAllocate.position());
                            this.f25587a.d(this.f25588b.f25600f.c());
                            if (dVarC != null) {
                                Trace.endSection();
                            }
                            return cyVarB;
                        }
                        if (i8 == 1) {
                            oVar = com.google.android.libraries.navigation.internal.gs.o.f25216d;
                        } else if (i8 == 7) {
                            oVar = com.google.android.libraries.navigation.internal.gs.o.f25226n;
                        } else if (i8 == 9 || i8 == 11) {
                            oVar = com.google.android.libraries.navigation.internal.gs.o.f25220h;
                        } else if (i8 == 16) {
                            oVar = com.google.android.libraries.navigation.internal.gs.o.f25226n;
                        } else if (i8 == 3) {
                            oVar = com.google.android.libraries.navigation.internal.gs.o.f25220h;
                        } else if (i8 == 4) {
                            oVar = com.google.android.libraries.navigation.internal.gs.o.f25222j;
                        } else if (i8 != 5) {
                            oVar = (i8 == 13 || i8 == 14) ? com.google.android.libraries.navigation.internal.gs.o.f25222j : com.google.android.libraries.navigation.internal.gs.o.f25213a;
                        } else {
                            oVar = com.google.android.libraries.navigation.internal.gs.o.f25225m;
                        }
                        Integer num = oVar.f25232s;
                        Integer numValueOf = Integer.valueOf(i8);
                        if (!am.a(num, numValueOf)) {
                            oVar = new com.google.android.libraries.navigation.internal.gs.o(oVar.f25229p, oVar.f25230q, oVar.f25231r, numValueOf, oVar.f25233t);
                        }
                        throw new com.google.android.libraries.navigation.internal.gs.p(oVar.d("Found individual request error status in ClientProperties."));
                    } catch (Throwable th3) {
                        if (dVarB2 == null) {
                            throw th3;
                        }
                        try {
                            Trace.endSection();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                        throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25215c.c(e));
                    }
                    if (dVarC != null) {
                        throw th;
                    }
                    try {
                        Trace.endSection();
                        throw th;
                    } catch (Throwable th5) {
                        th.addSuppressed(th5);
                        throw th;
                    }
                } catch (Throwable th6) {
                    if (dVarB == null) {
                        throw th6;
                    }
                    try {
                        Trace.endSection();
                        throw th6;
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                        throw th6;
                    }
                    throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25215c.c(e));
                }
            } catch (Throwable th8) {
                if (dVarC != null) {
                    throw th8;
                }
                Trace.endSection();
                throw th8;
            }
        } catch (BufferUnderflowException e7) {
            throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25215c.c(e7));
        }
        throw new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25215c.c(e7));
    }
}
