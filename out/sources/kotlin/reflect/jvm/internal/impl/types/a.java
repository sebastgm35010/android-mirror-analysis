package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes7.dex */
class a implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f52297b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final TypeCheckerState f52298f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TypeSystemContext f52299g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final SimpleTypeMarker f52300h0;

    public a(Collection collection, TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, SimpleTypeMarker simpleTypeMarker) {
        this.f52297b = collection;
        this.f52298f0 = typeCheckerState;
        this.f52299g0 = typeSystemContext;
        this.f52300h0 = simpleTypeMarker;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeChecker.x(this.f52297b, this.f52298f0, this.f52299g0, this.f52300h0, (TypeCheckerState.ForkPointContext) obj);
    }
}
