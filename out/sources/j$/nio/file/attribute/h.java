package j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.DosFileAttributeView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements InterfaceC0866e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DosFileAttributeView f48078a;

    private /* synthetic */ h(DosFileAttributeView dosFileAttributeView) {
        this.f48078a = dosFileAttributeView;
    }

    public static /* synthetic */ h c(DosFileAttributeView dosFileAttributeView) {
        if (dosFileAttributeView == null) {
            return null;
        }
        return new h(dosFileAttributeView);
    }

    @Override // j$.nio.file.attribute.InterfaceC0866e
    public final /* synthetic */ void b(v vVar, v vVar2, v vVar3) throws IOException {
        this.f48078a.setTimes(n.d(vVar), n.d(vVar2), n.d(vVar3));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof h) {
            obj = ((h) obj).f48078a;
        }
        return this.f48078a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48078a.hashCode();
    }

    @Override // j$.nio.file.attribute.InterfaceC0863b
    public final /* synthetic */ String name() {
        return this.f48078a.name();
    }

    @Override // j$.nio.file.attribute.InterfaceC0866e
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        return C0867f.a(this.f48078a.readAttributes());
    }
}
