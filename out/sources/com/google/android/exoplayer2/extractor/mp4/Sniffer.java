package com.google.android.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class Sniffer {
    public static final int BRAND_HEIC = 1751476579;
    public static final int BRAND_QUICKTIME = 1903435808;
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i7, boolean z6) {
        if ((i7 >>> 8) == 3368816) {
            return true;
        }
        if (i7 == 1751476579 && z6) {
            return true;
        }
        for (int i8 : COMPATIBLE_BRANDS) {
            if (i8 == i7) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, true, false);
    }

    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z6, boolean z7) throws IOException {
        boolean z8;
        boolean z9;
        boolean z10;
        int i7;
        boolean z11;
        boolean z12;
        long length = extractorInput.getLength();
        long j7 = -1;
        int i8 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j8 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i8 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j8 = length;
        }
        int i9 = (int) j8;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        boolean z13 = false;
        int i10 = 0;
        boolean z14 = false;
        while (true) {
            if (i10 < i9) {
                parsableByteArray.reset(8);
                if (extractorInput.peekFully(parsableByteArray.getData(), z13 ? 1 : 0, 8, true)) {
                    long unsignedInt = parsableByteArray.readUnsignedInt();
                    int i11 = parsableByteArray.readInt();
                    if (unsignedInt == 1) {
                        extractorInput.peekFully(parsableByteArray.getData(), 8, 8);
                        parsableByteArray.setLimit(16);
                        i7 = 16;
                        unsignedInt = parsableByteArray.readLong();
                    } else {
                        if (unsignedInt == 0) {
                            long length2 = extractorInput.getLength();
                            if (length2 != j7) {
                                unsignedInt = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i7 = 8;
                    }
                    long j9 = i7;
                    if (unsignedInt < j9) {
                        return z13;
                    }
                    i10 += i7;
                    if (i11 == 1836019574) {
                        i9 += (int) unsignedInt;
                        if (i8 != 0 && i9 > length) {
                            i9 = (int) length;
                        }
                    } else if (i11 == 1836019558 || i11 == 1836475768) {
                        z8 = z13 ? 1 : 0;
                        z9 = true;
                        z10 = true;
                    } else {
                        int i12 = i8;
                        if ((((long) i10) + unsignedInt) - j9 >= i9) {
                            z8 = false;
                            z9 = true;
                            z10 = z8 ? 1 : 0;
                        } else {
                            int i13 = (int) (unsignedInt - j9);
                            i10 += i13;
                            if (i11 != 1718909296) {
                                z11 = false;
                                z14 = z14;
                                if (i13 != 0) {
                                    extractorInput.advancePeekPosition(i13);
                                    z14 = z14;
                                }
                            } else {
                                if (i13 < 8) {
                                    return false;
                                }
                                parsableByteArray.reset(i13);
                                extractorInput.peekFully(parsableByteArray.getData(), 0, i13);
                                int i14 = i13 / 4;
                                int i15 = 0;
                                while (true) {
                                    if (i15 >= i14) {
                                        z12 = z14;
                                        break;
                                    }
                                    if (i15 == 1) {
                                        parsableByteArray.skipBytes(4);
                                    } else if (isCompatibleBrand(parsableByteArray.readInt(), z7)) {
                                        z12 = true;
                                        break;
                                    }
                                    i15++;
                                }
                                if (!z12) {
                                    return false;
                                }
                                z11 = false;
                                z14 = z12;
                            }
                            z13 = z11;
                            i8 = i12;
                        }
                    }
                    j7 = -1;
                    z14 = z14;
                }
                return (z14 || z6 != z10) ? z8 : z9;
            }
            z8 = z13 ? 1 : 0;
            z9 = true;
            z10 = z8 ? 1 : 0;
            if (z14) {
            }
        }
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws IOException {
        return sniffInternal(extractorInput, false, false);
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput, boolean z6) throws IOException {
        return sniffInternal(extractorInput, false, z6);
    }
}
