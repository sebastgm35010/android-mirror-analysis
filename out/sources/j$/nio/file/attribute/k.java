package j$.nio.file.attribute;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements java.nio.file.attribute.FileAttribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileAttribute f48081a;

    private /* synthetic */ k(FileAttribute fileAttribute) {
        this.f48081a = fileAttribute;
    }

    public static /* synthetic */ java.nio.file.attribute.FileAttribute a(FileAttribute fileAttribute) {
        if (fileAttribute == null) {
            return null;
        }
        return fileAttribute instanceof j ? ((j) fileAttribute).f48080a : new k(fileAttribute);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileAttribute fileAttribute = this.f48081a;
        if (obj instanceof k) {
            obj = ((k) obj).f48081a;
        }
        return fileAttribute.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48081a.hashCode();
    }

    @Override // java.nio.file.attribute.FileAttribute
    public final /* synthetic */ String name() {
        return this.f48081a.name();
    }

    @Override // java.nio.file.attribute.FileAttribute
    public final /* synthetic */ Object value() {
        return this.f48081a.value();
    }
}
