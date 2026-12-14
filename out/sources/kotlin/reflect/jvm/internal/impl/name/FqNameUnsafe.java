package kotlin.reflect.jvm.internal.impl.name;

import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class FqNameUnsafe {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Name f51400e = Name.p("<root>");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f51401f = Pattern.compile("\\.");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Function1 f51402g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f51403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient FqName f51404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient FqNameUnsafe f51405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Name f51406d;

    static class a implements Function1 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Name invoke(String str) {
            return Name.l(str);
        }
    }

    FqNameUnsafe(String str, FqName fqName) {
        if (str == null) {
            a(0);
        }
        if (fqName == null) {
            a(1);
        }
        this.f51403a = str;
        this.f51404b = fqName;
    }

    private static /* synthetic */ void a(int i7) {
        String str;
        int i8;
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                i8 = 2;
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                i8 = 3;
                break;
        }
        Object[] objArr = new Object[i8];
        if (i7 != 1) {
            switch (i7) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 18:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "other";
                    break;
                case 17:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i7) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 18:
                objArr[1] = "toString";
                break;
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
            case 16:
                objArr[2] = "startsWith";
                break;
            case 17:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    private void d() {
        int iLastIndexOf = this.f51403a.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f51406d = Name.l(this.f51403a.substring(iLastIndexOf + 1));
            this.f51405c = new FqNameUnsafe(this.f51403a.substring(0, iLastIndexOf));
        } else {
            this.f51406d = Name.l(this.f51403a);
            this.f51405c = FqName.f51397c.j();
        }
    }

    public static FqNameUnsafe m(Name name) {
        if (name == null) {
            a(17);
        }
        return new FqNameUnsafe(name.f(), FqName.f51397c.j(), name);
    }

    public String b() {
        String str = this.f51403a;
        if (str == null) {
            a(4);
        }
        return str;
    }

    public FqNameUnsafe c(Name name) {
        String strF;
        if (name == null) {
            a(9);
        }
        if (e()) {
            strF = name.f();
        } else {
            strF = this.f51403a + FileUtils.FILE_EXTENSION_SEPARATOR + name.f();
        }
        return new FqNameUnsafe(strF, this, name);
    }

    public boolean e() {
        return this.f51403a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqNameUnsafe) && this.f51403a.equals(((FqNameUnsafe) obj).f51403a);
    }

    public boolean f() {
        return this.f51404b != null || b().indexOf(60) < 0;
    }

    public FqNameUnsafe g() {
        FqNameUnsafe fqNameUnsafe = this.f51405c;
        if (fqNameUnsafe != null) {
            if (fqNameUnsafe == null) {
                a(7);
            }
            return fqNameUnsafe;
        }
        if (e()) {
            throw new IllegalStateException("root");
        }
        d();
        FqNameUnsafe fqNameUnsafe2 = this.f51405c;
        if (fqNameUnsafe2 == null) {
            a(8);
        }
        return fqNameUnsafe2;
    }

    public List h() {
        List listEmptyList = e() ? Collections.emptyList() : ArraysKt___ArraysKt.j0(f51401f.split(this.f51403a), f51402g);
        if (listEmptyList == null) {
            a(14);
        }
        return listEmptyList;
    }

    public int hashCode() {
        return this.f51403a.hashCode();
    }

    public Name i() {
        Name name = this.f51406d;
        if (name != null) {
            if (name == null) {
                a(10);
            }
            return name;
        }
        if (e()) {
            throw new IllegalStateException("root");
        }
        d();
        Name name2 = this.f51406d;
        if (name2 == null) {
            a(11);
        }
        return name2;
    }

    public Name j() {
        if (e()) {
            Name name = f51400e;
            if (name == null) {
                a(12);
            }
            return name;
        }
        Name nameI = i();
        if (nameI == null) {
            a(13);
        }
        return nameI;
    }

    public boolean k(Name name) {
        if (name == null) {
            a(15);
        }
        if (e()) {
            return false;
        }
        int iIndexOf = this.f51403a.indexOf(46);
        if (iIndexOf == -1) {
            iIndexOf = this.f51403a.length();
        }
        String strF = name.f();
        return iIndexOf == strF.length() && this.f51403a.regionMatches(0, strF, 0, iIndexOf);
    }

    public FqName l() {
        FqName fqName = this.f51404b;
        if (fqName != null) {
            if (fqName == null) {
                a(5);
            }
            return fqName;
        }
        FqName fqName2 = new FqName(this);
        this.f51404b = fqName2;
        return fqName2;
    }

    public String toString() {
        String strF = e() ? f51400e.f() : this.f51403a;
        if (strF == null) {
            a(18);
        }
        return strF;
    }

    public FqNameUnsafe(String str) {
        if (str == null) {
            a(2);
        }
        this.f51403a = str;
    }

    private FqNameUnsafe(String str, FqNameUnsafe fqNameUnsafe, Name name) {
        if (str == null) {
            a(3);
        }
        this.f51403a = str;
        this.f51405c = fqNameUnsafe;
        this.f51406d = name;
    }
}
