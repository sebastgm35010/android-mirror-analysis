package j$.nio.file.attribute;

import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.FileTime;

/* JADX INFO: renamed from: j$.nio.file.attribute.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0865d implements BasicFileAttributeView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0866e f48075a;

    private /* synthetic */ C0865d(InterfaceC0866e interfaceC0866e) {
        this.f48075a = interfaceC0866e;
    }

    public static /* synthetic */ BasicFileAttributeView a(InterfaceC0866e interfaceC0866e) {
        if (interfaceC0866e == null) {
            return null;
        }
        if (interfaceC0866e instanceof C0864c) {
            return ((C0864c) interfaceC0866e).f48074a;
        }
        if (interfaceC0866e instanceof h) {
            return ((h) interfaceC0866e).f48078a;
        }
        return interfaceC0866e instanceof x ? ((x) interfaceC0866e).f48094a : new C0865d(interfaceC0866e);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC0866e interfaceC0866e = this.f48075a;
        if (obj instanceof C0865d) {
            obj = ((C0865d) obj).f48075a;
        }
        return interfaceC0866e.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48075a.hashCode();
    }

    @Override // java.nio.file.attribute.BasicFileAttributeView, java.nio.file.attribute.AttributeView
    public final /* synthetic */ String name() {
        return this.f48075a.name();
    }

    @Override // java.nio.file.attribute.BasicFileAttributeView
    public final /* synthetic */ java.nio.file.attribute.BasicFileAttributes readAttributes() {
        return g.a(this.f48075a.readAttributes());
    }

    @Override // java.nio.file.attribute.BasicFileAttributeView
    public final /* synthetic */ void setTimes(FileTime fileTime, FileTime fileTime2, FileTime fileTime3) {
        this.f48075a.b(n.b(fileTime), n.b(fileTime2), n.b(fileTime3));
    }
}
