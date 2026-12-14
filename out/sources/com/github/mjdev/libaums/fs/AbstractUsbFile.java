package com.github.mjdev.libaums.fs;

import android.util.Log;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b&\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/github/mjdev/libaums/fs/AbstractUsbFile;", "Lcom/github/mjdev/libaums/fs/UsbFile;", "()V", "absolutePath", "", "getAbsolutePath", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "search", FileDownloadModel.PATH, "searchThis", "name", "toString", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public abstract class AbstractUsbFile implements UsbFile {
    private static final String TAG;

    static {
        String simpleName = AbstractUsbFile.class.getSimpleName();
        Intrinsics.f(simpleName, "AbstractUsbFile::class.java.simpleName");
        TAG = simpleName;
    }

    private final UsbFile searchThis(String name) throws IOException {
        for (UsbFile usbFile : listFiles()) {
            if (Intrinsics.e(usbFile.getName(), name)) {
                return usbFile;
            }
        }
        return null;
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof UsbFile) && Intrinsics.e(getAbsolutePath(), ((UsbFile) other).getAbsolutePath());
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public String getAbsolutePath() {
        String str;
        if (isRoot()) {
            return "/";
        }
        UsbFile parent = getParent();
        if (parent == null) {
            str = null;
        } else if (parent.isRoot()) {
            str = '/' + getName();
        } else {
            str = parent.getAbsolutePath() + "/" + getName();
        }
        return str != null ? str : "";
    }

    public int hashCode() {
        return getAbsolutePath().hashCode();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @Nullable
    public UsbFile search(@NotNull String path) throws IOException {
        Intrinsics.k(path, "path");
        if (!isDirectory()) {
            throw new UnsupportedOperationException("This is a file!");
        }
        String str = TAG;
        Log.d(str, "search file: " + path);
        if (isRoot() && Intrinsics.e(path, "/")) {
            return this;
        }
        if (isRoot() && m.I(path, "/", false, 2, null)) {
            path = path.substring(1);
            Intrinsics.f(path, "(this as java.lang.String).substring(startIndex)");
        }
        if (m.u(path, "/", false, 2, null)) {
            path = path.substring(0, path.length() - 1);
            Intrinsics.f(path, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        int iA0 = StringsKt__StringsKt.a0(path, "/", 0, false, 6, null);
        if (iA0 < 0) {
            Log.d(str, "search entry: " + path);
            return searchThis(path);
        }
        int i7 = iA0 + 1;
        if (path == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = path.substring(i7);
        Intrinsics.f(strSubstring, "(this as java.lang.String).substring(startIndex)");
        String strSubstring2 = path.substring(0, iA0);
        Intrinsics.f(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        Log.d(str, "search recursively " + strSubstring + " in " + strSubstring2);
        UsbFile usbFileSearchThis = searchThis(strSubstring2);
        if (usbFileSearchThis == null || !usbFileSearchThis.isDirectory()) {
            Log.d(str, "not found " + path);
            return null;
        }
        Log.d(str, "found directory " + strSubstring2);
        return usbFileSearchThis.search(strSubstring);
    }

    @NotNull
    public String toString() {
        return getName();
    }
}
