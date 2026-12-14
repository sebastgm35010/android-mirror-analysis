package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScopesHolderForClass f49823b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final KotlinTypeRefiner f49824f0;

    public h(ScopesHolderForClass scopesHolderForClass, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f49823b = scopesHolderForClass;
        this.f49824f0 = kotlinTypeRefiner;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ScopesHolderForClass.d(this.f49823b, this.f49824f0);
    }
}
