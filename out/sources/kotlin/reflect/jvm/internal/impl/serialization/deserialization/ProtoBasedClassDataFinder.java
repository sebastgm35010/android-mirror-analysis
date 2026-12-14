package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nProtoBasedClassDataFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtoBasedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/ProtoBasedClassDataFinder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1202#2,2:44\n1230#2,4:46\n*S KotlinDebug\n*F\n+ 1 ProtoBasedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/ProtoBasedClassDataFinder\n*L\n32#1:44,2\n32#1:46,4\n*E\n"})
public final class ProtoBasedClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NameResolver f51952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BinaryVersion f51953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f51954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f51955d;

    public ProtoBasedClassDataFinder(ProtoBuf.PackageFragment proto, NameResolver nameResolver, BinaryVersion metadataVersion, Function1 classSource) {
        Intrinsics.j(proto, "proto");
        Intrinsics.j(nameResolver, "nameResolver");
        Intrinsics.j(metadataVersion, "metadataVersion");
        Intrinsics.j(classSource, "classSource");
        this.f51952a = nameResolver;
        this.f51953b = metadataVersion;
        this.f51954c = classSource;
        List listH = proto.H();
        Intrinsics.i(listH, "getClass_List(...)");
        List list = listH;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.d.f(s.e(kotlin.collections.g.v(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(NameResolverUtilKt.a(this.f51952a, ((ProtoBuf.Class) obj).C0()), obj);
        }
        this.f51955d = linkedHashMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder
    public ClassData a(ClassId classId) {
        Intrinsics.j(classId, "classId");
        ProtoBuf.Class r6 = (ProtoBuf.Class) this.f51955d.get(classId);
        if (r6 == null) {
            return null;
        }
        return new ClassData(this.f51952a, r6, this.f51953b, (SourceElement) this.f51954c.invoke(classId));
    }

    public final Collection b() {
        return this.f51955d.keySet();
    }
}
