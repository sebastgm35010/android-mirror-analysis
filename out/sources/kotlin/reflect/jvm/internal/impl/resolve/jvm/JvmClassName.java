package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public class JvmClassName {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f51774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FqName f51775b;

    private JvmClassName(String str) {
        if (str == null) {
            a(7);
        }
        this.f51774a = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    private static /* synthetic */ void a(int i7) {
        String str;
        int i8;
        if (i7 != 3 && i7 != 5) {
            switch (i7) {
                case 8:
                case 9:
                case 10:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i7 != 3 && i7 != 5) {
            switch (i7) {
                case 8:
                case 9:
                case 10:
                    i8 = 2;
                    break;
                default:
                    i8 = 3;
                    break;
            }
        } else {
            i8 = 2;
        }
        Object[] objArr = new Object[i8];
        switch (i7) {
            case 1:
            case 2:
                objArr[0] = "classId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 4:
            case 6:
                objArr[0] = "fqName";
                break;
            case 7:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i7 == 3) {
            objArr[1] = "internalNameByClassId";
        } else if (i7 != 5) {
            switch (i7) {
                case 8:
                    objArr[1] = "getFqNameForClassNameWithoutDollars";
                    break;
                case 9:
                    objArr[1] = "getPackageFqName";
                    break;
                case 10:
                    objArr[1] = "getInternalName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                    break;
            }
        } else {
            objArr[1] = "byFqNameWithoutInnerClasses";
        }
        switch (i7) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
                objArr[2] = "internalNameByClassId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                break;
            case 4:
            case 6:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 3 && i7 != 5) {
            switch (i7) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static JvmClassName b(ClassId classId) {
        if (classId == null) {
            a(1);
        }
        return new JvmClassName(h(classId));
    }

    public static JvmClassName c(FqName fqName) {
        if (fqName == null) {
            a(4);
        }
        JvmClassName jvmClassName = new JvmClassName(fqName.b().replace('.', '/'));
        jvmClassName.f51775b = fqName;
        return jvmClassName;
    }

    public static JvmClassName d(String str) {
        if (str == null) {
            a(0);
        }
        return new JvmClassName(str);
    }

    public static String h(ClassId classId) {
        if (classId == null) {
            a(2);
        }
        FqName fqNameF = classId.f();
        String strReplace = classId.g().b().replace('.', '$');
        if (!fqNameF.d()) {
            strReplace = fqNameF.b().replace('.', '/') + "/" + strReplace;
        }
        if (strReplace == null) {
            a(3);
        }
        return strReplace;
    }

    public FqName e() {
        return new FqName(this.f51774a.replace('/', '.'));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f51774a.equals(((JvmClassName) obj).f51774a);
    }

    public String f() {
        String str = this.f51774a;
        if (str == null) {
            a(10);
        }
        return str;
    }

    public FqName g() {
        int iLastIndexOf = this.f51774a.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return new FqName(this.f51774a.substring(0, iLastIndexOf).replace('/', '.'));
        }
        FqName fqName = FqName.f51397c;
        if (fqName == null) {
            a(9);
        }
        return fqName;
    }

    public int hashCode() {
        return this.f51774a.hashCode();
    }

    public String toString() {
        return this.f51774a;
    }
}
