package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.collections.x;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public final class ExcludedTypeAnnotations {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExcludedTypeAnnotations f51663a = new ExcludedTypeAnnotations();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f51664b = x.h(new FqName("kotlin.internal.NoInfer"), new FqName("kotlin.internal.Exact"));

    private ExcludedTypeAnnotations() {
    }

    public final Set a() {
        return f51664b;
    }
}
