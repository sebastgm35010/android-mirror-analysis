package net.easyconn.carman.music.modle;

/* JADX INFO: loaded from: classes7.dex */
public enum PlayModel {
    Order(0),
    Single(1),
    Random(2);

    private int value;

    PlayModel(int i7) {
        this.value = i7;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i7) {
        this.value = i7;
    }
}
