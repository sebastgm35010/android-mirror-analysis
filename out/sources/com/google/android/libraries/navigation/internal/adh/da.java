package com.google.android.libraries.navigation.internal.adh;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
final class da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f15188a;

    static {
        char[] cArr = new char[80];
        f15188a = cArr;
        Arrays.fill(cArr, ' ');
    }

    static void a(StringBuilder sb, int i7, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i7, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i7, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        c(i7, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i8 = 1; i8 < str.length(); i8++) {
                char cCharAt = str.charAt(i8);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(eb.a(x.v((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof x) {
            sb.append(": \"");
            sb.append(eb.a((x) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof bi) {
            sb.append(" {");
            b((bi) obj, sb, i7 + 2);
            sb.append("\n");
            c(i7, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i9 = i7 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb, i9, "key", entry.getKey());
        a(sb, i9, EasyDriveProp.VALUE, entry.getValue());
        sb.append("\n");
        c(i7, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    public static void b(cy cyVar, StringBuilder sb, int i7) {
        int i8;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = cyVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i9 = 0;
        while (true) {
            i8 = 3;
            if (i9 >= length) {
                break;
            }
            Method method3 = declaredMethods[i9];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i9++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i8);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                a(sb, i7, strSubstring.substring(0, strSubstring.length() - 4), bi.A(method2, cyVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i7, strSubstring.substring(0, strSubstring.length() - 3), bi.A(method, cyVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objA = bi.A(method4, cyVar, new Object[0]);
                    if (method5 == null) {
                        if (objA instanceof Boolean) {
                            if (((Boolean) objA).booleanValue()) {
                                a(sb, i7, strSubstring, objA);
                            }
                        } else if (objA instanceof Integer) {
                            if (((Integer) objA).intValue() != 0) {
                                a(sb, i7, strSubstring, objA);
                            }
                        } else if (objA instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objA).floatValue()) != 0) {
                                a(sb, i7, strSubstring, objA);
                            }
                        } else if (!(objA instanceof Double)) {
                            if (objA instanceof String) {
                                zEquals = objA.equals("");
                            } else if (objA instanceof x) {
                                zEquals = objA.equals(x.f15339b);
                            } else if (objA instanceof cy) {
                                if (objA != ((cy) objA).ah()) {
                                    a(sb, i7, strSubstring, objA);
                                }
                            } else if (!(objA instanceof Enum) || ((Enum) objA).ordinal() != 0) {
                                a(sb, i7, strSubstring, objA);
                            }
                            if (!zEquals) {
                                a(sb, i7, strSubstring, objA);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objA).doubleValue()) != 0) {
                            a(sb, i7, strSubstring, objA);
                        }
                    } else if (((Boolean) bi.A(method5, cyVar, new Object[0])).booleanValue()) {
                        a(sb, i7, strSubstring, objA);
                    }
                }
            }
            i8 = 3;
        }
        if (cyVar instanceof be) {
            Iterator itD = ((be) cyVar).A.d();
            while (itD.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itD.next();
                a(sb, i7, "[" + ((bg) entry2.getKey()).f15120b + "]", entry2.getValue());
            }
        }
        eg egVar = ((bi) cyVar).an;
        if (egVar != null) {
            for (int i10 = 0; i10 < egVar.f15266b; i10++) {
                a(sb, i7, String.valueOf(eu.a(egVar.f15267c[i10])), egVar.f15268d[i10]);
            }
        }
    }

    private static void c(int i7, StringBuilder sb) {
        while (i7 > 0) {
            int i8 = 80;
            if (i7 <= 80) {
                i8 = i7;
            }
            sb.append(f15188a, 0, i8);
            i7 -= i8;
        }
    }
}
