package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
class h implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemberDeserializer f52121b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final boolean f52122f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ProtoBuf.Property f52123g0;

    public h(MemberDeserializer memberDeserializer, boolean z6, ProtoBuf.Property property) {
        this.f52121b = memberDeserializer;
        this.f52122f0 = z6;
        this.f52123g0 = property;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.n(this.f52121b, this.f52122f0, this.f52123g0);
    }
}
