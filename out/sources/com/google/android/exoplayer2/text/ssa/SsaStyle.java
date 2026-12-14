package com.google.android.exoplayer2.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class SsaStyle {
    public static final int SSA_ALIGNMENT_BOTTOM_CENTER = 2;
    public static final int SSA_ALIGNMENT_BOTTOM_LEFT = 1;
    public static final int SSA_ALIGNMENT_BOTTOM_RIGHT = 3;
    public static final int SSA_ALIGNMENT_MIDDLE_CENTER = 5;
    public static final int SSA_ALIGNMENT_MIDDLE_LEFT = 4;
    public static final int SSA_ALIGNMENT_MIDDLE_RIGHT = 6;
    public static final int SSA_ALIGNMENT_TOP_CENTER = 8;
    public static final int SSA_ALIGNMENT_TOP_LEFT = 7;
    public static final int SSA_ALIGNMENT_TOP_RIGHT = 9;
    public static final int SSA_ALIGNMENT_UNKNOWN = -1;
    public static final int SSA_BORDER_STYLE_BOX = 3;
    public static final int SSA_BORDER_STYLE_OUTLINE = 1;
    public static final int SSA_BORDER_STYLE_UNKNOWN = -1;
    private static final String TAG = "SsaStyle";
    public final int alignment;
    public final boolean bold;
    public final int borderStyle;
    public final float fontSize;
    public final boolean italic;
    public final String name;

    @Nullable
    @ColorInt
    public final Integer outlineColor;

    @Nullable
    @ColorInt
    public final Integer primaryColor;
    public final boolean strikeout;
    public final boolean underline;

    static final class Format {
        public final int alignmentIndex;
        public final int boldIndex;
        public final int borderStyleIndex;
        public final int fontSizeIndex;
        public final int italicIndex;
        public final int length;
        public final int nameIndex;
        public final int outlineColorIndex;
        public final int primaryColorIndex;
        public final int strikeoutIndex;
        public final int underlineIndex;

        private Format(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.nameIndex = i7;
            this.alignmentIndex = i8;
            this.primaryColorIndex = i9;
            this.outlineColorIndex = i10;
            this.fontSizeIndex = i11;
            this.boldIndex = i12;
            this.italicIndex = i13;
            this.underlineIndex = i14;
            this.strikeoutIndex = i15;
            this.borderStyleIndex = i16;
            this.length = i17;
        }

        @Nullable
        public static Format fromFormatLine(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                String lowerCase = Ascii.toLowerCase(strArrSplit[i17].trim());
                lowerCase.hashCode();
                switch (lowerCase) {
                    case "italic":
                        i13 = i17;
                        break;
                    case "underline":
                        i14 = i17;
                        break;
                    case "strikeout":
                        i15 = i17;
                        break;
                    case "primarycolour":
                        i9 = i17;
                        break;
                    case "bold":
                        i12 = i17;
                        break;
                    case "name":
                        i7 = i17;
                        break;
                    case "fontsize":
                        i11 = i17;
                        break;
                    case "borderstyle":
                        i16 = i17;
                        break;
                    case "alignment":
                        i8 = i17;
                        break;
                    case "outlinecolour":
                        i10 = i17;
                        break;
                }
            }
            if (i7 != -1) {
                return new Format(i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, strArrSplit.length);
            }
            return null;
        }
    }

    static final class Overrides {
        private static final String TAG = "SsaStyle.Overrides";
        public final int alignment;

        @Nullable
        public final PointF position;
        private static final Pattern BRACES_PATTERN = Pattern.compile("\\{([^}]*)\\}");
        private static final String PADDED_DECIMAL_PATTERN = "\\s*\\d+(?:\\.\\d+)?\\s*";
        private static final Pattern POSITION_PATTERN = Pattern.compile(Util.formatInvariant("\\\\pos\\((%1$s),(%1$s)\\)", PADDED_DECIMAL_PATTERN));
        private static final Pattern MOVE_PATTERN = Pattern.compile(Util.formatInvariant("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", PADDED_DECIMAL_PATTERN));
        private static final Pattern ALIGNMENT_OVERRIDE_PATTERN = Pattern.compile("\\\\an(\\d+)");

        private Overrides(int i7, @Nullable PointF pointF) {
            this.alignment = i7;
            this.position = pointF;
        }

        private static int parseAlignmentOverride(String str) {
            Matcher matcher = ALIGNMENT_OVERRIDE_PATTERN.matcher(str);
            if (matcher.find()) {
                return SsaStyle.parseAlignment((String) Assertions.checkNotNull(matcher.group(1)));
            }
            return -1;
        }

        public static Overrides parseFromDialogue(String str) {
            Matcher matcher = BRACES_PATTERN.matcher(str);
            PointF pointF = null;
            int i7 = -1;
            while (matcher.find()) {
                String str2 = (String) Assertions.checkNotNull(matcher.group(1));
                try {
                    PointF position = parsePosition(str2);
                    if (position != null) {
                        pointF = position;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int alignmentOverride = parseAlignmentOverride(str2);
                    if (alignmentOverride != -1) {
                        i7 = alignmentOverride;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new Overrides(i7, pointF);
        }

        @Nullable
        private static PointF parsePosition(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = POSITION_PATTERN.matcher(str);
            Matcher matcher2 = MOVE_PATTERN.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    Log.i(TAG, "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) Assertions.checkNotNull(strGroup)).trim()), Float.parseFloat(((String) Assertions.checkNotNull(strGroup2)).trim()));
        }

        public static String stripStyleOverrides(String str) {
            return BRACES_PATTERN.matcher(str).replaceAll("");
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaAlignment {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaBorderStyle {
    }

    private SsaStyle(String str, int i7, @Nullable @ColorInt Integer num, @Nullable @ColorInt Integer num2, float f7, boolean z6, boolean z7, boolean z8, boolean z9, int i8) {
        this.name = str;
        this.alignment = i7;
        this.primaryColor = num;
        this.outlineColor = num2;
        this.fontSize = f7;
        this.bold = z6;
        this.italic = z7;
        this.underline = z8;
        this.strikeout = z9;
        this.borderStyle = i8;
    }

    @Nullable
    public static SsaStyle fromStyleLine(String str, Format format) {
        Assertions.checkArgument(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i7 = format.length;
        if (length != i7) {
            Log.w(TAG, Util.formatInvariant("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i7), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[format.nameIndex].trim();
            int i8 = format.alignmentIndex;
            int alignment = i8 != -1 ? parseAlignment(strArrSplit[i8].trim()) : -1;
            int i9 = format.primaryColorIndex;
            Integer color = i9 != -1 ? parseColor(strArrSplit[i9].trim()) : null;
            int i10 = format.outlineColorIndex;
            Integer color2 = i10 != -1 ? parseColor(strArrSplit[i10].trim()) : null;
            int i11 = format.fontSizeIndex;
            float fontSize = i11 != -1 ? parseFontSize(strArrSplit[i11].trim()) : -3.4028235E38f;
            int i12 = format.boldIndex;
            boolean z6 = i12 != -1 && parseBooleanValue(strArrSplit[i12].trim());
            int i13 = format.italicIndex;
            boolean z7 = i13 != -1 && parseBooleanValue(strArrSplit[i13].trim());
            int i14 = format.underlineIndex;
            boolean z8 = i14 != -1 && parseBooleanValue(strArrSplit[i14].trim());
            int i15 = format.strikeoutIndex;
            boolean z9 = i15 != -1 && parseBooleanValue(strArrSplit[i15].trim());
            int i16 = format.borderStyleIndex;
            return new SsaStyle(strTrim, alignment, color, color2, fontSize, z6, z7, z8, z9, i16 != -1 ? parseBorderStyle(strArrSplit[i16].trim()) : -1);
        } catch (RuntimeException e7) {
            Log.w(TAG, "Skipping malformed 'Style:' line: '" + str + "'", e7);
            return null;
        }
    }

    private static boolean isValidAlignment(int i7) {
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean isValidBorderStyle(int i7) {
        return i7 == 1 || i7 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int parseAlignment(String str) {
        try {
            int i7 = Integer.parseInt(str.trim());
            if (isValidAlignment(i7)) {
                return i7;
            }
        } catch (NumberFormatException unused) {
        }
        Log.w(TAG, "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean parseBooleanValue(String str) {
        try {
            int i7 = Integer.parseInt(str);
            return i7 == 1 || i7 == -1;
        } catch (NumberFormatException e7) {
            Log.w(TAG, "Failed to parse boolean value: '" + str + "'", e7);
            return false;
        }
    }

    private static int parseBorderStyle(String str) {
        try {
            int i7 = Integer.parseInt(str.trim());
            if (isValidBorderStyle(i7)) {
                return i7;
            }
        } catch (NumberFormatException unused) {
        }
        Log.w(TAG, "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    @Nullable
    @ColorInt
    public static Integer parseColor(String str) {
        try {
            long j7 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            Assertions.checkArgument(j7 <= 4294967295L);
            return Integer.valueOf(Color.argb(Ints.checkedCast(((j7 >> 24) & 255) ^ 255), Ints.checkedCast(j7 & 255), Ints.checkedCast((j7 >> 8) & 255), Ints.checkedCast((j7 >> 16) & 255)));
        } catch (IllegalArgumentException e7) {
            Log.w(TAG, "Failed to parse color expression: '" + str + "'", e7);
            return null;
        }
    }

    private static float parseFontSize(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e7) {
            Log.w(TAG, "Failed to parse font size: '" + str + "'", e7);
            return -3.4028235E38f;
        }
    }
}
