package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
class g implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScopesHolderForClass f49822b;

    public g(ScopesHolderForClass scopesHolderForClass) {
        this.f49822b = scopesHolderForClass;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ScopesHolderForClass.f(this.f49822b);
    }
}
