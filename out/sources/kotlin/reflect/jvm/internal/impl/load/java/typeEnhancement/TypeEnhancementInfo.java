package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class TypeEnhancementInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f50574a;

    public TypeEnhancementInfo(Map map) {
        Intrinsics.j(map, "map");
        this.f50574a = map;
    }

    public final Map a() {
        return this.f50574a;
    }
}
