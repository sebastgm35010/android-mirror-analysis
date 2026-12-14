package kotlin.jvm.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/jvm/internal/BooleanSpreadBuilder;", "Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", "", "", "g", "([Z)I", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
public final class BooleanSpreadBuilder extends PrimitiveSpreadBuilder<boolean[]> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.PrimitiveSpreadBuilder
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int c(boolean[] zArr) {
        Intrinsics.j(zArr, "<this>");
        return zArr.length;
    }
}
