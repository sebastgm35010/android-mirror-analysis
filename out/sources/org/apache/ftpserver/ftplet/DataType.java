package org.apache.ftpserver.ftplet;

/* JADX INFO: loaded from: classes8.dex */
public enum DataType {
    BINARY,
    ASCII;

    public static DataType parseArgument(char c7) {
        if (c7 != 'A') {
            if (c7 != 'I') {
                if (c7 != 'a') {
                    if (c7 != 'i') {
                        throw new IllegalArgumentException("Unknown data type: " + c7);
                    }
                }
            }
            return BINARY;
        }
        return ASCII;
    }
}
