package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.exifinterface.media.ExifInterface;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
final class JvmTypeFactoryImpl implements JvmTypeFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JvmTypeFactoryImpl f50708a = new JvmTypeFactoryImpl();

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50709a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f50709a = iArr;
        }
    }

    private JvmTypeFactoryImpl() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public JvmType c(JvmType possiblyPrimitiveType) {
        Intrinsics.j(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!(possiblyPrimitiveType instanceof JvmType.Primitive)) {
            return possiblyPrimitiveType;
        }
        JvmType.Primitive primitive = (JvmType.Primitive) possiblyPrimitiveType;
        if (primitive.i() == null) {
            return possiblyPrimitiveType;
        }
        String strF = JvmClassName.c(primitive.i().l()).f();
        Intrinsics.i(strF, "getInternalName(...)");
        return f(strF);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public JvmType a(String representation) {
        JvmPrimitiveType jvmPrimitiveType;
        JvmType object;
        Intrinsics.j(representation, "representation");
        representation.length();
        char cCharAt = representation.charAt(0);
        JvmPrimitiveType[] jvmPrimitiveTypeArrValues = JvmPrimitiveType.values();
        int length = jvmPrimitiveTypeArrValues.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                jvmPrimitiveType = null;
                break;
            }
            jvmPrimitiveType = jvmPrimitiveTypeArrValues[i7];
            if (jvmPrimitiveType.f().charAt(0) == cCharAt) {
                break;
            }
            i7++;
        }
        if (jvmPrimitiveType != null) {
            return new JvmType.Primitive(jvmPrimitiveType);
        }
        if (cCharAt == 'V') {
            return new JvmType.Primitive(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            Intrinsics.i(strSubstring, "substring(...)");
            object = new JvmType.Array(a(strSubstring));
        } else {
            if (cCharAt == 'L') {
                StringsKt__StringsKt.Q(representation, ';', false, 2, null);
            }
            String strSubstring2 = representation.substring(1, representation.length() - 1);
            Intrinsics.i(strSubstring2, "substring(...)");
            object = new JvmType.Object(strSubstring2);
        }
        return object;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public JvmType.Object f(String internalName) {
        Intrinsics.j(internalName, "internalName");
        return new JvmType.Object(internalName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public JvmType d(PrimitiveType primitiveType) {
        Intrinsics.j(primitiveType, "primitiveType");
        switch (WhenMappings.f50709a[primitiveType.ordinal()]) {
            case 1:
                return JvmType.f50696a.a();
            case 2:
                return JvmType.f50696a.c();
            case 3:
                return JvmType.f50696a.b();
            case 4:
                return JvmType.f50696a.h();
            case 5:
                return JvmType.f50696a.f();
            case 6:
                return JvmType.f50696a.e();
            case 7:
                return JvmType.f50696a.g();
            case 8:
                return JvmType.f50696a.d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public JvmType b() {
        return f("java/lang/Class");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String e(JvmType type) {
        String strF;
        Intrinsics.j(type, "type");
        if (type instanceof JvmType.Array) {
            return '[' + e(((JvmType.Array) type).i());
        }
        if (type instanceof JvmType.Primitive) {
            JvmPrimitiveType jvmPrimitiveTypeI = ((JvmType.Primitive) type).i();
            return (jvmPrimitiveTypeI == null || (strF = jvmPrimitiveTypeI.f()) == null) ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : strF;
        }
        if (!(type instanceof JvmType.Object)) {
            throw new NoWhenBranchMatchedException();
        }
        return 'L' + ((JvmType.Object) type).i() + ';';
    }
}
