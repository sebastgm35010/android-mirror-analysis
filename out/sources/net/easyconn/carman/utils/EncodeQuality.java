package net.easyconn.carman.utils;

/* JADX INFO: loaded from: classes8.dex */
public enum EncodeQuality {
    HIGH(1, 60, -1, -1),
    MIDDLE(2, 36, 1920, 1080),
    LOW(3, 36, 1280, 720);

    private final int fps;
    private final int height;
    private final int type;
    private final int width;

    EncodeQuality(int i7, int i8, int i9, int i10) {
        this.type = i7;
        this.fps = i8;
        this.width = i9;
        this.height = i10;
    }

    public static EncodeQuality convert(int i7) {
        EncodeQuality encodeQuality = LOW;
        if (i7 == encodeQuality.type) {
            return encodeQuality;
        }
        EncodeQuality encodeQuality2 = MIDDLE;
        return i7 == encodeQuality2.type ? encodeQuality2 : HIGH;
    }

    public int fps() {
        return this.fps;
    }

    public int height() {
        return this.height;
    }

    public int type() {
        return this.type;
    }

    public int width() {
        return this.width;
    }
}
