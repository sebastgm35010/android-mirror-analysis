package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1439x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1440y;

    public boolean contains(int i7, int i8) {
        int i9;
        int i10 = this.f1439x;
        return i7 >= i10 && i7 < i10 + this.width && i8 >= (i9 = this.f1440y) && i8 < i9 + this.height;
    }

    public int getCenterX() {
        return (this.f1439x + this.width) / 2;
    }

    public int getCenterY() {
        return (this.f1440y + this.height) / 2;
    }

    void grow(int i7, int i8) {
        this.f1439x -= i7;
        this.f1440y -= i8;
        this.width += i7 * 2;
        this.height += i8 * 2;
    }

    boolean intersects(Rectangle rectangle) {
        int i7;
        int i8;
        int i9 = this.f1439x;
        int i10 = rectangle.f1439x;
        return i9 >= i10 && i9 < i10 + rectangle.width && (i7 = this.f1440y) >= (i8 = rectangle.f1440y) && i7 < i8 + rectangle.height;
    }

    public void setBounds(int i7, int i8, int i9, int i10) {
        this.f1439x = i7;
        this.f1440y = i8;
        this.width = i9;
        this.height = i10;
    }
}
