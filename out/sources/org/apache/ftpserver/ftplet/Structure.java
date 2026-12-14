package org.apache.ftpserver.ftplet;

/* JADX INFO: loaded from: classes8.dex */
public enum Structure {
    FILE;

    public static Structure parseArgument(char c7) {
        if (c7 == 'F' || c7 == 'f') {
            return FILE;
        }
        throw new IllegalArgumentException("Unknown structure: " + c7);
    }
}
