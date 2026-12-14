package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\noverridingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 overridingUtils.kt\norg/jetbrains/kotlin/resolve/OverridingUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1628#2,3:85\n855#2,2:88\n*S KotlinDebug\n*F\n+ 1 overridingUtils.kt\norg/jetbrains/kotlin/resolve/OverridingUtilsKt\n*L\n40#1:85,3\n72#1:88,2\n*E\n"})
public final class OverridingUtilsKt {
    public static final Collection b(Collection collection, Function1 descriptorByHandle) {
        Intrinsics.j(collection, "<this>");
        Intrinsics.j(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        SmartSet smartSetA = SmartSet.f52514g0.a();
        while (!linkedList.isEmpty()) {
            Object objG0 = CollectionsKt___CollectionsKt.g0(linkedList);
            SmartSet smartSetA2 = SmartSet.f52514g0.a();
            Collection collectionP = OverridingUtil.p(objG0, linkedList, descriptorByHandle, new f(smartSetA2));
            Intrinsics.i(collectionP, "extractMembersOverridableInBothWays(...)");
            if (collectionP.size() == 1 && smartSetA2.isEmpty()) {
                Object objD0 = CollectionsKt___CollectionsKt.D0(collectionP);
                Intrinsics.i(objD0, "single(...)");
                smartSetA.add(objD0);
            } else {
                Object objL = OverridingUtil.L(collectionP, descriptorByHandle);
                CallableDescriptor callableDescriptor = (CallableDescriptor) descriptorByHandle.invoke(objL);
                for (Object obj : collectionP) {
                    Intrinsics.g(obj);
                    if (!OverridingUtil.B(callableDescriptor, (CallableDescriptor) descriptorByHandle.invoke(obj))) {
                        smartSetA2.add(obj);
                    }
                }
                if (!smartSetA2.isEmpty()) {
                    smartSetA.addAll(smartSetA2);
                }
                smartSetA.add(objL);
            }
        }
        return smartSetA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(SmartSet conflictedHandles, Object obj) {
        Intrinsics.j(conflictedHandles, "$conflictedHandles");
        Intrinsics.g(obj);
        conflictedHandles.add(obj);
        return Unit.f48771a;
    }
}
