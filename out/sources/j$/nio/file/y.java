package j$.nio.file;

import java.nio.file.DirectoryStream;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements DirectoryStream.Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DirectoryStream.Filter f48134a;

    public y(DirectoryStream.Filter filter) {
        this.f48134a = filter;
    }

    @Override // java.nio.file.DirectoryStream.Filter
    public final boolean accept(Object obj) {
        return this.f48134a.accept(AbstractC0878l.b(obj));
    }
}
