package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes3.dex */
public final class Name2 extends Name {
    final int mQuad1;
    final int mQuad2;

    Name2(String str, int i7, int i8, int i9) {
        super(str, i7);
        this.mQuad1 = i8;
        this.mQuad2 = i9;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i7) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int i7, int i8) {
        return i7 == this.mQuad1 && i8 == this.mQuad2;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i7) {
        return i7 == 2 && iArr[0] == this.mQuad1 && iArr[1] == this.mQuad2;
    }
}
