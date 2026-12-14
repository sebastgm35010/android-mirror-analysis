package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.d;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nJvmNameResolverBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmNameResolverBase.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolverBase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1216#2,2:107\n1246#2,4:109\n*S KotlinDebug\n*F\n+ 1 JvmNameResolverBase.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolverBase\n*L\n101#1:107,2\n101#1:109,4\n*E\n"})
public class JvmNameResolverBase implements NameResolver {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f51375d = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f51376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List f51377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map f51378g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f51379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f51380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f51381c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51382a;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f51382a = iArr;
        }
    }

    static {
        String strP0 = CollectionsKt___CollectionsKt.p0(f.n('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f51376e = strP0;
        List listN = f.n(strP0 + "/Any", strP0 + "/Nothing", strP0 + "/Unit", strP0 + "/Throwable", strP0 + "/Number", strP0 + "/Byte", strP0 + "/Double", strP0 + "/Float", strP0 + "/Int", strP0 + "/Long", strP0 + "/Short", strP0 + "/Boolean", strP0 + "/Char", strP0 + "/CharSequence", strP0 + "/String", strP0 + "/Comparable", strP0 + "/Enum", strP0 + "/Array", strP0 + "/ByteArray", strP0 + "/DoubleArray", strP0 + "/FloatArray", strP0 + "/IntArray", strP0 + "/LongArray", strP0 + "/ShortArray", strP0 + "/BooleanArray", strP0 + "/CharArray", strP0 + "/Cloneable", strP0 + "/Annotation", strP0 + "/collections/Iterable", strP0 + "/collections/MutableIterable", strP0 + "/collections/Collection", strP0 + "/collections/MutableCollection", strP0 + "/collections/List", strP0 + "/collections/MutableList", strP0 + "/collections/Set", strP0 + "/collections/MutableSet", strP0 + "/collections/Map", strP0 + "/collections/MutableMap", strP0 + "/collections/Map.Entry", strP0 + "/collections/MutableMap.MutableEntry", strP0 + "/collections/Iterator", strP0 + "/collections/MutableIterator", strP0 + "/collections/ListIterator", strP0 + "/collections/MutableListIterator");
        f51377f = listN;
        Iterable<IndexedValue> iterableY0 = CollectionsKt___CollectionsKt.Y0(listN);
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.f(s.e(g.v(iterableY0, 10)), 16));
        for (IndexedValue indexedValue : iterableY0) {
            linkedHashMap.put((String) indexedValue.d(), Integer.valueOf(indexedValue.c()));
        }
        f51378g = linkedHashMap;
    }

    public JvmNameResolverBase(String[] strings, Set localNameIndices, List records) {
        Intrinsics.j(strings, "strings");
        Intrinsics.j(localNameIndices, "localNameIndices");
        Intrinsics.j(records, "records");
        this.f51379a = strings;
        this.f51380b = localNameIndices;
        this.f51381c = records;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String a(int i7) {
        return getString(i7);
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public boolean b(int i7) {
        return this.f51380b.contains(Integer.valueOf(i7));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getString(int i7) {
        String strSubstring;
        JvmProtoBuf.StringTableTypes.Record record = (JvmProtoBuf.StringTableTypes.Record) this.f51381c.get(i7);
        if (record.N()) {
            strSubstring = record.G();
        } else if (record.L()) {
            List list = f51377f;
            int size = list.size();
            int iC = record.C();
            if (iC < 0 || iC >= size) {
                strSubstring = this.f51379a[i7];
            } else {
                strSubstring = (String) list.get(record.C());
            }
        } else {
            strSubstring = this.f51379a[i7];
        }
        if (record.I() >= 2) {
            List listJ = record.J();
            Intrinsics.g(listJ);
            Integer num = (Integer) listJ.get(0);
            Integer num2 = (Integer) listJ.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                Intrinsics.g(strSubstring);
                Intrinsics.g(num);
                int iIntValue = num.intValue();
                Intrinsics.g(num2);
                strSubstring = strSubstring.substring(iIntValue, num2.intValue());
                Intrinsics.i(strSubstring, "substring(...)");
            }
        }
        String strD = strSubstring;
        if (record.E() >= 2) {
            List listF = record.F();
            Intrinsics.g(listF);
            Integer num3 = (Integer) listF.get(0);
            Integer num4 = (Integer) listF.get(1);
            Intrinsics.g(strD);
            strD = m.D(strD, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strD2 = strD;
        JvmProtoBuf.StringTableTypes.Record.Operation operationB = record.B();
        if (operationB == null) {
            operationB = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        int i8 = WhenMappings.f51382a[operationB.ordinal()];
        if (i8 != 1) {
            if (i8 == 2) {
                Intrinsics.g(strD2);
                strD2 = m.D(strD2, '$', '.', false, 4, null);
            } else {
                if (i8 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (strD2.length() >= 2) {
                    Intrinsics.g(strD2);
                    strD2 = strD2.substring(1, strD2.length() - 1);
                    Intrinsics.i(strD2, "substring(...)");
                }
                String str = strD2;
                Intrinsics.g(str);
                strD2 = m.D(str, '$', '.', false, 4, null);
            }
        }
        Intrinsics.g(strD2);
        return strD2;
    }
}
