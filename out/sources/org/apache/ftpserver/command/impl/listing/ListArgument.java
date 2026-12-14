package org.apache.ftpserver.command.impl.listing;

/* JADX INFO: loaded from: classes8.dex */
public class ListArgument {
    private final String file;
    private final char[] options;
    private final String pattern;

    public ListArgument(String str, String str2, char[] cArr) {
        this.file = str;
        this.pattern = str2;
        if (cArr == null) {
            this.options = new char[0];
        } else {
            this.options = (char[]) cArr.clone();
        }
    }

    public String getFile() {
        return this.file;
    }

    public char[] getOptions() {
        return (char[]) this.options.clone();
    }

    public String getPattern() {
        return this.pattern;
    }

    public boolean hasOption(char c7) {
        int i7 = 0;
        while (true) {
            char[] cArr = this.options;
            if (i7 >= cArr.length) {
                return false;
            }
            if (c7 == cArr[i7]) {
                return true;
            }
            i7++;
        }
    }
}
