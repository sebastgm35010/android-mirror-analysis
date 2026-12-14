package androidx.profileinstaller;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class WritableFileSection {
    final byte[] mContents;
    final int mExpectedInflateSize;
    final boolean mNeedsCompression;
    final FileSectionType mType;

    WritableFileSection(@NonNull FileSectionType fileSectionType, int i7, @NonNull byte[] bArr, boolean z6) {
        this.mType = fileSectionType;
        this.mExpectedInflateSize = i7;
        this.mContents = bArr;
        this.mNeedsCompression = z6;
    }
}
