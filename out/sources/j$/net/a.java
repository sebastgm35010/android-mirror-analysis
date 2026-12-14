package j$.net;

import j$.nio.file.attribute.FileAttribute;
import j$.nio.file.attribute.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ FileAttribute[] a(java.nio.file.attribute.FileAttribute[] fileAttributeArr) {
        if (fileAttributeArr == null) {
            return null;
        }
        int length = fileAttributeArr.length;
        FileAttribute[] fileAttributeArr2 = new FileAttribute[length];
        for (int i7 = 0; i7 < length; i7++) {
            fileAttributeArr2[i7] = n.a(fileAttributeArr[i7]);
        }
        return fileAttributeArr2;
    }

    public static /* synthetic */ java.nio.file.attribute.FileAttribute[] b(FileAttribute[] fileAttributeArr) {
        if (fileAttributeArr == null) {
            return null;
        }
        int length = fileAttributeArr.length;
        java.nio.file.attribute.FileAttribute[] fileAttributeArr2 = new java.nio.file.attribute.FileAttribute[length];
        for (int i7 = 0; i7 < length; i7++) {
            fileAttributeArr2[i7] = n.c(fileAttributeArr[i7]);
        }
        return fileAttributeArr2;
    }
}
