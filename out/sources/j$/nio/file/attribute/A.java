package j$.nio.file.attribute;

import java.nio.file.attribute.UserDefinedFileAttributeView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UserDefinedFileAttributeView f48068a;

    private /* synthetic */ A(UserDefinedFileAttributeView userDefinedFileAttributeView) {
        this.f48068a = userDefinedFileAttributeView;
    }

    public static /* synthetic */ A c(UserDefinedFileAttributeView userDefinedFileAttributeView) {
        if (userDefinedFileAttributeView == null) {
            return null;
        }
        return new A(userDefinedFileAttributeView);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof A) {
            obj = ((A) obj).f48068a;
        }
        return this.f48068a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48068a.hashCode();
    }

    @Override // j$.nio.file.attribute.InterfaceC0863b
    public final /* synthetic */ String name() {
        return this.f48068a.name();
    }
}
