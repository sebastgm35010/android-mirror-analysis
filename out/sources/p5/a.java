package p5;

import kotlin.jvm.internal.Intrinsics;
import net.easyconn.custom.home.annotation.HomeContainer;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o5.a f59840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f59841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f59842c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(HomeContainer annotation) {
        this(annotation.sizeType(), annotation.canEdit(), annotation.defaultWidget());
        Intrinsics.j(annotation, "annotation");
    }

    public final o5.a a() {
        return this.f59840a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59840a == aVar.f59840a && this.f59841b == aVar.f59841b && Intrinsics.e(this.f59842c, aVar.f59842c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = this.f59840a.hashCode() * 31;
        boolean z6 = this.f59841b;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return ((iHashCode + r6) * 31) + this.f59842c.hashCode();
    }

    public String toString() {
        return "ContainerProp(sizeType=" + this.f59840a + ", canEdit=" + this.f59841b + ", defaultWidgetKey=" + this.f59842c + ')';
    }

    public a(o5.a sizeType, boolean z6, String defaultWidgetKey) {
        Intrinsics.j(sizeType, "sizeType");
        Intrinsics.j(defaultWidgetKey, "defaultWidgetKey");
        this.f59840a = sizeType;
        this.f59841b = z6;
        this.f59842c = defaultWidgetKey;
    }
}
