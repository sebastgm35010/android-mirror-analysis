package com.google.android.libraries.navigation.internal.ps;

import android.util.SparseIntArray;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ace.ej;
import com.google.android.libraries.navigation.internal.ace.el;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.fi;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.ha;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.ace.ie;
import com.google.android.libraries.navigation.internal.ace.il;
import com.google.android.libraries.navigation.internal.ace.jl;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.afb.du;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class an extends bp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f32401a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ps.an");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.afa.bj f32402b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.afa.bj f32403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.afa.bj f32404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.afa.bj f32405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.afa.bj f32406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final du f32407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f32408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a f32409k;

    final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.libraries.navigation.internal.acf.c f32410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.libraries.navigation.internal.acf.b f32411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f32412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f32413d;

        public a(byte[] bArr, com.google.android.libraries.navigation.internal.acg.c cVar) {
            com.google.android.libraries.navigation.internal.acf.b bVar;
            com.google.android.libraries.navigation.internal.acf.e eVar;
            com.google.android.libraries.navigation.internal.acf.e eVar2;
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LazyMultiZoomStyleTable.<init>");
            try {
                this.f32413d = bArr;
                int iOrdinal = cVar.ordinal();
                com.google.android.libraries.navigation.internal.acf.c cVar2 = null;
                if (iOrdinal == 0) {
                    com.google.android.libraries.navigation.internal.acf.c cVar3 = new com.google.android.libraries.navigation.internal.acf.c(com.google.android.libraries.navigation.internal.adh.ar.b());
                    cVar3.o(bArr, bArr.length);
                    cVar2 = cVar3;
                    bVar = null;
                } else if (iOrdinal == 1 || iOrdinal == 2) {
                    bVar = new com.google.android.libraries.navigation.internal.acf.b(com.google.android.libraries.navigation.internal.adh.ar.b());
                    bVar.o(bArr, bArr.length);
                } else {
                    bVar = null;
                }
                if (cVar2 == null) {
                    com.google.android.libraries.navigation.internal.ya.ar.q(bVar);
                }
                this.f32410a = cVar2;
                this.f32411b = bVar;
                if (cVar2 != null) {
                    if (cVar2.f12517d == null) {
                        cVar2.f12517d = new com.google.android.libraries.navigation.internal.acf.e();
                    }
                    if (cVar2.f12515b.e(0)) {
                        cVar2.f12517d.b(cVar2.f12531t, cVar2.f12515b.b(0), cVar2.f12515b.a(0));
                        eVar2 = cVar2.f12517d;
                    } else {
                        cVar2.f12517d.b(cVar2.f12531t, 0, 0);
                        eVar2 = cVar2.f12517d;
                    }
                    this.f32412c = eVar2.toString().getBytes();
                } else {
                    com.google.android.libraries.navigation.internal.ya.ar.q(bVar);
                    if (bVar.f12506p == null) {
                        bVar.f12506p = new com.google.android.libraries.navigation.internal.acf.e();
                    }
                    if (bVar.f12492b.e(2)) {
                        bVar.f12506p.b(bVar.f12531t, bVar.f12492b.b(2), bVar.f12492b.a(2));
                        eVar = bVar.f12506p;
                    } else {
                        bVar.f12506p.b(bVar.f12531t, 0, 0);
                        eVar = bVar.f12506p;
                    }
                    this.f32412c = eVar.toString().getBytes();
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

        public final synchronized int a(long j7) {
            int i7;
            int iBinarySearch;
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("getGlobalStyleIdForNamedStyleIndex");
            try {
                com.google.android.libraries.navigation.internal.acf.b bVar = this.f32411b;
                i7 = -1;
                try {
                    if (bVar != null) {
                        int iBinarySearch2 = Collections.binarySearch(new am(bVar), Integer.valueOf((int) j7));
                        if (iBinarySearch2 >= 0) {
                            i7 = this.f32411b.f(iBinarySearch2).f11954c;
                        }
                    } else {
                        com.google.android.libraries.navigation.internal.acf.c cVar = this.f32410a;
                        if (cVar != null && (iBinarySearch = Collections.binarySearch(new ap(cVar), Integer.valueOf((int) j7))) >= 0) {
                            i7 = this.f32410a.f(iBinarySearch).f11954c;
                        }
                    }
                } catch (com.google.android.libraries.navigation.internal.adh.cc unused) {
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
            return i7;
        }

        public final int b(long j7) {
            int iBinarySearch;
            com.google.android.libraries.navigation.internal.acf.b bVar = this.f32411b;
            if (bVar != null) {
                int iBinarySearch2 = Collections.binarySearch(new al(bVar), Long.valueOf(j7));
                if (iBinarySearch2 < 0 || this.f32411b.e(iBinarySearch2) != j7) {
                    return -1;
                }
                return iBinarySearch2;
            }
            com.google.android.libraries.navigation.internal.acf.c cVar = this.f32410a;
            if (cVar == null || (iBinarySearch = Collections.binarySearch(new ao(cVar), Long.valueOf(j7))) < 0 || this.f32410a.e(iBinarySearch) != j7) {
                return -1;
            }
            return iBinarySearch;
        }
    }

    public an() {
        this(new a(new byte[0], com.google.android.libraries.navigation.internal.acg.c.MULTIZOOM_STYLE_TABLE), false);
    }

    private final int l(int i7) {
        return this.f32409k.a(i7);
    }

    /* JADX WARN: Code duplicated, block: B:159:0x03c9 A[Catch: all -> 0x0086, cc -> 0x0133, IndexOutOfBoundsException -> 0x0138, TryCatch #5 {all -> 0x0086, blocks: (B:17:0x0073, B:32:0x009e, B:34:0x00a6, B:250:0x05d8, B:256:0x05e3, B:272:0x0658, B:35:0x00bf, B:38:0x00c7, B:40:0x00d7, B:42:0x0117, B:44:0x011c, B:46:0x0128, B:52:0x0149, B:51:0x013a, B:54:0x014f, B:56:0x0157, B:57:0x016f, B:59:0x0176, B:61:0x0180, B:63:0x0188, B:67:0x0191, B:71:0x01ab, B:73:0x01c6, B:74:0x01c8, B:76:0x01d2, B:77:0x01d4, B:79:0x01de, B:80:0x01e0, B:82:0x01e7, B:84:0x01ed, B:86:0x021c, B:88:0x0224, B:90:0x0228, B:92:0x024a, B:94:0x0250, B:95:0x0254, B:97:0x0258, B:98:0x0260, B:100:0x0264, B:101:0x026c, B:103:0x0270, B:104:0x0278, B:106:0x027c, B:108:0x0289, B:110:0x0290, B:113:0x02e6, B:114:0x02e9, B:116:0x02ef, B:118:0x02ff, B:120:0x0315, B:119:0x0308, B:122:0x031a, B:124:0x0320, B:125:0x0336, B:126:0x033c, B:127:0x0340, B:129:0x0346, B:131:0x036d, B:133:0x037d, B:135:0x0381, B:136:0x0383, B:138:0x038d, B:139:0x038f, B:141:0x0397, B:143:0x039b, B:144:0x039d, B:157:0x03c1, B:159:0x03c9, B:162:0x03d9, B:164:0x03e2, B:166:0x03ea, B:174:0x0428, B:176:0x0438, B:178:0x043e, B:179:0x0446, B:181:0x044a, B:182:0x0452, B:184:0x0456, B:185:0x045e, B:187:0x0462, B:189:0x046a, B:190:0x046c, B:191:0x046e, B:193:0x0475, B:195:0x047f, B:211:0x050c, B:213:0x0516, B:215:0x051e, B:216:0x0520, B:217:0x0522, B:219:0x052a, B:220:0x0530, B:222:0x0536, B:224:0x053e, B:225:0x0540, B:227:0x0544, B:229:0x054c, B:230:0x054e, B:232:0x0557, B:234:0x055d, B:236:0x0590, B:238:0x0595, B:240:0x05a2, B:241:0x05a7, B:242:0x05aa, B:244:0x05b0, B:246:0x05b5, B:247:0x05b8, B:196:0x048d, B:197:0x04b7, B:199:0x04bf, B:200:0x04cb, B:201:0x04d7, B:203:0x04e1, B:205:0x04e5, B:206:0x04e7, B:207:0x04f0, B:209:0x04f8, B:210:0x0504, B:167:0x03f4, B:168:0x041a, B:170:0x041f, B:172:0x0423, B:173:0x0425, B:161:0x03d1, B:148:0x03a8, B:150:0x03ac, B:152:0x03b0, B:154:0x03b4, B:155:0x03b6, B:156:0x03bd, B:175:0x042e, B:87:0x0221, B:62:0x0185, B:58:0x0172, B:248:0x05ce, B:259:0x05fd, B:264:0x062c, B:269:0x0634, B:262:0x0605, B:271:0x0643), top: B:290:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x03d1 A[Catch: all -> 0x0086, cc -> 0x0133, IndexOutOfBoundsException -> 0x0138, TryCatch #5 {all -> 0x0086, blocks: (B:17:0x0073, B:32:0x009e, B:34:0x00a6, B:250:0x05d8, B:256:0x05e3, B:272:0x0658, B:35:0x00bf, B:38:0x00c7, B:40:0x00d7, B:42:0x0117, B:44:0x011c, B:46:0x0128, B:52:0x0149, B:51:0x013a, B:54:0x014f, B:56:0x0157, B:57:0x016f, B:59:0x0176, B:61:0x0180, B:63:0x0188, B:67:0x0191, B:71:0x01ab, B:73:0x01c6, B:74:0x01c8, B:76:0x01d2, B:77:0x01d4, B:79:0x01de, B:80:0x01e0, B:82:0x01e7, B:84:0x01ed, B:86:0x021c, B:88:0x0224, B:90:0x0228, B:92:0x024a, B:94:0x0250, B:95:0x0254, B:97:0x0258, B:98:0x0260, B:100:0x0264, B:101:0x026c, B:103:0x0270, B:104:0x0278, B:106:0x027c, B:108:0x0289, B:110:0x0290, B:113:0x02e6, B:114:0x02e9, B:116:0x02ef, B:118:0x02ff, B:120:0x0315, B:119:0x0308, B:122:0x031a, B:124:0x0320, B:125:0x0336, B:126:0x033c, B:127:0x0340, B:129:0x0346, B:131:0x036d, B:133:0x037d, B:135:0x0381, B:136:0x0383, B:138:0x038d, B:139:0x038f, B:141:0x0397, B:143:0x039b, B:144:0x039d, B:157:0x03c1, B:159:0x03c9, B:162:0x03d9, B:164:0x03e2, B:166:0x03ea, B:174:0x0428, B:176:0x0438, B:178:0x043e, B:179:0x0446, B:181:0x044a, B:182:0x0452, B:184:0x0456, B:185:0x045e, B:187:0x0462, B:189:0x046a, B:190:0x046c, B:191:0x046e, B:193:0x0475, B:195:0x047f, B:211:0x050c, B:213:0x0516, B:215:0x051e, B:216:0x0520, B:217:0x0522, B:219:0x052a, B:220:0x0530, B:222:0x0536, B:224:0x053e, B:225:0x0540, B:227:0x0544, B:229:0x054c, B:230:0x054e, B:232:0x0557, B:234:0x055d, B:236:0x0590, B:238:0x0595, B:240:0x05a2, B:241:0x05a7, B:242:0x05aa, B:244:0x05b0, B:246:0x05b5, B:247:0x05b8, B:196:0x048d, B:197:0x04b7, B:199:0x04bf, B:200:0x04cb, B:201:0x04d7, B:203:0x04e1, B:205:0x04e5, B:206:0x04e7, B:207:0x04f0, B:209:0x04f8, B:210:0x0504, B:167:0x03f4, B:168:0x041a, B:170:0x041f, B:172:0x0423, B:173:0x0425, B:161:0x03d1, B:148:0x03a8, B:150:0x03ac, B:152:0x03b0, B:154:0x03b4, B:155:0x03b6, B:156:0x03bd, B:175:0x042e, B:87:0x0221, B:62:0x0185, B:58:0x0172, B:248:0x05ce, B:259:0x05fd, B:264:0x062c, B:269:0x0634, B:262:0x0605, B:271:0x0643), top: B:290:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03e2 A[Catch: all -> 0x0086, cc -> 0x0133, IndexOutOfBoundsException -> 0x0138, TryCatch #5 {all -> 0x0086, blocks: (B:17:0x0073, B:32:0x009e, B:34:0x00a6, B:250:0x05d8, B:256:0x05e3, B:272:0x0658, B:35:0x00bf, B:38:0x00c7, B:40:0x00d7, B:42:0x0117, B:44:0x011c, B:46:0x0128, B:52:0x0149, B:51:0x013a, B:54:0x014f, B:56:0x0157, B:57:0x016f, B:59:0x0176, B:61:0x0180, B:63:0x0188, B:67:0x0191, B:71:0x01ab, B:73:0x01c6, B:74:0x01c8, B:76:0x01d2, B:77:0x01d4, B:79:0x01de, B:80:0x01e0, B:82:0x01e7, B:84:0x01ed, B:86:0x021c, B:88:0x0224, B:90:0x0228, B:92:0x024a, B:94:0x0250, B:95:0x0254, B:97:0x0258, B:98:0x0260, B:100:0x0264, B:101:0x026c, B:103:0x0270, B:104:0x0278, B:106:0x027c, B:108:0x0289, B:110:0x0290, B:113:0x02e6, B:114:0x02e9, B:116:0x02ef, B:118:0x02ff, B:120:0x0315, B:119:0x0308, B:122:0x031a, B:124:0x0320, B:125:0x0336, B:126:0x033c, B:127:0x0340, B:129:0x0346, B:131:0x036d, B:133:0x037d, B:135:0x0381, B:136:0x0383, B:138:0x038d, B:139:0x038f, B:141:0x0397, B:143:0x039b, B:144:0x039d, B:157:0x03c1, B:159:0x03c9, B:162:0x03d9, B:164:0x03e2, B:166:0x03ea, B:174:0x0428, B:176:0x0438, B:178:0x043e, B:179:0x0446, B:181:0x044a, B:182:0x0452, B:184:0x0456, B:185:0x045e, B:187:0x0462, B:189:0x046a, B:190:0x046c, B:191:0x046e, B:193:0x0475, B:195:0x047f, B:211:0x050c, B:213:0x0516, B:215:0x051e, B:216:0x0520, B:217:0x0522, B:219:0x052a, B:220:0x0530, B:222:0x0536, B:224:0x053e, B:225:0x0540, B:227:0x0544, B:229:0x054c, B:230:0x054e, B:232:0x0557, B:234:0x055d, B:236:0x0590, B:238:0x0595, B:240:0x05a2, B:241:0x05a7, B:242:0x05aa, B:244:0x05b0, B:246:0x05b5, B:247:0x05b8, B:196:0x048d, B:197:0x04b7, B:199:0x04bf, B:200:0x04cb, B:201:0x04d7, B:203:0x04e1, B:205:0x04e5, B:206:0x04e7, B:207:0x04f0, B:209:0x04f8, B:210:0x0504, B:167:0x03f4, B:168:0x041a, B:170:0x041f, B:172:0x0423, B:173:0x0425, B:161:0x03d1, B:148:0x03a8, B:150:0x03ac, B:152:0x03b0, B:154:0x03b4, B:155:0x03b6, B:156:0x03bd, B:175:0x042e, B:87:0x0221, B:62:0x0185, B:58:0x0172, B:248:0x05ce, B:259:0x05fd, B:264:0x062c, B:269:0x0634, B:262:0x0605, B:271:0x0643), top: B:290:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x03ea A[Catch: all -> 0x0086, cc -> 0x0133, IndexOutOfBoundsException -> 0x0138, TryCatch #5 {all -> 0x0086, blocks: (B:17:0x0073, B:32:0x009e, B:34:0x00a6, B:250:0x05d8, B:256:0x05e3, B:272:0x0658, B:35:0x00bf, B:38:0x00c7, B:40:0x00d7, B:42:0x0117, B:44:0x011c, B:46:0x0128, B:52:0x0149, B:51:0x013a, B:54:0x014f, B:56:0x0157, B:57:0x016f, B:59:0x0176, B:61:0x0180, B:63:0x0188, B:67:0x0191, B:71:0x01ab, B:73:0x01c6, B:74:0x01c8, B:76:0x01d2, B:77:0x01d4, B:79:0x01de, B:80:0x01e0, B:82:0x01e7, B:84:0x01ed, B:86:0x021c, B:88:0x0224, B:90:0x0228, B:92:0x024a, B:94:0x0250, B:95:0x0254, B:97:0x0258, B:98:0x0260, B:100:0x0264, B:101:0x026c, B:103:0x0270, B:104:0x0278, B:106:0x027c, B:108:0x0289, B:110:0x0290, B:113:0x02e6, B:114:0x02e9, B:116:0x02ef, B:118:0x02ff, B:120:0x0315, B:119:0x0308, B:122:0x031a, B:124:0x0320, B:125:0x0336, B:126:0x033c, B:127:0x0340, B:129:0x0346, B:131:0x036d, B:133:0x037d, B:135:0x0381, B:136:0x0383, B:138:0x038d, B:139:0x038f, B:141:0x0397, B:143:0x039b, B:144:0x039d, B:157:0x03c1, B:159:0x03c9, B:162:0x03d9, B:164:0x03e2, B:166:0x03ea, B:174:0x0428, B:176:0x0438, B:178:0x043e, B:179:0x0446, B:181:0x044a, B:182:0x0452, B:184:0x0456, B:185:0x045e, B:187:0x0462, B:189:0x046a, B:190:0x046c, B:191:0x046e, B:193:0x0475, B:195:0x047f, B:211:0x050c, B:213:0x0516, B:215:0x051e, B:216:0x0520, B:217:0x0522, B:219:0x052a, B:220:0x0530, B:222:0x0536, B:224:0x053e, B:225:0x0540, B:227:0x0544, B:229:0x054c, B:230:0x054e, B:232:0x0557, B:234:0x055d, B:236:0x0590, B:238:0x0595, B:240:0x05a2, B:241:0x05a7, B:242:0x05aa, B:244:0x05b0, B:246:0x05b5, B:247:0x05b8, B:196:0x048d, B:197:0x04b7, B:199:0x04bf, B:200:0x04cb, B:201:0x04d7, B:203:0x04e1, B:205:0x04e5, B:206:0x04e7, B:207:0x04f0, B:209:0x04f8, B:210:0x0504, B:167:0x03f4, B:168:0x041a, B:170:0x041f, B:172:0x0423, B:173:0x0425, B:161:0x03d1, B:148:0x03a8, B:150:0x03ac, B:152:0x03b0, B:154:0x03b4, B:155:0x03b6, B:156:0x03bd, B:175:0x042e, B:87:0x0221, B:62:0x0185, B:58:0x0172, B:248:0x05ce, B:259:0x05fd, B:264:0x062c, B:269:0x0634, B:262:0x0605, B:271:0x0643), top: B:290:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03f4 A[Catch: all -> 0x0086, cc -> 0x0133, IndexOutOfBoundsException -> 0x0138, TryCatch #5 {all -> 0x0086, blocks: (B:17:0x0073, B:32:0x009e, B:34:0x00a6, B:250:0x05d8, B:256:0x05e3, B:272:0x0658, B:35:0x00bf, B:38:0x00c7, B:40:0x00d7, B:42:0x0117, B:44:0x011c, B:46:0x0128, B:52:0x0149, B:51:0x013a, B:54:0x014f, B:56:0x0157, B:57:0x016f, B:59:0x0176, B:61:0x0180, B:63:0x0188, B:67:0x0191, B:71:0x01ab, B:73:0x01c6, B:74:0x01c8, B:76:0x01d2, B:77:0x01d4, B:79:0x01de, B:80:0x01e0, B:82:0x01e7, B:84:0x01ed, B:86:0x021c, B:88:0x0224, B:90:0x0228, B:92:0x024a, B:94:0x0250, B:95:0x0254, B:97:0x0258, B:98:0x0260, B:100:0x0264, B:101:0x026c, B:103:0x0270, B:104:0x0278, B:106:0x027c, B:108:0x0289, B:110:0x0290, B:113:0x02e6, B:114:0x02e9, B:116:0x02ef, B:118:0x02ff, B:120:0x0315, B:119:0x0308, B:122:0x031a, B:124:0x0320, B:125:0x0336, B:126:0x033c, B:127:0x0340, B:129:0x0346, B:131:0x036d, B:133:0x037d, B:135:0x0381, B:136:0x0383, B:138:0x038d, B:139:0x038f, B:141:0x0397, B:143:0x039b, B:144:0x039d, B:157:0x03c1, B:159:0x03c9, B:162:0x03d9, B:164:0x03e2, B:166:0x03ea, B:174:0x0428, B:176:0x0438, B:178:0x043e, B:179:0x0446, B:181:0x044a, B:182:0x0452, B:184:0x0456, B:185:0x045e, B:187:0x0462, B:189:0x046a, B:190:0x046c, B:191:0x046e, B:193:0x0475, B:195:0x047f, B:211:0x050c, B:213:0x0516, B:215:0x051e, B:216:0x0520, B:217:0x0522, B:219:0x052a, B:220:0x0530, B:222:0x0536, B:224:0x053e, B:225:0x0540, B:227:0x0544, B:229:0x054c, B:230:0x054e, B:232:0x0557, B:234:0x055d, B:236:0x0590, B:238:0x0595, B:240:0x05a2, B:241:0x05a7, B:242:0x05aa, B:244:0x05b0, B:246:0x05b5, B:247:0x05b8, B:196:0x048d, B:197:0x04b7, B:199:0x04bf, B:200:0x04cb, B:201:0x04d7, B:203:0x04e1, B:205:0x04e5, B:206:0x04e7, B:207:0x04f0, B:209:0x04f8, B:210:0x0504, B:167:0x03f4, B:168:0x041a, B:170:0x041f, B:172:0x0423, B:173:0x0425, B:161:0x03d1, B:148:0x03a8, B:150:0x03ac, B:152:0x03b0, B:154:0x03b4, B:155:0x03b6, B:156:0x03bd, B:175:0x042e, B:87:0x0221, B:62:0x0185, B:58:0x0172, B:248:0x05ce, B:259:0x05fd, B:264:0x062c, B:269:0x0634, B:262:0x0605, B:271:0x0643), top: B:290:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x041a A[Catch: all -> 0x0086, cc -> 0x0133, IndexOutOfBoundsException -> 0x0138, TryCatch #5 {all -> 0x0086, blocks: (B:17:0x0073, B:32:0x009e, B:34:0x00a6, B:250:0x05d8, B:256:0x05e3, B:272:0x0658, B:35:0x00bf, B:38:0x00c7, B:40:0x00d7, B:42:0x0117, B:44:0x011c, B:46:0x0128, B:52:0x0149, B:51:0x013a, B:54:0x014f, B:56:0x0157, B:57:0x016f, B:59:0x0176, B:61:0x0180, B:63:0x0188, B:67:0x0191, B:71:0x01ab, B:73:0x01c6, B:74:0x01c8, B:76:0x01d2, B:77:0x01d4, B:79:0x01de, B:80:0x01e0, B:82:0x01e7, B:84:0x01ed, B:86:0x021c, B:88:0x0224, B:90:0x0228, B:92:0x024a, B:94:0x0250, B:95:0x0254, B:97:0x0258, B:98:0x0260, B:100:0x0264, B:101:0x026c, B:103:0x0270, B:104:0x0278, B:106:0x027c, B:108:0x0289, B:110:0x0290, B:113:0x02e6, B:114:0x02e9, B:116:0x02ef, B:118:0x02ff, B:120:0x0315, B:119:0x0308, B:122:0x031a, B:124:0x0320, B:125:0x0336, B:126:0x033c, B:127:0x0340, B:129:0x0346, B:131:0x036d, B:133:0x037d, B:135:0x0381, B:136:0x0383, B:138:0x038d, B:139:0x038f, B:141:0x0397, B:143:0x039b, B:144:0x039d, B:157:0x03c1, B:159:0x03c9, B:162:0x03d9, B:164:0x03e2, B:166:0x03ea, B:174:0x0428, B:176:0x0438, B:178:0x043e, B:179:0x0446, B:181:0x044a, B:182:0x0452, B:184:0x0456, B:185:0x045e, B:187:0x0462, B:189:0x046a, B:190:0x046c, B:191:0x046e, B:193:0x0475, B:195:0x047f, B:211:0x050c, B:213:0x0516, B:215:0x051e, B:216:0x0520, B:217:0x0522, B:219:0x052a, B:220:0x0530, B:222:0x0536, B:224:0x053e, B:225:0x0540, B:227:0x0544, B:229:0x054c, B:230:0x054e, B:232:0x0557, B:234:0x055d, B:236:0x0590, B:238:0x0595, B:240:0x05a2, B:241:0x05a7, B:242:0x05aa, B:244:0x05b0, B:246:0x05b5, B:247:0x05b8, B:196:0x048d, B:197:0x04b7, B:199:0x04bf, B:200:0x04cb, B:201:0x04d7, B:203:0x04e1, B:205:0x04e5, B:206:0x04e7, B:207:0x04f0, B:209:0x04f8, B:210:0x0504, B:167:0x03f4, B:168:0x041a, B:170:0x041f, B:172:0x0423, B:173:0x0425, B:161:0x03d1, B:148:0x03a8, B:150:0x03ac, B:152:0x03b0, B:154:0x03b4, B:155:0x03b6, B:156:0x03bd, B:175:0x042e, B:87:0x0221, B:62:0x0185, B:58:0x0172, B:248:0x05ce, B:259:0x05fd, B:264:0x062c, B:269:0x0634, B:262:0x0605, B:271:0x0643), top: B:290:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x041f A[Catch: all -> 0x0086, cc -> 0x0133, IndexOutOfBoundsException -> 0x0138, TryCatch #5 {all -> 0x0086, blocks: (B:17:0x0073, B:32:0x009e, B:34:0x00a6, B:250:0x05d8, B:256:0x05e3, B:272:0x0658, B:35:0x00bf, B:38:0x00c7, B:40:0x00d7, B:42:0x0117, B:44:0x011c, B:46:0x0128, B:52:0x0149, B:51:0x013a, B:54:0x014f, B:56:0x0157, B:57:0x016f, B:59:0x0176, B:61:0x0180, B:63:0x0188, B:67:0x0191, B:71:0x01ab, B:73:0x01c6, B:74:0x01c8, B:76:0x01d2, B:77:0x01d4, B:79:0x01de, B:80:0x01e0, B:82:0x01e7, B:84:0x01ed, B:86:0x021c, B:88:0x0224, B:90:0x0228, B:92:0x024a, B:94:0x0250, B:95:0x0254, B:97:0x0258, B:98:0x0260, B:100:0x0264, B:101:0x026c, B:103:0x0270, B:104:0x0278, B:106:0x027c, B:108:0x0289, B:110:0x0290, B:113:0x02e6, B:114:0x02e9, B:116:0x02ef, B:118:0x02ff, B:120:0x0315, B:119:0x0308, B:122:0x031a, B:124:0x0320, B:125:0x0336, B:126:0x033c, B:127:0x0340, B:129:0x0346, B:131:0x036d, B:133:0x037d, B:135:0x0381, B:136:0x0383, B:138:0x038d, B:139:0x038f, B:141:0x0397, B:143:0x039b, B:144:0x039d, B:157:0x03c1, B:159:0x03c9, B:162:0x03d9, B:164:0x03e2, B:166:0x03ea, B:174:0x0428, B:176:0x0438, B:178:0x043e, B:179:0x0446, B:181:0x044a, B:182:0x0452, B:184:0x0456, B:185:0x045e, B:187:0x0462, B:189:0x046a, B:190:0x046c, B:191:0x046e, B:193:0x0475, B:195:0x047f, B:211:0x050c, B:213:0x0516, B:215:0x051e, B:216:0x0520, B:217:0x0522, B:219:0x052a, B:220:0x0530, B:222:0x0536, B:224:0x053e, B:225:0x0540, B:227:0x0544, B:229:0x054c, B:230:0x054e, B:232:0x0557, B:234:0x055d, B:236:0x0590, B:238:0x0595, B:240:0x05a2, B:241:0x05a7, B:242:0x05aa, B:244:0x05b0, B:246:0x05b5, B:247:0x05b8, B:196:0x048d, B:197:0x04b7, B:199:0x04bf, B:200:0x04cb, B:201:0x04d7, B:203:0x04e1, B:205:0x04e5, B:206:0x04e7, B:207:0x04f0, B:209:0x04f8, B:210:0x0504, B:167:0x03f4, B:168:0x041a, B:170:0x041f, B:172:0x0423, B:173:0x0425, B:161:0x03d1, B:148:0x03a8, B:150:0x03ac, B:152:0x03b0, B:154:0x03b4, B:155:0x03b6, B:156:0x03bd, B:175:0x042e, B:87:0x0221, B:62:0x0185, B:58:0x0172, B:248:0x05ce, B:259:0x05fd, B:264:0x062c, B:269:0x0634, B:262:0x0605, B:271:0x0643), top: B:290:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0423 A[Catch: all -> 0x0086, cc -> 0x0133, IndexOutOfBoundsException -> 0x0138, TryCatch #5 {all -> 0x0086, blocks: (B:17:0x0073, B:32:0x009e, B:34:0x00a6, B:250:0x05d8, B:256:0x05e3, B:272:0x0658, B:35:0x00bf, B:38:0x00c7, B:40:0x00d7, B:42:0x0117, B:44:0x011c, B:46:0x0128, B:52:0x0149, B:51:0x013a, B:54:0x014f, B:56:0x0157, B:57:0x016f, B:59:0x0176, B:61:0x0180, B:63:0x0188, B:67:0x0191, B:71:0x01ab, B:73:0x01c6, B:74:0x01c8, B:76:0x01d2, B:77:0x01d4, B:79:0x01de, B:80:0x01e0, B:82:0x01e7, B:84:0x01ed, B:86:0x021c, B:88:0x0224, B:90:0x0228, B:92:0x024a, B:94:0x0250, B:95:0x0254, B:97:0x0258, B:98:0x0260, B:100:0x0264, B:101:0x026c, B:103:0x0270, B:104:0x0278, B:106:0x027c, B:108:0x0289, B:110:0x0290, B:113:0x02e6, B:114:0x02e9, B:116:0x02ef, B:118:0x02ff, B:120:0x0315, B:119:0x0308, B:122:0x031a, B:124:0x0320, B:125:0x0336, B:126:0x033c, B:127:0x0340, B:129:0x0346, B:131:0x036d, B:133:0x037d, B:135:0x0381, B:136:0x0383, B:138:0x038d, B:139:0x038f, B:141:0x0397, B:143:0x039b, B:144:0x039d, B:157:0x03c1, B:159:0x03c9, B:162:0x03d9, B:164:0x03e2, B:166:0x03ea, B:174:0x0428, B:176:0x0438, B:178:0x043e, B:179:0x0446, B:181:0x044a, B:182:0x0452, B:184:0x0456, B:185:0x045e, B:187:0x0462, B:189:0x046a, B:190:0x046c, B:191:0x046e, B:193:0x0475, B:195:0x047f, B:211:0x050c, B:213:0x0516, B:215:0x051e, B:216:0x0520, B:217:0x0522, B:219:0x052a, B:220:0x0530, B:222:0x0536, B:224:0x053e, B:225:0x0540, B:227:0x0544, B:229:0x054c, B:230:0x054e, B:232:0x0557, B:234:0x055d, B:236:0x0590, B:238:0x0595, B:240:0x05a2, B:241:0x05a7, B:242:0x05aa, B:244:0x05b0, B:246:0x05b5, B:247:0x05b8, B:196:0x048d, B:197:0x04b7, B:199:0x04bf, B:200:0x04cb, B:201:0x04d7, B:203:0x04e1, B:205:0x04e5, B:206:0x04e7, B:207:0x04f0, B:209:0x04f8, B:210:0x0504, B:167:0x03f4, B:168:0x041a, B:170:0x041f, B:172:0x0423, B:173:0x0425, B:161:0x03d1, B:148:0x03a8, B:150:0x03ac, B:152:0x03b0, B:154:0x03b4, B:155:0x03b6, B:156:0x03bd, B:175:0x042e, B:87:0x0221, B:62:0x0185, B:58:0x0172, B:248:0x05ce, B:259:0x05fd, B:264:0x062c, B:269:0x0634, B:262:0x0605, B:271:0x0643), top: B:290:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:274:0x065c A[Catch: all -> 0x0660, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:274:0x065c, B:286:0x0670, B:285:0x066d, B:281:0x0667), top: B:289:0x0005, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0667 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:? A[Catch: all -> 0x0660, SYNTHETIC, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:274:0x065c, B:286:0x0670, B:285:0x066d, B:281:0x0667), top: B:289:0x0005, inners: #7 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final synchronized bn m(long j7) {
        Throwable th;
        com.google.android.libraries.navigation.internal.nk.d dVar;
        fy fyVar;
        bn bnVarJ;
        long j8;
        SparseIntArray sparseIntArrayG;
        com.google.android.libraries.navigation.internal.afa.bj bjVar;
        com.google.android.libraries.navigation.internal.afa.bj bjVar2;
        com.google.android.libraries.navigation.internal.afa.bj bjVar3;
        ab abVarB;
        int i7;
        com.google.android.libraries.navigation.internal.ace.n nVar;
        int i8;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("getStyleEntryLazily");
        try {
            a aVar = this.f32409k;
            try {
                if (aVar.f32411b != null) {
                    int iB = aVar.b(j7);
                    if (iB < 0) {
                        try {
                            bnVarJ = bp.f32571c;
                            dVar = dVarB;
                        } catch (Throwable th2) {
                            th = th2;
                            if (dVarB != null) {
                                throw th;
                            }
                            try {
                                Trace.endSection();
                                throw th;
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                                throw th;
                            }
                        }
                    } else {
                        try {
                            com.google.android.libraries.navigation.internal.acf.b bVar = this.f32409k.f32411b;
                            com.google.android.libraries.navigation.internal.ya.ar.q(bVar);
                            bo boVar = new bo(this.f32408j);
                            com.google.android.libraries.navigation.internal.afa.bj bjVar4 = this.f32402b;
                            com.google.android.libraries.navigation.internal.afa.bj bjVar5 = this.f32403e;
                            com.google.android.libraries.navigation.internal.afa.bj bjVar6 = this.f32404f;
                            com.google.android.libraries.navigation.internal.afa.bj bjVar7 = this.f32405g;
                            com.google.android.libraries.navigation.internal.ace.bq bqVar = (com.google.android.libraries.navigation.internal.ace.bq) ((dg) com.google.android.libraries.navigation.internal.ace.bq.f11623a.H(7)).j(bVar.f12531t, bVar.f12493c.b(iB), bVar.f12493c.a(iB), bVar.f12491a);
                            if ((bqVar.f11625b & 2) != 0) {
                                int i9 = bqVar.f11628e;
                                dVar = dVarB;
                                try {
                                    sparseIntArrayG = bp.g((ie) ((dg) ie.f12303a.H(7)).j(bVar.f12531t, bVar.f12499i.b(i9), bVar.f12499i.a(i9), bVar.f12491a));
                                } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
                                    e = e7;
                                    j8 = j7;
                                    ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1034)).v("getStyleEntryLazily: Error in parsing CompactMultiZoomStyle with id: %s %s", j8, e);
                                    bnVarJ = bp.f32571c;
                                    if (dVar != null) {
                                        Trace.endSection();
                                    }
                                    return bnVarJ;
                                } catch (IndexOutOfBoundsException e8) {
                                    e = e8;
                                    j8 = j7;
                                    ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1034)).v("getStyleEntryLazily: Error in parsing CompactMultiZoomStyle with id: %s %s", j8, e);
                                    bnVarJ = bp.f32571c;
                                    if (dVar != null) {
                                        Trace.endSection();
                                    }
                                    return bnVarJ;
                                }
                            } else {
                                dVar = dVarB;
                                sparseIntArrayG = null;
                            }
                            int size = bqVar.f11627d.size();
                            if (size <= 0) {
                                j8 = j7;
                                bnVarJ = new bn(bqVar.f11626c, null, null, sparseIntArrayG, boVar.f32568c);
                            } else {
                                boVar.c(size);
                                ah ahVar = boVar.f32566a;
                                int i10 = 0;
                                while (i10 < size) {
                                    try {
                                        com.google.android.libraries.navigation.internal.ace.bo boVar2 = (com.google.android.libraries.navigation.internal.ace.bo) bqVar.f11627d.get(i10);
                                        int i11 = size;
                                        if ((boVar2.f11616b & 2) != 0) {
                                            int i12 = boVar2.f11618d;
                                            com.google.android.libraries.navigation.internal.ace.ay ayVar = (com.google.android.libraries.navigation.internal.ace.ay) ((dg) com.google.android.libraries.navigation.internal.ace.ay.f11519a.H(7)).j(bVar.f12531t, bVar.f12494d.b(i12), bVar.f12494d.a(i12), bVar.f12491a);
                                            boVar.f32567b = ayVar.f11526g;
                                            int size2 = ayVar.f11522c.size() + ayVar.f11523d.size();
                                            ahVar.f32348b = ayVar.f11527h;
                                            ahVar.f32372z = ayVar.f11524e;
                                            if (size2 > 0) {
                                                bm[] bmVarArr = new bm[size2];
                                                int i13 = 0;
                                                while (i13 < size2) {
                                                    int iD = ayVar.f11523d.d(i13);
                                                    if (bjVar4.c(iD)) {
                                                        bmVarArr[i13] = (bm) bjVar4.p(iD);
                                                    } else {
                                                        bm bmVarA = bm.a(bVar.g(iD), bVar);
                                                        bmVarArr[i13] = bmVarA;
                                                        bjVar4.a(iD, bmVarA);
                                                    }
                                                    i13++;
                                                    size2 = size2;
                                                }
                                                for (int i14 = 0; i14 < ayVar.f11522c.size(); i14++) {
                                                    bmVarArr[ayVar.f11523d.size() + i14] = bm.a((hz) ayVar.f11522c.get(i14), bVar);
                                                }
                                                ahVar.f32356j = bmVarArr;
                                            } else {
                                                ahVar.f32356j = ai.f32374b;
                                            }
                                            ahVar.f32347a = ayVar.f11528i;
                                            int i15 = ayVar.f11521b;
                                            if ((i15 & 2) != 0) {
                                                ahVar.f32353g = ayVar.f11525f;
                                            } else {
                                                ahVar.f32353g = 0;
                                            }
                                            ahVar.A = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(cf.a(ayVar.f11529j, (i15 & 64) != 0, ayVar.f11530k, bVar), com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP);
                                            ahVar.C = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a(cf.a(ayVar.f11531l, (ayVar.f11521b & 256) != 0, ayVar.f11532m, bVar), com.google.android.libraries.geo.mapcore.internal.vector.gl.o.WRAP_T);
                                            ahVar.B = boVar2.f11617c;
                                            int iA = com.google.android.libraries.navigation.internal.ace.ax.a(ayVar.f11533n);
                                            if (iA == 0) {
                                                iA = com.google.android.libraries.navigation.internal.ace.ax.f11514a;
                                            }
                                            ahVar.T = iA;
                                            int iA2 = com.google.android.libraries.navigation.internal.ace.at.a(ayVar.f11534o);
                                            if (iA2 == 0) {
                                                iA2 = com.google.android.libraries.navigation.internal.ace.at.f11504a;
                                            }
                                            ahVar.U = iA2;
                                            int iA3 = com.google.android.libraries.navigation.internal.ace.av.a(ayVar.f11535p);
                                            if (iA3 == 0) {
                                                iA3 = com.google.android.libraries.navigation.internal.ace.av.f11509a;
                                            }
                                            ahVar.V = iA3;
                                        }
                                        if ((boVar2.f11616b & 32) != 0) {
                                            int i16 = boVar2.f11621g;
                                            jl jlVar = (jl) ((dg) jl.f12422a.H(7)).j(bVar.f12531t, bVar.f12497g.b(i16), bVar.f12497g.a(i16), bVar.f12491a);
                                            boVar.f32567b = jlVar.f12429g;
                                            ahVar.f32350d = jlVar.f12430h;
                                            int i17 = jlVar.f12424b;
                                            if ((i17 & 4) != 0) {
                                                ahVar.f32354h = jlVar.f12427e;
                                            } else {
                                                ahVar.f32354h = 0;
                                            }
                                            if ((i17 & 1) != 0) {
                                                ahVar.f32358l = new bm[]{new bm(jlVar.f12425c, ay.a(jlVar.f12426d), new int[0], 0.0f)};
                                            }
                                            int i18 = jlVar.f12424b;
                                            if ((i18 & 8) != 0) {
                                                ahVar.N = jlVar.f12428f;
                                            }
                                            if ((i18 & 128) != 0) {
                                                ahVar.O = Float.valueOf(jlVar.f12431i);
                                            }
                                            if ((i18 & 256) != 0) {
                                                ahVar.P = Float.valueOf(jlVar.f12432j);
                                            }
                                            if ((i18 & 1024) != 0) {
                                                ahVar.Q = Float.valueOf(jlVar.f12433k);
                                            }
                                            if ((i18 & 2048) != 0) {
                                                ahVar.R = Float.valueOf(jlVar.f12434l);
                                            }
                                        } else {
                                            bjVar6 = bjVar6;
                                            i10 = i10;
                                        }
                                        if ((boVar2.f11616b & 8) != 0) {
                                            int i19 = boVar2.f11620f;
                                            fi fiVar = (fi) ((dg) fi.f12037a.H(7)).j(bVar.f12531t, bVar.f12496f.b(i19), bVar.f12496f.a(i19), bVar.f12491a);
                                            boVar.f32567b = fiVar.f12044g;
                                            ArrayList arrayList = new ArrayList(4);
                                            ArrayList arrayList2 = new ArrayList(4);
                                            arrayList.addAll(fiVar.f12040c);
                                            arrayList.addAll(fiVar.f12042e);
                                            arrayList2.addAll(fiVar.f12041d);
                                            arrayList2.addAll(fiVar.f12043f);
                                            int size3 = arrayList.size() + arrayList2.size();
                                            ahVar.f32371y = fiVar.f12050m;
                                            if (fiVar.f12045h || size3 <= 0) {
                                                ahVar.f32357k = ai.f32374b;
                                            } else {
                                                bm[] bmVarArr2 = new bm[size3];
                                                for (int i20 = 0; i20 < arrayList2.size(); i20++) {
                                                    int iIntValue = ((Integer) arrayList2.get(i20)).intValue();
                                                    if (bjVar4.c(iIntValue)) {
                                                        bmVarArr2[i20] = (bm) bjVar4.p(iIntValue);
                                                    } else {
                                                        bm bmVarA2 = bm.a(bVar.g(iIntValue), bVar);
                                                        bmVarArr2[i20] = bmVarA2;
                                                        bjVar4.a(iIntValue, bmVarA2);
                                                    }
                                                }
                                                for (int i21 = 0; i21 < arrayList.size(); i21++) {
                                                    bmVarArr2[fiVar.f12041d.size() + i21] = bm.a((hz) arrayList.get(i21), bVar);
                                                }
                                                bp.k(fiVar, bmVarArr2);
                                                ahVar.f32357k = bmVarArr2;
                                            }
                                        }
                                        if ((boVar2.f11616b & 4) != 0) {
                                            int i22 = boVar2.f11619e;
                                            em emVar = (em) ((dg) em.f11905a.H(7)).j(bVar.f12531t, bVar.f12495e.b(i22), bVar.f12495e.a(i22), bVar.f12491a);
                                            boolean z6 = emVar.f11917l;
                                            ahVar.f32349c = z6;
                                            if (z6) {
                                                boVar.f32567b = 0;
                                                ahVar.f32360n = null;
                                                ahVar.f32361o = null;
                                                ahVar.f32362p = null;
                                            } else {
                                                boVar.f32567b = emVar.f11914i;
                                                ahVar.f32360n = bv.j(emVar);
                                                if ((emVar.f11907b & 32) != 0) {
                                                    il ilVar = emVar.f11913h;
                                                    if (ilVar == null) {
                                                        ilVar = il.f12319b;
                                                    }
                                                    ahVar.f32361o = bt.v(ilVar);
                                                    il ilVar2 = emVar.f11913h;
                                                    if (ilVar2 == null) {
                                                        ilVar2 = il.f12319b;
                                                    }
                                                    if (ilVar2.f12336r.size() <= 0) {
                                                        il ilVar3 = emVar.f11913h;
                                                        if (ilVar3 == null) {
                                                            ilVar3 = il.f12319b;
                                                        }
                                                        if (ilVar3.f12337s.size() > 0) {
                                                        }
                                                        if (emVar.f11910e.size() <= 0 || emVar.f11911f.size() > 0) {
                                                            abVarB = ab.b(emVar.f11911f, emVar.f11910e, bjVar5, bVar);
                                                        }
                                                        ahVar.f32362p = abVarB;
                                                        i7 = emVar.f11907b;
                                                        if ((262144 & i7) != 0) {
                                                            i8 = emVar.f11926u;
                                                            if (bjVar7.c(i8)) {
                                                                ahVar.a((com.google.android.libraries.navigation.internal.ace.n) bjVar7.p(i8));
                                                            } else {
                                                                com.google.android.libraries.navigation.internal.ace.n nVar2 = (com.google.android.libraries.navigation.internal.ace.n) ((dg) com.google.android.libraries.navigation.internal.ace.n.f12445a.H(7)).j(bVar.f12531t, bVar.f12507q.b(i8), bVar.f12507q.a(i8), bVar.f12491a);
                                                                ahVar.a(nVar2);
                                                                bjVar7.a(i8, nVar2);
                                                            }
                                                        } else if ((i7 & 131072) != 0) {
                                                            nVar = emVar.f11925t;
                                                            if (nVar == null) {
                                                                nVar = com.google.android.libraries.navigation.internal.ace.n.f12445a;
                                                            }
                                                            ahVar.a(nVar);
                                                        }
                                                        ahVar.M = emVar.f11927v;
                                                    }
                                                    il ilVar4 = emVar.f11913h;
                                                    com.google.android.libraries.navigation.internal.adh.bq bqVar2 = (ilVar4 == null ? il.f12319b : ilVar4).f12337s;
                                                    if (ilVar4 == null) {
                                                        ilVar4 = il.f12319b;
                                                    }
                                                    abVarB = ab.b(bqVar2, ilVar4.f12336r, bjVar5, bVar);
                                                    if (emVar.f11910e.size() <= 0) {
                                                        abVarB = ab.b(emVar.f11911f, emVar.f11910e, bjVar5, bVar);
                                                    } else {
                                                        abVarB = ab.b(emVar.f11911f, emVar.f11910e, bjVar5, bVar);
                                                    }
                                                    ahVar.f32362p = abVarB;
                                                    i7 = emVar.f11907b;
                                                    if ((262144 & i7) != 0) {
                                                        i8 = emVar.f11926u;
                                                        if (bjVar7.c(i8)) {
                                                            ahVar.a((com.google.android.libraries.navigation.internal.ace.n) bjVar7.p(i8));
                                                        } else {
                                                            com.google.android.libraries.navigation.internal.ace.n nVar3 = (com.google.android.libraries.navigation.internal.ace.n) ((dg) com.google.android.libraries.navigation.internal.ace.n.f12445a.H(7)).j(bVar.f12531t, bVar.f12507q.b(i8), bVar.f12507q.a(i8), bVar.f12491a);
                                                            ahVar.a(nVar3);
                                                            bjVar7.a(i8, nVar3);
                                                        }
                                                    } else if ((i7 & 131072) != 0) {
                                                        nVar = emVar.f11925t;
                                                        if (nVar == null) {
                                                            nVar = com.google.android.libraries.navigation.internal.ace.n.f12445a;
                                                        }
                                                        ahVar.a(nVar);
                                                    }
                                                    ahVar.M = emVar.f11927v;
                                                } else {
                                                    ahVar.f32361o = null;
                                                }
                                                abVarB = null;
                                                if (emVar.f11910e.size() <= 0) {
                                                    abVarB = ab.b(emVar.f11911f, emVar.f11910e, bjVar5, bVar);
                                                } else {
                                                    abVarB = ab.b(emVar.f11911f, emVar.f11910e, bjVar5, bVar);
                                                }
                                                ahVar.f32362p = abVarB;
                                                i7 = emVar.f11907b;
                                                if ((262144 & i7) != 0) {
                                                    i8 = emVar.f11926u;
                                                    if (bjVar7.c(i8)) {
                                                        ahVar.a((com.google.android.libraries.navigation.internal.ace.n) bjVar7.p(i8));
                                                    } else {
                                                        com.google.android.libraries.navigation.internal.ace.n nVar4 = (com.google.android.libraries.navigation.internal.ace.n) ((dg) com.google.android.libraries.navigation.internal.ace.n.f12445a.H(7)).j(bVar.f12531t, bVar.f12507q.b(i8), bVar.f12507q.a(i8), bVar.f12491a);
                                                        ahVar.a(nVar4);
                                                        bjVar7.a(i8, nVar4);
                                                    }
                                                } else if ((i7 & 131072) != 0) {
                                                    nVar = emVar.f11925t;
                                                    if (nVar == null) {
                                                        nVar = com.google.android.libraries.navigation.internal.ace.n.f12445a;
                                                    }
                                                    ahVar.a(nVar);
                                                }
                                                ahVar.M = emVar.f11927v;
                                            }
                                            int i23 = emVar.f11907b;
                                            if ((i23 & 1024) != 0) {
                                                ahVar.f32363q = ay.a(emVar.f11918m);
                                            }
                                            if ((i23 & 2048) != 0) {
                                                ahVar.f32364r = ay.a(emVar.f11919n);
                                            }
                                            if ((i23 & 4096) != 0) {
                                                ahVar.f32365s = ay.a(emVar.f11920o);
                                            }
                                            if ((i23 & 8192) != 0) {
                                                el elVarB = el.b(emVar.f11921p);
                                                if (elVarB == null) {
                                                    elVarB = el.SUBTITLE_ANNOTATE_UNKNOWN;
                                                }
                                                ahVar.F = elVarB;
                                            }
                                            int i24 = emVar.f11907b;
                                            if ((65536 & i24) != 0) {
                                                int i25 = emVar.f11924s;
                                                bjVar2 = bjVar6;
                                                if (bjVar2.c(i25)) {
                                                    ahVar.G = (com.google.android.libraries.navigation.internal.ace.ai) bjVar2.p(i25);
                                                    bjVar3 = bjVar4;
                                                    bjVar = bjVar5;
                                                } else {
                                                    com.google.android.libraries.navigation.internal.ace.ai aiVar = com.google.android.libraries.navigation.internal.ace.ai.f11474a;
                                                    bjVar3 = bjVar4;
                                                    bjVar = bjVar5;
                                                    com.google.android.libraries.navigation.internal.ace.ai aiVar2 = (com.google.android.libraries.navigation.internal.ace.ai) ((dg) aiVar.H(7)).j(bVar.f12531t, bVar.f12501k.b(i25), bVar.f12501k.a(i25), bVar.f12491a);
                                                    com.google.android.libraries.navigation.internal.ace.ah ahVar2 = (com.google.android.libraries.navigation.internal.ace.ah) aiVar.q();
                                                    for (int i26 = 0; i26 < aiVar2.f11476b.size(); i26++) {
                                                        ahVar2.c(aiVar2.f11476b.d(i26));
                                                    }
                                                    com.google.android.libraries.navigation.internal.ace.ai aiVar3 = (com.google.android.libraries.navigation.internal.ace.ai) ahVar2.v();
                                                    ahVar.G = aiVar3;
                                                    bjVar2.a(i25, aiVar3);
                                                }
                                            } else {
                                                bjVar = bjVar5;
                                                bjVar2 = bjVar6;
                                                bjVar3 = bjVar4;
                                                if ((i24 & 16384) != 0) {
                                                    com.google.android.libraries.navigation.internal.ace.ai aiVar4 = emVar.f11922q;
                                                    if (aiVar4 == null) {
                                                        aiVar4 = com.google.android.libraries.navigation.internal.ace.ai.f11474a;
                                                    }
                                                    com.google.android.libraries.navigation.internal.ace.ah ahVar3 = (com.google.android.libraries.navigation.internal.ace.ah) com.google.android.libraries.navigation.internal.ace.ai.f11474a.q();
                                                    for (int i27 = 0; i27 < aiVar4.f11476b.size(); i27++) {
                                                        ahVar3.c(aiVar4.f11476b.d(i27));
                                                    }
                                                    ahVar.G = (com.google.android.libraries.navigation.internal.ace.ai) ahVar3.v();
                                                }
                                            }
                                            ahVar.H = emVar.f11923r;
                                            if ((emVar.f11907b & 128) != 0) {
                                                com.google.android.libraries.navigation.internal.ace.b bVarB = com.google.android.libraries.navigation.internal.ace.b.b(emVar.f11915j);
                                                if (bVarB == null) {
                                                    bVarB = com.google.android.libraries.navigation.internal.ace.b.CENTER;
                                                }
                                                ahVar.I = bVarB;
                                            }
                                            if (emVar.f11928w.size() > 0) {
                                                ahVar.J = ak.a(emVar);
                                            }
                                            if ((emVar.f11907b & 256) != 0) {
                                                ej ejVarB = ej.b(emVar.f11916k);
                                                if (ejVarB == null) {
                                                    ejVarB = ej.PROJECTION_SCREEN_ALIGNED;
                                                }
                                                if (ejVarB != ej.UNKNOWN_PROJECTION_BEHAVIOR) {
                                                    ej ejVarB2 = ej.b(emVar.f11916k);
                                                    if (ejVarB2 == null) {
                                                        ejVarB2 = ej.PROJECTION_SCREEN_ALIGNED;
                                                    }
                                                    ahVar.K = ejVarB2;
                                                }
                                            }
                                        } else {
                                            bjVar = bjVar5;
                                            bjVar2 = bjVar6;
                                            bjVar3 = bjVar4;
                                        }
                                        if ((boVar2.f11616b & 64) != 0) {
                                            int i28 = boVar2.f11622h;
                                            ha haVar = (ha) ((dg) ha.f12196a.H(7)).j(bVar.f12531t, bVar.f12498h.b(i28), bVar.f12498h.a(i28), bVar.f12491a);
                                            ahVar.f32351e = haVar.f12200d;
                                            boVar.f32567b = haVar.f12199c;
                                            if (haVar.f12198b.size() == 20) {
                                                float[] fArr = new float[20];
                                                for (int i29 = 0; i29 < 20; i29++) {
                                                    float fD = haVar.f12198b.d(i29);
                                                    fArr[i29] = fD;
                                                    if (i29 % 5 == 4) {
                                                        fArr[i29] = fD * 255.0f;
                                                    }
                                                }
                                                ahVar.f32367u = fArr;
                                                if (haVar.f12200d) {
                                                    Arrays.toString(fArr);
                                                }
                                            } else {
                                                ahVar.f32367u = null;
                                            }
                                        }
                                        boVar.b(boVar2.f11617c);
                                        i10++;
                                        bjVar6 = bjVar2;
                                        size = i11;
                                        sparseIntArrayG = sparseIntArrayG;
                                        bqVar = bqVar;
                                        bjVar4 = bjVar3;
                                        bjVar5 = bjVar;
                                    } catch (com.google.android.libraries.navigation.internal.adh.cc e9) {
                                        e = e9;
                                        j8 = j7;
                                        ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1034)).v("getStyleEntryLazily: Error in parsing CompactMultiZoomStyle with id: %s %s", j8, e);
                                        bnVarJ = bp.f32571c;
                                        if (dVar != null) {
                                            Trace.endSection();
                                        }
                                        return bnVarJ;
                                    } catch (IndexOutOfBoundsException e10) {
                                        e = e10;
                                        j8 = j7;
                                        ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1034)).v("getStyleEntryLazily: Error in parsing CompactMultiZoomStyle with id: %s %s", j8, e);
                                        bnVarJ = bp.f32571c;
                                        if (dVar != null) {
                                            Trace.endSection();
                                        }
                                        return bnVarJ;
                                    }
                                }
                                bnVarJ = boVar.a(bqVar.f11626c, sparseIntArrayG);
                                j8 = j7;
                            }
                            try {
                                f(j8, bnVarJ);
                            } catch (com.google.android.libraries.navigation.internal.adh.cc e11) {
                                e = e11;
                                ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1034)).v("getStyleEntryLazily: Error in parsing CompactMultiZoomStyle with id: %s %s", j8, e);
                                bnVarJ = bp.f32571c;
                            } catch (IndexOutOfBoundsException e12) {
                                e = e12;
                                ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1034)).v("getStyleEntryLazily: Error in parsing CompactMultiZoomStyle with id: %s %s", j8, e);
                                bnVarJ = bp.f32571c;
                            }
                        } catch (com.google.android.libraries.navigation.internal.adh.cc e13) {
                            e = e13;
                            dVar = dVarB;
                            j8 = j7;
                            ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1034)).v("getStyleEntryLazily: Error in parsing CompactMultiZoomStyle with id: %s %s", j8, e);
                            bnVarJ = bp.f32571c;
                            if (dVar != null) {
                                Trace.endSection();
                            }
                            return bnVarJ;
                        } catch (IndexOutOfBoundsException e14) {
                            e = e14;
                            dVar = dVarB;
                            j8 = j7;
                            ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1034)).v("getStyleEntryLazily: Error in parsing CompactMultiZoomStyle with id: %s %s", j8, e);
                            bnVarJ = bp.f32571c;
                            if (dVar != null) {
                                Trace.endSection();
                            }
                            return bnVarJ;
                        }
                    }
                } else {
                    dVar = dVarB;
                    try {
                        int iB2 = aVar.b(j7);
                        if (iB2 < 0) {
                            fyVar = null;
                        } else {
                            com.google.android.libraries.navigation.internal.acf.c cVar = aVar.f32410a;
                            com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
                            fyVar = (fy) ((dg) fy.f12099a.H(7)).j(cVar.f12531t, cVar.f12516c.b(iB2), cVar.f12516c.a(iB2), cVar.f12514a);
                        }
                        if (fyVar == null) {
                            bnVarJ = bp.f32571c;
                        } else {
                            bnVarJ = bp.j(fyVar, new bo(this.f32408j));
                            f(j7, bnVarJ);
                        }
                    } catch (com.google.android.libraries.navigation.internal.adh.cc e15) {
                        e = e15;
                        ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1033)).v("getStyleEntryLazily: Error in parsing MultiZoomStyle with id: %s %s", j7, e);
                        bnVarJ = bp.f32571c;
                    } catch (IndexOutOfBoundsException e16) {
                        e = e16;
                        ((com.google.android.libraries.navigation.internal.ye.h) f32401a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1033)).v("getStyleEntryLazily: Error in parsing MultiZoomStyle with id: %s %s", j7, e);
                        bnVarJ = bp.f32571c;
                    }
                }
                if (dVar != null) {
                    Trace.endSection();
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                if (dVarB != null) {
                    throw th;
                }
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        return bnVarJ;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final int a() {
        int i7;
        synchronized (this.f32407i) {
            i7 = this.f32407i.f19445k;
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final bn b(int i7) {
        bn bnVar;
        synchronized (this) {
            try {
                if (!this.f32406h.c(i7)) {
                    this.f32406h.a(i7, c(l(i7)));
                }
                bnVar = (bn) this.f32406h.p(i7);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final bn c(long j7) {
        bn bnVar;
        synchronized (this.f32407i) {
            bnVar = (bn) this.f32407i.aN(j7);
        }
        return bnVar == null ? m(j7) : bnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final bn d(int i7, ey eyVar, br brVar) {
        return eyVar.isEmpty() ? b(i7) : c(brVar.a(l(i7), eyVar));
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bp
    public final byte[] e() {
        return this.f32409k.f32412c;
    }

    public final void f(long j7, bn bnVar) {
        synchronized (this.f32407i) {
            this.f32407i.a(j7, bnVar);
        }
    }

    public an(a aVar, boolean z6) {
        this.f32402b = new com.google.android.libraries.navigation.internal.afa.be();
        this.f32403e = new com.google.android.libraries.navigation.internal.afa.be();
        this.f32404f = new com.google.android.libraries.navigation.internal.afa.be();
        this.f32405g = new com.google.android.libraries.navigation.internal.afa.be();
        this.f32406h = new com.google.android.libraries.navigation.internal.afa.be();
        this.f32407i = new du();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("StyleEntryTable.<init>");
        try {
            this.f32409k = aVar;
            this.f32408j = z6;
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
}
