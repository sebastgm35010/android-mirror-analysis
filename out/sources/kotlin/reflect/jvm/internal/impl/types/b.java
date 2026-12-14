package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes7.dex */
class b implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeCheckerState f52301b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TypeSystemContext f52302f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final SimpleTypeMarker f52303g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final SimpleTypeMarker f52304h0;

    public b(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker, SimpleTypeMarker simpleTypeMarker2) {
        this.f52301b = typeCheckerState;
        this.f52302f0 = typeSystemContext;
        this.f52303g0 = simpleTypeMarker;
        this.f52304h0 = simpleTypeMarker2;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return Boolean.valueOf(AbstractTypeChecker.y(this.f52301b, this.f52302f0, this.f52303g0, this.f52304h0));
    }
}
