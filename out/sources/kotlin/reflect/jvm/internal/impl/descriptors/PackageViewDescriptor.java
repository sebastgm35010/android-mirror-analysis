package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes7.dex */
public interface PackageViewDescriptor extends DeclarationDescriptor {
    ModuleDescriptor A0();

    List I();

    FqName d();

    boolean isEmpty();

    MemberScope o();
}
