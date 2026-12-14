package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class PredefinedFunctionEnhancementInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TypeEnhancementInfo f50564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f50565b;

    /* JADX WARN: Multi-variable type inference failed */
    public PredefinedFunctionEnhancementInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final List a() {
        return this.f50565b;
    }

    public final TypeEnhancementInfo b() {
        return this.f50564a;
    }

    public PredefinedFunctionEnhancementInfo(TypeEnhancementInfo typeEnhancementInfo, List parametersInfo) {
        Intrinsics.j(parametersInfo, "parametersInfo");
        this.f50564a = typeEnhancementInfo;
        this.f50565b = parametersInfo;
    }

    public /* synthetic */ PredefinedFunctionEnhancementInfo(TypeEnhancementInfo typeEnhancementInfo, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : typeEnhancementInfo, (i7 & 2) != 0 ? kotlin.collections.f.k() : list);
    }
}
