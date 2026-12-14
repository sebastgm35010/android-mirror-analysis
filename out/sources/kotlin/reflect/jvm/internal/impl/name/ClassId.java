package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nClassId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassId.kt\norg/jetbrains/kotlin/name/ClassId\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n1#1,141:1\n1#2:142\n226#3:143\n226#3:144\n*S KotlinDebug\n*F\n+ 1 ClassId.kt\norg/jetbrains/kotlin/name/ClassId\n*L\n37#1:143\n47#1:144\n*E\n"})
public final class ClassId {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f51393d = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FqName f51394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FqName f51395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f51396c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ClassId b(Companion companion, String str, boolean z6, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                z6 = false;
            }
            return companion.a(str, z6);
        }

        public final ClassId a(String string, boolean z6) {
            String strE;
            String str;
            Intrinsics.j(string, "string");
            int iZ = StringsKt__StringsKt.Z(string, '`', 0, false, 6, null);
            if (iZ == -1) {
                iZ = string.length();
            }
            int iH0 = StringsKt__StringsKt.h0(string, "/", iZ, false, 4, null);
            if (iH0 == -1) {
                strE = m.E(string, "`", "", false, 4, null);
                str = "";
            } else {
                String strSubstring = string.substring(0, iH0);
                Intrinsics.i(strSubstring, "substring(...)");
                String strD = m.D(strSubstring, '/', '.', false, 4, null);
                String strSubstring2 = string.substring(iH0 + 1);
                Intrinsics.i(strSubstring2, "substring(...)");
                strE = m.E(strSubstring2, "`", "", false, 4, null);
                str = strD;
            }
            return new ClassId(new FqName(str), new FqName(strE), z6);
        }

        public final ClassId c(FqName topLevelFqName) {
            Intrinsics.j(topLevelFqName, "topLevelFqName");
            FqName fqNameE = topLevelFqName.e();
            Intrinsics.i(fqNameE, "parent(...)");
            Name nameG = topLevelFqName.g();
            Intrinsics.i(nameG, "shortName(...)");
            return new ClassId(fqNameE, nameG);
        }

        private Companion() {
        }
    }

    public ClassId(FqName packageFqName, FqName relativeClassName, boolean z6) {
        Intrinsics.j(packageFqName, "packageFqName");
        Intrinsics.j(relativeClassName, "relativeClassName");
        this.f51394a = packageFqName;
        this.f51395b = relativeClassName;
        this.f51396c = z6;
        relativeClassName.d();
    }

    private static final String c(FqName fqName) {
        String strB = fqName.b();
        Intrinsics.i(strB, "asString(...)");
        if (!StringsKt__StringsKt.M(strB, '/', false, 2, null)) {
            return strB;
        }
        return '`' + strB + '`';
    }

    public static final ClassId k(FqName fqName) {
        return f51393d.c(fqName);
    }

    public final FqName a() {
        if (this.f51394a.d()) {
            return this.f51395b;
        }
        return new FqName(this.f51394a.b() + '.' + this.f51395b.b());
    }

    public final String b() {
        if (this.f51394a.d()) {
            return c(this.f51395b);
        }
        StringBuilder sb = new StringBuilder();
        String strB = this.f51394a.b();
        Intrinsics.i(strB, "asString(...)");
        sb.append(m.D(strB, '.', '/', false, 4, null));
        sb.append("/");
        sb.append(c(this.f51395b));
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final ClassId d(Name name) {
        Intrinsics.j(name, "name");
        FqName fqName = this.f51394a;
        FqName fqNameC = this.f51395b.c(name);
        Intrinsics.i(fqNameC, "child(...)");
        return new ClassId(fqName, fqNameC, this.f51396c);
    }

    public final ClassId e() {
        FqName fqNameE = this.f51395b.e();
        Intrinsics.i(fqNameE, "parent(...)");
        if (!fqNameE.d()) {
            return new ClassId(this.f51394a, fqNameE, this.f51396c);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassId)) {
            return false;
        }
        ClassId classId = (ClassId) obj;
        return Intrinsics.e(this.f51394a, classId.f51394a) && Intrinsics.e(this.f51395b, classId.f51395b) && this.f51396c == classId.f51396c;
    }

    public final FqName f() {
        return this.f51394a;
    }

    public final FqName g() {
        return this.f51395b;
    }

    public final Name h() {
        Name nameG = this.f51395b.g();
        Intrinsics.i(nameG, "shortName(...)");
        return nameG;
    }

    public int hashCode() {
        return (((this.f51394a.hashCode() * 31) + this.f51395b.hashCode()) * 31) + Boolean.hashCode(this.f51396c);
    }

    public final boolean i() {
        return this.f51396c;
    }

    public final boolean j() {
        return !this.f51395b.e().d();
    }

    public String toString() {
        if (!this.f51394a.d()) {
            return b();
        }
        return '/' + b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ClassId(FqName packageFqName, Name topLevelName) {
        Intrinsics.j(packageFqName, "packageFqName");
        Intrinsics.j(topLevelName, "topLevelName");
        FqName fqNameK = FqName.k(topLevelName);
        Intrinsics.i(fqNameK, "topLevel(...)");
        this(packageFqName, fqNameK, false);
    }
}
