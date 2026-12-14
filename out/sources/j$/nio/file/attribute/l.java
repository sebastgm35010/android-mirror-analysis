package j$.nio.file.attribute;

import j$.nio.file.AbstractC0878l;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class l implements FileAttribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.nio.file.attribute.FileAttribute f48082a;

    l(java.nio.file.attribute.FileAttribute fileAttribute) {
        this.f48082a = fileAttribute;
    }

    @Override // j$.nio.file.attribute.FileAttribute
    public final String name() {
        return "posix:permissions";
    }

    @Override // j$.nio.file.attribute.FileAttribute
    public final Object value() {
        return Collections.unmodifiableSet(AbstractC0878l.h((Set) this.f48082a.value()));
    }
}
