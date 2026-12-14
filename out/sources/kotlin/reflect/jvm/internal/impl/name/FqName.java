package kotlin.reflect.jvm.internal.impl.name;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class FqName {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FqName f51397c = new FqName("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FqNameUnsafe f51398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient FqName f51399b;

    public FqName(String str) {
        if (str == null) {
            a(1);
        }
        this.f51398a = new FqNameUnsafe(str, this);
    }

    private static /* synthetic */ void a(int i7) {
        String str;
        int i8;
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i8 = 2;
                break;
            case 8:
            default:
                i8 = 3;
                break;
        }
        Object[] objArr = new Object[i8];
        switch (i7) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "other";
                break;
            case 14:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i7) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i7) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
            case 13:
                objArr[2] = "startsWith";
                break;
            case 14:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static FqName k(Name name) {
        if (name == null) {
            a(14);
        }
        return new FqName(FqNameUnsafe.m(name));
    }

    public String b() {
        String strB = this.f51398a.b();
        if (strB == null) {
            a(4);
        }
        return strB;
    }

    public FqName c(Name name) {
        if (name == null) {
            a(8);
        }
        return new FqName(this.f51398a.c(name), this);
    }

    public boolean d() {
        return this.f51398a.e();
    }

    public FqName e() {
        FqName fqName = this.f51399b;
        if (fqName != null) {
            if (fqName == null) {
                a(6);
            }
            return fqName;
        }
        if (d()) {
            throw new IllegalStateException("root");
        }
        FqName fqName2 = new FqName(this.f51398a.g());
        this.f51399b = fqName2;
        return fqName2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqName) && this.f51398a.equals(((FqName) obj).f51398a);
    }

    public List f() {
        List listH = this.f51398a.h();
        if (listH == null) {
            a(11);
        }
        return listH;
    }

    public Name g() {
        Name nameI = this.f51398a.i();
        if (nameI == null) {
            a(9);
        }
        return nameI;
    }

    public Name h() {
        Name nameJ = this.f51398a.j();
        if (nameJ == null) {
            a(10);
        }
        return nameJ;
    }

    public int hashCode() {
        return this.f51398a.hashCode();
    }

    public boolean i(Name name) {
        if (name == null) {
            a(12);
        }
        return this.f51398a.k(name);
    }

    public FqNameUnsafe j() {
        FqNameUnsafe fqNameUnsafe = this.f51398a;
        if (fqNameUnsafe == null) {
            a(5);
        }
        return fqNameUnsafe;
    }

    public String toString() {
        return this.f51398a.toString();
    }

    public FqName(FqNameUnsafe fqNameUnsafe) {
        if (fqNameUnsafe == null) {
            a(2);
        }
        this.f51398a = fqNameUnsafe;
    }

    private FqName(FqNameUnsafe fqNameUnsafe, FqName fqName) {
        if (fqNameUnsafe == null) {
            a(3);
        }
        this.f51398a = fqNameUnsafe;
        this.f51399b = fqName;
    }
}
