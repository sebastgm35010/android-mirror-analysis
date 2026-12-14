package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;

/* JADX INFO: loaded from: classes7.dex */
public class Flags {
    public static final BooleanFlagField A;
    public static final BooleanFlagField B;
    public static final BooleanFlagField C;
    public static final BooleanFlagField D;
    public static final BooleanFlagField E;
    public static final BooleanFlagField F;
    public static final BooleanFlagField G;
    public static final BooleanFlagField H;
    public static final BooleanFlagField I;
    public static final BooleanFlagField J;
    public static final BooleanFlagField K;
    public static final BooleanFlagField L;
    public static final BooleanFlagField M;
    public static final BooleanFlagField N;
    public static final BooleanFlagField O;
    public static final BooleanFlagField P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BooleanFlagField f51236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BooleanFlagField f51237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BooleanFlagField f51238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FlagField f51239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FlagField f51240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FlagField f51241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BooleanFlagField f51242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BooleanFlagField f51243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BooleanFlagField f51244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BooleanFlagField f51245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BooleanFlagField f51246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final BooleanFlagField f51247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final BooleanFlagField f51248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final BooleanFlagField f51249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final BooleanFlagField f51250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final FlagField f51251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BooleanFlagField f51252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final BooleanFlagField f51253r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final BooleanFlagField f51254s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final BooleanFlagField f51255t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final BooleanFlagField f51256u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final BooleanFlagField f51257v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final BooleanFlagField f51258w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final BooleanFlagField f51259x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final BooleanFlagField f51260y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final BooleanFlagField f51261z;

    public static class BooleanFlagField extends FlagField<Boolean> {
        public BooleanFlagField(int i7) {
            super(i7, 1);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean d(int i7) {
            return Boolean.valueOf((i7 & (1 << this.f51262a)) != 0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f51262a;
            }
            return 0;
        }
    }

    public static abstract class FlagField<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f51262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f51263b;

        public static FlagField a(FlagField flagField, Internal.EnumLite[] enumLiteArr) {
            return new b(flagField.f51262a + flagField.f51263b, enumLiteArr);
        }

        public static BooleanFlagField b(FlagField flagField) {
            return new BooleanFlagField(flagField.f51262a + flagField.f51263b);
        }

        public static BooleanFlagField c() {
            return new BooleanFlagField(0);
        }

        public abstract Object d(int i7);

        public abstract int e(Object obj);

        private FlagField(int i7, int i8) {
            this.f51262a = i7;
            this.f51263b = i8;
        }
    }

    private static class b extends FlagField {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Internal.EnumLite[] f51264c;

        public b(int i7, Internal.EnumLite[] enumLiteArr) {
            super(i7, g(enumLiteArr));
            this.f51264c = enumLiteArr;
        }

