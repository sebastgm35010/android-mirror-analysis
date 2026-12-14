package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import androidx.exifinterface.media.ExifInterface;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
public final class ClassMapperLite {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ClassMapperLite f51358a = new ClassMapperLite();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f51359b = CollectionsKt___CollectionsKt.p0(f.n('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f51360c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listN = f.n("Boolean", "Z", "Char", "C", "Byte", "B", "Short", ExifInterface.LATITUDE_SOUTH, "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iC = ProgressionUtilKt.c(0, listN.size() - 1, 2);
        if (iC >= 0) {
            int i7 = 0;
            while (true) {
                StringBuilder sb = new StringBuilder();
                String str = f51359b;
                sb.append(str);
                sb.append('/');
                sb.append((String) listN.get(i7));
                int i8 = i7 + 1;
                linkedHashMap.put(sb.toString(), listN.get(i8));
                linkedHashMap.put(str + '/' + ((String) listN.get(i7)) + "Array", '[' + ((String) listN.get(i8)));
                if (i7 == iC) {
                    break;
                } else {
                    i7 += 2;
                }
            }
        }
        linkedHashMap.put(f51359b + "/Unit", ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : f.n("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : f.n("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i9 = 0; i9 < 23; i9++) {
            StringBuilder sb2 = new StringBuilder();
            String str4 = f51359b;
            sb2.append(str4);
            sb2.append("/jvm/functions/Function");
            sb2.append(i9);
            a(linkedHashMap, "Function" + i9, sb2.toString());
            a(linkedHashMap, "reflect/KFunction" + i9, str4 + "/reflect/KFunction");
        }
        for (String str5 : f.n("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(linkedHashMap, str5 + ".Companion", f51359b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f51360c = linkedHashMap;
    }

    private ClassMapperLite() {
    }

    private static final void a(Map map, String str, String str2) {
        map.put(f51359b + '/' + str, 'L' + str2 + ';');
    }

    public static final String b(String classId) {
        Intrinsics.j(classId, "classId");
        String str = (String) f51360c.get(classId);
        if (str != null) {
            return str;
        }
        return 'L' + m.D(classId, '.', '$', false, 4, null) + ';';
    }
}
