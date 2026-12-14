package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.github.mjdev.libaums.fs.fat32.FatDirectoryEntry;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.base.Ascii;
import com.umeng.analytics.pro.q;
import com.umeng.ccg.c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes3.dex */
public final class Cea608Decoder extends CeaDecoder {
    private static final int CC_FIELD_FLAG = 1;
    private static final byte CC_IMPLICIT_DATA_HEADER = -4;
    private static final int CC_MODE_PAINT_ON = 3;
    private static final int CC_MODE_POP_ON = 2;
    private static final int CC_MODE_ROLL_UP = 1;
    private static final int CC_MODE_UNKNOWN = 0;
    private static final int CC_TYPE_FLAG = 2;
    private static final int CC_VALID_FLAG = 4;
    private static final byte CTRL_BACKSPACE = 33;
    private static final byte CTRL_CARRIAGE_RETURN = 45;
    private static final byte CTRL_DELETE_TO_END_OF_ROW = 36;
    private static final byte CTRL_END_OF_CAPTION = 47;
    private static final byte CTRL_ERASE_DISPLAYED_MEMORY = 44;
    private static final byte CTRL_ERASE_NON_DISPLAYED_MEMORY = 46;
    private static final byte CTRL_RESUME_CAPTION_LOADING = 32;
    private static final byte CTRL_RESUME_DIRECT_CAPTIONING = 41;
    private static final byte CTRL_RESUME_TEXT_DISPLAY = 43;
    private static final byte CTRL_ROLL_UP_CAPTIONS_2_ROWS = 37;
    private static final byte CTRL_ROLL_UP_CAPTIONS_3_ROWS = 38;
    private static final byte CTRL_ROLL_UP_CAPTIONS_4_ROWS = 39;
    private static final byte CTRL_TEXT_RESTART = 42;
    private static final int DEFAULT_CAPTIONS_ROW_COUNT = 4;
    public static final long MIN_DATA_CHANNEL_TIMEOUT_MS = 16000;
    private static final int NTSC_CC_CHANNEL_1 = 0;
    private static final int NTSC_CC_CHANNEL_2 = 1;
    private static final int NTSC_CC_FIELD_1 = 0;
    private static final int NTSC_CC_FIELD_2 = 1;
    private static final int STYLE_ITALICS = 7;
    private static final int STYLE_UNCHANGED = 8;
    private static final String TAG = "Cea608Decoder";
    private int captionMode;
    private int captionRowCount;

    @Nullable
    private List<Cue> cues;
    private boolean isCaptionValid;
    private boolean isInCaptionService;
    private long lastCueUpdateUs;

