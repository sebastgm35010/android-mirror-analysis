package com.google.android.libraries.navigation.internal.aef;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.exifinterface.media.ExifInterface;
import com.blankj.utilcode.constant.CacheConstants;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.libraries.mapsplatform.turnbyturn.TurnByTurnManager;
import com.mapbox.api.geocoding.v6.models.V6Worldview;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.aef.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
public final class Cdo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Cdo f16675a;
    private static volatile com.google.android.libraries.navigation.internal.adh.dg aY;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public dj aA;
    public boolean aB;
    public int aC;
    public boolean aD;
    public dn aF;
    public boolean aG;
    public boolean aH;
    public boolean aI;
    public float aK;
    public int aL;
    public boolean aM;
    public boolean aN;
    public bk aO;
    public boolean aP;
    public go aQ;
    public boolean aR;
    public boolean aS;
    public boolean aT;
    public gk aV;
    public boolean aW;
    public boolean aX;
    private int aZ;
    public int ab;
    public boolean ae;
    public int ag;
    public boolean ah;
    public int aq;
    public int ar;
    public int as;
    public boolean at;
    public boolean au;
    public boolean av;
    public boolean aw;
    public boolean ax;
    public boolean ay;
    public int az;
    private int ba;
    private int bb;
    private int bc;
    private int bd;
    private int be;
    private int bf;
    private int bg;
    private int bh;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f16697w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public eh f16699y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f16700z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16676b = 70;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16677c = 650000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16678d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16679e = 120;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16680f = 128;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16681g = 128;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16682h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16683i = PlaybackException.CUSTOM_ERROR_CODE_BASE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16684j = PlaybackException.CUSTOM_ERROR_CODE_BASE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16685k = 200;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16686l = 2000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16687m = 1000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16688n = TypedValues.Custom.TYPE_INT;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16689o = 50;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16690p = 10000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16691q = 400;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16692r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16693s = 1000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16694t = 5000;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16695u = 64;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f16696v = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16698x = 50;
    public int A = 35;
    public int E = 60;
    public int F = 10;
    public int G = 30;
    public int H = 14400;
    public int I = 70;
    public int J = TypedValues.Custom.TYPE_INT;
    public int K = CacheConstants.HOUR;
    public com.google.android.libraries.navigation.internal.adh.bz L = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    public int R = 1000;
    public int S = 10;
    public int T = 60;
    public int U = 1800;
    public int V = 500;
    public int W = 1000;
    public int X = 30;
    public int Y = TurnByTurnManager.MSG_NAV_INFO;
    public int Z = 10;
    public int aa = CacheConstants.HOUR;
    public boolean ac = true;
    public boolean ad = true;
    public int af = 90;
    public int ai = 3;
    public int aj = 3;
    public int ao = 10000;
    public int ap = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
    public int aE = 5;
    public int aJ = 300;
    public float aU = 0.05f;

    static {
        Cdo cdo = new Cdo();
        f16675a = cdo;
        com.google.android.libraries.navigation.internal.adh.bi.E(Cdo.class, cdo);
    }

    private Cdo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16675a, "\u0001`\u0000\t\u0001ĵ`\u0000\u0001\u0000\u0001င\u0000\u0002ဆ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0007င\u0006\bဆ\u0007\tင\u000b\nင\f\fင\u0011\u0011င\u0016\u0012င\u0017\u0013ဆ\u0018\u0014င\u0019\u0015င\u001a\u0016င\u001b\u0017င\u001c\u0018င\u001d\u0019ဇ\u001e\u001cင \u001dဉ\"\u001eင!\u001fဇ# င$!ဇ%\"ဇ&#ဇ'$င((င.*င0+င1,င2-ဆ\n1င\u00052င34\u001bYခSZခT^ဇW_ဇX`ငYaငZbင[cင\\dင]eင^fင_gင`hငaiငbjငckဇdlဇemဇfnငgoငhpဇirငj}ဉ\u0084~င)\u0082ငl\u0083ငm\u0084ငn\u008aင\u0092\u008dငo\u008eငp\u0090ဉ\u0097\u0096ဇ\u009b\u0099ဇs\u009cဇ\u009f\u009fဇ¡¦ဇ\u008c§င\u008d¨ဇ\u008e¯ဇH±ဇu²င«µဇvºခ°»᠌±¾ဇ²Èဇ½Éဉ¾ËဇyÌဇzÎဇÁÏဉÂÒဇÄÔဇÅ×င{ßငqîဇÜûခäąဉöīဇČĵဇĘ", new Object[]{"aZ", "ba", "bb", "bc", "bd", "be", "bf", "bg", "bh", "b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "k", "l", "m", "n", "o", "p", "q", "r", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "w", "y", "x", com.umeng.analytics.pro.bc.aJ, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "G", "H", "I", "J", "j", "g", "K", "L", cw.class, "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "aa", "ab", "ac", com.umeng.analytics.pro.bc.aC, "ae", "af", "ag", "ah", "ai", "aA", "F", "aj", "ao", "ap", "aE", "aq", V6Worldview.ARGENTINA, "aF", "aG", "at", "aH", "aI", "aB", "aC", "aD", "M", "av", "aJ", "aw", "aK", "aL", dk.f16662a, "aM", "aN", "aO", "ax", "ay", "aP", "aQ", "aR", "aS", "az", "as", "aT", "aU", "aV", "aW", "aX"});
        }
        if (i8 == 3) {
            return new Cdo();
        }
        if (i8 == 4) {
            return new df();
        }
        if (i8 == 5) {
            return f16675a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = aY;
        if (bcVar == null) {
            synchronized (Cdo.class) {
                try {
                    bcVar = aY;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16675a);
                        aY = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
