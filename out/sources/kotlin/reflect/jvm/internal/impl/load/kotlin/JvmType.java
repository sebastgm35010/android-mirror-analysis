package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JvmType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f50696a = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Primitive f50697b = new Primitive(JvmPrimitiveType.BOOLEAN);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Primitive f50698c = new Primitive(JvmPrimitiveType.CHAR);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Primitive f50699d = new Primitive(JvmPrimitiveType.BYTE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Primitive f50700e = new Primitive(JvmPrimitiveType.SHORT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Primitive f50701f = new Primitive(JvmPrimitiveType.INT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Primitive f50702g = new Primitive(JvmPrimitiveType.FLOAT);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Primitive f50703h = new Primitive(JvmPrimitiveType.LONG);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Primitive f50704i = new Primitive(JvmPrimitiveType.DOUBLE);

    public static final class Array extends JvmType {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final JvmType f50705j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Array(JvmType elementType) {
            super(null);
            Intrinsics.j(elementType, "elementType");
            this.f50705j = elementType;
        }

        public final JvmType i() {
            return this.f50705j;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Primitive a() {
            return JvmType.f50697b;
        }

        public final Primitive b() {
            return JvmType.f50699d;
        }

        public final Primitive c() {
            return JvmType.f50698c;
        }

        public final Primitive d() {
            return JvmType.f50704i;
        }

        public final Primitive e() {
            return JvmType.f50702g;
        }

        public final Primitive f() {
            return JvmType.f50701f;
        }

        public final Primitive g() {
            return JvmType.f50703h;
        }

        public final Primitive h() {
            return JvmType.f50700e;
        }

        private Companion() {
        }
    }

    public static final class Object extends JvmType {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f50706j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Object(String internalName) {
            super(null);
            Intrinsics.j(internalName, "internalName");
            this.f50706j = internalName;
        }

        public final String i() {
            return this.f50706j;
        }
    }

    public static final class Primitive extends JvmType {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final JvmPrimitiveType f50707j;

        public Primitive(JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.f50707j = jvmPrimitiveType;
        }

        public final JvmPrimitiveType i() {
            return this.f50707j;
        }
    }

    public /* synthetic */ JvmType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public String toString() {
        return JvmTypeFactoryImpl.f50708a.e(this);
    }

    private JvmType() {
    }
}
