package g0;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f47584a = String.valueOf('.');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f47585b = String.valueOf('$');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f47586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f47587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f47588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f47589f;

    static {
        HashMap map = new HashMap();
        f47586c = map;
        map.put(Boolean.TYPE, Boolean.class);
        map.put(Byte.TYPE, Byte.class);
        map.put(Character.TYPE, Character.class);
        map.put(Short.TYPE, Short.class);
        map.put(Integer.TYPE, Integer.class);
        map.put(Long.TYPE, Long.class);
        map.put(Double.TYPE, Double.class);
        map.put(Float.TYPE, Float.class);
        Class cls = Void.TYPE;
        map.put(cls, cls);
        f47587d = new HashMap();
        for (Class cls2 : map.keySet()) {
            Class cls3 = (Class) f47586c.get(cls2);
            if (!cls2.equals(cls3)) {
                f47587d.put(cls3, cls2);
            }
        }
        f47588e = new HashMap();
        f47589f = new HashMap();
        a("int", "I");
        a(TypedValues.Custom.S_BOOLEAN, "Z");
        a(TypedValues.Custom.S_FLOAT, "F");
        a("long", "J");
        a("short", ExifInterface.LATITUDE_SOUTH);
        a("byte", "B");
        a("double", "D");
        a("char", "C");
    }

    private static void a(String str, String str2) {
        f47588e.put(str, str2);
        f47589f.put(str2, str);
    }

    public static Class b(ClassLoader classLoader, String str, boolean z6) throws ClassNotFoundException {
        try {
            Map map = f47588e;
            if (!map.containsKey(str)) {
                return Class.forName(g(str), z6, classLoader);
            }
            return Class.forName("[" + ((String) map.get(str)), z6, classLoader).getComponentType();
        } catch (ClassNotFoundException e7) {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                try {
                    return b(classLoader, str.substring(0, iLastIndexOf) + '$' + str.substring(iLastIndexOf + 1), z6);
                } catch (ClassNotFoundException unused) {
                    throw e7;
                }
            }
            throw e7;
        }
    }

    public static boolean c(Class cls, Class cls2) {
        return d(cls, cls2, e.e(c.JAVA_1_5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(Class cls, Class cls2, boolean z6) {
        if (cls2 == 0) {
            return false;
        }
        if (cls == null) {
            return !cls2.isPrimitive();
        }
        if (z6) {
            if (cls.isPrimitive() && !cls2.isPrimitive() && (cls = f(cls)) == null) {
                return false;
            }
            if (cls2.isPrimitive() && !cls.isPrimitive() && (cls = h(cls)) == null) {
                return false;
            }
        }
        if (cls.equals(cls2)) {
            return true;
        }
        if (!cls.isPrimitive()) {
            return cls2.isAssignableFrom(cls);
        }
        if (!cls2.isPrimitive()) {
            return false;
        }
        Class cls3 = Integer.TYPE;
        if (cls3.equals(cls)) {
            return Long.TYPE.equals(cls2) || Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        Class cls4 = Long.TYPE;
        if (cls4.equals(cls)) {
            return Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        if (Boolean.TYPE.equals(cls)) {
            return false;
        }
        Class cls5 = Double.TYPE;
        if (cls5.equals(cls)) {
            return false;
        }
        Class cls6 = Float.TYPE;
        if (cls6.equals(cls)) {
            return cls5.equals(cls2);
        }
        if (Character.TYPE.equals(cls)) {
            return cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        Class cls7 = Short.TYPE;
        if (cls7.equals(cls)) {
            return cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        if (Byte.TYPE.equals(cls)) {
            return cls7.equals(cls2) || cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        return false;
    }

    public static boolean e(Class[] clsArr, Class[] clsArr2, boolean z6) {
        if (!a.a(clsArr, clsArr2)) {
            return false;
        }
        if (clsArr == null) {
            clsArr = a.f47566b;
        }
        if (clsArr2 == null) {
            clsArr2 = a.f47566b;
        }
        for (int i7 = 0; i7 < clsArr.length; i7++) {
            if (!d(clsArr[i7], clsArr2[i7], z6)) {
                return false;
            }
        }
        return true;
    }

    public static Class f(Class cls) {
        return (cls == null || !cls.isPrimitive()) ? cls : (Class) f47586c.get(cls);
    }

    private static String g(String str) {
        String strA = d.a(str);
        if (strA == null) {
            throw new NullPointerException("className must not be null.");
        }
        if (!strA.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            return strA;
        }
        StringBuilder sb = new StringBuilder();
        while (strA.endsWith(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
            strA = strA.substring(0, strA.length() - 2);
            sb.append("[");
        }
        String str2 = (String) f47588e.get(strA);
        if (str2 != null) {
            sb.append(str2);
        } else {
            sb.append("L");
            sb.append(strA);
            sb.append(";");
        }
        return sb.toString();
    }

    public static Class h(Class cls) {
        return (Class) f47587d.get(cls);
    }
}
