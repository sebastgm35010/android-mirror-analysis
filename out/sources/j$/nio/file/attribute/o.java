package j$.nio.file.attribute;

import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.UserDefinedFileAttributeView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileAttributeView f48084a;

    private /* synthetic */ o(FileAttributeView fileAttributeView) {
        this.f48084a = fileAttributeView;
    }

    public static /* synthetic */ q c(FileAttributeView fileAttributeView) {
        if (fileAttributeView == null) {
            return null;
        }
        if (fileAttributeView instanceof p) {
            return ((p) fileAttributeView).f48085a;
        }
        if (fileAttributeView instanceof BasicFileAttributeView) {
            return C0864c.c((BasicFileAttributeView) fileAttributeView);
        }
        if (fileAttributeView instanceof FileOwnerAttributeView) {
            return r.c((FileOwnerAttributeView) fileAttributeView);
        }
        return fileAttributeView instanceof UserDefinedFileAttributeView ? A.c((UserDefinedFileAttributeView) fileAttributeView) : new o(fileAttributeView);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof o) {
            obj = ((o) obj).f48084a;
        }
        return this.f48084a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48084a.hashCode();
    }

    @Override // j$.nio.file.attribute.InterfaceC0863b
    public final /* synthetic */ String name() {
        return this.f48084a.name();
    }
}
