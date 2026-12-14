package com.google.android.libraries.navigation.internal.yq;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class f extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f40599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Character f40600c;

    public f(a aVar, Character ch) {
        ar.q(aVar);
        this.f40599b = aVar;
        boolean z6 = true;
        if (ch != null && aVar.f40589f[61] != -1) {
            z6 = false;
        }
        ar.f(z6, "Padding character %s was already in alphabet", ch);
        this.f40600c = ch;
    }

    @Override // com.google.android.libraries.navigation.internal.yq.g
    public int a(byte[] bArr, CharSequence charSequence) throws d {
        a aVar;
        CharSequence charSequenceG = g(charSequence);
        if (!this.f40599b.c(charSequenceG.length())) {
            throw new d("Invalid input length " + charSequenceG.length());
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < charSequenceG.length()) {
            long jB = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                aVar = this.f40599b;
                if (i9 >= aVar.f40587d) {
                    break;
                }
                jB <<= aVar.f40586c;
                if (i7 + i9 < charSequenceG.length()) {
                    jB |= (long) this.f40599b.b(charSequenceG.charAt(i10 + i7));
                    i10++;
                }
                i9++;
            }
            int i11 = aVar.f40588e;
            int i12 = i10 * aVar.f40586c;
            int i13 = (i11 - 1) * 8;
            while (i13 >= (i11 * 8) - i12) {
                bArr[i8] = (byte) ((jB >>> i13) & 255);
                i13 -= 8;
                i8++;
            }
            i7 += this.f40599b.f40587d;
        }
        return i8;
    }

    @Override // com.google.android.libraries.navigation.internal.yq.g
    public void b(Appendable appendable, byte[] bArr, int i7) throws IOException {
        int i8 = 0;
        ar.j(0, i7, bArr.length);
        while (i8 < i7) {
            h(appendable, bArr, i8, Math.min(this.f40599b.f40588e, i7 - i8));
            i8 += this.f40599b.f40588e;
        }
    }

    public g c(a aVar) {
        return new f(aVar, null);
    }

    @Override // com.google.android.libraries.navigation.internal.yq.g
    public final int d(int i7) {
        return (int) (((((long) this.f40599b.f40586c) * ((long) i7)) + 7) / 8);
    }

    @Override // com.google.android.libraries.navigation.internal.yq.g
    public final int e(int i7) {
        a aVar = this.f40599b;
        return aVar.f40587d * com.google.android.libraries.navigation.internal.yy.e.a(i7, aVar.f40588e, RoundingMode.CEILING);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f40599b.equals(fVar.f40599b) && Objects.equals(this.f40600c, fVar.f40600c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yq.g
    public final g f() {
        return this.f40600c == null ? this : c(this.f40599b);
    }

    @Override // com.google.android.libraries.navigation.internal.yq.g
    public final CharSequence g(CharSequence charSequence) {
        ar.q(charSequence);
        if (this.f40600c == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    final void h(Appendable appendable, byte[] bArr, int i7, int i8) throws IOException {
        ar.j(i7, i7 + i8, bArr.length);
        int i9 = 0;
        ar.a(i8 <= this.f40599b.f40588e);
        long j7 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            j7 = (j7 | ((long) (bArr[i7 + i10] & 255))) << 8;
        }
        int i11 = (i8 + 1) * 8;
        a aVar = this.f40599b;
        while (i9 < i8 * 8) {
            long j8 = j7 >>> ((i11 - aVar.f40586c) - i9);
            a aVar2 = this.f40599b;
            appendable.append(aVar2.a(((int) j8) & aVar2.f40585b));
            i9 += this.f40599b.f40586c;
        }
        if (this.f40600c != null) {
            while (i9 < this.f40599b.f40588e * 8) {
                this.f40600c.charValue();
                appendable.append('=');
                i9 += this.f40599b.f40586c;
            }
        }
    }

    public final int hashCode() {
        Character ch = this.f40600c;
        return Objects.hashCode(ch) ^ this.f40599b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.f40599b);
        if (8 % this.f40599b.f40586c != 0) {
            if (this.f40600c == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.f40600c);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public f(String str, String str2, Character ch) {
        this(new a(str, str2.toCharArray()), ch);
    }
}
