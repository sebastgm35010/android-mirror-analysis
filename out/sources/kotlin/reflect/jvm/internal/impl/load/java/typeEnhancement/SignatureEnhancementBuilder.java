package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes7.dex */
final class SignatureEnhancementBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f50567a = new LinkedHashMap();

    public final class ClassEnhancementBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f50568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SignatureEnhancementBuilder f50569b;

        @SourceDebugExtension({"SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n1216#2,2:255\n1246#2,4:257\n1216#2,2:261\n1246#2,4:263\n1557#2:267\n1628#2,3:268\n1557#2:271\n1628#2,3:272\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder\n*L\n226#1:255,2\n226#1:257,4\n237#1:261,2\n237#1:263,4\n245#1:267\n245#1:268,3\n246#1:271\n246#1:272,3\n*E\n"})
        public final class FunctionEnhancementBuilder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f50570a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final List f50571b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Pair f50572c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ClassEnhancementBuilder f50573d;

            public FunctionEnhancementBuilder(ClassEnhancementBuilder classEnhancementBuilder, String functionName) {
                Intrinsics.j(functionName, "functionName");
                this.f50573d = classEnhancementBuilder;
                this.f50570a = functionName;
                this.f50571b = new ArrayList();
                this.f50572c = TuplesKt.a(ExifInterface.GPS_MEASUREMENT_INTERRUPTED, null);
            }

            public final Pair a() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f50721a;
                String strB = this.f50573d.b();
                String str = this.f50570a;
                List list = this.f50571b;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).h());
                }
                String strL = signatureBuildingComponents.l(strB, signatureBuildingComponents.j(str, arrayList, (String) this.f50572c.h()));
                TypeEnhancementInfo typeEnhancementInfo = (TypeEnhancementInfo) this.f50572c.i();
                List list2 = this.f50571b;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((TypeEnhancementInfo) ((Pair) it2.next()).i());
                }
                return TuplesKt.a(strL, new PredefinedFunctionEnhancementInfo(typeEnhancementInfo, arrayList2));
            }

            public final void b(String type, JavaTypeQualifiers... qualifiers) {
                TypeEnhancementInfo typeEnhancementInfo;
                Intrinsics.j(type, "type");
                Intrinsics.j(qualifiers, "qualifiers");
                List list = this.f50571b;
                if (qualifiers.length == 0) {
                    typeEnhancementInfo = null;
                } else {
                    Iterable<IndexedValue> iterableM0 = ArraysKt___ArraysKt.M0(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(kotlin.collections.s.e(kotlin.collections.g.v(iterableM0, 10)), 16));
                    for (IndexedValue indexedValue : iterableM0) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.c()), (JavaTypeQualifiers) indexedValue.d());
                    }
                    typeEnhancementInfo = new TypeEnhancementInfo(linkedHashMap);
                }
                list.add(TuplesKt.a(type, typeEnhancementInfo));
            }

            public final void c(String type, JavaTypeQualifiers... qualifiers) {
                Intrinsics.j(type, "type");
                Intrinsics.j(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableM0 = ArraysKt___ArraysKt.M0(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(kotlin.collections.s.e(kotlin.collections.g.v(iterableM0, 10)), 16));
                for (IndexedValue indexedValue : iterableM0) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.c()), (JavaTypeQualifiers) indexedValue.d());
                }
                this.f50572c = TuplesKt.a(type, new TypeEnhancementInfo(linkedHashMap));
            }

            public final void d(JvmPrimitiveType type) {
                Intrinsics.j(type, "type");
                this.f50572c = TuplesKt.a(type.f(), null);
            }
        }

        public ClassEnhancementBuilder(SignatureEnhancementBuilder signatureEnhancementBuilder, String className) {
            Intrinsics.j(className, "className");
            this.f50569b = signatureEnhancementBuilder;
            this.f50568a = className;
        }

        public final void a(String name, Function1 block) {
            Intrinsics.j(name, "name");
            Intrinsics.j(block, "block");
            Map map = this.f50569b.f50567a;
            FunctionEnhancementBuilder functionEnhancementBuilder = new FunctionEnhancementBuilder(this, name);
            block.invoke(functionEnhancementBuilder);
            Pair pairA = functionEnhancementBuilder.a();
            map.put(pairA.h(), pairA.i());
        }

        public final String b() {
            return this.f50568a;
        }
    }

    public final Map b() {
        return this.f50567a;
    }
}