    @Nullable
    private List<Cue> lastCues;
    private final int packetLength;
    private byte repeatableControlCc1;
    private byte repeatableControlCc2;
    private boolean repeatableControlSet;
    private final int selectedChannel;
    private final int selectedField;
    private final long validDataChannelTimeoutUs;
    private static final int[] ROW_INDICES = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] COLUMN_INDICES = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] STYLE_COLORS = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -65281};
    private static final int[] BASIC_CHARACTER_SET = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] SPECIAL_CHARACTER_SET = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, FtpReply.REPLY_226_CLOSING_DATA_CONNECTION, 234, 238, 244, 251};
    private static final int[] SPECIAL_ES_FR_CHARACTER_SET = {193, 201, FtpReply.REPLY_211_SYSTEM_STATUS_REPLY, 218, FtpReply.REPLY_220_SERVICE_READY, 252, 8216, 161, 42, 39, q.a.D, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, 199, 200, 202, c.f46663n, 235, 206, 207, 239, FtpReply.REPLY_212_DIRECTORY_STATUS, 217, 249, 219, 171, 187};
    private static final int[] SPECIAL_PT_DE_CHARACTER_SET = {195, FtpReply.REPLY_227_ENTERING_PASSIVE_MODE, 205, HttpStatusCodes.STATUS_CODE_NO_CONTENT, 236, 210, 242, FtpReply.REPLY_213_FILE_STATUS, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, FtpReply.REPLY_214_HELP_MESSAGE, 246, 223, 165, 164, 9474, 197, FatDirectoryEntry.ENTRY_DELETED, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] ODD_PARITY_BYTE_TABLE = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final ParsableByteArray ccData = new ParsableByteArray();
    private final ArrayList<CueBuilder> cueBuilders = new ArrayList<>();
    private CueBuilder currentCueBuilder = new CueBuilder(0, 4);
    private int currentChannel = 0;

    private static final class CueBuilder {
        private static final int BASE_ROW = 15;
        private static final int SCREEN_CHARWIDTH = 32;
        private int captionMode;
        private int captionRowCount;
        private int indent;
        private int row;
        private int tabOffset;
        private final List<CueStyle> cueStyles = new ArrayList();
        private final List<SpannableString> rolledUpCaptions = new ArrayList();
        private final StringBuilder captionStringBuilder = new StringBuilder();

        private static class CueStyle {
            public int start;
            public final int style;
            public final boolean underline;

            public CueStyle(int i7, boolean z6, int i8) {
                this.style = i7;
                this.underline = z6;
                this.start = i8;
            }
        }

        public CueBuilder(int i7, int i8) {
            reset(i7);
            this.captionRowCount = i8;
        }

        private SpannableString buildCurrentLine() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.captionStringBuilder);
            int length = spannableStringBuilder.length();
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = 0;
            int i12 = 0;
            boolean z6 = false;
            while (i11 < this.cueStyles.size()) {
                CueStyle cueStyle = this.cueStyles.get(i11);
                boolean z7 = cueStyle.underline;
                int i13 = cueStyle.style;
                if (i13 != 8) {
                    boolean z8 = i13 == 7;
                    if (i13 != 7) {
                        i10 = Cea608Decoder.STYLE_COLORS[i13];
                    }
                    z6 = z8;
                }
                int i14 = cueStyle.start;
                i11++;
                if (i14 != (i11 < this.cueStyles.size() ? this.cueStyles.get(i11).start : length)) {
                    if (i7 != -1 && !z7) {
                        setUnderlineSpan(spannableStringBuilder, i7, i14);
                        i7 = -1;
                    } else if (i7 == -1 && z7) {
                        i7 = i14;
                    }
                    if (i8 != -1 && !z6) {
                        setItalicSpan(spannableStringBuilder, i8, i14);
                        i8 = -1;
                    } else if (i8 == -1 && z6) {
                        i8 = i14;
                    }
                    if (i10 != i9) {
                        setColorSpan(spannableStringBuilder, i12, i14, i9);
                        i9 = i10;
                        i12 = i14;
                    }
                }
            }
            if (i7 != -1 && i7 != length) {
                setUnderlineSpan(spannableStringBuilder, i7, length);
            }
            if (i8 != -1 && i8 != length) {
                setItalicSpan(spannableStringBuilder, i8, length);
            }
            if (i12 != length) {
                setColorSpan(spannableStringBuilder, i12, length, i9);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void setColorSpan(SpannableStringBuilder spannableStringBuilder, int i7, int i8, int i9) {
            if (i9 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i9), i7, i8, 33);
        }

        private static void setItalicSpan(SpannableStringBuilder spannableStringBuilder, int i7, int i8) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i7, i8, 33);
        }

        private static void setUnderlineSpan(SpannableStringBuilder spannableStringBuilder, int i7, int i8) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i7, i8, 33);
        }

        public void append(char c7) {
            if (this.captionStringBuilder.length() < 32) {
                this.captionStringBuilder.append(c7);
            }
        }

        public void backspace() {
            int length = this.captionStringBuilder.length();
            if (length > 0) {
                this.captionStringBuilder.delete(length - 1, length);
                for (int size = this.cueStyles.size() - 1; size >= 0; size--) {
                    CueStyle cueStyle = this.cueStyles.get(size);
                    int i7 = cueStyle.start;
                    if (i7 != length) {
                        return;
                    }
                    cueStyle.start = i7 - 1;
                }
            }
        }

        @Nullable
        public Cue build(int i7) {
            float f7;
            int i8 = this.indent + this.tabOffset;
            int i9 = 32 - i8;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i10 = 0; i10 < this.rolledUpCaptions.size(); i10++) {
                spannableStringBuilder.append(Util.truncateAscii(this.rolledUpCaptions.get(i10), i9));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(Util.truncateAscii(buildCurrentLine(), i9));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i9 - spannableStringBuilder.length();
            int i11 = i8 - length;
            if (i7 == Integer.MIN_VALUE) {
                i7 = (this.captionMode != 2 || (Math.abs(i11) >= 3 && length >= 0)) ? (this.captionMode != 2 || i11 <= 0) ? 0 : 2 : 1;
            }
            if (i7 != 1) {
                if (i7 == 2) {
                    i8 = 32 - length;
                }
                f7 = ((i8 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f7 = 0.5f;
            }
            int i12 = this.row;
            if (i12 > 7) {
                i12 -= 17;
            } else if (this.captionMode == 1) {
                i12 -= this.captionRowCount - 1;
            }
            return new Cue.Builder().setText(spannableStringBuilder).setTextAlignment(Layout.Alignment.ALIGN_NORMAL).setLine(i12, 1).setPosition(f7).setPositionAnchor(i7).build();
        }

        public boolean isEmpty() {
            return this.cueStyles.isEmpty() && this.rolledUpCaptions.isEmpty() && this.captionStringBuilder.length() == 0;
        }

        public void reset(int i7) {
            this.captionMode = i7;
            this.cueStyles.clear();
            this.rolledUpCaptions.clear();
            this.captionStringBuilder.setLength(0);
            this.row = 15;
            this.indent = 0;
            this.tabOffset = 0;
        }

        public void rollUp() {
            this.rolledUpCaptions.add(buildCurrentLine());
            this.captionStringBuilder.setLength(0);
            this.cueStyles.clear();
            int iMin = Math.min(this.captionRowCount, this.row);
            while (this.rolledUpCaptions.size() >= iMin) {
                this.rolledUpCaptions.remove(0);
            }
        }

        public void setCaptionMode(int i7) {
            this.captionMode = i7;
        }

        public void setCaptionRowCount(int i7) {
            this.captionRowCount = i7;
        }

        public void setStyle(int i7, boolean z6) {
            this.cueStyles.add(new CueStyle(i7, z6, this.captionStringBuilder.length()));
        }
    }

    public Cea608Decoder(String str, int i7, long j7) {
        this.validDataChannelTimeoutUs = j7 > 0 ? j7 * 1000 : -9223372036854775807L;
        this.packetLength = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i7 == 1) {
            this.selectedChannel = 0;
            this.selectedField = 0;
        } else if (i7 == 2) {
            this.selectedChannel = 1;
            this.selectedField = 0;
        } else if (i7 == 3) {
            this.selectedChannel = 0;
            this.selectedField = 1;
        } else if (i7 != 4) {
            Log.w(TAG, "Invalid channel. Defaulting to CC1.");
            this.selectedChannel = 0;
            this.selectedField = 0;
        } else {
            this.selectedChannel = 1;
            this.selectedField = 1;
        }
        setCaptionMode(0);
        resetCueBuilders();
        this.isInCaptionService = true;
        this.lastCueUpdateUs = C.TIME_UNSET;
    }

    private static char getBasicChar(byte b7) {
        return (char) BASIC_CHARACTER_SET[(b7 & Ascii.DEL) - 32];
    }

    private static int getChannel(byte b7) {
        return (b7 >> 3) & 1;
    }

    private List<Cue> getDisplayCues() {
        int size = this.cueBuilders.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i7 = 0; i7 < size; i7++) {
            Cue cueBuild = this.cueBuilders.get(i7).build(Integer.MIN_VALUE);
            arrayList.add(cueBuild);
            if (cueBuild != null) {
                iMin = Math.min(iMin, cueBuild.positionAnchor);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i8 = 0; i8 < size; i8++) {
            Cue cue = (Cue) arrayList.get(i8);
            if (cue != null) {
                if (cue.positionAnchor != iMin) {
                    cue = (Cue) Assertions.checkNotNull(this.cueBuilders.get(i8).build(iMin));
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    private static char getExtendedEsFrChar(byte b7) {
        return (char) SPECIAL_ES_FR_CHARACTER_SET[b7 & 31];
    }

    private static char getExtendedPtDeChar(byte b7) {
        return (char) SPECIAL_PT_DE_CHARACTER_SET[b7 & 31];
    }

    private static char getExtendedWestEuropeanChar(byte b7, byte b8) {
        return (b7 & 1) == 0 ? getExtendedEsFrChar(b8) : getExtendedPtDeChar(b8);
    }

    private static char getSpecialNorthAmericanChar(byte b7) {
        return (char) SPECIAL_CHARACTER_SET[b7 & 15];
    }

    private void handleMidrowCtrl(byte b7) {
        this.currentCueBuilder.append(' ');
        this.currentCueBuilder.setStyle((b7 >> 1) & 7, (b7 & 1) == 1);
    }

    private void handleMiscCode(byte b7) {
        if (b7 == 32) {
            setCaptionMode(2);
            return;
        }
        if (b7 == 41) {
            setCaptionMode(3);
            return;
        }
        switch (b7) {
            case 37:
                setCaptionMode(1);
                setCaptionRowCount(2);
                break;
            case 38:
                setCaptionMode(1);
                setCaptionRowCount(3);
                break;
            case 39:
                setCaptionMode(1);
                setCaptionRowCount(4);
                break;
            default:
                int i7 = this.captionMode;
                if (i7 != 0) {
                    if (b7 != 33) {
                        switch (b7) {
                            case 44:
                                this.cues = Collections.emptyList();
                                int i8 = this.captionMode;
                                if (i8 == 1 || i8 == 3) {
                                    resetCueBuilders();
                                }
                                break;
                            case 45:
                                if (i7 == 1 && !this.currentCueBuilder.isEmpty()) {
                                    this.currentCueBuilder.rollUp();
                                    break;
                                }
                                break;
                            case 46:
                                resetCueBuilders();
                                break;
                            case 47:
                                this.cues = getDisplayCues();
                                resetCueBuilders();
                                break;
                        }
                    } else {
                        this.currentCueBuilder.backspace();
                        break;
                    }
                }
                break;
        }
    }

    private void handlePreambleAddressCode(byte b7, byte b8) {
        int i7 = ROW_INDICES[b7 & 7];
        if ((b8 & 32) != 0) {
            i7++;
        }
        if (i7 != this.currentCueBuilder.row) {
            if (this.captionMode != 1 && !this.currentCueBuilder.isEmpty()) {
                CueBuilder cueBuilder = new CueBuilder(this.captionMode, this.captionRowCount);
                this.currentCueBuilder = cueBuilder;
                this.cueBuilders.add(cueBuilder);
            }
            this.currentCueBuilder.row = i7;
        }
        boolean z6 = (b8 & 16) == 16;
        boolean z7 = (b8 & 1) == 1;
        int i8 = (b8 >> 1) & 7;
        this.currentCueBuilder.setStyle(z6 ? 8 : i8, z7);
        if (z6) {
            this.currentCueBuilder.indent = COLUMN_INDICES[i8];
        }
    }

    private static boolean isCtrlCode(byte b7) {
        return (b7 & 224) == 0;
    }

    private static boolean isExtendedWestEuropeanChar(byte b7, byte b8) {
        return (b7 & 246) == 18 && (b8 & 224) == 32;
    }

    private static boolean isMidrowCtrlCode(byte b7, byte b8) {
        return (b7 & 247) == 17 && (b8 & 240) == 32;
    }

    private static boolean isMiscCode(byte b7, byte b8) {
        return (b7 & 246) == 20 && (b8 & 240) == 32;
    }

    private static boolean isPreambleAddressCode(byte b7, byte b8) {
        return (b7 & 240) == 16 && (b8 & 192) == 64;
    }

    private static boolean isRepeatable(byte b7) {
        return (b7 & 240) == 16;
    }

    private boolean isRepeatedCommand(boolean z6, byte b7, byte b8) {
        if (!z6 || !isRepeatable(b7)) {
            this.repeatableControlSet = false;
        } else {
            if (this.repeatableControlSet && this.repeatableControlCc1 == b7 && this.repeatableControlCc2 == b8) {
                this.repeatableControlSet = false;
                return true;
            }
            this.repeatableControlSet = true;
            this.repeatableControlCc1 = b7;
            this.repeatableControlCc2 = b8;
        }
        return false;
    }

    private static boolean isServiceSwitchCommand(byte b7) {
        return (b7 & 247) == 20;
    }

    private static boolean isSpecialNorthAmericanChar(byte b7, byte b8) {
        return (b7 & 247) == 17 && (b8 & 240) == 48;
    }

    private static boolean isTabCtrlCode(byte b7, byte b8) {
        return (b7 & 247) == 23 && b8 >= 33 && b8 <= 35;
    }

    private static boolean isXdsControlCode(byte b7) {
        return 1 <= b7 && b7 <= 15;
    }

    private void maybeUpdateIsInCaptionService(byte b7, byte b8) {
        if (isXdsControlCode(b7)) {
            this.isInCaptionService = false;
            return;
        }
        if (isServiceSwitchCommand(b7)) {
            if (b8 != 32 && b8 != 47) {
                switch (b8) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b8) {
                            case 42:
                            case 43:
                                this.isInCaptionService = false;
                                break;
                        }
                }
            }
            this.isInCaptionService = true;
        }
    }

    private void resetCueBuilders() {
        this.currentCueBuilder.reset(this.captionMode);
        this.cueBuilders.clear();
        this.cueBuilders.add(this.currentCueBuilder);
    }

    private void setCaptionMode(int i7) {
        int i8 = this.captionMode;
        if (i8 == i7) {
            return;
        }
        this.captionMode = i7;
        if (i7 == 3) {
            for (int i9 = 0; i9 < this.cueBuilders.size(); i9++) {
                this.cueBuilders.get(i9).setCaptionMode(i7);
            }
            return;
        }
        resetCueBuilders();
        if (i8 == 3 || i7 == 1 || i7 == 0) {
            this.cues = Collections.emptyList();
        }
    }

    private void setCaptionRowCount(int i7) {
        this.captionRowCount = i7;
        this.currentCueBuilder.setCaptionRowCount(i7);
    }

    private boolean shouldClearStuckCaptions() {
        return (this.validDataChannelTimeoutUs == C.TIME_UNSET || this.lastCueUpdateUs == C.TIME_UNSET || getPositionUs() - this.lastCueUpdateUs < this.validDataChannelTimeoutUs) ? false : true;
    }

    private boolean updateAndVerifyCurrentChannel(byte b7) {
        if (isCtrlCode(b7)) {
            this.currentChannel = getChannel(b7);
        }
        return this.currentChannel == this.selectedChannel;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    protected Subtitle createSubtitle() {
        List<Cue> list = this.cues;
        this.lastCues = list;
        return new CeaSubtitle((List) Assertions.checkNotNull(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    protected void decode(SubtitleInputBuffer subtitleInputBuffer) {
        boolean z6;
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(subtitleInputBuffer.data);
        this.ccData.reset(byteBuffer.array(), byteBuffer.limit());
        boolean z7 = false;
        while (true) {
            int iBytesLeft = this.ccData.bytesLeft();
            int i7 = this.packetLength;
            if (iBytesLeft < i7) {
                break;
            }
            byte unsignedByte = i7 == 2 ? (byte) -4 : (byte) this.ccData.readUnsignedByte();
            int unsignedByte2 = this.ccData.readUnsignedByte();
            int unsignedByte3 = this.ccData.readUnsignedByte();
            if ((unsignedByte & 2) == 0 && (unsignedByte & 1) == this.selectedField) {
                byte b7 = (byte) (unsignedByte2 & 127);
                byte b8 = (byte) (unsignedByte3 & 127);
                if (b7 != 0 || b8 != 0) {
                    boolean z8 = this.isCaptionValid;
                    if ((unsignedByte & 4) == 4) {
                        boolean[] zArr = ODD_PARITY_BYTE_TABLE;
                        if (zArr[unsignedByte2] && zArr[unsignedByte3]) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } else {
                        z6 = false;
                    }
                    this.isCaptionValid = z6;
                    if (!isRepeatedCommand(z6, b7, b8)) {
                        if (this.isCaptionValid) {
                            maybeUpdateIsInCaptionService(b7, b8);
                            if (this.isInCaptionService && updateAndVerifyCurrentChannel(b7)) {
                                if (!isCtrlCode(b7)) {
                                    this.currentCueBuilder.append(getBasicChar(b7));
                                    if ((b8 & 224) != 0) {
                                        this.currentCueBuilder.append(getBasicChar(b8));
                                    }
                                } else if (isSpecialNorthAmericanChar(b7, b8)) {
                                    this.currentCueBuilder.append(getSpecialNorthAmericanChar(b8));
                                } else if (isExtendedWestEuropeanChar(b7, b8)) {
                                    this.currentCueBuilder.backspace();
                                    this.currentCueBuilder.append(getExtendedWestEuropeanChar(b7, b8));
                                } else if (isMidrowCtrlCode(b7, b8)) {
                                    handleMidrowCtrl(b8);
                                } else if (isPreambleAddressCode(b7, b8)) {
                                    handlePreambleAddressCode(b7, b8);
                                } else if (isTabCtrlCode(b7, b8)) {
                                    this.currentCueBuilder.tabOffset = b8 - 32;
                                } else if (isMiscCode(b7, b8)) {
                                    handleMiscCode(b8);
                                }
                                z7 = true;
                            }
                        } else if (z8) {
                            resetCueBuilders();
                            z7 = true;
                        }
                    }
                }
            }
        }
        if (z7) {
            int i8 = this.captionMode;
            if (i8 == 1 || i8 == 3) {
                this.cues = getDisplayCues();
                this.lastCueUpdateUs = getPositionUs();
            }
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        setCaptionMode(0);
        setCaptionRowCount(4);
        resetCueBuilders();
        this.isCaptionValid = false;
        this.repeatableControlSet = false;
        this.repeatableControlCc1 = (byte) 0;
        this.repeatableControlCc2 = (byte) 0;
        this.currentChannel = 0;
        this.isInCaptionService = true;
        this.lastCueUpdateUs = C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public String getName() {
        return TAG;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    protected boolean isNewSubtitleDataAvailable() {
        return this.cues != this.lastCues;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void release() {
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long j7) {
        super.setPositionUs(j7);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    public SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        SubtitleOutputBuffer availableOutputBuffer;
        SubtitleOutputBuffer subtitleOutputBufferDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (subtitleOutputBufferDequeueOutputBuffer != null) {
            return subtitleOutputBufferDequeueOutputBuffer;
        }
        if (!shouldClearStuckCaptions() || (availableOutputBuffer = getAvailableOutputBuffer()) == null) {
            return null;
        }
        this.cues = Collections.emptyList();
        this.lastCueUpdateUs = C.TIME_UNSET;
        availableOutputBuffer.setContent(getPositionUs(), createSubtitle(), Long.MAX_VALUE);
        return availableOutputBuffer;
    }
}
