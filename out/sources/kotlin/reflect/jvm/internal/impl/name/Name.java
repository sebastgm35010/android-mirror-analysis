package kotlin.reflect.jvm.internal.impl.name;

/* JADX INFO: loaded from: classes7.dex */
public final class Name implements Comparable<Name> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f51408b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final boolean f51409f0;

    private Name(String str, boolean z6) {
        if (str == null) {
            a(0);
        }
        this.f51408b = str;
        this.f51409f0 = z6;
    }

    private static /* synthetic */ void a(int i7) {
        String str = (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) ? 2 : 3];
        if (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i7 == 1) {
            objArr[1] = "asString";
        } else if (i7 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i7 == 3 || i7 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 1 && i7 != 2 && i7 != 3 && i7 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static Name l(String str) {
        if (str == null) {
            a(9);
        }
        return str.startsWith("<") ? p(str) : m(str);
    }

    public static Name m(String str) {
        if (str == null) {
            a(5);
        }
        return new Name(str, false);
    }

    public static boolean o(String str) {
        if (str == null) {
            a(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    public static Name p(String str) {
        if (str == null) {
            a(8);
        }
        if (str.startsWith("<")) {
            return new Name(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Name)) {
            return false;
        }
        Name name = (Name) obj;
        return this.f51409f0 == name.f51409f0 && this.f51408b.equals(name.f51408b);
    }

    public String f() {
        String str = this.f51408b;
        if (str == null) {
            a(1);
        }
        return str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(Name name) {
        return this.f51408b.compareTo(name.f51408b);
    }

    public int hashCode() {
        return (this.f51408b.hashCode() * 31) + (this.f51409f0 ? 1 : 0);
    }

    public String k() {
        if (this.f51409f0) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strF = f();
        if (strF == null) {
            a(2);
        }
        return strF;
    }

    public boolean n() {
        return this.f51409f0;
    }

    public String toString() {
        return this.f51408b;
    }
}
