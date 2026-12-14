package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.BitEncoding;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;

/* JADX INFO: loaded from: classes7.dex */
public class ReadKotlinClassHeaderAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f50758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f50759k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f50760a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f50761b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f50762c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f50763d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f50764e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f50765f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f50766g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private KotlinClassHeader.Kind f50767h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f50768i = null;

    private static abstract class b implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f50769a = new ArrayList();

        private static /* synthetic */ void f(int i7) {
            Object[] objArr = new Object[3];
            if (i7 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i7 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i7 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i7 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i7 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        public void a() {
            g((String[]) this.f50769a.toArray(new String[0]));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        public void b(Object obj) {
            if (obj instanceof String) {
                this.f50769a.add((String) obj);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor c(ClassId classId) {
            if (classId != null) {
                return null;
            }
            f(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        public void d(ClassId classId, Name name) {
            if (classId == null) {
                f(0);
            }
            if (name == null) {
                f(1);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
        public void e(ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                f(2);
            }
        }

        protected abstract void g(String[] strArr);
    }

    private class c implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {

        class a extends b {
            a() {
            }

            private static /* synthetic */ void f(int i7) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f50764e = strArr;
            }
        }

        class b extends b {
            b() {
            }

            private static /* synthetic */ void f(int i7) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f50765f = strArr;
            }
        }

        private c() {
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 == 1) {
                objArr[0] = "enumClassId";
            } else if (i7 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i7 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i7 == 1 || i7 == 2) {
                objArr[2] = "visitEnum";
            } else if (i7 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor h() {
            return new a();
        }

        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor i() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void b(Name name, ClassId classId, Name name2) {
            if (classId == null) {
                g(1);
            }
            if (name2 == null) {
                g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor c(Name name, ClassId classId) {
            if (classId != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void d(Name name, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void e(Name name, Object obj) {
            if (name == null) {
                return;
            }
            String strF = name.f();
            if ("k".equals(strF)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f50767h = KotlinClassHeader.Kind.i(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strF)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f50760a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strF)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    ReadKotlinClassHeaderAnnotationVisitor.this.f50761b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strF)) {
                if (obj instanceof Integer) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f50762c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strF) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f50763d = str2;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor f(Name name) {
            String strF = name != null ? name.f() : null;
            if ("d1".equals(strF)) {
                return h();
            }
            if ("d2".equals(strF)) {
                return i();
            }
            return null;
        }
    }

    private class d implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {

        class a extends b {
            a() {
            }

            private static /* synthetic */ void f(int i7) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f50768i = strArr;
            }
        }

        private d() {
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 == 1) {
                objArr[0] = "enumClassId";
            } else if (i7 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i7 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i7 == 1 || i7 == 2) {
                objArr[2] = "visitEnum";
            } else if (i7 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor h() {
            return new a();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void b(Name name, ClassId classId, Name name2) {
            if (classId == null) {
                g(1);
            }
            if (name2 == null) {
                g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor c(Name name, ClassId classId) {
            if (classId != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void d(Name name, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void e(Name name, Object obj) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor f(Name name) {
            if ("b".equals(name != null ? name.f() : null)) {
                return h();
            }
            return null;
        }
    }

    private class e implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {

        class a extends b {
            a() {
            }

            private static /* synthetic */ void f(int i7) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f50764e = strArr;
            }
        }

        class b extends b {
            b() {
            }

            private static /* synthetic */ void f(int i7) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor.b
            protected void g(String[] strArr) {
                if (strArr == null) {
                    f(0);
                }
                ReadKotlinClassHeaderAnnotationVisitor.this.f50765f = strArr;
            }
        }

        private e() {
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 == 1) {
                objArr[0] = "enumClassId";
            } else if (i7 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i7 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i7 == 1 || i7 == 2) {
                objArr[2] = "visitEnum";
            } else if (i7 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor h() {
            return new a();
        }

        private KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor i() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void b(Name name, ClassId classId, Name name2) {
            if (classId == null) {
                g(1);
            }
            if (name2 == null) {
                g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor c(Name name, ClassId classId) {
            if (classId != null) {
                return null;
            }
            g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void d(Name name, ClassLiteralValue classLiteralValue) {
            if (classLiteralValue == null) {
                g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public void e(Name name, Object obj) {
            if (name == null) {
                return;
            }
            String strF = name.f();
            if (WiseOpenHianalyticsData.UNION_VERSION.equals(strF)) {
                if (obj instanceof int[]) {
                    ReadKotlinClassHeaderAnnotationVisitor.this.f50760a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strF)) {
                ReadKotlinClassHeaderAnnotationVisitor.this.f50761b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor f(Name name) {
            String strF = name != null ? name.f() : null;
            if ("data".equals(strF) || "filePartClassNames".equals(strF)) {
                return h();
            }
            if ("strings".equals(strF)) {
                return i();
            }
            return null;
        }
    }

    static {
        try {
            f50758j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f50758j = false;
        }
        HashMap map = new HashMap();
        f50759k = map;
        map.put(ClassId.k(new FqName("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
        map.put(ClassId.k(new FqName("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
        map.put(ClassId.k(new FqName("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
        map.put(ClassId.k(new FqName("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
        map.put(ClassId.k(new FqName("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
    }

    private static /* synthetic */ void d(int i7) {
        Object[] objArr = new Object[3];
        if (i7 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    private boolean o() {
        KotlinClassHeader.Kind kind = this.f50767h;
        return kind == KotlinClassHeader.Kind.CLASS || kind == KotlinClassHeader.Kind.FILE_FACADE || kind == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
    public void a() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
    public KotlinJvmBinaryClass.AnnotationArgumentVisitor c(ClassId classId, SourceElement sourceElement) {
        KotlinClassHeader.Kind kind;
        if (classId == null) {
            d(0);
        }
        if (sourceElement == null) {
            d(1);
        }
        FqName fqNameA = classId.a();
        if (fqNameA.equals(JvmAnnotationNames.f50204a)) {
            return new c();
        }
        if (fqNameA.equals(JvmAnnotationNames.f50223t)) {
            return new d();
        }
        if (f50758j || this.f50767h != null || (kind = (KotlinClassHeader.Kind) f50759k.get(classId)) == null) {
            return null;
        }
        this.f50767h = kind;
        return new e();
    }

    public KotlinClassHeader m(JvmMetadataVersion jvmMetadataVersion) {
        if (this.f50767h == null || this.f50760a == null) {
            return null;
        }
        JvmMetadataVersion jvmMetadataVersion2 = new JvmMetadataVersion(this.f50760a, (this.f50762c & 8) != 0);
        if (!jvmMetadataVersion2.h(jvmMetadataVersion)) {
            this.f50766g = this.f50764e;
            this.f50764e = null;
        } else if (o() && this.f50764e == null) {
            return null;
        }
        String[] strArr = this.f50768i;
        return new KotlinClassHeader(this.f50767h, jvmMetadataVersion2, this.f50764e, this.f50766g, this.f50765f, this.f50761b, this.f50762c, this.f50763d, strArr != null ? BitEncoding.e(strArr) : null);
    }

    public KotlinClassHeader n() {
        return m(JvmMetadataVersion.f51370i);
    }
}
