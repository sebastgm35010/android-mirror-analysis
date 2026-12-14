package com.google.android.libraries.navigation.internal.qd;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aeg.dc;
import java.io.IOException;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public class aa implements com.google.android.libraries.navigation.internal.qe.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f33241a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.aa");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f33242q = TimeUnit.MINUTES.toMillis(10);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.yo.m f33243r = com.google.android.libraries.navigation.internal.yo.aa.f40531a;
    private final Runnable A;
    private long B;
    private final bt D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cg f33245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f33246d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.an f33248f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f33251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qe.f f33252j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Executor f33254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Executor f33255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f33256n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f33257o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final cd f33258p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ba f33259s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.py.v f33260t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.aw f33262v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ps.ca f33263w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile int f33264x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qe.e f33265y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f33266z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33244b = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile boolean f33261u = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f33247e = new m();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f33249g = new u();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f33250h = new w();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile long f33253k = 0;
    private final Map C = new EnumMap(com.google.android.libraries.navigation.internal.kd.p.class);

    public aa(com.google.android.libraries.geo.mapcore.api.model.aw awVar, com.google.android.libraries.navigation.internal.ps.ca caVar, cd cdVar, com.google.android.libraries.navigation.internal.qe.f fVar, com.google.android.libraries.navigation.internal.qe.e eVar, com.google.android.libraries.navigation.internal.py.v vVar, com.google.android.libraries.geo.mapcore.api.model.ba baVar, com.google.android.libraries.navigation.internal.kc.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, Runnable runnable, com.google.android.libraries.navigation.internal.mb.b bVar, Executor executor, Executor executor2, int i7, bt btVar, cg cgVar) {
        this.f33251i = -1;
        this.f33262v = awVar;
        com.google.android.libraries.navigation.internal.acg.an anVar = awVar.f3671c;
        this.f33248f = anVar;
        this.f33263w = caVar;
        this.f33266z = aVar;
        this.f33256n = aVar2;
        this.A = runnable;
        this.f33246d = bVar;
        this.f33254l = executor;
        this.f33255m = executor2;
        this.f33258p = cdVar;
        this.f33259s = baVar;
        this.f33245c = cgVar;
        this.f33252j = fVar;
        this.f33265y = eVar;
        this.f33260t = vVar;
        this.f33251i = i7;
        this.D = btVar;
        com.google.android.libraries.navigation.internal.nv.p pVar = (com.google.android.libraries.navigation.internal.nv.p) aVar2.a();
        this.f33264x = f(anVar, pVar.f());
        this.f33257o = ((com.google.android.libraries.navigation.internal.nv.d) pVar.b()).f29555a;
    }

    private final void B(final bs bsVar) {
        this.f33254l.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.q
            /* JADX WARN: Code duplicated, block: B:100:0x01e0 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:105:0x01f1 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:106:0x01f4 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:146:0x02a7 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:148:0x02b2  */
            /* JADX WARN: Code duplicated, block: B:149:0x02b4  */
            /* JADX WARN: Code duplicated, block: B:151:0x02b7  */
            /* JADX WARN: Code duplicated, block: B:152:0x02b9  */
            /* JADX WARN: Code duplicated, block: B:160:0x02cf A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:161:0x02d1 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:162:0x02d6  */
            /* JADX WARN: Code duplicated, block: B:164:0x02d9 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:165:0x02db A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:166:0x02de A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:168:0x02e8 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:169:0x02ea A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:171:0x02f0 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:172:0x02f3 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:177:0x02ff  */
            /* JADX WARN: Code duplicated, block: B:180:0x0304 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:183:0x0310 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:189:0x0334  */
            /* JADX WARN: Code duplicated, block: B:192:0x0339 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:194:0x034e A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:198:0x0367 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:200:0x0383 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:201:0x0393 A[Catch: all -> 0x01c9, TryCatch #7 {all -> 0x01c9, blocks: (B:109:0x0216, B:111:0x021a, B:112:0x021f, B:114:0x0222, B:116:0x0226, B:118:0x022e, B:119:0x023b, B:121:0x023e, B:123:0x0244, B:131:0x0261, B:133:0x0279, B:135:0x027e, B:136:0x0288, B:134:0x027c, B:126:0x024f, B:128:0x0258, B:138:0x028c, B:139:0x0291, B:146:0x02a7, B:153:0x02ba, B:155:0x02be, B:159:0x02c6, B:165:0x02db, B:167:0x02e0, B:180:0x0304, B:181:0x0307, B:183:0x0310, B:184:0x031a, B:190:0x0335, B:192:0x0339, B:194:0x034e, B:195:0x0358, B:196:0x0365, B:198:0x0367, B:200:0x0383, B:202:0x0396, B:203:0x039b, B:201:0x0393, B:166:0x02de, B:169:0x02ea, B:171:0x02f0, B:174:0x02f7, B:172:0x02f3, B:161:0x02d1, B:141:0x0294, B:143:0x029a, B:144:0x02a4, B:108:0x020b, B:100:0x01e0, B:103:0x01e8, B:105:0x01f1, B:107:0x01f6, B:106:0x01f4, B:83:0x01ab, B:86:0x01b6, B:88:0x01bc, B:93:0x01cc, B:218:0x03c2), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:206:0x03a0 A[Catch: all -> 0x03b6, TryCatch #16 {all -> 0x03b6, blocks: (B:204:0x039c, B:206:0x03a0, B:208:0x03a8, B:211:0x03b3, B:215:0x03bb, B:214:0x03b9, B:219:0x03c3), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:208:0x03a8 A[Catch: all -> 0x03b6, TryCatch #16 {all -> 0x03b6, blocks: (B:204:0x039c, B:206:0x03a0, B:208:0x03a8, B:211:0x03b3, B:215:0x03bb, B:214:0x03b9, B:219:0x03c3), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:214:0x03b9 A[Catch: all -> 0x03b6, TryCatch #16 {all -> 0x03b6, blocks: (B:204:0x039c, B:206:0x03a0, B:208:0x03a8, B:211:0x03b3, B:215:0x03bb, B:214:0x03b9, B:219:0x03c3), top: B:349:0x014f }] */
            /* JADX WARN: Code duplicated, block: B:244:0x0413 A[Catch: all -> 0x0330, TryCatch #13 {all -> 0x0330, blocks: (B:185:0x031b, B:242:0x040c, B:244:0x0413, B:246:0x0417, B:248:0x041b, B:227:0x03d1, B:226:0x03ce, B:216:0x03be, B:241:0x0409, B:317:0x04f4, B:316:0x04f1, B:222:0x03c8, B:312:0x04eb), top: B:360:0x0075, inners: #9, #11 }] */
            /* JADX WARN: Code duplicated, block: B:250:0x041f A[Catch: all -> 0x0423, TRY_ENTER, TryCatch #1 {all -> 0x0423, blocks: (B:250:0x041f, B:253:0x0426, B:255:0x0432, B:257:0x0438, B:259:0x0445, B:260:0x044c, B:286:0x04b8, B:287:0x04bb, B:301:0x04d7, B:302:0x04da, B:299:0x04d4, B:298:0x04d1, B:311:0x04ea, B:310:0x04e7, B:325:0x0501, B:324:0x0500, B:323:0x04fd, B:306:0x04e1, B:289:0x04c3, B:294:0x04cb, B:265:0x0479, B:267:0x047f, B:269:0x048a, B:271:0x0490, B:280:0x04a5, B:284:0x04b3, B:319:0x04f7), top: B:338:0x0013, inners: #3, #5, #12, #15, #19 }] */
            /* JADX WARN: Code duplicated, block: B:255:0x0432 A[Catch: all -> 0x0423, TryCatch #1 {all -> 0x0423, blocks: (B:250:0x041f, B:253:0x0426, B:255:0x0432, B:257:0x0438, B:259:0x0445, B:260:0x044c, B:286:0x04b8, B:287:0x04bb, B:301:0x04d7, B:302:0x04da, B:299:0x04d4, B:298:0x04d1, B:311:0x04ea, B:310:0x04e7, B:325:0x0501, B:324:0x0500, B:323:0x04fd, B:306:0x04e1, B:289:0x04c3, B:294:0x04cb, B:265:0x0479, B:267:0x047f, B:269:0x048a, B:271:0x0490, B:280:0x04a5, B:284:0x04b3, B:319:0x04f7), top: B:338:0x0013, inners: #3, #5, #12, #15, #19 }] */
            /* JADX WARN: Code duplicated, block: B:262:0x0474 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:263:0x0476  */
            /* JADX WARN: Code duplicated, block: B:264:0x0478  */
            /* JADX WARN: Code duplicated, block: B:267:0x047f A[Catch: all -> 0x0493, TryCatch #15 {all -> 0x0493, blocks: (B:265:0x0479, B:267:0x047f, B:269:0x048a, B:271:0x0490, B:280:0x04a5, B:284:0x04b3), top: B:362:0x0479, outer: #1 }] */
            /* JADX WARN: Code duplicated, block: B:274:0x049b A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:275:0x049d  */
            /* JADX WARN: Code duplicated, block: B:276:0x049f  */
            /* JADX WARN: Code duplicated, block: B:278:0x04a2  */
            /* JADX WARN: Code duplicated, block: B:279:0x04a4  */
            /* JADX WARN: Code duplicated, block: B:282:0x04b0  */
            /* JADX WARN: Code duplicated, block: B:283:0x04b2  */
            /* JADX WARN: Code duplicated, block: B:286:0x04b8 A[Catch: all -> 0x0423, TRY_ENTER, TryCatch #1 {all -> 0x0423, blocks: (B:250:0x041f, B:253:0x0426, B:255:0x0432, B:257:0x0438, B:259:0x0445, B:260:0x044c, B:286:0x04b8, B:287:0x04bb, B:301:0x04d7, B:302:0x04da, B:299:0x04d4, B:298:0x04d1, B:311:0x04ea, B:310:0x04e7, B:325:0x0501, B:324:0x0500, B:323:0x04fd, B:306:0x04e1, B:289:0x04c3, B:294:0x04cb, B:265:0x0479, B:267:0x047f, B:269:0x048a, B:271:0x0490, B:280:0x04a5, B:284:0x04b3, B:319:0x04f7), top: B:338:0x0013, inners: #3, #5, #12, #15, #19 }] */
            /* JADX WARN: Code duplicated, block: B:301:0x04d7 A[Catch: all -> 0x0423, TryCatch #1 {all -> 0x0423, blocks: (B:250:0x041f, B:253:0x0426, B:255:0x0432, B:257:0x0438, B:259:0x0445, B:260:0x044c, B:286:0x04b8, B:287:0x04bb, B:301:0x04d7, B:302:0x04da, B:299:0x04d4, B:298:0x04d1, B:311:0x04ea, B:310:0x04e7, B:325:0x0501, B:324:0x0500, B:323:0x04fd, B:306:0x04e1, B:289:0x04c3, B:294:0x04cb, B:265:0x0479, B:267:0x047f, B:269:0x048a, B:271:0x0490, B:280:0x04a5, B:284:0x04b3, B:319:0x04f7), top: B:338:0x0013, inners: #3, #5, #12, #15, #19 }] */
            /* JADX WARN: Code duplicated, block: B:345:0x04c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:367:0x04f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:378:? A[Catch: all -> 0x0423, SYNTHETIC, TryCatch #1 {all -> 0x0423, blocks: (B:250:0x041f, B:253:0x0426, B:255:0x0432, B:257:0x0438, B:259:0x0445, B:260:0x044c, B:286:0x04b8, B:287:0x04bb, B:301:0x04d7, B:302:0x04da, B:299:0x04d4, B:298:0x04d1, B:311:0x04ea, B:310:0x04e7, B:325:0x0501, B:324:0x0500, B:323:0x04fd, B:306:0x04e1, B:289:0x04c3, B:294:0x04cb, B:265:0x0479, B:267:0x047f, B:269:0x048a, B:271:0x0490, B:280:0x04a5, B:284:0x04b3, B:319:0x04f7), top: B:338:0x0013, inners: #3, #5, #12, #15, #19 }] */
            /* JADX WARN: Code duplicated, block: B:99:0x01df A[ADDED_TO_REGION] */
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                Throwable th;
                Throwable th2;
                boolean z6;
                com.google.android.libraries.navigation.internal.qe.h hVar;
                com.google.android.libraries.navigation.internal.qe.h hVar2;
                com.google.android.libraries.navigation.internal.ps.bw bwVar;
                bs bsVar2;
                com.google.android.libraries.navigation.internal.qe.h hVar3;
                com.google.android.libraries.navigation.internal.nk.d dVarB;
                boolean z7;
                boolean z8;
                com.google.android.libraries.navigation.internal.ps.bw bwVar2;
                com.google.android.libraries.navigation.internal.nk.d dVarB2;
                com.google.android.libraries.navigation.internal.xv.a aVarA;
                Throwable th3;
                com.google.android.libraries.navigation.internal.dv.s sVar;
                boolean z9;
                boolean z10;
                com.google.android.libraries.navigation.internal.kd.y yVar;
                z zVar;
                com.google.android.libraries.navigation.internal.qe.d dVar;
                com.google.android.libraries.navigation.internal.qe.d dVar2;
                boolean z11;
                com.google.android.libraries.navigation.internal.qe.d dVar3;
                com.google.android.libraries.navigation.internal.qe.d dVar4;
                com.google.android.libraries.navigation.internal.dv.s sVar2;
                com.google.android.libraries.navigation.internal.ps.bw bwVarB;
                int i7;
                boolean zJ;
                v vVar;
                com.google.android.libraries.navigation.internal.ps.bw bwVar3;
                bs bsVarM;
                com.google.android.libraries.navigation.internal.ps.bw bwVar4;
                bs bsVarM2;
                com.google.android.libraries.navigation.internal.ps.bw bwVar5;
                com.google.android.libraries.navigation.internal.kd.p pVar;
                bs bsVar3 = bsVar;
                com.google.android.libraries.navigation.internal.acg.an anVar = ((l) bsVar3).f33563a;
                aa aaVar = this.f33579a;
                com.google.android.libraries.navigation.internal.xv.a aVarC = com.google.android.libraries.navigation.internal.xv.d.c("DashServerTileStore.addTileRequest ", anVar);
                try {
                    try {
                        synchronized (aaVar.f33244b) {
                            try {
                                if (((l) bsVar3).f33563a != aaVar.f33248f) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) aa.f33241a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1088)).p("Tile type mismatch");
                                }
                                if (((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) aaVar.f33256n.a()).e()).f29643e) {
                                    com.google.android.libraries.navigation.internal.hb.b bVar = ((l) bsVar3).f33571i;
                                    com.google.android.libraries.navigation.internal.acg.an anVar2 = ((l) bsVar3).f33563a;
                                    com.google.android.libraries.navigation.internal.acd.i iVar = bVar.f25660a;
                                    if (!iVar.f15117b.G()) {
                                        iVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.acd.j jVar = (com.google.android.libraries.navigation.internal.acd.j) iVar.f15117b;
                                    com.google.android.libraries.navigation.internal.acd.j jVar2 = com.google.android.libraries.navigation.internal.acd.j.f11433a;
                                    jVar.f11439f = anVar2.af;
                                    jVar.f11435b |= 8;
                                }
                                w wVar = aaVar.f33250h;
                                aaVar.f33249g.a();
                                com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("DashServerTileStore.doLocalRequest 1");
                                try {
                                    try {
                                        u uVar = aaVar.f33249g;
                                        com.google.android.libraries.navigation.internal.xv.a aVarA2 = com.google.android.libraries.navigation.internal.xv.d.a("Tile lookup from in-memory Cache");
                                        try {
                                            com.google.android.libraries.navigation.internal.ps.bw bwVarC = aaVar.c(aaVar.f33258p.f33484b, ((l) bsVar3).f33564b, bsVar3);
                                            try {
                                                try {
                                                    if (bwVarC == null) {
                                                        aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27568u, bsVar3);
                                                        aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11431i);
                                                    } else {
                                                        aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27569v, bsVar3);
                                                        com.google.android.libraries.navigation.internal.dv.s sVarB = bwVarC.b();
                                                        if (!com.google.android.libraries.navigation.internal.ps.cb.b(sVarB, aaVar.f33246d)) {
                                                            if (aaVar.f33258p.f33484b.j(bwVarC) || aaVar.u(bwVarC)) {
                                                                aVarC = aVarC;
                                                                z6 = false;
                                                                try {
                                                                    aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27573z, bsVar3);
                                                                    uVar.f33587a = true;
                                                                    uVar.f33588b = com.google.android.libraries.navigation.internal.qe.h.NOT_EXIST;
                                                                    if (aaVar.u(bwVarC)) {
                                                                        bs bsVarM3 = aaVar.m(bwVarC, bsVar3);
                                                                        uVar.f33590d = bsVarM3;
                                                                        if (bsVarM3 == null) {
                                                                            aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27570w, bsVar3);
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    th2 = th;
                                                                    try {
                                                                        aVarA2.close();
                                                                        throw th2;
                                                                    } catch (Throwable th5) {
                                                                        th2.addSuppressed(th5);
                                                                        throw th2;
                                                                    }
                                                                }
                                                            } else {
                                                                if (!bsVar3.l()) {
                                                                    bs bsVarM4 = aaVar.m(bwVarC, bsVar3);
                                                                    uVar.f33590d = bsVarM4;
                                                                    uVar.f33588b = com.google.android.libraries.navigation.internal.qe.h.OK;
                                                                    uVar.f33589c = bwVarC;
                                                                    uVar.f33587a = true;
                                                                    if (bsVarM4 == null) {
                                                                        aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27570w, bsVar3);
                                                                    }
                                                                    aaVar.n(com.google.android.libraries.navigation.internal.kd.q.D, bsVar3);
                                                                } else if (!bsVar3.l()) {
                                                                    aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27568u, bsVar3);
                                                                    aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11431i);
                                                                } else if (com.google.android.libraries.navigation.internal.ps.cb.d(sVarB, aaVar.f33246d)) {
                                                                    aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27571x, bsVar3);
                                                                    aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11425c);
                                                                } else {
                                                                    uVar.f33588b = com.google.android.libraries.navigation.internal.qe.h.OK;
                                                                    uVar.f33587a = true;
                                                                    uVar.f33589c = bwVarC;
                                                                    aaVar.n(com.google.android.libraries.navigation.internal.kd.q.E, bsVar3);
                                                                }
                                                                aVarC = aVarC;
                                                                z6 = false;
                                                            }
                                                            aaVar.z(bsVar3, com.google.android.libraries.navigation.internal.acd.f.f11417b);
                                                            aaVar.s(bsVar3, com.google.android.libraries.navigation.internal.kd.p.MEMORY);
                                                            aVarA2.close();
                                                            if (((l) bsVar3).f33566d && !uVar.f33587a && uVar.f33590d == null) {
                                                                uVar.f33590d = bsVar3;
                                                            }
                                                            if (dVarB3 != null) {
                                                                Trace.endSection();
                                                            }
                                                            hVar = aaVar.f33249g.f33588b;
                                                            if (hVar.equals(com.google.android.libraries.navigation.internal.qe.h.NOT_FOUND_LOCALLY) && aaVar.f33249g.f33590d != null && !aaVar.f33245c.c(((l) bsVar3).f33564b)) {
                                                                hVar = com.google.android.libraries.navigation.internal.qe.h.NETWORK_ERROR;
                                                                aaVar.f33249g.f33590d = null;
                                                            }
                                                            u uVar2 = aaVar.f33249g;
                                                            com.google.android.libraries.navigation.internal.ps.bw bwVar6 = uVar2.f33589c;
                                                            bs bsVar4 = uVar2.f33590d;
                                                            wVar.f33593a = bwVar6;
                                                            wVar.f33594b = hVar;
                                                            wVar.f33595c = bsVar4;
                                                            uVar2.a();
                                                            w wVar2 = aaVar.f33250h;
                                                            hVar2 = wVar2.f33594b;
                                                            bwVar = wVar2.f33593a;
                                                            bsVar2 = wVar2.f33595c;
                                                            wVar2.f33593a = null;
                                                            hVar3 = com.google.android.libraries.navigation.internal.qe.h.OK;
                                                            wVar2.f33594b = hVar3;
                                                            wVar2.f33595c = null;
                                                            dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DashServerTileStore.addTileRequest.notifyTile");
                                                            if (bwVar != null) {
                                                                if (dVarB != null) {
                                                                    z7 = z6;
                                                                } else {
                                                                    z7 = true;
                                                                }
                                                                try {
                                                                    if (hVar2.equals(hVar3) && bs.m(((l) bsVar3).f33572j) && !aaVar.v(bwVar)) {
                                                                        hVar2 = com.google.android.libraries.navigation.internal.qe.h.NOT_OFFLINEABLE;
                                                                    }
                                                                } catch (Throwable th6) {
                                                                    if (true == z7) {
                                                                        throw th6;
                                                                    }
                                                                    try {
                                                                        Trace.endSection();
                                                                        throw th6;
                                                                    } catch (Throwable th7) {
                                                                        th6.addSuppressed(th7);
                                                                        throw th6;
                                                                    }
                                                                    throw th;
                                                                }
                                                            } else if (dVarB != null) {
                                                                z7 = z6;
                                                            } else {
                                                                z7 = true;
                                                            }
                                                            if (bsVar2 != null) {
                                                                z8 = true;
                                                            } else {
                                                                z8 = z6;
                                                            }
                                                            com.google.android.libraries.navigation.internal.qe.h hVarA = com.google.android.libraries.navigation.internal.qe.h.a(hVar2, z8);
                                                            if (true != bsVar3.l()) {
                                                                bwVar2 = bwVar;
                                                            } else {
                                                                bwVar2 = null;
                                                            }
                                                            aaVar.r(bsVar3, hVarA, bwVar2);
                                                            if (true != z7) {
                                                                Trace.endSection();
                                                            }
                                                            dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("DashServerTileStore.addTileRequest.addServerRequest");
                                                            if (bsVar2 != null) {
                                                                try {
                                                                    aaVar.d(bsVar2);
                                                                } catch (Throwable th8) {
                                                                    if (dVarB2 == null) {
                                                                        throw th8;
                                                                    }
                                                                    try {
                                                                        Trace.endSection();
                                                                        throw th8;
                                                                    } catch (Throwable th9) {
                                                                        th8.addSuppressed(th9);
                                                                        throw th8;
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            if (dVarB2 != null) {
                                                                Trace.endSection();
                                                            }
                                                            aVarC.close();
                                                            return;
                                                        }
                                                        aaVar.n(com.google.android.libraries.navigation.internal.kd.q.F, bsVar3);
                                                        aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11425c);
                                                    }
                                                    com.google.android.libraries.navigation.internal.ps.bx bxVar = ((l) bsVar3).f33564b;
                                                    cd cdVar = aaVar.f33258p;
                                                    com.google.android.libraries.navigation.internal.qe.d dVar5 = cdVar.f33485c;
                                                    com.google.android.libraries.navigation.internal.qe.d dVar6 = cdVar.f33486d;
                                                    if (dVar5 == null && dVar6 == null) {
                                                        try {
                                                            aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11431i);
                                                            aVarC = aVarC;
                                                        } catch (Throwable th10) {
                                                            th3 = th10;
                                                            aVarA.close();
                                                            throw th3;
                                                        }
                                                    } else {
                                                        try {
                                                            try {
                                                                synchronized (aaVar.f33244b) {
                                                                    try {
                                                                        cd cdVar2 = aaVar.f33258p;
                                                                        com.google.android.libraries.navigation.internal.qe.d dVar7 = cdVar2.f33485c;
                                                                        com.google.android.libraries.navigation.internal.qe.d dVar8 = cdVar2.f33486d;
                                                                        com.google.android.libraries.navigation.internal.dv.s sVarA = dVar7 != null ? dVar7.a(bxVar) : null;
                                                                        com.google.android.libraries.navigation.internal.dv.s sVarA2 = dVar8 != null ? dVar8.a(bxVar) : null;
                                                                        y yVar2 = new y(sVarA2);
                                                                        if (sVarA == null && sVarA2 == null) {
                                                                            bsVar3.l();
                                                                            aaVar.n(bsVar3.l() ? com.google.android.libraries.navigation.internal.kd.q.C : com.google.android.libraries.navigation.internal.kd.q.f27572y, bsVar3);
                                                                            zVar = new z(false, null, yVar2, false, false);
                                                                            aVarC = aVarC;
                                                                        } else {
                                                                            if (sVarA2 != null) {
                                                                                if (sVarA == null) {
                                                                                    aVarC = aVarC;
                                                                                    z9 = true;
                                                                                    sVar = sVarA2;
                                                                                } else {
                                                                                    long j7 = sVarA2.f23236m;
                                                                                    aVarC = aVarC;
                                                                                    if (j7 <= sVarA.f23236m) {
                                                                                        if ((sVarA.f23225b & 8192) != 0) {
                                                                                            if (j7 == sVarA.f23239p) {
                                                                                                sVar = sVarA;
                                                                                                z9 = false;
                                                                                                z10 = true;
                                                                                            }
                                                                                            if (sVarA == null && (sVarA.f23225b & 8192) != 0 && sVarA2 == null) {
                                                                                                bsVar3.l();
                                                                                                if (bsVar3.l()) {
                                                                                                    yVar = com.google.android.libraries.navigation.internal.kd.q.C;
                                                                                                } else {
                                                                                                    yVar = com.google.android.libraries.navigation.internal.kd.q.f27572y;
                                                                                                }
                                                                                                aaVar.n(yVar, bsVar3);
                                                                                                zVar = new z(false, null, yVar2, false, false);
                                                                                            } else {
                                                                                                zVar = new z(true, sVar, yVar2, z9, z10);
                                                                                            }
                                                                                        } else if (com.google.android.libraries.navigation.internal.ps.cb.b(sVarA, aaVar.f33246d)) {
                                                                                        }
                                                                                    }
                                                                                    sVar = sVarA2;
                                                                                    z9 = true;
                                                                                }
                                                                                z10 = false;
                                                                                if (sVarA == null) {
                                                                                    bsVar3.l();
                                                                                    if (bsVar3.l()) {
                                                                                        yVar = com.google.android.libraries.navigation.internal.kd.q.C;
                                                                                    } else {
                                                                                        yVar = com.google.android.libraries.navigation.internal.kd.q.f27572y;
                                                                                    }
                                                                                    aaVar.n(yVar, bsVar3);
                                                                                    zVar = new z(false, null, yVar2, false, false);
                                                                                }
                                                                                zVar = new z(true, sVar, yVar2, z9, z10);
                                                                            } else {
                                                                                aVarC = aVarC;
                                                                            }
                                                                            sVar = sVarA;
                                                                            z9 = false;
                                                                            z10 = false;
                                                                            if (sVarA == null) {
                                                                                bsVar3.l();
                                                                                if (bsVar3.l()) {
                                                                                    yVar = com.google.android.libraries.navigation.internal.kd.q.C;
                                                                                } else {
                                                                                    yVar = com.google.android.libraries.navigation.internal.kd.q.f27572y;
                                                                                }
                                                                                aaVar.n(yVar, bsVar3);
                                                                                zVar = new z(false, null, yVar2, false, false);
                                                                            }
                                                                            zVar = new z(true, sVar, yVar2, z9, z10);
                                                                        }
                                                                        if (zVar.f33597a) {
                                                                            com.google.android.libraries.navigation.internal.dv.s sVar3 = zVar.f33598b;
                                                                            if (sVar3 != null) {
                                                                                if (com.google.android.libraries.navigation.internal.ps.cb.b(sVar3, aaVar.f33246d)) {
                                                                                    aaVar.n(com.google.android.libraries.navigation.internal.kd.k.f27498c, bsVar3);
                                                                                    bsVar3.l();
                                                                                    aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11425c);
                                                                                } else if (bsVar3.l()) {
                                                                                    y yVar3 = zVar.f33601e;
                                                                                    if (com.google.android.libraries.navigation.internal.ps.cb.d(sVar3, aaVar.f33246d)) {
                                                                                        aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27571x, bsVar3);
                                                                                        com.google.android.libraries.navigation.internal.dv.s sVar4 = yVar3.f33596a;
                                                                                        if (sVar4 != null) {
                                                                                            if (com.google.android.libraries.navigation.internal.ps.cb.d(sVar4, aaVar.f33246d)) {
                                                                                            }
                                                                                        }
                                                                                        aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11425c);
                                                                                    }
                                                                                    uVar.f33588b = com.google.android.libraries.navigation.internal.ps.cb.e(sVar3.f23233j, ((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) aaVar.f33256n.a()).e()).f29639a) ? com.google.android.libraries.navigation.internal.qe.h.OK : com.google.android.libraries.navigation.internal.qe.h.NOT_OFFLINEABLE;
                                                                                    uVar.f33587a = true;
                                                                                    aaVar.n(com.google.android.libraries.navigation.internal.kd.q.H, bsVar3);
                                                                                    z6 = false;
                                                                                    bwVar5 = uVar.f33589c;
                                                                                    if (bwVar5 != null) {
                                                                                        if (bwVar5.c() != com.google.android.libraries.geo.mapcore.api.model.az.OFFLINE || uVar.f33589c.c() == com.google.android.libraries.geo.mapcore.api.model.az.OFFLINE_UPDATED_FROM_NETWORK_DATA_UNCHANGED) {
                                                                                            pVar = com.google.android.libraries.navigation.internal.kd.p.OFFROAD;
                                                                                        } else {
                                                                                            pVar = com.google.android.libraries.navigation.internal.kd.p.SQLITE;
                                                                                        }
                                                                                        aaVar.s(bsVar3, pVar);
                                                                                    }
                                                                                    aVarA.close();
                                                                                } else {
                                                                                    cd cdVar3 = aaVar.f33258p;
                                                                                    dVar = cdVar3.f33485c;
                                                                                    dVar2 = cdVar3.f33486d;
                                                                                    z11 = zVar.f33599c;
                                                                                    if (true != z11) {
                                                                                        dVar3 = dVar2;
                                                                                    } else {
                                                                                        dVar3 = dVar;
                                                                                    }
                                                                                    if (true != z11) {
                                                                                        dVar4 = dVar;
                                                                                    } else {
                                                                                        dVar4 = dVar2;
                                                                                    }
                                                                                    sVar2 = zVar.f33598b;
                                                                                    if (sVar2 == null && zVar.f33600d && dVar != null && dVar2 != null) {
                                                                                        com.google.android.libraries.navigation.internal.ya.ar.q(sVar2);
                                                                                        bwVarB = aaVar.l(bxVar, dVar2, sVar2, false);
                                                                                    } else if (dVar4 != null) {
                                                                                        bwVarB = dVar4.b(bxVar);
                                                                                    } else {
                                                                                        bwVarB = null;
                                                                                    }
                                                                                    if (bwVarB != null) {
                                                                                        if (z11) {
                                                                                            i7 = com.google.android.libraries.navigation.internal.acd.f.f11419d;
                                                                                        } else {
                                                                                            i7 = com.google.android.libraries.navigation.internal.acd.f.f11418c;
                                                                                        }
                                                                                        com.google.android.libraries.navigation.internal.ya.ar.q(dVar4);
                                                                                        zJ = dVar4.j(bwVarB);
                                                                                    } else {
                                                                                        if (dVar3 != null) {
                                                                                            bwVarB = dVar3.b(bxVar);
                                                                                            if (z11) {
                                                                                                i7 = com.google.android.libraries.navigation.internal.acd.f.f11418c;
                                                                                            } else {
                                                                                                i7 = com.google.android.libraries.navigation.internal.acd.f.f11419d;
                                                                                            }
                                                                                            if (bwVarB == null && dVar3.j(bwVarB)) {
                                                                                                zJ = true;
                                                                                            }
                                                                                        } else {
                                                                                            bwVarB = null;
                                                                                            i7 = 0;
                                                                                        }
                                                                                        zJ = false;
                                                                                    }
                                                                                    if (i7 != 0) {
                                                                                        aaVar.z(bsVar3, i7);
                                                                                    }
                                                                                    vVar = new v(bwVarB, zJ);
                                                                                    bwVar3 = vVar.f33591a;
                                                                                    if (bwVar3 == null) {
                                                                                        aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27572y, bsVar3);
                                                                                        aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11431i);
                                                                                    } else {
                                                                                        z6 = false;
                                                                                        if (vVar.f33592b) {
                                                                                            aaVar.q(bsVar3, bwVar3.b());
                                                                                            uVar.f33588b = com.google.android.libraries.navigation.internal.qe.h.NOT_EXIST;
                                                                                            bsVarM2 = aaVar.m(vVar.f33591a, bsVar3);
                                                                                            uVar.f33590d = bsVarM2;
                                                                                            if (bsVarM2 == null) {
                                                                                                aaVar.n(com.google.android.libraries.navigation.internal.kd.q.A, bsVar3);
                                                                                                aaVar.p(com.google.android.libraries.navigation.internal.kd.q.B, bsVar3);
                                                                                            }
                                                                                            uVar.f33587a = true;
                                                                                            vVar.f33591a.b();
                                                                                            aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27573z, bsVar3);
                                                                                        } else {
                                                                                            aaVar.f33258p.f33484b.e(bxVar, bwVar3);
                                                                                            bsVarM = aaVar.m(vVar.f33591a, bsVar3);
                                                                                            uVar.f33590d = bsVarM;
                                                                                            uVar.f33587a = true;
                                                                                            uVar.f33588b = com.google.android.libraries.navigation.internal.qe.h.OK;
                                                                                            bwVar4 = vVar.f33591a;
                                                                                            uVar.f33589c = bwVar4;
                                                                                            if (bsVarM == null) {
                                                                                                aaVar.n(com.google.android.libraries.navigation.internal.kd.q.A, bsVar3);
                                                                                                aaVar.p(com.google.android.libraries.navigation.internal.kd.q.B, bsVar3);
                                                                                                vVar.f33591a.b();
                                                                                            } else {
                                                                                                bwVar4.b();
                                                                                            }
                                                                                            aaVar.n(com.google.android.libraries.navigation.internal.kd.q.G, bsVar3);
                                                                                        }
                                                                                        bwVar5 = uVar.f33589c;
                                                                                        if (bwVar5 != null) {
                                                                                            if (bwVar5.c() != com.google.android.libraries.geo.mapcore.api.model.az.OFFLINE) {
                                                                                                pVar = com.google.android.libraries.navigation.internal.kd.p.OFFROAD;
                                                                                            } else {
                                                                                                pVar = com.google.android.libraries.navigation.internal.kd.p.OFFROAD;
                                                                                            }
                                                                                            aaVar.s(bsVar3, pVar);
                                                                                        }
                                                                                        aVarA.close();
                                                                                    }
                                                                                }
                                                                            } else if (bsVar3.l()) {
                                                                                aaVar.n(com.google.android.libraries.navigation.internal.kd.q.C, bsVar3);
                                                                                aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11431i);
                                                                            } else {
                                                                                cd cdVar4 = aaVar.f33258p;
                                                                                dVar = cdVar4.f33485c;
                                                                                dVar2 = cdVar4.f33486d;
                                                                                z11 = zVar.f33599c;
                                                                                if (true != z11) {
                                                                                    dVar3 = dVar2;
                                                                                } else {
                                                                                    dVar3 = dVar;
                                                                                }
                                                                                if (true != z11) {
                                                                                    dVar4 = dVar;
                                                                                } else {
                                                                                    dVar4 = dVar2;
                                                                                }
                                                                                sVar2 = zVar.f33598b;
                                                                                if (sVar2 == null) {
                                                                                    if (dVar4 != null) {
                                                                                        bwVarB = dVar4.b(bxVar);
                                                                                    } else {
                                                                                        bwVarB = null;
                                                                                    }
                                                                                } else if (dVar4 != null) {
                                                                                    bwVarB = dVar4.b(bxVar);
                                                                                } else {
                                                                                    bwVarB = null;
                                                                                }
                                                                                if (bwVarB != null) {
                                                                                    if (z11) {
                                                                                        i7 = com.google.android.libraries.navigation.internal.acd.f.f11419d;
                                                                                    } else {
                                                                                        i7 = com.google.android.libraries.navigation.internal.acd.f.f11418c;
                                                                                    }
                                                                                    com.google.android.libraries.navigation.internal.ya.ar.q(dVar4);
                                                                                    zJ = dVar4.j(bwVarB);
                                                                                } else {
                                                                                    if (dVar3 != null) {
                                                                                        bwVarB = dVar3.b(bxVar);
                                                                                        if (z11) {
                                                                                            i7 = com.google.android.libraries.navigation.internal.acd.f.f11418c;
                                                                                        } else {
                                                                                            i7 = com.google.android.libraries.navigation.internal.acd.f.f11419d;
                                                                                        }
                                                                                        if (bwVarB == null) {
                                                                                        }
                                                                                    } else {
                                                                                        bwVarB = null;
                                                                                        i7 = 0;
                                                                                    }
                                                                                    zJ = false;
                                                                                }
                                                                                if (i7 != 0) {
                                                                                    aaVar.z(bsVar3, i7);
                                                                                }
                                                                                vVar = new v(bwVarB, zJ);
                                                                                bwVar3 = vVar.f33591a;
                                                                                if (bwVar3 == null) {
                                                                                    aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27572y, bsVar3);
                                                                                    aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11431i);
                                                                                } else {
                                                                                    z6 = false;
                                                                                    if (vVar.f33592b) {
                                                                                        aaVar.q(bsVar3, bwVar3.b());
                                                                                        uVar.f33588b = com.google.android.libraries.navigation.internal.qe.h.NOT_EXIST;
                                                                                        bsVarM2 = aaVar.m(vVar.f33591a, bsVar3);
                                                                                        uVar.f33590d = bsVarM2;
                                                                                        if (bsVarM2 == null) {
                                                                                            aaVar.n(com.google.android.libraries.navigation.internal.kd.q.A, bsVar3);
                                                                                            aaVar.p(com.google.android.libraries.navigation.internal.kd.q.B, bsVar3);
                                                                                        }
                                                                                        uVar.f33587a = true;
                                                                                        vVar.f33591a.b();
                                                                                        aaVar.n(com.google.android.libraries.navigation.internal.kd.q.f27573z, bsVar3);
                                                                                    } else {
                                                                                        aaVar.f33258p.f33484b.e(bxVar, bwVar3);
                                                                                        bsVarM = aaVar.m(vVar.f33591a, bsVar3);
                                                                                        uVar.f33590d = bsVarM;
                                                                                        uVar.f33587a = true;
                                                                                        uVar.f33588b = com.google.android.libraries.navigation.internal.qe.h.OK;
                                                                                        bwVar4 = vVar.f33591a;
                                                                                        uVar.f33589c = bwVar4;
                                                                                        if (bsVarM == null) {
                                                                                            aaVar.n(com.google.android.libraries.navigation.internal.kd.q.A, bsVar3);
                                                                                            aaVar.p(com.google.android.libraries.navigation.internal.kd.q.B, bsVar3);
                                                                                            vVar.f33591a.b();
                                                                                        } else {
                                                                                            bwVar4.b();
                                                                                        }
                                                                                        aaVar.n(com.google.android.libraries.navigation.internal.kd.q.G, bsVar3);
                                                                                    }
                                                                                    bwVar5 = uVar.f33589c;
                                                                                    if (bwVar5 != null) {
                                                                                        if (bwVar5.c() != com.google.android.libraries.geo.mapcore.api.model.az.OFFLINE) {
                                                                                            pVar = com.google.android.libraries.navigation.internal.kd.p.OFFROAD;
                                                                                        } else {
                                                                                            pVar = com.google.android.libraries.navigation.internal.kd.p.OFFROAD;
                                                                                        }
                                                                                        aaVar.s(bsVar3, pVar);
                                                                                    }
                                                                                    aVarA.close();
                                                                                }
                                                                            }
                                                                            if (((l) bsVar3).f33566d) {
                                                                                uVar.f33590d = bsVar3;
                                                                            }
                                                                            if (dVarB3 != null) {
                                                                                Trace.endSection();
                                                                            }
                                                                            hVar = aaVar.f33249g.f33588b;
                                                                            if (hVar.equals(com.google.android.libraries.navigation.internal.qe.h.NOT_FOUND_LOCALLY)) {
                                                                                hVar = com.google.android.libraries.navigation.internal.qe.h.NETWORK_ERROR;
                                                                                aaVar.f33249g.f33590d = null;
                                                                            }
                                                                            u uVar3 = aaVar.f33249g;
                                                                            com.google.android.libraries.navigation.internal.ps.bw bwVar7 = uVar3.f33589c;
                                                                            bs bsVar5 = uVar3.f33590d;
                                                                            wVar.f33593a = bwVar7;
                                                                            wVar.f33594b = hVar;
                                                                            wVar.f33595c = bsVar5;
                                                                            uVar3.a();
                                                                            w wVar3 = aaVar.f33250h;
                                                                            hVar2 = wVar3.f33594b;
                                                                            bwVar = wVar3.f33593a;
                                                                            bsVar2 = wVar3.f33595c;
                                                                            wVar3.f33593a = null;
                                                                            hVar3 = com.google.android.libraries.navigation.internal.qe.h.OK;
                                                                            wVar3.f33594b = hVar3;
                                                                            wVar3.f33595c = null;
                                                                            dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DashServerTileStore.addTileRequest.notifyTile");
                                                                            if (bwVar != null) {
                                                                                if (dVarB != null) {
                                                                                    z7 = z6;
                                                                                } else {
                                                                                    z7 = true;
                                                                                }
                                                                                if (hVar2.equals(hVar3)) {
                                                                                    hVar2 = com.google.android.libraries.navigation.internal.qe.h.NOT_OFFLINEABLE;
                                                                                }
                                                                            } else if (dVarB != null) {
                                                                                z7 = z6;
                                                                            } else {
                                                                                z7 = true;
                                                                            }
                                                                            if (bsVar2 != null) {
                                                                                z8 = true;
                                                                            } else {
                                                                                z8 = z6;
                                                                            }
                                                                            com.google.android.libraries.navigation.internal.qe.h hVarA2 = com.google.android.libraries.navigation.internal.qe.h.a(hVar2, z8);
                                                                            if (true != bsVar3.l()) {
                                                                                bwVar2 = bwVar;
                                                                            } else {
                                                                                bwVar2 = null;
                                                                            }
                                                                            aaVar.r(bsVar3, hVarA2, bwVar2);
                                                                            if (true != z7) {
                                                                                Trace.endSection();
                                                                            }
                                                                            dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("DashServerTileStore.addTileRequest.addServerRequest");
                                                                            if (bsVar2 != null) {
                                                                                aaVar.d(bsVar2);
                                                                            }
                                                                            if (dVarB2 != null) {
                                                                                Trace.endSection();
                                                                            }
                                                                            aVarC.close();
                                                                            return;
                                                                        }
                                                                        aaVar.A(bsVar3, com.google.android.libraries.navigation.internal.acd.h.f11431i);
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                            }
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            th3 = th;
                                                            try {
                                                                aVarA.close();
                                                                throw th3;
                                                            } catch (Throwable th14) {
                                                                th3.addSuppressed(th14);
                                                                throw th3;
                                                            }
                                                        }
                                                    }
                                                    aVarA.close();
                                                    aaVar.z(bsVar3, com.google.android.libraries.navigation.internal.acd.f.f11420e);
                                                    aaVar.s(bsVar3, com.google.android.libraries.navigation.internal.kd.p.NOT_CACHED);
                                                    z6 = false;
                                                    uVar.f33587a = false;
                                                    uVar.f33590d = null;
                                                    if (((l) bsVar3).f33566d) {
                                                        uVar.f33590d = bsVar3;
                                                    }
                                                    if (dVarB3 != null) {
                                                        Trace.endSection();
                                                    }
                                                    hVar = aaVar.f33249g.f33588b;
                                                    if (hVar.equals(com.google.android.libraries.navigation.internal.qe.h.NOT_FOUND_LOCALLY)) {
                                                        hVar = com.google.android.libraries.navigation.internal.qe.h.NETWORK_ERROR;
                                                        aaVar.f33249g.f33590d = null;
                                                    }
                                                    u uVar4 = aaVar.f33249g;
                                                    com.google.android.libraries.navigation.internal.ps.bw bwVar8 = uVar4.f33589c;
                                                    bs bsVar6 = uVar4.f33590d;
                                                    wVar.f33593a = bwVar8;
                                                    wVar.f33594b = hVar;
                                                    wVar.f33595c = bsVar6;
                                                    uVar4.a();
                                                    w wVar4 = aaVar.f33250h;
                                                    hVar2 = wVar4.f33594b;
                                                    bwVar = wVar4.f33593a;
                                                    bsVar2 = wVar4.f33595c;
                                                    wVar4.f33593a = null;
                                                    hVar3 = com.google.android.libraries.navigation.internal.qe.h.OK;
                                                    wVar4.f33594b = hVar3;
                                                    wVar4.f33595c = null;
                                                    dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DashServerTileStore.addTileRequest.notifyTile");
                                                    if (bwVar != null) {
                                                        if (dVarB != null) {
                                                            z7 = z6;
                                                        } else {
                                                            z7 = true;
                                                        }
                                                        if (hVar2.equals(hVar3)) {
                                                            hVar2 = com.google.android.libraries.navigation.internal.qe.h.NOT_OFFLINEABLE;
                                                        }
                                                    } else if (dVarB != null) {
                                                        z7 = z6;
                                                    } else {
                                                        z7 = true;
                                                    }
                                                    if (bsVar2 != null) {
                                                        z8 = true;
                                                    } else {
                                                        z8 = z6;
                                                    }
                                                    com.google.android.libraries.navigation.internal.qe.h hVarA3 = com.google.android.libraries.navigation.internal.qe.h.a(hVar2, z8);
                                                    if (true != bsVar3.l()) {
                                                        bwVar2 = bwVar;
                                                    } else {
                                                        bwVar2 = null;
                                                    }
                                                    aaVar.r(bsVar3, hVarA3, bwVar2);
                                                    if (true != z7) {
                                                        Trace.endSection();
                                                    }
                                                    dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("DashServerTileStore.addTileRequest.addServerRequest");
                                                    if (bsVar2 != null) {
                                                        aaVar.d(bsVar2);
                                                    }
                                                    if (dVarB2 != null) {
                                                        Trace.endSection();
                                                    }
                                                    aVarC.close();
                                                    return;
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                }
                                                aVarA2.close();
                                                aVarA = com.google.android.libraries.navigation.internal.xv.d.a("Tile lookup from on-disk Cache");
                                            } catch (Throwable th16) {
                                                th2 = th16;
                                                aVarC = aVarC;
                                                aVarA2.close();
                                                throw th2;
                                            }
                                        } catch (Throwable th17) {
                                            th = th17;
                                            aVarC = aVarC;
                                        }
                                    } catch (Throwable th18) {
                                        th = th18;
                                        th = th;
                                        if (dVarB3 != null) {
                                            throw th;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th;
                                        } catch (Throwable th19) {
                                            th.addSuppressed(th19);
                                            throw th;
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th20) {
                                    th = th20;
                                    aVarC = aVarC;
                                    th = th;
                                    if (dVarB3 != null) {
                                        throw th;
                                    }
                                    Trace.endSection();
                                    throw th;
                                    throw th;
                                }
                            } catch (Throwable th21) {
                                th = th21;
                                aVarC = aVarC;
                            }
                        }
                    } catch (Throwable th22) {
                        th = th22;
                    }
                    try {
                        throw th;
                    } catch (Throwable th23) {
                        th = th23;
                        Throwable th24 = th;
                        try {
                            aVarC.close();
                            throw th24;
                        } catch (Throwable th25) {
                            th24.addSuppressed(th25);
                            throw th24;
                        }
                    }
                } catch (Throwable th26) {
                    th = th26;
                    aVarC = aVarC;
                }
            }
        });
    }

    private static final bs C(bs bsVar, String str, boolean z6) {
        l lVar = (l) bsVar;
        return new l(lVar.f33563a, lVar.f33564b, lVar.f33565c, dc.f18013a, true, true, true, str, z6, lVar.f33571i);
    }

    private static int f(com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.acg.af afVar) {
        com.google.android.libraries.navigation.internal.acg.ar arVar = afVar.f12561c;
        if (arVar == null) {
            arVar = com.google.android.libraries.navigation.internal.acg.ar.f12640a;
        }
        com.google.android.libraries.navigation.internal.adh.bq bqVar = null;
        for (com.google.android.libraries.navigation.internal.acg.al alVar : arVar.f12643c) {
            com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
            if (anVarB == null) {
                anVarB = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
            }
            if (anVarB == anVar) {
                com.google.android.libraries.navigation.internal.acg.aj ajVar = alVar.f12597d;
                if (ajVar == null) {
                    ajVar = com.google.android.libraries.navigation.internal.acg.aj.f12580a;
                }
                bqVar = ajVar.f12590j;
            }
        }
        if (bqVar != null) {
            return j(bqVar);
        }
        return 0;
    }

    public static int j(List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int[] iArrF = com.google.android.libraries.navigation.internal.za.i.f(list);
        Arrays.sort(iArrF);
        com.google.android.libraries.navigation.internal.yo.n nVarE = f33243r.e();
        for (int i7 : iArrF) {
            nVarE.g(i7);
        }
        return nVarE.n().a();
    }

    public static byte[] x(bs bsVar, com.google.android.libraries.navigation.internal.py.ab abVar) {
        com.google.android.libraries.navigation.internal.acg.an anVar = ((l) bsVar).f33563a;
        return (anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE || anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN || anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN_DARK) ? abVar.a(anVar) : abVar.f32963a.f12664d.B();
    }

    public final void A(bs bsVar, int i7) {
        if (((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) this.f33256n.a()).e()).f29643e) {
            com.google.android.libraries.navigation.internal.hb.b bVar = ((l) bsVar).f33571i;
            if (i7 == com.google.android.libraries.navigation.internal.acd.h.f11431i) {
                int iA = com.google.android.libraries.navigation.internal.acd.h.a(((com.google.android.libraries.navigation.internal.acd.j) bVar.f25660a.v()).f11437d);
                if (iA == 0) {
                    iA = com.google.android.libraries.navigation.internal.acd.h.f11423a;
                }
                if (iA != com.google.android.libraries.navigation.internal.acd.h.f11423a) {
                    return;
                }
            }
            com.google.android.libraries.navigation.internal.acd.i iVar = bVar.f25660a;
            if (!iVar.f15117b.G()) {
                iVar.x();
            }
            com.google.android.libraries.navigation.internal.acd.j jVar = (com.google.android.libraries.navigation.internal.acd.j) iVar.f15117b;
            com.google.android.libraries.navigation.internal.acd.j jVar2 = com.google.android.libraries.navigation.internal.acd.j.f11433a;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            jVar.f11437d = i8;
            jVar.f11435b |= 2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final com.google.android.libraries.navigation.internal.ps.ca D() {
        return this.f33263w;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final com.google.android.libraries.navigation.internal.acg.an E() {
        return this.f33248f;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final void F() {
        this.f33255m.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.o
            @Override // java.lang.Runnable
            public final void run() {
                final aa aaVar = this.f33577a;
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("DashServerTileStore.clearCacheInternal");
                try {
                    synchronized (aaVar.f33244b) {
                        try {
                            aaVar.f33258p.f33484b.t();
                            aaVar.f33255m.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.p
                                @Override // java.lang.Runnable
                                public final void run() {
                                    aaVar.f33247e.a();
                                }
                            });
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                } catch (Throwable th2) {
                    if (dVarB != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final String a() {
        return null;
    }

    protected com.google.android.libraries.navigation.internal.ps.bw b(bs bsVar, com.google.android.libraries.navigation.internal.py.ab abVar, com.google.android.libraries.navigation.internal.hp.a aVar) throws IOException {
        if ((abVar.f32963a.f12662b & 16) == 0) {
            return null;
        }
        int iJ = j(abVar.f32966d);
        com.google.android.libraries.navigation.internal.dv.r rVar = (com.google.android.libraries.navigation.internal.dv.r) com.google.android.libraries.navigation.internal.dv.s.f23223a.q();
        l lVar = (l) bsVar;
        y(rVar, lVar.f33564b, abVar, aVar, iJ);
        com.google.android.libraries.navigation.internal.dv.s sVar = (com.google.android.libraries.navigation.internal.dv.s) rVar.v();
        com.google.android.libraries.navigation.internal.acg.an anVar = lVar.f33563a;
        byte[] bArrA = (anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE || anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN || anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN_DARK) ? abVar.a(anVar) : abVar.f32963a.f12664d.B();
        com.google.android.libraries.navigation.internal.ps.q qVar = (com.google.android.libraries.navigation.internal.ps.q) this.f33252j.a(sVar, this.f33248f, lVar.f33564b, bArrA, lVar.f33568f ? com.google.android.libraries.geo.mapcore.api.model.az.UPDATED_FROM_NETWORK : com.google.android.libraries.geo.mapcore.api.model.az.NETWORK);
        com.google.android.libraries.navigation.internal.ps.cd cdVar = qVar.f32766a;
        if (cdVar == com.google.android.libraries.navigation.internal.ps.cd.IO_ERROR) {
            throw new IOException(String.format("Error unpacking network tile result for tile type %s and coords %s", this.f33248f.name(), lVar.f33564b));
        }
        if (cdVar != com.google.android.libraries.navigation.internal.ps.cd.SUCCESS) {
            throw new x(String.format("Error unpacking network tile result for tile type %s and coords %s: %s", this.f33248f.name(), lVar.f33564b, qVar.f32766a));
        }
        com.google.android.libraries.navigation.internal.ps.bw bwVar = (com.google.android.libraries.navigation.internal.ps.bw) qVar.f32767b.f();
        if (!bsVar.l() && bwVar != null) {
            this.f33258p.f33484b.e(((l) bsVar).f33564b, bwVar);
        }
        s(bsVar, ((l) bsVar).f33568f ? com.google.android.libraries.navigation.internal.kd.p.NETWORK_UPDATE : com.google.android.libraries.navigation.internal.kd.p.NETWORK);
        if (bwVar != null) {
            int i7 = bwVar.b().f23233j;
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar2 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar2.f23225b |= 128;
            sVar2.f23233j = i7;
            if ((sVar.f23225b & 8) == 0 || sVar.f23229f == -1) {
                int i8 = bwVar.b().f23229f;
                if (!rVar.f15117b.G()) {
                    rVar.x();
                }
                com.google.android.libraries.navigation.internal.dv.s sVar3 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
                sVar3.f23225b |= 8;
                sVar3.f23229f = i8;
            }
            sVar = (com.google.android.libraries.navigation.internal.dv.s) rVar.v();
        }
        com.google.android.libraries.navigation.internal.qe.d dVar = this.f33258p.f33485c;
        if (dVar != null && dVar.k()) {
            dVar.o(sVar, bArrA, aVar);
        }
        if (bsVar.l()) {
            return null;
        }
        return bwVar;
    }

    protected com.google.android.libraries.navigation.internal.ps.bw c(com.google.android.libraries.navigation.internal.qe.g gVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, bs bsVar) {
        com.google.android.libraries.navigation.internal.ps.bw bwVarB = gVar.b(bxVar);
        if (bwVarB == null) {
            return null;
        }
        if (gVar.j(bwVarB)) {
            return bwVarB;
        }
        com.google.android.libraries.navigation.internal.dv.o oVar = bwVarB.b().f23226c;
        if (oVar == null) {
            oVar = com.google.android.libraries.navigation.internal.dv.o.f23203a;
        }
        if (!oVar.f23211h.isEmpty()) {
            com.google.android.libraries.navigation.internal.dv.o oVar2 = bwVarB.b().f23226c;
            if (oVar2 == null) {
                oVar2 = com.google.android.libraries.navigation.internal.dv.o.f23203a;
            }
            if (!oVar2.f23207d.isEmpty()) {
                com.google.android.libraries.navigation.internal.dv.o oVar3 = bwVarB.b().f23226c;
                if (oVar3 == null) {
                    oVar3 = com.google.android.libraries.navigation.internal.dv.o.f23203a;
                }
                if (oVar3.f23211h.equals(this.D.a())) {
                    com.google.android.libraries.navigation.internal.dv.o oVar4 = bwVarB.b().f23226c;
                    if (oVar4 == null) {
                        oVar4 = com.google.android.libraries.navigation.internal.dv.o.f23203a;
                    }
                    if (oVar4.f23207d.equals(Locale.getDefault().toLanguageTag())) {
                        return bwVarB;
                    }
                }
                com.google.android.libraries.navigation.internal.dv.o oVar5 = bwVarB.b().f23226c;
                if (oVar5 == null) {
                    oVar5 = com.google.android.libraries.navigation.internal.dv.o.f23203a;
                }
                if (!oVar5.f23211h.isEmpty()) {
                    com.google.android.libraries.navigation.internal.dv.o oVar6 = bwVarB.b().f23226c;
                    if (oVar6 == null) {
                        oVar6 = com.google.android.libraries.navigation.internal.dv.o.f23203a;
                    }
                    if (!oVar6.f23207d.isEmpty()) {
                        com.google.android.libraries.navigation.internal.dv.o oVar7 = bwVarB.b().f23226c;
                        if (oVar7 == null) {
                            oVar7 = com.google.android.libraries.navigation.internal.dv.o.f23203a;
                        }
                        if (!oVar7.f23211h.equals(this.D.a())) {
                            A(bsVar, com.google.android.libraries.navigation.internal.acd.h.f11426d);
                        }
                        com.google.android.libraries.navigation.internal.dv.o oVar8 = bwVarB.b().f23226c;
                        if (oVar8 == null) {
                            oVar8 = com.google.android.libraries.navigation.internal.dv.o.f23203a;
                        }
                        if (!oVar8.f23207d.equals(Locale.getDefault().toLanguageTag())) {
                            A(bsVar, com.google.android.libraries.navigation.internal.acd.h.f11427e);
                        }
                    }
                }
                return null;
            }
        }
        return bwVarB;
    }

    protected void d(bs bsVar) {
        if (!t()) {
            this.f33248f.name();
        }
        t tVar = new t(this, bsVar);
        l lVar = (l) bsVar;
        com.google.android.libraries.navigation.internal.acg.an anVar = lVar.f33563a;
        com.google.android.libraries.navigation.internal.ps.bx bxVar = lVar.f33564b;
        String str = lVar.f33569g;
        boolean z6 = lVar.f33570h;
        com.google.android.libraries.navigation.internal.hb.b bVar = lVar.f33571i;
        int i7 = bsVar.l() ? com.google.android.libraries.navigation.internal.go.h.f25074c : 0;
        if (i7 == 0) {
            i7 = com.google.android.libraries.navigation.internal.go.h.f25072a;
        }
        final com.google.android.libraries.navigation.internal.py.c cVar = new com.google.android.libraries.navigation.internal.py.c(anVar, bxVar, str, z6, tVar, bVar, i7);
        final com.google.android.libraries.navigation.internal.py.v vVar = this.f33260t;
        vVar.f33009b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.py.q
            @Override // java.lang.Runnable
            public final void run() {
                vVar.c(cVar);
            }
        });
    }

    protected void e(bs bsVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        if (oVar.equals(com.google.android.libraries.navigation.internal.gs.o.f25227o)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.B > f33242q) {
                this.B = jCurrentTimeMillis;
                this.A.run();
                return;
            }
            return;
        }
        cd cdVar = this.f33258p;
        l lVar = (l) bsVar;
        cdVar.f33484b.f(lVar.f33564b);
        com.google.android.libraries.navigation.internal.gs.o oVar2 = com.google.android.libraries.navigation.internal.gs.o.f25220h;
        if (oVar.equals(oVar2) || oVar.equals(com.google.android.libraries.navigation.internal.gs.o.f25225m)) {
            this.f33245c.b(lVar.f33564b);
        } else {
            this.f33245c.a(lVar.f33564b);
        }
        r(bsVar, com.google.android.libraries.navigation.internal.qe.h.NOT_EXIST, null);
        if (oVar.equals(com.google.android.libraries.navigation.internal.gs.o.f25225m)) {
            n(com.google.android.libraries.navigation.internal.kd.q.ac, bsVar);
        } else if (oVar.equals(oVar2)) {
            n(com.google.android.libraries.navigation.internal.kd.q.ad, bsVar);
        } else if (oVar.equals(com.google.android.libraries.navigation.internal.gs.o.f25222j)) {
            n(com.google.android.libraries.navigation.internal.kd.q.ae, bsVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public void g(com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.qe.i iVar, com.google.android.libraries.navigation.internal.acd.j jVar) {
        com.google.android.libraries.navigation.internal.hb.b bVar = new com.google.android.libraries.navigation.internal.hb.b();
        if (((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) this.f33256n.a()).e()).f29643e) {
            bVar.f25660a.z(jVar);
        }
        B(new l(this.f33248f, bxVar, iVar, dc.f18013a, true, true, false, "", true, bVar));
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public void h(float f7) {
        this.f33258p.f33484b.t();
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final void i(com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.qe.i iVar, boolean z6) {
        com.google.android.libraries.navigation.internal.hb.b bVar = new com.google.android.libraries.navigation.internal.hb.b();
        B(new l(this.f33248f, bxVar, iVar, dc.f18013a, false, z6, false, "", true, bVar));
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final void k(com.google.android.libraries.navigation.internal.pl.v vVar) {
        this.f33247e.b(vVar);
    }

    public final com.google.android.libraries.navigation.internal.ps.bw l(com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.qe.d dVar, com.google.android.libraries.navigation.internal.dv.s sVar, boolean z6) {
        byte[] bArrM = dVar.m(bxVar);
        if (bArrM == null) {
            return null;
        }
        com.google.android.libraries.geo.mapcore.api.model.az azVar = (z6 && dVar.k()) ? com.google.android.libraries.geo.mapcore.api.model.az.UPDATED_FROM_NETWORK_DATA_UNCHANGED : com.google.android.libraries.geo.mapcore.api.model.az.OFFLINE_UPDATED_FROM_NETWORK_DATA_UNCHANGED;
        if (bArrM.length == 0) {
            return new com.google.android.libraries.navigation.internal.ps.t(sVar, this.f33248f, bxVar, azVar);
        }
        com.google.android.libraries.navigation.internal.qe.e eVar = this.f33265y;
        if (eVar == null) {
            return null;
        }
        com.google.android.libraries.navigation.internal.ps.ce ceVarA = eVar.a(sVar, this.f33248f, bxVar, bArrM, dVar.l(), azVar);
        com.google.android.libraries.navigation.internal.of.d.a(this.f33266z, this.f33248f.af, ceVarA);
        com.google.android.libraries.navigation.internal.ps.q qVar = (com.google.android.libraries.navigation.internal.ps.q) ceVarA;
        ((com.google.android.libraries.navigation.internal.ye.h) f33241a.d(qVar.f32766a == com.google.android.libraries.navigation.internal.ps.cd.SUCCESS ? Level.FINE : Level.WARNING).F(1085)).y("unpackTileWithGivenMetadata tile unpack result: coords=%s, paintTileType=%s - %s", bxVar, this.f33248f.name(), qVar.f32766a);
        return (com.google.android.libraries.navigation.internal.ps.bw) qVar.f32767b.f();
    }

    public final bs m(com.google.android.libraries.navigation.internal.ps.bw bwVar, bs bsVar) {
        if (!((l) bsVar).f33567e || !t() || bwVar.d() == com.google.android.libraries.navigation.internal.acg.an.GMM_ROAD_GRAPH) {
            return null;
        }
        if (!bwVar.b().f23238o && this.f33251i != 0 && this.f33251i != bwVar.b().f23234k) {
            n(com.google.android.libraries.navigation.internal.kd.q.J, bsVar);
            A(bsVar, com.google.android.libraries.navigation.internal.acd.h.f11428f);
            return C(bsVar, bwVar.b().f23235l, true);
        }
        boolean z6 = bwVar.b().f23238o;
        if (bsVar.l()) {
            return null;
        }
        if (com.google.android.libraries.navigation.internal.ps.cb.d(bwVar.b(), this.f33246d)) {
            n(com.google.android.libraries.navigation.internal.kd.q.I, bsVar);
            A(bsVar, com.google.android.libraries.navigation.internal.acd.h.f11424b);
            return C(bsVar, bwVar.b().f23235l, true);
        }
        if (bwVar.b().f23238o || bwVar.b().f23228e == this.f33264x) {
            return null;
        }
        n(com.google.android.libraries.navigation.internal.kd.q.K, bsVar);
        A(bsVar, com.google.android.libraries.navigation.internal.acd.h.f11429g);
        return C(bsVar, bwVar.b().f23235l, false);
    }

    protected final void n(com.google.android.libraries.navigation.internal.kd.y yVar, bs bsVar) {
        ((com.google.android.libraries.navigation.internal.kb.j) this.f33266z.a(yVar)).b(((l) bsVar).f33563a.af);
    }

    public final void o(com.google.android.libraries.navigation.internal.kd.z zVar, bs bsVar, long j7) {
        ((com.google.android.libraries.navigation.internal.kb.k) this.f33266z.a(zVar)).b(((l) bsVar).f33563a.af, j7);
    }

    protected final void p(com.google.android.libraries.navigation.internal.kd.y yVar, bs bsVar) {
        l lVar = (l) bsVar;
        if (lVar.f33563a == com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE) {
            ((com.google.android.libraries.navigation.internal.kb.j) this.f33266z.a(yVar)).b(lVar.f33564b.f32585a);
        }
    }

    public final void q(bs bsVar, com.google.android.libraries.navigation.internal.dv.s sVar) {
        l lVar = (l) bsVar;
        com.google.android.libraries.navigation.internal.ps.t tVar = new com.google.android.libraries.navigation.internal.ps.t(sVar, lVar.f33563a, lVar.f33564b, com.google.android.libraries.geo.mapcore.api.model.az.UNKNOWN);
        this.f33258p.f33484b.e(lVar.f33564b, tVar);
    }

    public final void r(final bs bsVar, final com.google.android.libraries.navigation.internal.qe.h hVar, final com.google.android.libraries.navigation.internal.ps.bw bwVar) {
        if (((l) bsVar).f33565c == null) {
            return;
        }
        this.f33254l.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.n
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.ye.j jVar = aa.f33241a;
                l lVar = (l) bsVar;
                com.google.android.libraries.navigation.internal.qe.i iVar = lVar.f33565c;
                if (iVar != null) {
                    com.google.android.libraries.navigation.internal.ps.bw bwVar2 = bwVar;
                    iVar.a(lVar.f33564b, hVar, bwVar2);
                }
            }
        });
    }

    public final void s(bs bsVar, com.google.android.libraries.navigation.internal.kd.p pVar) {
        if (((l) bsVar).f33563a == com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE) {
            ((com.google.android.libraries.navigation.internal.kb.j) this.f33266z.a(com.google.android.libraries.navigation.internal.kd.q.as)).b(pVar.f27547g);
        }
        if (!this.C.containsKey(pVar)) {
            this.C.put(pVar, 1);
        } else {
            Map map = this.C;
            map.put(pVar, Integer.valueOf(((Integer) map.get(pVar)).intValue() + 1));
        }
    }

    public final boolean t() {
        return this.f33251i > 0 || !this.f33259s.t(this.f33248f);
    }

    public final boolean u(com.google.android.libraries.navigation.internal.ps.bw bwVar) {
        return (bwVar instanceof com.google.android.libraries.navigation.internal.ps.t) && !this.f33258p.f33484b.j(bwVar);
    }

    public final boolean v(com.google.android.libraries.navigation.internal.ps.bw bwVar) {
        return com.google.android.libraries.navigation.internal.ps.cb.e(bwVar.b().f23233j, ((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) this.f33256n.a()).e()).f29639a);
    }

    public final synchronized boolean w() {
        int iF = f(this.f33248f, ((com.google.android.libraries.navigation.internal.nv.p) this.f33256n.a()).f());
        if (iF == this.f33264x) {
            return false;
        }
        this.f33264x = iF;
        return true;
    }

    public final void y(com.google.android.libraries.navigation.internal.dv.r rVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.py.ab abVar, com.google.android.libraries.navigation.internal.hp.a aVar, int i7) {
        com.google.android.libraries.navigation.internal.dv.o oVarA = com.google.android.libraries.navigation.internal.ps.cb.a(this.f33262v, this.f33263w, bxVar, abVar.f32964b, abVar.f32965c);
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        com.google.android.libraries.navigation.internal.dv.s sVar = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
        com.google.android.libraries.navigation.internal.dv.s sVar2 = com.google.android.libraries.navigation.internal.dv.s.f23223a;
        oVarA.getClass();
        sVar.f23226c = oVarA;
        sVar.f23225b |= 1;
        int i8 = abVar.f32963a.f12665e;
        if (i8 != 0) {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar3 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar3.f23225b |= 256;
            sVar3.f23234k = i8;
        } else {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar4 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar4.f23225b &= -257;
            sVar4.f23234k = 0;
        }
        long jD = this.f33259s.d(this.f33248f, aVar);
        if (jD != -1) {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar5 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar5.f23225b |= 64;
            sVar5.f23232i = jD;
        } else {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar6 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar6.f23225b &= -65;
            sVar6.f23232i = 0L;
        }
        long jB = this.f33259s.b(this.f33248f, aVar);
        if (jB != -1) {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar7 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar7.f23225b |= 32;
            sVar7.f23231h = jB;
        } else {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar8 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar8.f23225b &= -33;
            sVar8.f23231h = 0L;
        }
        com.google.android.libraries.navigation.internal.acg.av avVar = abVar.f32963a;
        if ((avVar.f12662b & 512) != 0) {
            String str = avVar.f12668h;
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar9 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            str.getClass();
            sVar9.f23225b |= 512;
            sVar9.f23235l = str;
        } else {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar10 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar10.f23225b &= -513;
            sVar10.f23235l = com.google.android.libraries.navigation.internal.dv.s.f23223a.f23235l;
        }
        if (i7 != 0) {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar11 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar11.f23225b |= 4;
            sVar11.f23228e = i7;
        } else {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar12 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            sVar12.f23225b &= -5;
            sVar12.f23228e = 0;
        }
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = rVar.f15117b;
        com.google.android.libraries.navigation.internal.dv.s sVar13 = (com.google.android.libraries.navigation.internal.dv.s) biVar;
        sVar13.f23225b &= -9;
        sVar13.f23229f = 0;
        if (!biVar.G()) {
            rVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = rVar.f15117b;
        com.google.android.libraries.navigation.internal.dv.s sVar14 = (com.google.android.libraries.navigation.internal.dv.s) biVar2;
        sVar14.f23225b &= -17;
        sVar14.f23230g = 0;
        com.google.android.libraries.navigation.internal.acg.av avVar2 = abVar.f32963a;
        if ((avVar2.f12662b & 256) != 0) {
            com.google.android.libraries.navigation.internal.adh.x xVar = avVar2.f12667g;
            if (!biVar2.G()) {
                rVar.x();
            }
            com.google.android.libraries.navigation.internal.dv.s sVar15 = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
            xVar.getClass();
            sVar15.f23225b |= 2048;
            sVar15.f23237n = xVar;
        }
    }

    public final void z(bs bsVar, int i7) {
        if (((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) this.f33256n.a()).e()).f29643e) {
            com.google.android.libraries.navigation.internal.acd.i iVar = ((l) bsVar).f33571i.f25660a;
            if (!iVar.f15117b.G()) {
                iVar.x();
            }
            com.google.android.libraries.navigation.internal.acd.j jVar = (com.google.android.libraries.navigation.internal.acd.j) iVar.f15117b;
            com.google.android.libraries.navigation.internal.acd.j jVar2 = com.google.android.libraries.navigation.internal.acd.j.f11433a;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            jVar.f11438e = i8;
            jVar.f11435b |= 4;
        }
    }
}
