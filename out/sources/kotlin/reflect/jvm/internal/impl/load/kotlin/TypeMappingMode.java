package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.core.app.FrameMetricsAggregator;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes7.dex */
public final class TypeMappingMode {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Companion f50723k = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final TypeMappingMode f50724l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final TypeMappingMode f50725m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final TypeMappingMode f50726n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final TypeMappingMode f50727o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final TypeMappingMode f50728p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final TypeMappingMode f50729q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final TypeMappingMode f50730r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final TypeMappingMode f50731s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final TypeMappingMode f50732t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f50733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f50734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f50735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f50736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f50737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TypeMappingMode f50738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f50739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TypeMappingMode f50740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TypeMappingMode f50741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f50742j;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50743a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50743a = iArr;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        TypeMappingMode typeMappingMode = null;
        boolean z10 = false;
        TypeMappingMode typeMappingMode2 = null;
        TypeMappingMode typeMappingMode3 = null;
        boolean z11 = false;
        TypeMappingMode typeMappingMode4 = new TypeMappingMode(z6, false, z7, z8, z9, typeMappingMode, z10, typeMappingMode2, typeMappingMode3, z11, AnalyticsListener.EVENT_DRM_KEYS_LOADED, defaultConstructorMarker);
        f50724l = typeMappingMode4;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        TypeMappingMode typeMappingMode5 = null;
        TypeMappingMode typeMappingMode6 = null;
        boolean z18 = true;
        TypeMappingMode typeMappingMode7 = new TypeMappingMode(z12, z13, z14, z15, z16, null, z17, typeMappingMode5, typeMappingMode6, z18, FrameMetricsAggregator.EVERY_DURATION, defaultConstructorMarker2);
        f50725m = typeMappingMode7;
        f50726n = new TypeMappingMode(z6, true, z7, z8, z9, typeMappingMode, z10, typeMappingMode2, typeMappingMode3, z11, 1021, defaultConstructorMarker);
        int i7 = 988;
        f50727o = new TypeMappingMode(z6, false, z7, z8, z9, typeMappingMode4, z10, typeMappingMode2, typeMappingMode3, z11, i7, defaultConstructorMarker);
        f50728p = new TypeMappingMode(z12, z13, z14, z15, z16, typeMappingMode7, z17, typeMappingMode5, typeMappingMode6, z18, 476, defaultConstructorMarker2);
        f50729q = new TypeMappingMode(z6, true, z7, z8, z9, typeMappingMode4, z10, typeMappingMode2, typeMappingMode3, z11, i7, defaultConstructorMarker);
        boolean z19 = false;
        boolean z20 = true;
        f50730r = new TypeMappingMode(z6, z19, z7, z20, z9, typeMappingMode4, z10, typeMappingMode2, typeMappingMode3, z11, 983, defaultConstructorMarker);
        f50731s = new TypeMappingMode(z6, z19, z7, z20, z9, typeMappingMode4, z10, typeMappingMode2, typeMappingMode3, z11, 919, defaultConstructorMarker);
        f50732t = new TypeMappingMode(z6, z19, true, false, z9, typeMappingMode4, z10, typeMappingMode2, typeMappingMode3, z11, 984, defaultConstructorMarker);
    }

    public TypeMappingMode() {
        this(false, false, false, false, false, null, false, null, null, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public final boolean a() {
        return this.f50739g;
    }

    public final boolean b() {
        return this.f50742j;
    }

    public final boolean c() {
        return this.f50734b;
    }

    public final boolean d() {
        return this.f50733a;
    }

    public final boolean e() {
        return this.f50735c;
    }

    public final TypeMappingMode f(Variance effectiveVariance, boolean z6) {
        Intrinsics.j(effectiveVariance, "effectiveVariance");
        if (!z6 || !this.f50735c) {
            int i7 = WhenMappings.f50743a[effectiveVariance.ordinal()];
            if (i7 == 1) {
                TypeMappingMode typeMappingMode = this.f50740h;
                if (typeMappingMode != null) {
                    return typeMappingMode;
                }
            } else if (i7 != 2) {
                TypeMappingMode typeMappingMode2 = this.f50738f;
                if (typeMappingMode2 != null) {
                    return typeMappingMode2;
                }
            } else {
                TypeMappingMode typeMappingMode3 = this.f50741i;
                if (typeMappingMode3 != null) {
                    return typeMappingMode3;
                }
            }
        }
        return this;
    }

    public final TypeMappingMode g() {
        return new TypeMappingMode(this.f50733a, true, this.f50735c, this.f50736d, this.f50737e, this.f50738f, this.f50739g, this.f50740h, this.f50741i, false, 512, null);
    }

    public TypeMappingMode(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, TypeMappingMode typeMappingMode, boolean z11, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z12) {
        this.f50733a = z6;
        this.f50734b = z7;
        this.f50735c = z8;
        this.f50736d = z9;
        this.f50737e = z10;
        this.f50738f = typeMappingMode;
        this.f50739g = z11;
        this.f50740h = typeMappingMode2;
        this.f50741i = typeMappingMode3;
        this.f50742j = z12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TypeMappingMode(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, TypeMappingMode typeMappingMode, boolean z11, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z12, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z13 = (i7 & 1) != 0 ? true : z6;
        boolean z14 = (i7 & 2) != 0 ? true : z7;
        boolean z15 = (i7 & 4) != 0 ? false : z8;
        boolean z16 = (i7 & 8) != 0 ? false : z9;
        boolean z17 = (i7 & 16) != 0 ? false : z10;
        TypeMappingMode typeMappingMode4 = (i7 & 32) != 0 ? null : typeMappingMode;
        this(z13, z14, z15, z16, z17, typeMappingMode4, (i7 & 64) == 0 ? z11 : true, (i7 & 128) != 0 ? typeMappingMode4 : typeMappingMode2, (i7 & 256) != 0 ? typeMappingMode4 : typeMappingMode3, (i7 & 512) == 0 ? z12 : false);
    }
}
