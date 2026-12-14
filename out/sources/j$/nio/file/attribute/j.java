package j$.nio.file.attribute;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements FileAttribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.nio.file.attribute.FileAttribute f48080a;

    private /* synthetic */ j(java.nio.file.attribute.FileAttribute fileAttribute) {
        this.f48080a = fileAttribute;
    }

    public static /* synthetic */ FileAttribute a(java.nio.file.attribute.FileAttribute fileAttribute) {
        if (fileAttribute == null) {
            return null;
        }
        return fileAttribute instanceof k ? ((k) fileAttribute).f48081a : new j(fileAttribute);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof j) {
            obj = ((j) obj).f48080a;
        }
        return this.f48080a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48080a.hashCode();
    }

    @Override // j$.nio.file.attribute.FileAttribute
    public final /* synthetic */ String name() {
        return this.f48080a.name();
    }

    @Override // j$.nio.file.attribute.FileAttribute
    public final /* synthetic */ Object value() {
        return this.f48080a.value();
    }
}
