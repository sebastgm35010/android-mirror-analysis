package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLoadingKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nDeclaredMemberIndex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeclaredMemberIndex.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/ClassDeclaredMemberIndex\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n992#2:67\n1021#2,3:68\n1024#2,3:78\n678#2:81\n708#2,4:82\n1159#2,3:95\n1159#2,3:98\n381#3,7:71\n774#4:86\n865#4,2:87\n1202#4,2:89\n1230#4,4:91\n*S KotlinDebug\n*F\n+ 1 DeclaredMemberIndex.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/ClassDeclaredMemberIndex\n*L\n52#1:67\n52#1:68,3\n52#1:78,3\n53#1:81\n53#1:82,4\n57#1:95,3\n60#1:98,3\n52#1:71,7\n54#1:86\n54#1:87,2\n54#1:89,2\n54#1:91,4\n*E\n"})
public class ClassDeclaredMemberIndex implements DeclaredMemberIndex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JavaClass f50372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f50373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f50374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f50375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f50376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f50377f;

    public ClassDeclaredMemberIndex(JavaClass jClass, Function1 memberFilter) {
        Intrinsics.j(jClass, "jClass");
        Intrinsics.j(memberFilter, "memberFilter");
        this.f50372a = jClass;
        this.f50373b = memberFilter;
        a aVar = new a(this);
        this.f50374c = aVar;
        Sequence sequenceO = SequencesKt___SequencesKt.o(CollectionsKt___CollectionsKt.W(jClass.r()), aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceO) {
            Name name = ((JavaMethod) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f50375d = linkedHashMap;
        Sequence sequenceO2 = SequencesKt___SequencesKt.o(CollectionsKt___CollectionsKt.W(this.f50372a.getFields()), this.f50373b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : sequenceO2) {
            linkedHashMap2.put(((JavaField) obj2).getName(), obj2);
        }
        this.f50376e = linkedHashMap2;
        Collection collectionA = this.f50372a.A();
        Function1 function1 = this.f50373b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionA) {
            if (((Boolean) function1.invoke(obj3)).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(kotlin.ranges.d.f(kotlin.collections.s.e(kotlin.collections.g.v(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((JavaRecordComponent) obj4).getName(), obj4);
        }
        this.f50377f = linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(ClassDeclaredMemberIndex this$0, JavaMethod m6) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(m6, "m");
        return ((Boolean) this$0.f50373b.invoke(m6)).booleanValue() && !JavaLoadingKt.c(m6);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public Set a() {
        Sequence sequenceO = SequencesKt___SequencesKt.o(CollectionsKt___CollectionsKt.W(this.f50372a.r()), this.f50374c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator f52632a = sequenceO.getF52632a();
        while (f52632a.hasNext()) {
            linkedHashSet.add(((JavaMethod) f52632a.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public Set b() {
        return this.f50377f.keySet();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public JavaField c(Name name) {
        Intrinsics.j(name, "name");
        return (JavaField) this.f50376e.get(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public Set d() {
        Sequence sequenceO = SequencesKt___SequencesKt.o(CollectionsKt___CollectionsKt.W(this.f50372a.getFields()), this.f50373b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator f52632a = sequenceO.getF52632a();
        while (f52632a.hasNext()) {
            linkedHashSet.add(((JavaField) f52632a.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public Collection e(Name name) {
        Intrinsics.j(name, "name");
        List listK = (List) this.f50375d.get(name);
        if (listK == null) {
            listK = kotlin.collections.f.k();
        }
        return listK;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    public JavaRecordComponent f(Name name) {
        Intrinsics.j(name, "name");
        return (JavaRecordComponent) this.f50377f.get(name);
    }
}