        private static /* synthetic */ void f(int i7) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        private static int g(Object[] objArr) {
            if (objArr == null) {
                f(0);
            }
            int length = objArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i7 = 31; i7 >= 0; i7--) {
                if (((1 << i7) & length) != 0) {
                    return i7 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + objArr.getClass());
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Internal.EnumLite d(int i7) {
            int i8 = (1 << this.f51263b) - 1;
            int i9 = this.f51262a;
            int i10 = (i7 & (i8 << i9)) >> i9;
            for (Internal.EnumLite enumLite : this.f51264c) {
                if (enumLite.getNumber() == i10) {
                    return enumLite;
                }
            }
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.FlagField
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int e(Internal.EnumLite enumLite) {
            return enumLite.getNumber() << this.f51262a;
        }
    }

    static {
        BooleanFlagField booleanFlagFieldC = FlagField.c();
        f51236a = booleanFlagFieldC;
        f51237b = FlagField.b(booleanFlagFieldC);
        BooleanFlagField booleanFlagFieldC2 = FlagField.c();
        f51238c = booleanFlagFieldC2;
        FlagField flagFieldA = FlagField.a(booleanFlagFieldC2, ProtoBuf.Visibility.values());
        f51239d = flagFieldA;
        FlagField flagFieldA2 = FlagField.a(flagFieldA, ProtoBuf.Modality.values());
        f51240e = flagFieldA2;
        FlagField flagFieldA3 = FlagField.a(flagFieldA2, ProtoBuf.Class.Kind.values());
        f51241f = flagFieldA3;
        BooleanFlagField booleanFlagFieldB = FlagField.b(flagFieldA3);
        f51242g = booleanFlagFieldB;
        BooleanFlagField booleanFlagFieldB2 = FlagField.b(booleanFlagFieldB);
        f51243h = booleanFlagFieldB2;
        BooleanFlagField booleanFlagFieldB3 = FlagField.b(booleanFlagFieldB2);
        f51244i = booleanFlagFieldB3;
        BooleanFlagField booleanFlagFieldB4 = FlagField.b(booleanFlagFieldB3);
        f51245j = booleanFlagFieldB4;
        BooleanFlagField booleanFlagFieldB5 = FlagField.b(booleanFlagFieldB4);
        f51246k = booleanFlagFieldB5;
        BooleanFlagField booleanFlagFieldB6 = FlagField.b(booleanFlagFieldB5);
        f51247l = booleanFlagFieldB6;
        f51248m = FlagField.b(booleanFlagFieldB6);
        BooleanFlagField booleanFlagFieldB7 = FlagField.b(flagFieldA);
        f51249n = booleanFlagFieldB7;
        f51250o = FlagField.b(booleanFlagFieldB7);
        FlagField flagFieldA4 = FlagField.a(flagFieldA2, ProtoBuf.MemberKind.values());
        f51251p = flagFieldA4;
        BooleanFlagField booleanFlagFieldB8 = FlagField.b(flagFieldA4);
        f51252q = booleanFlagFieldB8;
        BooleanFlagField booleanFlagFieldB9 = FlagField.b(booleanFlagFieldB8);
        f51253r = booleanFlagFieldB9;
        BooleanFlagField booleanFlagFieldB10 = FlagField.b(booleanFlagFieldB9);
        f51254s = booleanFlagFieldB10;
        BooleanFlagField booleanFlagFieldB11 = FlagField.b(booleanFlagFieldB10);
        f51255t = booleanFlagFieldB11;
        BooleanFlagField booleanFlagFieldB12 = FlagField.b(booleanFlagFieldB11);
        f51256u = booleanFlagFieldB12;
        BooleanFlagField booleanFlagFieldB13 = FlagField.b(booleanFlagFieldB12);
        f51257v = booleanFlagFieldB13;
        BooleanFlagField booleanFlagFieldB14 = FlagField.b(booleanFlagFieldB13);
        f51258w = booleanFlagFieldB14;
        f51259x = FlagField.b(booleanFlagFieldB14);
        BooleanFlagField booleanFlagFieldB15 = FlagField.b(flagFieldA4);
        f51260y = booleanFlagFieldB15;
        BooleanFlagField booleanFlagFieldB16 = FlagField.b(booleanFlagFieldB15);
        f51261z = booleanFlagFieldB16;
        BooleanFlagField booleanFlagFieldB17 = FlagField.b(booleanFlagFieldB16);
        A = booleanFlagFieldB17;
        BooleanFlagField booleanFlagFieldB18 = FlagField.b(booleanFlagFieldB17);
        B = booleanFlagFieldB18;
        BooleanFlagField booleanFlagFieldB19 = FlagField.b(booleanFlagFieldB18);
        C = booleanFlagFieldB19;
        BooleanFlagField booleanFlagFieldB20 = FlagField.b(booleanFlagFieldB19);
        D = booleanFlagFieldB20;
        BooleanFlagField booleanFlagFieldB21 = FlagField.b(booleanFlagFieldB20);
        E = booleanFlagFieldB21;
        BooleanFlagField booleanFlagFieldB22 = FlagField.b(booleanFlagFieldB21);
        F = booleanFlagFieldB22;
        G = FlagField.b(booleanFlagFieldB22);
        BooleanFlagField booleanFlagFieldB23 = FlagField.b(booleanFlagFieldC2);
        H = booleanFlagFieldB23;
        BooleanFlagField booleanFlagFieldB24 = FlagField.b(booleanFlagFieldB23);
        I = booleanFlagFieldB24;
        J = FlagField.b(booleanFlagFieldB24);
        BooleanFlagField booleanFlagFieldB25 = FlagField.b(flagFieldA2);
        K = booleanFlagFieldB25;
        BooleanFlagField booleanFlagFieldB26 = FlagField.b(booleanFlagFieldB25);
        L = booleanFlagFieldB26;
        M = FlagField.b(booleanFlagFieldB26);
        BooleanFlagField booleanFlagFieldC3 = FlagField.c();
        N = booleanFlagFieldC3;
        O = FlagField.b(booleanFlagFieldC3);
        P = FlagField.c();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    private static /* synthetic */ void a(int i7) {
        Object[] objArr = new Object[3];
        if (i7 == 1) {
            objArr[0] = "modality";
        } else if (i7 == 2) {
            objArr[0] = "kind";
        } else if (i7 == 5) {
            objArr[0] = "modality";
        } else if (i7 == 6) {
            objArr[0] = "memberKind";
        } else if (i7 == 8) {
            objArr[0] = "modality";
        } else if (i7 == 9) {
            objArr[0] = "memberKind";
        } else if (i7 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i7) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static int b(boolean z6, ProtoBuf.Visibility visibility, ProtoBuf.Modality modality, boolean z7, boolean z8, boolean z9) {
        if (visibility == null) {
            a(10);
        }
        if (modality == null) {
            a(11);
        }
        return f51238c.e(Boolean.valueOf(z6)) | f51240e.e(modality) | f51239d.e(visibility) | K.e(Boolean.valueOf(z7)) | L.e(Boolean.valueOf(z8)) | M.e(Boolean.valueOf(z9));
    }
}
