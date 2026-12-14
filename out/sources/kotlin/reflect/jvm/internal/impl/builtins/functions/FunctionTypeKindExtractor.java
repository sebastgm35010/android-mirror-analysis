package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nFunctionTypeKindExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionTypeKindExtractor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionTypeKindExtractor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,70:1\n1485#2:71\n1510#2,3:72\n1513#2,3:82\n1755#2,3:85\n381#3,7:75\n*S KotlinDebug\n*F\n+ 1 FunctionTypeKindExtractor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionTypeKindExtractor\n*L\n32#1:71\n32#1:72,3\n32#1:82,3\n54#1:85,3\n32#1:75,7\n*E\n"})
public final class FunctionTypeKindExtractor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f49633c = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FunctionTypeKindExtractor f49634d = new FunctionTypeKindExtractor(f.n(FunctionTypeKind.Function.f49629e, FunctionTypeKind.SuspendFunction.f49632e, FunctionTypeKind.KFunction.f49630e, FunctionTypeKind.KSuspendFunction.f49631e));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f49635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f49636b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FunctionTypeKindExtractor a() {
            return FunctionTypeKindExtractor.f49634d;
        }

        private Companion() {
        }
    }

    public static final class KindWithArity {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FunctionTypeKind f49637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f49638b;

        public KindWithArity(FunctionTypeKind kind, int i7) {
            Intrinsics.j(kind, "kind");
            this.f49637a = kind;
            this.f49638b = i7;
        }

        public final FunctionTypeKind a() {
            return this.f49637a;
        }

        public final int b() {
            return this.f49638b;
        }

        public final FunctionTypeKind c() {
            return this.f49637a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KindWithArity)) {
                return false;
            }
            KindWithArity kindWithArity = (KindWithArity) obj;
            return Intrinsics.e(this.f49637a, kindWithArity.f49637a) && this.f49638b == kindWithArity.f49638b;
        }

        public int hashCode() {
            return (this.f49637a.hashCode() * 31) + Integer.hashCode(this.f49638b);
        }

        public String toString() {
            return "KindWithArity(kind=" + this.f49637a + ", arity=" + this.f49638b + ')';
        }
    }

    public FunctionTypeKindExtractor(List kinds) {
        Intrinsics.j(kinds, "kinds");
        this.f49635a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            FqName fqNameB = ((FunctionTypeKind) obj).b();
            Object arrayList = linkedHashMap.get(fqNameB);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(fqNameB, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f49636b = linkedHashMap;
    }

    private final Integer d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            int iCharAt = str.charAt(i8) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i7 = (i7 * 10) + iCharAt;
        }
        return Integer.valueOf(i7);
    }

    public final FunctionTypeKind b(FqName packageFqName, String className) {
        Intrinsics.j(packageFqName, "packageFqName");
        Intrinsics.j(className, "className");
        KindWithArity kindWithArityC = c(packageFqName, className);
        if (kindWithArityC != null) {
            return kindWithArityC.c();
        }
        return null;
    }

    public final KindWithArity c(FqName packageFqName, String className) {
        Intrinsics.j(packageFqName, "packageFqName");
        Intrinsics.j(className, "className");
        List<FunctionTypeKind> list = (List) this.f49636b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (FunctionTypeKind functionTypeKind : list) {
            if (m.I(className, functionTypeKind.a(), false, 2, null)) {
                String strSubstring = className.substring(functionTypeKind.a().length());
                Intrinsics.i(strSubstring, "substring(...)");
                Integer numD = d(strSubstring);
                if (numD != null) {
                    return new KindWithArity(functionTypeKind, numD.intValue());
                }
            }
        }
        return null;
    }
}
