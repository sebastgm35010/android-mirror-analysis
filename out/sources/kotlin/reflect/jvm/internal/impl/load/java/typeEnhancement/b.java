package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeEnhancementInfo f50581b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final JavaTypeQualifiers[] f50582f0;

    public b(TypeEnhancementInfo typeEnhancementInfo, JavaTypeQualifiers[] javaTypeQualifiersArr) {
        this.f50581b = typeEnhancementInfo;
        this.f50582f0 = javaTypeQualifiersArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractSignatureParts.e(this.f50581b, this.f50582f0, ((Number) obj).intValue());
    }
}
