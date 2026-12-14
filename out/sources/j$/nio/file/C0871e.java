package j$.nio.file;

import java.nio.file.FileStore;

/* JADX INFO: renamed from: j$.nio.file.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0871e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileStore f48099a;

    private C0871e(FileStore fileStore) {
        this.f48099a = fileStore;
    }

    public static /* synthetic */ C0871e a(FileStore fileStore) {
        if (fileStore == null) {
            return null;
        }
        return new C0871e(fileStore);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0871e) {
            obj = ((C0871e) obj).f48099a;
        }
        return this.f48099a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48099a.hashCode();
    }
}
