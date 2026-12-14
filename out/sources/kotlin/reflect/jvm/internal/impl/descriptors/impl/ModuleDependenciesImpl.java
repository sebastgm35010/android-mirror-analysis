package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class ModuleDependenciesImpl implements ModuleDependencies {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f49948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f49949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f49950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f49951d;

    public ModuleDependenciesImpl(List allDependencies, Set modulesWhoseInternalsAreVisible, List directExpectedByDependencies, Set allExpectedByDependencies) {
        Intrinsics.j(allDependencies, "allDependencies");
        Intrinsics.j(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics.j(directExpectedByDependencies, "directExpectedByDependencies");
        Intrinsics.j(allExpectedByDependencies, "allExpectedByDependencies");
        this.f49948a = allDependencies;
        this.f49949b = modulesWhoseInternalsAreVisible;
        this.f49950c = directExpectedByDependencies;
        this.f49951d = allExpectedByDependencies;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    public List a() {
        return this.f49950c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    public Set b() {
        return this.f49949b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    public List c() {
        return this.f49948a;
    }
}
