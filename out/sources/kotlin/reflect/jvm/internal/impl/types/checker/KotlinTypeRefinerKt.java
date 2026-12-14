package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nKotlinTypeRefiner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypeRefiner.kt\norg/jetbrains/kotlin/types/checker/KotlinTypeRefinerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1557#2:91\n1628#2,3:92\n*S KotlinDebug\n*F\n+ 1 KotlinTypeRefiner.kt\norg/jetbrains/kotlin/types/checker/KotlinTypeRefinerKt\n*L\n78#1:91\n78#1:92,3\n*E\n"})
public final class KotlinTypeRefinerKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ModuleCapability f52311a = new ModuleCapability("KotlinTypeRefiner");

    public static final ModuleCapability a() {
        return f52311a;
    }

    public static final List b(KotlinTypeRefiner kotlinTypeRefiner, Iterable types) {
        Intrinsics.j(kotlinTypeRefiner, "<this>");
        Intrinsics.j(types, "types");
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(types, 10));
        Iterator it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlinTypeRefiner.a((KotlinType) it.next()));
        }
        return arrayList;
    }
}
