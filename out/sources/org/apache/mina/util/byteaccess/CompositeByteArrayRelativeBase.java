package org.apache.mina.util.byteaccess;

import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes8.dex */
abstract class CompositeByteArrayRelativeBase {
    protected final CompositeByteArray cba;
    protected final ByteArray.Cursor cursor;

    public CompositeByteArrayRelativeBase(CompositeByteArray compositeByteArray) {
        this.cba = compositeByteArray;
        this.cursor = compositeByteArray.cursor(compositeByteArray.first(), new CompositeByteArray.CursorListener() { // from class: org.apache.mina.util.byteaccess.CompositeByteArrayRelativeBase.1
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // org.apache.mina.util.byteaccess.CompositeByteArray.CursorListener
            public void enteredFirstComponent(int i7, ByteArray byteArray) {
            }

            @Override // org.apache.mina.util.byteaccess.CompositeByteArray.CursorListener
            public void enteredLastComponent(int i7, ByteArray byteArray) {
            }

            @Override // org.apache.mina.util.byteaccess.CompositeByteArray.CursorListener
            public void enteredNextComponent(int i7, ByteArray byteArray) {
                CompositeByteArrayRelativeBase.this.cursorPassedFirstComponent();
            }

            @Override // org.apache.mina.util.byteaccess.CompositeByteArray.CursorListener
            public void enteredPreviousComponent(int i7, ByteArray byteArray) {
            }
        });
    }

    public final void append(ByteArray byteArray) {
        this.cba.addLast(byteArray);
    }

    protected abstract void cursorPassedFirstComponent();

    public final void free() {
        this.cba.free();
    }

    public final int getIndex() {
        return this.cursor.getIndex();
    }

    public final int getRemaining() {
        return this.cursor.getRemaining();
    }

    public final boolean hasRemaining() {
        return this.cursor.hasRemaining();
    }

    public final int last() {
        return this.cba.last();
    }

    public ByteOrder order() {
        return this.cba.order();
    }
}
