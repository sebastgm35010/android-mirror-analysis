package com.google.android.libraries.navigation.internal.th;

import android.graphics.Rect;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.aa;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.aef.cy;
import com.google.android.libraries.navigation.internal.aef.dd;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.oj.ac;
import com.google.android.libraries.navigation.internal.ti.t;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yv.aq;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements com.google.android.libraries.navigation.internal.ti.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.ol.g f36581a = new com.google.android.libraries.navigation.internal.ol.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.di.o f36583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f36584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jp.h f36585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ti.i f36586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l f36587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ol.h f36588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f36589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f36590j = dd.f16639c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f36582b = -1.0f;

    public o(com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.ti.i iVar, com.google.android.libraries.navigation.internal.ol.h hVar2, l lVar, t tVar) {
        this.f36584d = dVar;
        this.f36585e = hVar;
        this.f36586f = iVar;
        this.f36588h = hVar2;
        this.f36587g = lVar;
        this.f36589i = tVar;
    }

    private final boolean e(int i7, z zVar, com.google.android.libraries.navigation.internal.ol.e eVar, int i8, int i9, float f7) {
        int i10 = this.f36590j;
        com.google.android.libraries.navigation.internal.di.o oVar = this.f36583c;
        ar.q(oVar);
        com.google.android.libraries.navigation.internal.qo.c cVar = new com.google.android.libraries.navigation.internal.qo.c(com.google.android.libraries.navigation.internal.ol.d.b(new com.google.android.libraries.navigation.internal.ol.d(oVar.p(), this.f36587g.a(i7), d(i7), oVar.f(), eVar)), i8, i9, f7);
        bg bgVarF = cVar.f(zVar);
        int iD = cVar.d();
        int iC = cVar.c();
        if (bgVarF == null) {
            return false;
        }
        float f8 = i10 == i7 ? 0.0f : 0.19999999f;
        float f9 = iD;
        float f10 = bgVarF.f3713b;
        if (f10 <= f9 * f8 || f10 >= f9 * (1.0f - f8)) {
            return false;
        }
        float f11 = bgVarF.f3714c;
        float f12 = iC;
        return f11 < f12 && f11 > f12 * f8;
    }

    @Override // com.google.android.libraries.navigation.internal.ti.l
    public final com.google.android.libraries.navigation.internal.ol.d a(bn bnVar, Rect rect, int i7, int i8) {
        com.google.android.libraries.navigation.internal.ol.e eVarC = com.google.android.libraries.navigation.internal.ol.e.c(rect.exactCenterX(), rect.exactCenterY(), i7, i8);
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
        z zVar = bnVar.f21035c;
        aVar.d(new r(zVar.b(), zVar.d()));
        aVar.f30043e = bnVar.f21047o;
        l lVar = this.f36587g;
        int i9 = dd.f16641e;
        aVar.f30041c = lVar.a(i9);
        aVar.f30042d = d(i9);
        aVar.f30044f = eVarC;
        return aVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0282  */
    /* JADX WARN: Code duplicated, block: B:127:0x0284  */
    /* JADX WARN: Code duplicated, block: B:129:0x0289 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0294 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x029f A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02b8 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02c2 A[Catch: all -> 0x001f, LOOP:1: B:128:0x0287->B:140:0x02c2, LOOP_END, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02e1 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x02f8 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0300 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0308  */
    /* JADX WARN: Code duplicated, block: B:155:0x0314  */
    /* JADX WARN: Code duplicated, block: B:156:0x0316 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0320 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x032b  */
    /* JADX WARN: Code duplicated, block: B:161:0x032c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0347 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0359 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0366 A[EDGE_INSN: B:200:0x0366->B:173:0x0366 BREAK  A[LOOP:0: B:95:0x01e6->B:171:0x0351], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x029e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0247 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x033e A[EDGE_INSN: B:212:0x033e->B:167:0x033e BREAK  A[LOOP:3: B:147:0x02f4->B:165:0x0338], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x033e A[EDGE_INSN: B:214:0x033e->B:167:0x033e BREAK  A[LOOP:3: B:147:0x02f4->B:165:0x0338], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0076 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x016f A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01ef A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:3:0x0012, B:5:0x001a, B:8:0x0023, B:12:0x002d, B:14:0x0046, B:17:0x004e, B:19:0x0054, B:22:0x005f, B:57:0x00d3, B:61:0x00dd, B:65:0x00e8, B:67:0x00ec, B:176:0x0374, B:179:0x0393, B:181:0x039b, B:183:0x039f, B:185:0x03c7, B:186:0x03d5, B:68:0x00f3, B:70:0x00fb, B:72:0x00ff, B:74:0x010b, B:76:0x0117, B:81:0x012b, B:84:0x013c, B:88:0x0148, B:90:0x016f, B:92:0x0178, B:94:0x017f, B:95:0x01e6, B:97:0x01ef, B:99:0x0209, B:102:0x0215, B:168:0x033f, B:170:0x0347, B:172:0x0359, B:106:0x0232, B:108:0x023c, B:110:0x024a, B:129:0x0289, B:132:0x0294, B:135:0x029f, B:137:0x02a9, B:138:0x02b8, B:140:0x02c2, B:115:0x0254, B:117:0x025f, B:120:0x026b, B:124:0x0274, B:141:0x02cd, B:143:0x02e1, B:145:0x02eb, B:149:0x02f8, B:153:0x030a, B:165:0x0338, B:156:0x0316, B:158:0x0320, B:162:0x032d, B:150:0x0300, B:173:0x0366, B:175:0x0370, B:87:0x0143, B:77:0x011e, B:79:0x0122, B:64:0x00e5, B:25:0x0076, B:31:0x0086, B:33:0x008c, B:49:0x00c0, B:40:0x009c, B:44:0x00a3, B:46:0x00ae, B:50:0x00c3, B:52:0x00c9, B:56:0x00d0, B:11:0x002b), top: B:198:0x0012 }] */
    @Override // com.google.android.libraries.navigation.internal.ti.l
    public final com.google.android.libraries.navigation.internal.ti.n b(com.google.android.libraries.navigation.internal.di.o oVar, bn bnVar, com.google.android.libraries.navigation.internal.rg.b bVar, Rect rect, Float f7, int i7, int i8, float f8) {
        float f9;
        int i9;
        int i10;
        int i11;
        com.google.android.libraries.navigation.internal.ol.e eVar;
        float fA;
        double dB;
        z zVarA;
        z zVar;
        com.google.android.libraries.navigation.internal.qo.c cVarB;
        au auVarD;
        float fA2;
        float f10;
        float f11;
        float f12;
        int iC;
        float f13;
        au auVar;
        float f14;
        ac acVar;
        bg bgVar;
        int iE;
        boolean z6;
        boolean z7;
        int i12;
        boolean zD;
        int i13;
        int i14;
        int i15;
        al alVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ObliqueCameraPositioner.positionForFollowLocation");
        try {
            this.f36583c = oVar;
            if (oVar.y()) {
                this.f36582b = oVar.f22708f;
            }
            com.google.android.libraries.navigation.internal.ol.e eVarC = com.google.android.libraries.navigation.internal.ol.e.c(rect.exactCenterX(), rect.bottom - ((int) ((57.0f * f8) + (oVar.u() ? 0 : i8 / 10))), i7, i8);
            if (bVar != null) {
                long j7 = bVar.f34054b.W;
            }
            if (bnVar != null) {
                z zVar2 = bnVar.f21035c;
                com.google.android.libraries.navigation.internal.di.o oVar2 = this.f36583c;
                if (oVar2 == null || oVar2.e(zVar2) > 1000.0f) {
                    f9 = this.f36582b;
                    if (f9 >= 0.0f || f9 > 100.0f) {
                        i9 = this.f36590j;
                        if (i9 != dd.f16640d || i9 == dd.f16644h) {
                            i10 = dd.f16639c;
                            i11 = i10;
                        } else {
                            i11 = i9;
                        }
                    } else {
                        z zVar3 = bnVar != null ? bnVar.f21035c : null;
                        int i16 = this.f36590j;
                        i11 = dd.f16638b;
                        if (f9 >= (i16 == i11 ? 15.0f : 20.0f)) {
                            com.google.android.libraries.navigation.internal.di.o oVar3 = this.f36583c;
                            if (oVar3 != null) {
                                if (zVar3 != null) {
                                    if (oVar3.e(zVar3) <= 3000.0f) {
                                        if (e(dd.f16639c, zVar3, eVarC, i7, i8, f8)) {
                                        }
                                    }
                                }
                            }
                        }
                        i10 = dd.f16639c;
                        i11 = i10;
                    }
                } else {
                    i10 = dd.f16640d;
                    if (e(i10, zVar2, eVarC, i7, i8, f8)) {
                        i11 = i10;
                    } else {
                        f9 = this.f36582b;
                        if (f9 >= 0.0f) {
                            i9 = this.f36590j;
                            if (i9 != dd.f16640d) {
                            }
                            i10 = dd.f16639c;
                            i11 = i10;
                        } else {
                            i9 = this.f36590j;
                            if (i9 != dd.f16640d) {
                            }
                            i10 = dd.f16639c;
                            i11 = i10;
                        }
                    }
                }
            } else {
                f9 = this.f36582b;
                if (f9 >= 0.0f) {
                    i9 = this.f36590j;
                    if (i9 != dd.f16640d) {
                    }
                    i10 = dd.f16639c;
                    i11 = i10;
                } else {
                    i9 = this.f36590j;
                    if (i9 != dd.f16640d) {
                    }
                    i10 = dd.f16639c;
                    i11 = i10;
                }
            }
            int i17 = this.f36590j;
            int i18 = dd.f16644h;
            if (i11 == i18 && i17 != i18) {
                com.google.android.libraries.navigation.internal.nk.e.g("LimitedControlledAccessManeuverMode");
            } else if (i11 != i18 && i17 == i18) {
                com.google.android.libraries.navigation.internal.nk.e.h("LimitedControlledAccessManeuverMode");
            }
            this.f36590j = i11;
            if (f7 != null) {
                fA = f7.floatValue();
                eVar = eVarC;
            } else {
                l lVar = this.f36587g;
                z zVarQ = oVar.q();
                if (bVar == null || bVar.f34055c == null || lVar.f36569a.b().f25036a.aW) {
                    eVar = eVarC;
                } else {
                    bd bdVar = bVar.f34054b;
                    int iB = bVar.b() - 180;
                    if (bdVar.f20990r != null) {
                        dB = bdVar.f20990r.b(iB);
                    } else {
                        dB = bdVar.f20989q != null ? bdVar.f20989q.b(iB) : 0.0d;
                    }
                    double dA = ((double) bVar.f34058f) + bVar.a();
                    bn bnVar2 = bVar.f34055c;
                    if (dB > dA) {
                        if (bnVar2 != null) {
                            zVarA = bnVar2.f21035c;
                        } else {
                            zVar = null;
                        }
                        int i19 = er.f39868d;
                        eVar = eVarC;
                        cVarB = lVar.b(zVarQ, zVar, lr.f40142a, rect, i11, i7, i8, (int) (128.0f * f8), (i8 * 4) / 100, Float.NaN, f8);
                        if (cVarB != null) {
                            auVarD = bVar.d(Float.MAX_VALUE);
                            if (auVarD != null && auVarD.a() > 2) {
                                ac acVar2 = lVar.f36571c;
                                float f15 = rect.left;
                                float f16 = rect.top;
                                float f17 = rect.right;
                                float f18 = rect.bottom;
                                acVar2.f29922h = auVarD.c();
                                acVar2.f29921g.e(f15, f16, f17, f18);
                                acVar2.f29917c.p(f15, f16);
                                acVar2.f29918d.p(f15, f18);
                                acVar2.f29919e.p(f17, f16);
                                acVar2.f29920f.p(f17, f18);
                                com.google.android.libraries.navigation.internal.nz.a aVar = new com.google.android.libraries.navigation.internal.nz.a(cVarB.g());
                                aVar.e((float) z.a(auVarD.b(0), auVarD.b(1)));
                                cVarB = cVarB.h(aVar.j());
                                fA2 = lVar.a(i11);
                                f10 = ((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e;
                                int i20 = rect.bottom;
                                int i21 = rect.top;
                                f11 = 2.0f;
                                f12 = ((i20 - i21) / 2.0f) + i21;
                                iC = -1;
                                while (true) {
                                    f13 = fA2 - f10;
                                    if (f13 > 0.01f) {
                                        break;
                                    }
                                    com.google.android.libraries.navigation.internal.nz.a aVar2 = new com.google.android.libraries.navigation.internal.nz.a(cVarB.g());
                                    aVar2.i((f13 / f11) + f10);
                                    cVarB = cVarB.h(aVar2.j());
                                    if (iC >= 0 || iC >= auVarD.a()) {
                                        auVar = auVarD;
                                        f14 = fA2;
                                        acVar = lVar.f36571c;
                                        bgVar = lVar.f36570b;
                                        iE = acVar.f29922h.e() - 1;
                                        if (acVar.d(cVarB, iE, acVar.f29916b) || !acVar.f29921g.f(acVar.f29916b)) {
                                            z6 = false;
                                            while (true) {
                                                if (iE <= 0) {
                                                    z7 = true;
                                                    i12 = -1;
                                                    break;
                                                }
                                                if (z6) {
                                                    acVar.f29916b.q(acVar.f29915a);
                                                } else {
                                                    if (!acVar.d(cVarB, iE, acVar.f29916b)) {
                                                    }
                                                    iE--;
                                                }
                                                i12 = iE - 1;
                                                zD = acVar.d(cVarB, i12, acVar.f29915a);
                                                if (zD) {
                                                    if (acVar.f29921g.f(acVar.f29915a)) {
                                                        z7 = true;
                                                        if (acVar.b(acVar.f29915a, acVar.f29916b, true, bgVar)) {
                                                            break;
                                                        }
                                                    } else {
                                                        z7 = true;
                                                    }
                                                    if (acVar.a(acVar.f29915a, acVar.f29916b, bgVar)) {
                                                        break;
                                                    }
                                                }
                                                z6 = zD;
                                                iE--;
                                            }
                                        } else {
                                            bgVar.q(acVar.f29916b);
                                            i12 = iE;
                                            z7 = true;
                                        }
                                        iC = i12;
                                    } else {
                                        ac acVar3 = lVar.f36571c;
                                        bg bgVar2 = lVar.f36570b;
                                        ar.p(iC, acVar3.f29922h.e());
                                        if (acVar3.d(cVarB, iC, acVar3.f29915a)) {
                                            if (acVar3.f29921g.f(acVar3.f29915a)) {
                                                iC = acVar3.c(cVarB, iC, acVar3.f29915a, bgVar2);
                                                auVar = auVarD;
                                                f14 = fA2;
                                            } else {
                                                bg bgVar3 = acVar3.f29915a;
                                                if (iC == 0) {
                                                    auVar = auVarD;
                                                } else {
                                                    bg bgVar4 = acVar3.f29916b;
                                                    auVar = auVarD;
                                                    int i22 = iC;
                                                    int i23 = 0;
                                                    int i24 = 10;
                                                    while (true) {
                                                        if (i23 < i24) {
                                                            f14 = fA2;
                                                            i13 = i22 - 1;
                                                            if (acVar3.d(cVarB, i13, bgVar4)) {
                                                                if (!acVar3.a(bgVar4, bgVar3, bgVar2)) {
                                                                    if (i13 != 0) {
                                                                        bgVar3.q(bgVar4);
                                                                        i23++;
                                                                        i22 = i13;
                                                                        i24 = 10;
                                                                        fA2 = f14;
                                                                    }
                                                                }
                                                            }
                                                            i13 = -1;
                                                        }
                                                        if (i13 >= 0) {
                                                            iC = i13;
                                                        } else {
                                                            i14 = 0;
                                                            while (true) {
                                                                if (i14 >= 10) {
                                                                    if (iC == acVar3.f29922h.e() - 1) {
                                                                        i15 = iC + 1;
                                                                        if (!acVar3.d(cVarB, i15, acVar3.f29916b)) {
                                                                            if (acVar3.f29921g.f(acVar3.f29916b)) {
                                                                                acVar3.f29915a.q(acVar3.f29916b);
                                                                                iC = acVar3.c(cVarB, i15, acVar3.f29915a, bgVar2);
                                                                            } else if (!acVar3.a(acVar3.f29915a, acVar3.f29916b, bgVar2)) {
                                                                                acVar3.f29915a.q(acVar3.f29916b);
                                                                                i14++;
                                                                                iC = i15;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                f14 = fA2;
                                                i13 = -1;
                                                if (i13 >= 0) {
                                                    iC = i13;
                                                } else {
                                                    i14 = 0;
                                                    while (true) {
                                                        if (i14 >= 10) {
                                                            if (iC == acVar3.f29922h.e() - 1) {
                                                                i15 = iC + 1;
                                                                if (!acVar3.d(cVarB, i15, acVar3.f29916b)) {
                                                                    if (acVar3.f29921g.f(acVar3.f29916b)) {
                                                                        acVar3.f29915a.q(acVar3.f29916b);
                                                                        iC = acVar3.c(cVarB, i15, acVar3.f29915a, bgVar2);
                                                                    } else if (!acVar3.a(acVar3.f29915a, acVar3.f29916b, bgVar2)) {
                                                                        acVar3.f29915a.q(acVar3.f29916b);
                                                                        i14++;
                                                                        iC = i15;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z7 = true;
                                        } else {
                                            auVar = auVarD;
                                            f14 = fA2;
                                        }
                                        z7 = true;
                                        iC = -1;
                                    }
                                    if (lVar.f36570b.f3714c < f12) {
                                        fA2 = ((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e;
                                    } else {
                                        f10 = ((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e;
                                        fA2 = f14;
                                    }
                                    f11 = 2.0f;
                                    auVarD = auVar;
                                }
                            }
                            fA = ((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e;
                        }
                    } else {
                        zVarA = bdVar.A(dB);
                    }
                    zVar = zVarA;
                    int i110 = er.f39868d;
                    eVar = eVarC;
                    cVarB = lVar.b(zVarQ, zVar, lr.f40142a, rect, i11, i7, i8, (int) (128.0f * f8), (i8 * 4) / 100, Float.NaN, f8);
                    if (cVarB != null) {
                        auVarD = bVar.d(Float.MAX_VALUE);
                        if (auVarD != null) {
                            ac acVar4 = lVar.f36571c;
                            float f19 = rect.left;
                            float f110 = rect.top;
                            float f111 = rect.right;
                            float f112 = rect.bottom;
                            acVar4.f29922h = auVarD.c();
                            acVar4.f29921g.e(f19, f110, f111, f112);
                            acVar4.f29917c.p(f19, f110);
                            acVar4.f29918d.p(f19, f112);
                            acVar4.f29919e.p(f111, f110);
                            acVar4.f29920f.p(f111, f112);
                            com.google.android.libraries.navigation.internal.nz.a aVar3 = new com.google.android.libraries.navigation.internal.nz.a(cVarB.g());
                            aVar3.e((float) z.a(auVarD.b(0), auVarD.b(1)));
                            cVarB = cVarB.h(aVar3.j());
                            fA2 = lVar.a(i11);
                            f10 = ((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e;
                            int i25 = rect.bottom;
                            int i26 = rect.top;
                            f11 = 2.0f;
                            f12 = ((i25 - i26) / 2.0f) + i26;
                            iC = -1;
                            while (true) {
                                f13 = fA2 - f10;
                                if (f13 > 0.01f) {
                                    break;
                                    break;
                                }
                                com.google.android.libraries.navigation.internal.nz.a aVar4 = new com.google.android.libraries.navigation.internal.nz.a(cVarB.g());
                                aVar4.i((f13 / f11) + f10);
                                cVarB = cVarB.h(aVar4.j());
                                if (iC >= 0) {
                                    auVar = auVarD;
                                    f14 = fA2;
                                    acVar = lVar.f36571c;
                                    bgVar = lVar.f36570b;
                                    iE = acVar.f29922h.e() - 1;
                                    if (acVar.d(cVarB, iE, acVar.f29916b)) {
                                        z6 = false;
                                        while (true) {
                                            if (iE <= 0) {
                                                z7 = true;
                                                i12 = -1;
                                                break;
                                            }
                                            if (z6) {
                                                acVar.f29916b.q(acVar.f29915a);
                                            } else {
                                                if (!acVar.d(cVarB, iE, acVar.f29916b)) {
                                                }
                                                iE--;
                                            }
                                            i12 = iE - 1;
                                            zD = acVar.d(cVarB, i12, acVar.f29915a);
                                            if (zD) {
                                                if (acVar.f29921g.f(acVar.f29915a)) {
                                                    z7 = true;
                                                    if (acVar.b(acVar.f29915a, acVar.f29916b, true, bgVar)) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    z7 = true;
                                                }
                                                if (acVar.a(acVar.f29915a, acVar.f29916b, bgVar)) {
                                                    break;
                                                    break;
                                                }
                                            }
                                            z6 = zD;
                                            iE--;
                                        }
                                    } else {
                                        z6 = false;
                                        while (true) {
                                            if (iE <= 0) {
                                                z7 = true;
                                                i12 = -1;
                                                break;
                                            }
                                            if (z6) {
                                                acVar.f29916b.q(acVar.f29915a);
                                            } else {
                                                if (!acVar.d(cVarB, iE, acVar.f29916b)) {
                                                }
                                                iE--;
                                            }
                                            i12 = iE - 1;
                                            zD = acVar.d(cVarB, i12, acVar.f29915a);
                                            if (zD) {
                                                if (acVar.f29921g.f(acVar.f29915a)) {
                                                    z7 = true;
                                                    if (acVar.b(acVar.f29915a, acVar.f29916b, true, bgVar)) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    z7 = true;
                                                }
                                                if (acVar.a(acVar.f29915a, acVar.f29916b, bgVar)) {
                                                    break;
                                                    break;
                                                }
                                            }
                                            z6 = zD;
                                            iE--;
                                        }
                                    }
                                    iC = i12;
                                } else {
                                    auVar = auVarD;
                                    f14 = fA2;
                                    acVar = lVar.f36571c;
                                    bgVar = lVar.f36570b;
                                    iE = acVar.f29922h.e() - 1;
                                    if (acVar.d(cVarB, iE, acVar.f29916b)) {
                                        z6 = false;
                                        while (true) {
                                            if (iE <= 0) {
                                                z7 = true;
                                                i12 = -1;
                                                break;
                                            }
                                            if (z6) {
                                                acVar.f29916b.q(acVar.f29915a);
                                            } else {
                                                if (!acVar.d(cVarB, iE, acVar.f29916b)) {
                                                }
                                                iE--;
                                            }
                                            i12 = iE - 1;
                                            zD = acVar.d(cVarB, i12, acVar.f29915a);
                                            if (zD) {
                                                if (acVar.f29921g.f(acVar.f29915a)) {
                                                    z7 = true;
                                                    if (acVar.b(acVar.f29915a, acVar.f29916b, true, bgVar)) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    z7 = true;
                                                }
                                                if (acVar.a(acVar.f29915a, acVar.f29916b, bgVar)) {
                                                    break;
                                                    break;
                                                }
                                            }
                                            z6 = zD;
                                            iE--;
                                        }
                                    } else {
                                        z6 = false;
                                        while (true) {
                                            if (iE <= 0) {
                                                z7 = true;
                                                i12 = -1;
                                                break;
                                            }
                                            if (z6) {
                                                acVar.f29916b.q(acVar.f29915a);
                                            } else {
                                                if (!acVar.d(cVarB, iE, acVar.f29916b)) {
                                                }
                                                iE--;
                                            }
                                            i12 = iE - 1;
                                            zD = acVar.d(cVarB, i12, acVar.f29915a);
                                            if (zD) {
                                                if (acVar.f29921g.f(acVar.f29915a)) {
                                                    z7 = true;
                                                    if (acVar.b(acVar.f29915a, acVar.f29916b, true, bgVar)) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    z7 = true;
                                                }
                                                if (acVar.a(acVar.f29915a, acVar.f29916b, bgVar)) {
                                                    break;
                                                    break;
                                                }
                                            }
                                            z6 = zD;
                                            iE--;
                                        }
                                    }
                                    iC = i12;
                                }
                                if (lVar.f36570b.f3714c < f12) {
                                    fA2 = ((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e;
                                } else {
                                    f10 = ((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e;
                                    fA2 = f14;
                                }
                                f11 = 2.0f;
                                auVarD = auVar;
                            }
                        }
                        fA = ((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e;
                    }
                }
                fA = lVar.a(i11);
            }
            float fD = d(i11);
            com.google.android.libraries.navigation.internal.ol.f fVar = new com.google.android.libraries.navigation.internal.ol.f();
            fVar.f30071a = f36581a;
            fVar.f30076f = this.f36588h;
            fVar.f30075e = eVar;
            fVar.f30072b = fA;
            fVar.f30073c = fD;
            if (!oVar.u() && bVar != null && ((alVar = bVar.f34054b.f20980h) == al.DRIVE || alVar == al.TWO_WHEELER)) {
                this.f36585e.c().b(ab.c(com.google.android.libraries.navigation.internal.adz.i.f15870a));
                bd bdVar2 = bVar.f34054b;
                z zVarA2 = bdVar2.A(Math.min(bVar.a() + 500.0d, bdVar2.H));
                if (zVarA2 != null) {
                    float fC = aa.c(oVar.q(), zVarA2);
                    fVar.f30076f = com.google.android.libraries.navigation.internal.ol.h.LOCATION_ONLY;
                    fVar.f30074d = fC;
                }
            }
            com.google.android.libraries.navigation.internal.ti.m mVarE = com.google.android.libraries.navigation.internal.ti.n.e();
            mVarE.c(i11);
            mVarE.b(j.c(com.google.android.libraries.navigation.internal.ti.g.FOLLOWING));
            ((com.google.android.libraries.navigation.internal.ti.c) mVarE).f36607a = fVar.a();
            mVarE.d(aq.f41463a);
            com.google.android.libraries.navigation.internal.ti.n nVarA = mVarE.a();
            if (dVarB != null) {
                Trace.endSection();
            }
            return nVarA;
        } catch (Throwable th) {
            if (dVarB == null) {
                throw th;
            }
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ti.l
    public final com.google.android.libraries.navigation.internal.ol.d c(com.google.android.libraries.navigation.internal.di.o oVar, List list, Rect rect, int i7, int i8, float f7) {
        if (list.isEmpty()) {
            return null;
        }
        com.google.android.libraries.navigation.internal.qo.c cVarB = this.f36587g.b(oVar == null ? null : oVar.q(), null, list, rect, dd.f16642f, i7, i8, 0, (int) (65.0f * f7), Float.NaN, f7);
        if (cVarB != null) {
            return com.google.android.libraries.navigation.internal.ol.d.c(cVarB.g());
        }
        return null;
    }

    final float d(int i7) {
        com.google.android.libraries.navigation.internal.ti.b bVar = (com.google.android.libraries.navigation.internal.ti.b) this.f36586f;
        boolean z6 = bVar.f36606c;
        boolean z7 = bVar.f36605b;
        cy cyVar = this.f36584d.b().Q(bVar.f36604a, z7, z6, i7).f16619d;
        if (cyVar == null) {
            cyVar = cy.f16620a;
        }
        return cyVar.f16623c;
    }
}
