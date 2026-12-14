package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzsh extends zzsi {
    final zzsd zzb;

    @CheckForNull
    final Character zzc;

    zzsh(zzsd zzsdVar, @CheckForNull Character ch) {
        this.zzb = zzsdVar;
        boolean z6 = true;
        if (ch != null && zzsdVar.zzd('=')) {
            z6 = false;
        }
        zzmt.zzj(z6, "Padding character %s was already in alphabet", ch);
        this.zzc = ch;
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zzsh) {
            zzsh zzshVar = (zzsh) obj;
            if (this.zzb.equals(zzshVar.zzb) && Objects.equals(this.zzc, zzshVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch = this.zzc;
        return Objects.hashCode(ch) ^ this.zzb.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.zzb);
        if (8 % this.zzb.zzb != 0) {
            if (this.zzc == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.zzc);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzsi
    int zza(byte[] bArr, CharSequence charSequence) throws zzsg {
        zzsd zzsdVar;
        CharSequence charSequenceZzg = zzg(charSequence);
        if (!this.zzb.zzc(charSequenceZzg.length())) {
            throw new zzsg("Invalid input length " + charSequenceZzg.length());
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < charSequenceZzg.length()) {
            long jZzb = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                zzsdVar = this.zzb;
                if (i9 >= zzsdVar.zzc) {
                    break;
                }
                jZzb <<= zzsdVar.zzb;
                if (i7 + i9 < charSequenceZzg.length()) {
                    jZzb |= (long) this.zzb.zzb(charSequenceZzg.charAt(i10 + i7));
                    i10++;
                }
                i9++;
            }
            int i11 = zzsdVar.zzd;
            int i12 = i10 * zzsdVar.zzb;
            int i13 = (i11 - 1) * 8;
            while (i13 >= (i11 * 8) - i12) {
                bArr[i8] = (byte) ((jZzb >>> i13) & 255);
                i13 -= 8;
                i8++;
            }
            i7 += this.zzb.zzc;
        }
        return i8;
    }

    zzsi zzb(zzsd zzsdVar, @CheckForNull Character ch) {
        return new zzsh(zzsdVar, null);
    }

    @Override // com.google.android.libraries.places.internal.zzsi
    void zzc(Appendable appendable, byte[] bArr, int i7, int i8) throws IOException {
        int i9 = 0;
        zzmt.zzn(0, i8, bArr.length);
        while (i9 < i8) {
            zzh(appendable, bArr, i9, Math.min(this.zzb.zzd, i8 - i9));
            i9 += this.zzb.zzd;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzsi
    final int zzd(int i7) {
        return (int) (((((long) this.zzb.zzb) * ((long) i7)) + 7) / 8);
    }

    @Override // com.google.android.libraries.places.internal.zzsi
    final int zze(int i7) {
        zzsd zzsdVar = this.zzb;
        return zzsdVar.zzc * zzajl.zza(i7, zzsdVar.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.libraries.places.internal.zzsi
    public final zzsi zzf() {
        return this.zzc == null ? this : zzb(this.zzb, null);
    }

    @Override // com.google.android.libraries.places.internal.zzsi
    final CharSequence zzg(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzc == null) {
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

    final void zzh(Appendable appendable, byte[] bArr, int i7, int i8) throws IOException {
        zzmt.zzn(i7, i7 + i8, bArr.length);
        int i9 = 0;
        zzmt.zze(i8 <= this.zzb.zzd);
        long j7 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            j7 = (j7 | ((long) (bArr[i7 + i10] & 255))) << 8;
        }
        int i11 = (i8 + 1) * 8;
        zzsd zzsdVar = this.zzb;
        while (i9 < i8 * 8) {
            long j8 = j7 >>> ((i11 - zzsdVar.zzb) - i9);
            zzsd zzsdVar2 = this.zzb;
            appendable.append(zzsdVar2.zza(((int) j8) & zzsdVar2.zza));
            i9 += this.zzb.zzb;
        }
        if (this.zzc != null) {
            while (i9 < this.zzb.zzd * 8) {
                this.zzc.charValue();
                appendable.append('=');
                i9 += this.zzb.zzb;
            }
        }
    }

    zzsh(String str, String str2, @CheckForNull Character ch) {
        this(new zzsd(str, str2.toCharArray()), ch);
    }
}
