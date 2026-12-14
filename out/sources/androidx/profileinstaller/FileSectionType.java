package androidx.profileinstaller;

/* JADX INFO: loaded from: classes.dex */
enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    FileSectionType(long j7) {
        this.mValue = j7;
    }

    static FileSectionType fromValue(long j7) {
        FileSectionType[] fileSectionTypeArrValues = values();
        for (int i7 = 0; i7 < fileSectionTypeArrValues.length; i7++) {
            if (fileSectionTypeArrValues[i7].getValue() == j7) {
                return fileSectionTypeArrValues[i7];
            }
        }
        throw new IllegalArgumentException("Unsupported FileSection Type " + j7);
    }

    public long getValue() {
        return this.mValue;
    }
}
