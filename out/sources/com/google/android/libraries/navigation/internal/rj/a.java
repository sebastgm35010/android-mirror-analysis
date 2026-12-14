package com.google.android.libraries.navigation.internal.rj;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.libraries.navigation.internal.aco.dt;
import com.google.android.libraries.navigation.internal.rd.c;
import com.google.android.libraries.navigation.internal.rd.d;
import com.google.android.libraries.navigation.internal.rd.e;
import com.google.android.libraries.navigation.internal.rd.f;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.ye.j;
import com.umeng.analytics.pro.q;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f34072a = j.e("com.google.android.libraries.navigation.internal.rj.a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[][] f34073b = {new int[]{0}, new int[]{2, 1}, new int[]{16, 8}, new int[]{17}, new int[]{PsExtractor.AUDIO_STREAM, 128}, new int[]{194, 129}, new int[]{208, 136}, new int[]{209}, new int[]{1536, 1024}, new int[]{1538}, new int[]{1552}, new int[]{1553}, new int[]{1664}, new int[]{1665}, new int[]{1672}, new int[]{1672, 1665, 1553, 209}, new int[]{12288, 8192}, new int[]{12290, 8194}, new int[]{12304, q.a.f46522z}, new int[]{12305, q.a.A}, new int[]{12480, 12416, 8384, 8320}, new int[]{12482, 12417, 8386, 8321}, new int[]{12496, 12424, 8400, 8328}, new int[]{12497, 8401}, new int[]{9728}, new int[]{9730}, new int[]{9744}, new int[]{9745}, new int[]{9856}, new int[]{9857}, new int[]{9864}, new int[]{9864, 9857, 9745, 12497, 8401}, new int[]{65536, 32768}, new int[]{65538}, new int[]{65552}, new int[]{65553}, new int[]{65728, 65664}, new int[]{65730, 65665}, new int[]{65744, 65672}, new int[]{65745}, new int[]{67072}, new int[]{67074}, new int[]{67088}, new int[]{67089}, new int[]{67200}, new int[]{67201}, new int[]{67208}, new int[]{67208, 67201, 67089, 65745}, new int[]{77824, 40960}, new int[]{77826, 40962}, new int[]{77840, 40976}, new int[]{77841, 40977}, new int[]{78016, 77952, 41152, 41088}, new int[]{78018, 77953, 41154, 41089}, new int[]{78032, 77960, 41168, 41096}, new int[]{78033, 41169}, new int[]{42496}, new int[]{42498}, new int[]{42512}, new int[]{42513}, new int[]{42624}, new int[]{42625}, new int[]{42632}, new int[]{42632, 42625, 42513, 78033, 41169}, new int[]{524288, 262144}, new int[]{524290}, new int[]{524304}, new int[]{524305}, new int[]{524480, 524416}, new int[]{524482, 524417}, new int[]{524496, 524424}, new int[]{524497}, new int[]{525824}, new int[]{525826}, new int[]{525840}, new int[]{525841}, new int[]{525952}, new int[]{525953}, new int[]{525960}, new int[]{525960, 525953, 525841, 524497}, new int[]{536576, 270336}, new int[]{536578, 270338}, new int[]{536592, 270352}, new int[]{536593, 270353}, new int[]{536768, 536704, 270528, 270464}, new int[]{536770, 536705, 270530, 270465}, new int[]{536784, 536712, 270544, 270472}, new int[]{536785, 270545}, new int[]{271872}, new int[]{271874}, new int[]{271888}, new int[]{271889}, new int[]{272000}, new int[]{272001}, new int[]{272008}, new int[]{272008, 272001, 271889, 536785, 270545}, new int[]{327680}, new int[]{327682}, new int[]{327696}, new int[]{327697}, new int[]{327872, 327808}, new int[]{327874, 327809}, new int[]{327888, 327816}, new int[]{327889}, new int[]{329216}, new int[]{329218}, new int[]{329232}, new int[]{329233}, new int[]{329344}, new int[]{329345}, new int[]{329352}, new int[]{329352, 329345, 329233, 327889}, new int[]{339968}, new int[]{339970}, new int[]{339984}, new int[]{339985}, new int[]{340160, 340096}, new int[]{340162, 340097}, new int[]{340176, 340104}, new int[]{340177}, new int[]{339968, 329216, 271872, 42496}, new int[]{339970, 329218, 271874, 42498}, new int[]{339984, 329232, 271888, 42512}, new int[]{339985, 329233, 271889, 42513}, new int[]{340160, 340096, 329344, 272000, 42624}, new int[]{340162, 340097, 329345, 272001, 42625}, new int[]{340176, 340104, 329352, 272008, 42632}, new int[]{340176, 340104, 340162, 340097, 339985, 329352, 329345, 329233, 327889, 272008, 272001, 271889, 536785, 270545, 42632, 42625, 42513, 78033, 41169}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumMap f34074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d[][] f34075d;

    static {
        ev evVar = new ev();
        evVar.e(dt.STRAIGHT, 3);
        evVar.e(dt.SLIGHT, 2);
        evVar.e(dt.NORMAL, 1);
        evVar.e(dt.SHARP, 0);
        evVar.e(dt.U_TURN, 0);
        evVar.e(dt.MERGE, -1);
        f34074c = new EnumMap(evVar.d());
        d dVar = d.SHARP_SHORT;
        d dVar2 = d.SHARP;
        d dVar3 = d.NORMAL_SHORT;
        d dVar4 = d.NORMAL;
        d dVar5 = d.SLIGHT;
        d dVar6 = d.SLIGHT_TALL;
        f34075d = new d[][]{new d[]{null, dVar, dVar2, null}, new d[]{null, dVar3, dVar4, null}, new d[]{null, null, dVar5, dVar6}, new d[]{null, null, d.STRAIGHT, d.STRAIGHT_TALL}, new d[]{null, null, dVar5, dVar6}, new d[]{null, dVar3, dVar4, null}, new d[]{null, dVar, dVar2, null}};
    }

    public static f a(int i7, int i8, boolean z6, boolean z7) {
        int i9 = (i8 >> (i7 * 3)) & 7;
        d dVar = f34075d[i7][i9];
        if (z7) {
            dVar = i9 == 2 ? d.UTURN : d.UTURN_SHORT;
        }
        int i10 = i7 > 3 ? e.f34012b : e.f34013c;
        c cVarD = f.d();
        cVarD.b(dVar);
        cVarD.c(i10);
        ((com.google.android.libraries.navigation.internal.rd.a) cVarD).f33992a = Boolean.valueOf(z6);
        return cVarD.a();
    }

    public static f[] b() {
        c cVarD = f.d();
        cVarD.b(d.STUB);
        cVarD.c(e.f34013c);
        ((com.google.android.libraries.navigation.internal.rd.a) cVarD).f33992a = Boolean.FALSE;
        return new f[]{cVarD.a()};
    }
}
