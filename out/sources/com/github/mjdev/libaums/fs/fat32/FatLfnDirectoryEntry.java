package com.github.mjdev.libaums.fs.fat32;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import net.easyconn.carman.utils.FileUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0019\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\u0006\u0010(\u001a\u00020#J\u0016\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010+\u001a\u00020\u0003H\u0016R\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018¨\u0006-"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/FatLfnDirectoryEntry;", "", "name", "", "shortName", "Lcom/github/mjdev/libaums/fs/fat32/ShortName;", "(Ljava/lang/String;Lcom/github/mjdev/libaums/fs/fat32/ShortName;)V", "actualEntry", "Lcom/github/mjdev/libaums/fs/fat32/FatDirectoryEntry;", "lfnName", "(Lcom/github/mjdev/libaums/fs/fat32/FatDirectoryEntry;Ljava/lang/String;)V", "<set-?>", "getActualEntry", "()Lcom/github/mjdev/libaums/fs/fat32/FatDirectoryEntry;", "entryCount", "", "getEntryCount", "()I", "newSize", "", "fileSize", "getFileSize", "()J", "setFileSize", "(J)V", "isDirectory", "", "()Z", "getName$libaums_release", "()Ljava/lang/String;", "newStartCluster", "startCluster", "getStartCluster", "setStartCluster", "serialize", "", "buffer", "Ljava/nio/ByteBuffer;", "setDirectory", "setLastAccessedTimeToNow", "setLastModifiedTimeToNow", "setName", "newName", "toString", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class FatLfnDirectoryEntry {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private FatDirectoryEntry actualEntry;
    private String lfnName;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u001c\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¨\u0006\r"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/FatLfnDirectoryEntry$Companion;", "", "()V", "copyDateTime", "", TypedValues.TransitionType.S_FROM, "Lcom/github/mjdev/libaums/fs/fat32/FatLfnDirectoryEntry;", TypedValues.TransitionType.S_TO, "read", "actualEntry", "Lcom/github/mjdev/libaums/fs/fat32/FatDirectoryEntry;", "lfnParts", "", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public final void copyDateTime(@NotNull FatLfnDirectoryEntry from, @NotNull FatLfnDirectoryEntry to) {
            Intrinsics.k(from, "from");
            Intrinsics.k(to, "to");
            FatDirectoryEntry actualEntry = from.getActualEntry();
            FatDirectoryEntry actualEntry2 = to.getActualEntry();
            actualEntry2.setCreatedDateTime(actualEntry.getCreatedDateTime());
            actualEntry2.setLastAccessedDateTime(actualEntry.getLastAccessedDateTime());
            actualEntry2.setLastModifiedDateTime(actualEntry.getLastModifiedDateTime());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final FatLfnDirectoryEntry read(@NotNull FatDirectoryEntry actualEntry, @NotNull List<FatDirectoryEntry> lfnParts) {
            Intrinsics.k(actualEntry, "actualEntry");
            Intrinsics.k(lfnParts, "lfnParts");
            StringBuilder sb = new StringBuilder(lfnParts.size() * 13);
            List<FatDirectoryEntry> list = lfnParts;
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!(!list.isEmpty())) {
                return new FatLfnDirectoryEntry(actualEntry, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    return new FatLfnDirectoryEntry(actualEntry, sb.toString(), defaultConstructorMarker);
                }
                lfnParts.get(size).extractLfnPart(sb);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ FatLfnDirectoryEntry(FatDirectoryEntry fatDirectoryEntry, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(fatDirectoryEntry, str);
    }

    @NotNull
    public final FatDirectoryEntry getActualEntry() {
        return this.actualEntry;
    }

    public final int getEntryCount() {
        String str = this.lfnName;
        if (str == null) {
            return 1;
        }
        int length = str.length();
        int i7 = length / 13;
        return length % 13 != 0 ? i7 + 2 : i7 + 1;
    }

    public final long getFileSize() {
        return this.actualEntry.getFileSize();
    }

    @NotNull
    public final String getName$libaums_release() {
        List listK;
        String lowerCase;
        String str = this.lfnName;
        if (str != null) {
            return str;
        }
        ShortName shortName = this.actualEntry.getShortName();
        if (shortName == null) {
            Intrinsics.v();
        }
        String string = shortName.getString();
        List listF = new Regex(FileUtils.FILE_EXTENSION_SEPARATOR).f(string, 0);
        if (!listF.isEmpty()) {
            ListIterator listIterator = listF.listIterator(listF.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listK = f.k();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listK = CollectionsKt___CollectionsKt.M0(listF, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listK = f.k();
            break;
        }
        List list = listK;
        if (list == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
        }
        Object[] array = list.toArray(new String[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        if (strArr.length == 2) {
            string = strArr[0];
            lowerCase = string;
        } else {
            lowerCase = "";
        }
        if (this.actualEntry.isShortNameLowerCase()) {
            if (string == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            string = string.toLowerCase();
            Intrinsics.f(string, "(this as java.lang.String).toLowerCase()");
        }
        if (this.actualEntry.isShortNameExtLowerCase()) {
            if (lowerCase == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            lowerCase = lowerCase.toLowerCase();
            Intrinsics.f(lowerCase, "(this as java.lang.String).toLowerCase()");
        }
        if (lowerCase.length() <= 0) {
            return string;
        }
        return string + '.' + lowerCase;
    }

    public final long getStartCluster() {
        return this.actualEntry.getStartCluster();
    }

    public final boolean isDirectory() {
        return this.actualEntry.isDirectory();
    }

    public final void serialize(@NotNull ByteBuffer buffer) {
        Intrinsics.k(buffer, "buffer");
        String str = this.lfnName;
        if (str != null) {
            ShortName shortName = this.actualEntry.getShortName();
            if (shortName == null) {
                Intrinsics.v();
            }
            byte bCalculateCheckSum = shortName.calculateCheckSum();
            int entryCount = getEntryCount();
            int i7 = entryCount - 2;
            FatDirectoryEntry.INSTANCE.createLfnPart(str, i7 * 13, bCalculateCheckSum, entryCount - 1, true).serialize(buffer);
            while (true) {
                int i8 = i7;
                i7 = i8 - 1;
                if (i8 <= 0) {
                    break;
                } else {
                    FatDirectoryEntry.INSTANCE.createLfnPart(str, i7 * 13, bCalculateCheckSum, i8, false).serialize(buffer);
                }
            }
        }
        this.actualEntry.serialize(buffer);
    }

    public final void setDirectory() {
        this.actualEntry.setDirectory();
    }

    public final void setFileSize(long j7) {
        this.actualEntry.setFileSize(j7);
    }

    public final void setLastAccessedTimeToNow() {
        this.actualEntry.setLastAccessedDateTime(System.currentTimeMillis());
    }

    public final void setLastModifiedTimeToNow() {
        this.actualEntry.setLastModifiedDateTime(System.currentTimeMillis());
    }

    public final void setName(@NotNull String newName, @NotNull ShortName shortName) {
        Intrinsics.k(newName, "newName");
        Intrinsics.k(shortName, "shortName");
        this.lfnName = newName;
        this.actualEntry.setShortName(shortName);
    }

    public final void setStartCluster(long j7) {
        this.actualEntry.setStartCluster(j7);
    }

    @NotNull
    public String toString() {
        return "[FatLfnDirectoryEntry getName()=" + getName$libaums_release() + ']';
    }

    private FatLfnDirectoryEntry(FatDirectoryEntry fatDirectoryEntry, String str) {
        this.lfnName = str;
        this.actualEntry = fatDirectoryEntry;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FatLfnDirectoryEntry(@Nullable String str, @NotNull ShortName shortName) {
        this(new FatDirectoryEntry(), str);
        Intrinsics.k(shortName, "shortName");
        this.actualEntry.setShortName(shortName);
    }
}
