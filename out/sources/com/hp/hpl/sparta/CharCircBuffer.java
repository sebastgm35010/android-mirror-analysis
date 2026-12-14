package com.hp.hpl.sparta;

/* JADX INFO: loaded from: classes5.dex */
class CharCircBuffer {
    private final int[] buf_;
    private int next_ = 0;
    private int total_ = 0;
    private boolean enabled_ = true;

    CharCircBuffer(int i7) {
        this.buf_ = new int[i7];
    }

    private void addRaw(int i7) {
        if (this.enabled_) {
            int[] iArr = this.buf_;
            int i8 = this.next_;
            iArr[i8] = i7;
            this.next_ = (i8 + 1) % iArr.length;
            this.total_++;
        }
    }

    void addChar(char c7) {
        addRaw(c7);
    }

    void addInt(int i7) {
        addRaw(i7 + 65536);
    }

    void addString(String str) {
        for (char c7 : str.toCharArray()) {
            addChar(c7);
        }
    }

    void disable() {
        this.enabled_ = false;
    }

    void enable() {
        this.enabled_ = true;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer((this.buf_.length * 11) / 10);
        int i7 = this.total_;
        int[] iArr = this.buf_;
        int length = i7 < iArr.length ? iArr.length - i7 : 0;
        while (true) {
            int[] iArr2 = this.buf_;
            if (length >= iArr2.length) {
                return stringBuffer.toString();
            }
            int i8 = iArr2[(this.next_ + length) % iArr2.length];
            if (i8 < 65536) {
                stringBuffer.append((char) i8);
            } else {
                stringBuffer.append(Integer.toString(i8 - 65536));
            }
            length++;
        }
    }
}
