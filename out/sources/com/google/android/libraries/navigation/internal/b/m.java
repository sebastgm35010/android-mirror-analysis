package com.google.android.libraries.navigation.internal.b;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import com.google.common.net.HttpHeaders;
import com.google.maps.android.BuildConfig;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f20406a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue f20407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f20408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f20409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final aa f20410e;

    public m(BlockingQueue blockingQueue, l lVar, c cVar, aa aaVar) {
        this.f20407b = blockingQueue;
        this.f20408c = lVar;
        this.f20409d = cVar;
        this.f20410e = aaVar;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0306 A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0337 A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TRY_ENTER, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x038f A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TRY_LEAVE, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x03d5 A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x03e2 A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x03e8 A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x03ff A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0418  */
    /* JADX WARN: Code duplicated, block: B:241:0x0421  */
    /* JADX WARN: Code duplicated, block: B:248:0x043e A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x0466 A[Catch: all -> 0x0029, Exception -> 0x002e, ad -> 0x0032, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x002e, blocks: (B:3:0x0013, B:5:0x001e, B:13:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x0049, B:33:0x0084, B:65:0x015f, B:66:0x0162, B:68:0x016a, B:70:0x0174, B:147:0x02e7, B:149:0x02f0, B:150:0x02f2, B:154:0x02f8, B:159:0x0305, B:160:0x0306, B:162:0x0313, B:164:0x0317, B:165:0x0327, B:166:0x0331, B:170:0x0337, B:172:0x033b, B:175:0x0346, B:176:0x034a, B:180:0x0359, B:182:0x035d, B:183:0x0372, B:184:0x0376, B:186:0x037c, B:191:0x038e, B:192:0x038f, B:197:0x0399, B:73:0x018a, B:75:0x0197, B:76:0x019b, B:78:0x01a1, B:79:0x01ad, B:81:0x01b6, B:83:0x01bc, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:97:0x0217, B:89:0x01da, B:91:0x01e2, B:92:0x01ec, B:94:0x01f2, B:96:0x0202, B:99:0x022b, B:103:0x0232, B:112:0x0255, B:115:0x0260, B:126:0x027f, B:145:0x02d1, B:200:0x039d, B:201:0x03a2, B:132:0x0293, B:134:0x02a3, B:139:0x02b2, B:141:0x02b9, B:226:0x03d1, B:228:0x03d5, B:249:0x044a, B:250:0x0450, B:252:0x0466, B:254:0x0481, B:257:0x0484, B:258:0x049b, B:229:0x03e2, B:232:0x03e8, B:234:0x03ff, B:243:0x0425, B:244:0x042a, B:245:0x042b, B:246:0x0430, B:247:0x0431, B:248:0x043e, B:259:0x049c, B:260:0x04a1, B:261:0x04a2, B:262:0x04b3, B:114:0x0259, B:119:0x026a, B:122:0x0275, B:123:0x027b, B:121:0x026e, B:124:0x027c, B:221:0x03c7, B:224:0x03ce, B:22:0x0053, B:24:0x005c, B:25:0x0061, B:28:0x0069), top: B:280:0x0013, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x03c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x0332 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x04a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x049c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x0481 A[SYNTHETIC] */
    private void a() throws Throwable {
        Throwable th;
        int i7;
        char c7;
        byte[] bArr;
        com.google.android.libraries.navigation.internal.c.j jVar;
        IOException iOException;
        int i8;
        com.google.android.libraries.navigation.internal.c.n nVar;
        o oVar;
        g gVar;
        int iA;
        ad adVar;
        int i9;
        Map mapEmptyMap;
        Throwable th2;
        boolean z6;
        com.google.android.libraries.navigation.internal.c.j jVar2;
        o oVar2;
        z zVarB;
        s sVar;
        b bVar;
        List list;
        boolean z7;
        Throwable th3;
        byte[] bArrB;
        byte[] byteArray;
        Object objValueOf;
        int i10;
        t tVar = (t) this.f20407b.take();
        SystemClock.elapsedRealtime();
        char c8 = 3;
        tVar.l(3);
        boolean z8 = true;
        try {
            try {
                try {
                    tVar.f("network-queue-take");
                    if (tVar.n()) {
                        tVar.i("network-discard-cancelled");
                        tVar.k();
                    } else {
                        TrafficStats.setThreadStatsTag(tVar.f20422d);
                        l lVar = this.f20408c;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        while (true) {
                            Collections.emptyList();
                            try {
                                b bVar2 = tVar.f20429k;
                                if (bVar2 == null) {
                                    mapEmptyMap = Collections.emptyMap();
                                } else {
                                    HashMap map = new HashMap();
                                    String str = bVar2.f20379b;
                                    if (str != null) {
                                        map.put(HttpHeaders.IF_NONE_MATCH, str);
                                    }
                                    long j7 = bVar2.f20381d;
                                    if (j7 > 0) {
                                        try {
                                            map.put(HttpHeaders.IF_MODIFIED_SINCE, com.google.android.libraries.navigation.internal.c.i.c("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j7)));
                                        } catch (IOException e7) {
                                            iOException = e7;
                                            c7 = 3;
                                            jVar = null;
                                        }
                                    }
                                    mapEmptyMap = map;
                                }
                                try {
                                    com.google.android.libraries.navigation.internal.c.a aVar = ((com.google.android.libraries.navigation.internal.c.b) lVar).f21451a;
                                    String str2 = tVar.f20421c;
                                    HashMap map2 = new HashMap();
                                    map2.putAll(mapEmptyMap);
                                    map2.putAll(tVar.e());
                                    URL url = new URL(str2);
                                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                                    httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
                                    int iA2 = tVar.a();
                                    httpURLConnection.setConnectTimeout(iA2);
                                    httpURLConnection.setReadTimeout(iA2);
                                    httpURLConnection.setUseCaches(false);
                                    httpURLConnection.setDoInput(z8);
                                    url.getProtocol();
                                    try {
                                        for (String str3 : map2.keySet()) {
                                            try {
                                                httpURLConnection.setRequestProperty(str3, (String) map2.get(str3));
                                            } catch (Throwable th4) {
                                                th2 = th4;
                                                c7 = 3;
                                                z6 = false;
                                                if (!z6) {
                                                    try {
                                                        httpURLConnection.disconnect();
                                                    } catch (IOException e8) {
                                                        e = e8;
                                                    }
                                                }
                                                throw th2;
                                            }
                                        }
                                        if (tVar.f20420b != 0) {
                                            httpURLConnection.setRequestMethod("POST");
                                            byte[] bArrO = tVar.o();
                                            if (bArrO != null) {
                                                httpURLConnection.setDoOutput(z8);
                                                if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                                                    httpURLConnection.setRequestProperty("Content-Type", tVar.c());
                                                }
                                                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                                                dataOutputStream.write(bArrO);
                                                dataOutputStream.close();
                                            }
                                        } else {
                                            httpURLConnection.setRequestMethod("GET");
                                        }
                                        int responseCode = httpURLConnection.getResponseCode();
                                        if (responseCode == -1) {
                                            c7 = 3;
                                            try {
                                                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th2 = th;
                                                z6 = false;
                                                if (!z6) {
                                                    httpURLConnection.disconnect();
                                                }
                                                throw th2;
                                            }
                                        }
                                        if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                                            jVar2 = new com.google.android.libraries.navigation.internal.c.j(responseCode, com.google.android.libraries.navigation.internal.c.l.a(httpURLConnection.getHeaderFields()), -1, null);
                                            httpURLConnection.disconnect();
                                        } else {
                                            try {
                                                jVar2 = new com.google.android.libraries.navigation.internal.c.j(responseCode, com.google.android.libraries.navigation.internal.c.l.a(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new com.google.android.libraries.navigation.internal.c.k(httpURLConnection));
                                            } catch (Throwable th6) {
                                                th2 = th6;
                                                z6 = true;
                                                c7 = 3;
                                                if (!z6) {
                                                    httpURLConnection.disconnect();
                                                }
                                                throw th2;
                                            }
                                        }
                                        try {
                                            int i11 = jVar2.f21472a;
                                            List listA = jVar2.a();
                                            if (i11 == 304) {
                                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                b bVar3 = tVar.f20429k;
                                                if (bVar3 == null) {
                                                    oVar2 = new o(304, (byte[]) null, true, jElapsedRealtime2, listA);
                                                } else {
                                                    TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                                                    if (!listA.isEmpty()) {
                                                        Iterator it = listA.iterator();
                                                        while (it.hasNext()) {
                                                            treeSet.add(((k) it.next()).f20404a);
                                                        }
                                                    }
                                                    ArrayList arrayList = new ArrayList(listA);
                                                    List list2 = bVar3.f20385h;
                                                    if (list2 != null) {
                                                        if (!list2.isEmpty()) {
                                                            for (k kVar : bVar3.f20385h) {
                                                                if (!treeSet.contains(kVar.f20404a)) {
                                                                    arrayList.add(kVar);
                                                                }
                                                            }
                                                        }
                                                    } else if (!bVar3.f20384g.isEmpty()) {
                                                        for (Map.Entry entry : bVar3.f20384g.entrySet()) {
                                                            if (!treeSet.contains(entry.getKey())) {
                                                                arrayList.add(new k((String) entry.getKey(), (String) entry.getValue()));
                                                            }
                                                        }
                                                    }
                                                    oVar2 = new o(304, bVar3.f20378a, true, jElapsedRealtime2, (List) arrayList);
                                                }
                                            } else {
                                                InputStream inputStream = jVar2.f21474c;
                                                if (inputStream == null) {
                                                    inputStream = null;
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        int i12 = jVar2.f21473b;
                                                        com.google.android.libraries.navigation.internal.c.d dVar = ((com.google.android.libraries.navigation.internal.c.b) lVar).f21452b;
                                                        com.google.android.libraries.navigation.internal.c.o oVar3 = new com.google.android.libraries.navigation.internal.c.o(dVar, i12);
                                                        try {
                                                            bArrB = dVar.b(1024);
                                                            while (true) {
                                                                try {
                                                                    int i13 = inputStream.read(bArrB);
                                                                    if (i13 == -1) {
                                                                        break;
                                                                    } else {
                                                                        oVar3.write(bArrB, 0, i13);
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th3 = th7;
                                                                    try {
                                                                        inputStream.close();
                                                                    } catch (IOException unused) {
                                                                        ag.a("Error occurred when closing InputStream", new Object[0]);
                                                                    }
                                                                    dVar.a(bArrB);
                                                                    oVar3.close();
                                                                    throw th3;
                                                                }
                                                            }
                                                            byteArray = oVar3.toByteArray();
                                                            try {
                                                                inputStream.close();
                                                            } catch (IOException unused2) {
                                                                ag.a("Error occurred when closing InputStream", new Object[0]);
                                                            }
                                                            dVar.a(bArrB);
                                                            oVar3.close();
                                                        } catch (Throwable th8) {
                                                            th3 = th8;
                                                            bArrB = null;
                                                        }
                                                    } catch (IOException e9) {
                                                        iOException = e9;
                                                        c7 = 3;
                                                        jVar = jVar2;
                                                        bArr = null;
                                                    }
                                                } else {
                                                    byteArray = new byte[0];
                                                }
                                                try {
                                                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                                    if (ag.f20372b || jElapsedRealtime3 > 3000) {
                                                        Object[] objArr = new Object[5];
                                                        objArr[0] = tVar;
                                                        objArr[1] = Long.valueOf(jElapsedRealtime3);
                                                        if (byteArray != null) {
                                                            try {
                                                                objValueOf = Integer.valueOf(byteArray.length);
                                                            } catch (IOException e10) {
                                                                iOException = e10;
                                                                c7 = 3;
                                                                bArr = byteArray;
                                                                jVar = jVar2;
                                                                if (iOException instanceof SocketTimeoutException) {
                                                                    nVar = new com.google.android.libraries.navigation.internal.c.n("socket", new ac());
                                                                } else {
                                                                    if (iOException instanceof MalformedURLException) {
                                                                        throw new RuntimeException("Bad URL ".concat(String.valueOf(tVar.f20421c)), iOException);
                                                                    }
                                                                    if (jVar == null) {
                                                                        throw new p(iOException);
                                                                    }
                                                                    i8 = jVar.f21472a;
                                                                    ag.b("Unexpected response code %d for %s", Integer.valueOf(i8), tVar.f20421c);
                                                                    if (bArr != null) {
                                                                        oVar = new o(i8, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, jVar.a());
                                                                        if (i8 != 401) {
                                                                            if (i8 < 400) {
                                                                            }
                                                                            throw new ab(oVar);
                                                                        }
                                                                        nVar = new com.google.android.libraries.navigation.internal.c.n("auth", new a(oVar));
                                                                    } else {
                                                                        nVar = new com.google.android.libraries.navigation.internal.c.n("network", new n());
                                                                    }
                                                                }
                                                                gVar = tVar.f20431m;
                                                                iA = tVar.a();
                                                                adVar = nVar.f21482b;
                                                                i9 = gVar.f20396b + 1;
                                                                gVar.f20396b = i9;
                                                                int i14 = gVar.f20395a;
                                                                gVar.f20395a = i14 + ((int) (i14 * gVar.f20398d));
                                                                if (i9 > gVar.f20397c) {
                                                                    throw adVar;
                                                                }
                                                                tVar.f(String.format("%s-retry [timeout=%s]", nVar.f21481a, Integer.valueOf(iA)));
                                                                c8 = c7;
                                                                z8 = true;
                                                            }
                                                        } else {
                                                            objValueOf = BuildConfig.TRAVIS;
                                                        }
                                                        objArr[2] = objValueOf;
                                                        c7 = 3;
                                                        try {
                                                            objArr[3] = Integer.valueOf(i11);
                                                            objArr[4] = Integer.valueOf(tVar.f20431m.f20396b);
                                                            ag.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                                                            i10 = 200;
                                                        } catch (IOException e11) {
                                                            e = e11;
                                                            iOException = e;
                                                            bArr = byteArray;
                                                            jVar = jVar2;
                                                            if (iOException instanceof SocketTimeoutException) {
                                                                nVar = new com.google.android.libraries.navigation.internal.c.n("socket", new ac());
                                                            } else {
                                                                if (iOException instanceof MalformedURLException) {
                                                                    throw new RuntimeException("Bad URL ".concat(String.valueOf(tVar.f20421c)), iOException);
                                                                }
                                                                if (jVar == null) {
                                                                    throw new p(iOException);
                                                                }
                                                                i8 = jVar.f21472a;
                                                                ag.b("Unexpected response code %d for %s", Integer.valueOf(i8), tVar.f20421c);
                                                                if (bArr != null) {
                                                                    oVar = new o(i8, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, jVar.a());
                                                                    if (i8 != 401) {
                                                                        if (i8 < 400) {
                                                                        }
                                                                        throw new ab(oVar);
                                                                    }
                                                                    nVar = new com.google.android.libraries.navigation.internal.c.n("auth", new a(oVar));
                                                                } else {
                                                                    nVar = new com.google.android.libraries.navigation.internal.c.n("network", new n());
                                                                }
                                                            }
                                                            gVar = tVar.f20431m;
                                                            iA = tVar.a();
                                                            adVar = nVar.f21482b;
                                                            i9 = gVar.f20396b + 1;
                                                            gVar.f20396b = i9;
                                                            int i15 = gVar.f20395a;
                                                            gVar.f20395a = i15 + ((int) (i15 * gVar.f20398d));
                                                            if (i9 > gVar.f20397c) {
                                                                throw adVar;
                                                            }
                                                            tVar.f(String.format("%s-retry [timeout=%s]", nVar.f21481a, Integer.valueOf(iA)));
                                                            c8 = c7;
                                                            z8 = true;
                                                        }
                                                    } else {
                                                        i10 = 200;
                                                    }
                                                    if (i11 < i10 || i11 > 299) {
                                                        throw new IOException();
                                                    }
                                                    oVar2 = new o(i11, byteArray, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listA);
                                                } catch (IOException e12) {
                                                    e = e12;
                                                    c7 = 3;
                                                }
                                            }
                                            tVar.f("network-http-complete");
                                            if (oVar2.f20415e) {
                                                synchronized (tVar.f20423e) {
                                                    z7 = tVar.f20428j;
                                                }
                                                if (z7) {
                                                    tVar.i("not-modified");
                                                    tVar.k();
                                                } else {
                                                    zVarB = tVar.b(oVar2);
                                                    tVar.f("network-parse-complete");
                                                    if (tVar.f20427i && zVarB.f20445b != null) {
                                                        this.f20409d.c(tVar.d(), zVarB.f20445b);
                                                        tVar.f("network-cache-written");
                                                    }
                                                    tVar.j();
                                                    this.f20410e.b(tVar, zVarB);
                                                    synchronized (tVar.f20423e) {
                                                        sVar = tVar.f20430l;
                                                    }
                                                    if (sVar != null) {
                                                        bVar = zVarB.f20445b;
                                                        if (bVar != null || bVar.a(System.currentTimeMillis())) {
                                                            ((ah) sVar).a(tVar);
                                                        } else {
                                                            String strD = tVar.d();
                                                            synchronized (sVar) {
                                                                list = (List) ((ah) sVar).f20374a.remove(strD);
                                                            }
                                                            if (list != null) {
                                                                if (ag.f20372b) {
                                                                    ag.a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), strD);
                                                                }
                                                                Iterator it2 = list.iterator();
                                                                while (it2.hasNext()) {
                                                                    ((ah) sVar).f20375b.b((t) it2.next(), zVarB);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                zVarB = tVar.b(oVar2);
                                                tVar.f("network-parse-complete");
                                                if (tVar.f20427i) {
                                                    this.f20409d.c(tVar.d(), zVarB.f20445b);
                                                    tVar.f("network-cache-written");
                                                }
                                                tVar.j();
                                                this.f20410e.b(tVar, zVarB);
                                                synchronized (tVar.f20423e) {
                                                    sVar = tVar.f20430l;
                                                    if (sVar != null) {
                                                        bVar = zVarB.f20445b;
                                                        if (bVar != null) {
                                                            ((ah) sVar).a(tVar);
                                                        } else {
                                                            ((ah) sVar).a(tVar);
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (IOException e13) {
                                            c7 = 3;
                                            iOException = e13;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        c7 = 3;
                                    }
                                } catch (IOException e14) {
                                    e = e14;
                                    c7 = 3;
                                }
                            } catch (IOException e15) {
                                e = e15;
                                c7 = c8;
                            }
                            iOException = e;
                            jVar = null;
                            bArr = null;
                            if (iOException instanceof SocketTimeoutException) {
                                nVar = new com.google.android.libraries.navigation.internal.c.n("socket", new ac());
                            } else {
                                if (iOException instanceof MalformedURLException) {
                                    throw new RuntimeException("Bad URL ".concat(String.valueOf(tVar.f20421c)), iOException);
                                }
                                if (jVar == null) {
                                    throw new p(iOException);
                                }
                                i8 = jVar.f21472a;
                                ag.b("Unexpected response code %d for %s", Integer.valueOf(i8), tVar.f20421c);
                                if (bArr != null) {
                                    oVar = new o(i8, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, jVar.a());
                                    if (i8 != 401 && i8 != 403) {
                                        if (i8 < 400 && i8 <= 499) {
                                            throw new f(oVar);
                                        }
                                        throw new ab(oVar);
                                    }
                                    nVar = new com.google.android.libraries.navigation.internal.c.n("auth", new a(oVar));
                                } else {
                                    nVar = new com.google.android.libraries.navigation.internal.c.n("network", new n());
                                }
                            }
                            gVar = tVar.f20431m;
                            iA = tVar.a();
                            try {
                                adVar = nVar.f21482b;
                                i9 = gVar.f20396b + 1;
                                gVar.f20396b = i9;
                                int i16 = gVar.f20395a;
                                gVar.f20395a = i16 + ((int) (i16 * gVar.f20398d));
                                if (i9 > gVar.f20397c) {
                                    throw adVar;
                                }
                                tVar.f(String.format("%s-retry [timeout=%s]", nVar.f21481a, Integer.valueOf(iA)));
                                c8 = c7;
                                z8 = true;
                            } catch (ad e16) {
                                tVar.f(String.format("%s-timeout-giveup [timeout=%s]", nVar.f21481a, Integer.valueOf(iA)));
                                throw e16;
                            }
                        }
                    }
                } catch (Exception e17) {
                    ag.b("Unhandled exception %s", e17.toString());
                    ad adVar2 = new ad(e17);
                    SystemClock.elapsedRealtime();
                    this.f20410e.a(tVar, adVar2);
                    tVar.k();
                }
            } catch (ad e18) {
                try {
                    SystemClock.elapsedRealtime();
                    this.f20410e.a(tVar, e18);
                    tVar.k();
                } catch (Throwable th10) {
                    i7 = 4;
                    th = th10;
                    tVar.l(i7);
                    throw th;
                }
            }
            tVar.l(4);
        } catch (Throwable th11) {
            th = th11;
            i7 = 4;
            tVar.l(i7);
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f20406a) {
                    Thread.currentThread().interrupt();
                    return;
                }
                ag.b("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
