package net.easyconn.carman.music.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.google.maps.android.BuildConfig;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.music.modle.AudioInfo;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0002J\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002J\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0004H\u0002J\u0012\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\u0004J\"\u0010'\u001a\u0004\u0018\u00010(2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020 J\u001a\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\bH\u0002J\"\u0010.\u001a\u0004\u0018\u00010(2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020 J\"\u00101\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020 J\u0018\u00102\u001a\u00020 2\u0006\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020 H\u0002J.\u00105\u001a\n\u0012\u0004\u0012\u00020 \u0018\u0001062\u0006\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020 2\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020 J\u0010\u00109\u001a\u00020\"2\b\u0010:\u001a\u0004\u0018\u00010\u0004J\u001e\u0010;\u001a\u00020\u00112\b\u0010<\u001a\u0004\u0018\u00010=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00110?J\u0018\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J9\u0010A\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132)\u0010B\u001a%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017¢\u0006\f\bD\u0012\b\bE\u0012\u0004\b\b(F\u0012\u0004\u0012\u00020\u00110CR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006G"}, d2 = {"Lnet/easyconn/carman/music/utils/MusicUtils;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "albumArtUri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "getAlbumArtUri", "()Landroid/net/Uri;", "lowSize", "", "getLowSize", "()J", "addSong2List", "", "context", "Landroid/content/Context;", "audioCursor", "Landroid/database/Cursor;", "musicList", "Ljava/util/ArrayList;", "Lnet/easyconn/carman/music/modle/AudioInfo;", "pathSet", "Ljava/util/HashSet;", "checkString", "strName", "defValue", "convertMusicDur2Time", "dur", "", "formatFilter", "", FileDownloadModel.PATH, "getAlbumThumbnail", "", "filePath", "getArtworkBitmap", "Landroid/graphics/Bitmap;", "songId", "albumId", "getArtworkFd", "Ljava/io/FileDescriptor;", ModelSourceWrapper.URL, "getArtworkFromFile", "songid", "albumid", "getArtworkUri", "getRandom", "min", "max", "getRandoms", "", "current", "count", "isHttpUrl", "url", "ktClick", "view", "Landroid/view/View;", "action", "Lkotlin/Function0;", "queryAllMusic", "refreshMusicList", "finish", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "list", "module_music_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MusicUtils {

    @NotNull
    public static final MusicUtils INSTANCE = new MusicUtils();

    @NotNull
    private static final String TAG = "MusicUtils";
    private static final long lowSize = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    private static final Uri albumArtUri = Uri.parse("content://media/external/audio/albumart");

    private MusicUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:27:0x0108  */
    /* JADX WARN: Code duplicated, block: B:28:0x011f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0127  */
    /* JADX WARN: Code duplicated, block: B:31:0x013e  */
    /* JADX WARN: Code duplicated, block: B:35:0x014f  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x00f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0108, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0127, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void addSong2List(Context context, Cursor audioCursor, ArrayList<AudioInfo> musicList, HashSet<String> pathSet) {
        int i7;
        String strCheckString;
        String string;
        int i8;
        long j7;
        if (audioCursor == null || audioCursor.getCount() == 0) {
            return;
        }
        int count = audioCursor.getCount();
        ?? r6 = 0;
        int i9 = 0;
        while (i9 < count) {
            audioCursor.moveToNext();
            String string2 = audioCursor.getString(audioCursor.getColumnIndexOrThrow("_data"));
            if (string2 == 0) {
                return;
            }
            String separator = File.separator;
            Intrinsics.i(separator, "separator");
            int iH0 = StringsKt__StringsKt.h0(string2, separator, 0, false, 6, null);
            if (iH0 > 0) {
                String strSubstring = string2.substring(r6, iH0 + 1);
                Intrinsics.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String lowerCase = strSubstring.toLowerCase();
                Intrinsics.i(lowerCase, "this as java.lang.String).toLowerCase()");
                if (!StringsKt__StringsKt.N(lowerCase, separator + "record" + separator, r6, 2, null)) {
                    if (!StringsKt__StringsKt.N(lowerCase, separator + "ringtone" + separator, r6, 2, null)) {
                        if (!StringsKt__StringsKt.N(lowerCase, separator + NotificationCompat.CATEGORY_CALL + separator, r6, 2, null)) {
                            if (!StringsKt__StringsKt.N(lowerCase, separator + "com.gotokeep.keep" + separator, r6, 2, null)) {
                                if (!StringsKt__StringsKt.N(lowerCase, separator + "com.hotbody.fitzero" + separator, r6, 2, null)) {
                                    if (StringsKt__StringsKt.N(string2, separator + '.', r6, 2, null)) {
                                        L.d(TAG, "skip 2:" + string2);
                                    } else if (INSTANCE.formatFilter(string2)) {
                                        File file = new File(string2);
                                        if (TextUtils.isEmpty(string2) && file.exists()) {
                                            L.d(TAG, "music path = " + string2);
                                            String strCheckString2 = checkString(audioCursor.getString(audioCursor.getColumnIndexOrThrow(H5PersonalNormalWebCover.KEY_TITLE)), audioCursor.getString(audioCursor.getColumnIndexOrThrow("_display_name")));
                                            try {
                                                strCheckString = checkString(audioCursor.getString(audioCursor.getColumnIndexOrThrow("artist")), "<unknown>");
                                            } catch (Exception e7) {
                                                L.e(TAG, e7.getMessage());
                                                strCheckString = "<unknown>";
                                            }
                                            try {
                                                string = audioCursor.getString(audioCursor.getColumnIndexOrThrow("album"));
                                            } catch (Exception e8) {
                                                L.e(TAG, e8.getMessage());
                                                string = "<unknown>";
                                            }
                                            int i10 = -1;
                                            try {
                                                i8 = audioCursor.getInt(audioCursor.getColumnIndexOrThrow("album_id"));
                                            } catch (Exception e9) {
                                                L.e(TAG, e9.getMessage());
                                                i8 = -1;
                                            }
                                            try {
                                                i10 = audioCursor.getInt(audioCursor.getColumnIndexOrThrow("_id"));
                                            } catch (Exception e10) {
                                                L.e(TAG, e10.getMessage());
                                            }
                                            try {
                                                j7 = audioCursor.getLong(audioCursor.getColumnIndexOrThrow("duration"));
                                            } catch (Exception e11) {
                                                L.e(TAG, e11.getMessage());
                                                j7 = -1;
                                            }
                                            i7 = i9;
                                            long j8 = j7;
                                            AudioInfo audioInfo = new AudioInfo();
                                            audioInfo.setTitle(strCheckString2);
                                            audioInfo.setArtist(strCheckString);
                                            audioInfo.setAlbum(string);
                                            audioInfo.setAlbumId(i8);
                                            audioInfo.setSongId(i10);
                                            audioInfo.setPath(string2);
                                            audioInfo.setDuration(j8);
                                            if (Intrinsics.e("<unknown>", strCheckString)) {
                                                audioInfo.setArtist(context.getString(R.string.music_unknown_artist));
                                            }
                                            if (!pathSet.contains(string2)) {
                                                pathSet.add(string2);
                                                musicList.add(audioInfo);
                                                L.d(TAG, "========" + string2 + "========" + strCheckString + "========" + strCheckString2 + "========" + string + "========" + i8 + "========" + i10);
                                            }
                                        } else {
                                            i7 = i9;
                                            L.d(TAG, "skip 4:" + string2);
                                        }
                                    } else {
                                        L.d(TAG, "skip 3:" + string2);
                                    }
                                }
                                i7 = i9;
                            }
                        }
                    }
                }
                L.d(TAG, "skip 1:" + string2);
                i7 = i9;
            } else {
                if (StringsKt__StringsKt.N(string2, separator + '.', r6, 2, null)) {
                    L.d(TAG, "skip 2:" + string2);
                } else if (INSTANCE.formatFilter(string2)) {
                    L.d(TAG, "skip 3:" + string2);
                } else {
                    File file2 = new File(string2);
                    if (TextUtils.isEmpty(string2)) {
                        i7 = i9;
                        L.d(TAG, "skip 4:" + string2);
                    } else {
                        i7 = i9;
                        L.d(TAG, "skip 4:" + string2);
                    }
                }
                i7 = i9;
            }
            i9 = i7 + 1;
            r6 = 0;
        }
    }

    private final String checkString(String strName, String defValue) {
        if (strName == null) {
            return "";
        }
        try {
            Charset charsetForName = Charset.forName("ISO8859-1");
            Intrinsics.i(charsetForName, "forName(charsetName)");
            byte[] bytes = strName.getBytes(charsetForName);
            Intrinsics.i(bytes, "this as java.lang.String).getBytes(charset)");
            for (byte b7 : bytes) {
                if (b7 < 0) {
                    if (defValue == null || !INSTANCE.formatFilter(defValue)) {
                        return defValue;
                    }
                    String strSubstring = defValue.substring(0, StringsKt__StringsKt.h0(defValue, FileUtils.FILE_EXTENSION_SEPARATOR, 0, false, 6, null));
                    Intrinsics.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return strSubstring;
                }
            }
            return strName;
        } catch (UnsupportedEncodingException e7) {
            L.e(TAG, e7);
        }
    }

    private final boolean formatFilter(String path) {
        int iG0 = StringsKt__StringsKt.g0(path, '.', 0, false, 6, null);
        if (iG0 < 0) {
            return false;
        }
        String strSubstring = path.substring(iG0);
        Intrinsics.i(strSubstring, "this as java.lang.String).substring(startIndex)");
        String lowerCase = strSubstring.toLowerCase();
        Intrinsics.i(lowerCase, "this as java.lang.String).toLowerCase()");
        return Intrinsics.e(lowerCase, ".wav") || Intrinsics.e(lowerCase, ".mp3") || Intrinsics.e(lowerCase, ".aac") || Intrinsics.e(lowerCase, ".flac") || Intrinsics.e(lowerCase, ".ogg") || Intrinsics.e(lowerCase, ".amr");
    }

    private final FileDescriptor getArtworkFd(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                return parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
            }
            return null;
        } catch (Exception e7) {
            String str = TAG;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str2 = String.format("getArtworkFd() uri:%s failed because %s", Arrays.copyOf(new Object[]{uri, e7.getClass().getSimpleName()}, 2));
            Intrinsics.i(str2, "format(format, *args)");
            L.w(str, str2);
            return null;
        }
    }

    private final int getRandom(int min, int max) {
        return new Random().nextInt((max - min) + 1) + min;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<AudioInfo> queryAllMusic(Context context) {
        if (!PermissionCheck.checkPermissionGrant(context, PermissionCheck.getRequestPermissions(16))) {
            return null;
        }
        ArrayList<AudioInfo> arrayList = new ArrayList<>();
        try {
            HashSet<String> hashSet = new HashSet<>();
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            long j7 = lowSize;
            Cursor cursorQuery = contentResolver.query(uri, null, "(is_music <> ? and _size > ? )", new String[]{BuildConfig.TRAVIS, String.valueOf(j7)}, "title_key");
            if (cursorQuery != null) {
                addSong2List(context, cursorQuery, arrayList, hashSet);
                cursorQuery.close();
            }
            Cursor cursorQuery2 = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), null, "(is_music <> ? and _size > ? )", new String[]{BuildConfig.TRAVIS, String.valueOf(j7)}, "title_key");
            if (cursorQuery2 != null) {
                addSong2List(context, cursorQuery2, arrayList, hashSet);
                cursorQuery2.close();
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
        return arrayList;
    }

    @NotNull
    public final String convertMusicDur2Time(int dur) {
        StringBuilder sb = new StringBuilder();
        if (dur <= 0) {
            return "00:00";
        }
        int i7 = dur / 1000;
        int i8 = i7 / 60;
        int i9 = i7 % 60;
        if (i8 > 60) {
            L.d(TAG, "what??");
        }
        sb.setLength(0);
        if (i8 < 10) {
            sb.append('0');
            sb.append(i8);
            sb.append(':');
        } else {
            sb.append(i8);
            sb.append(':');
        }
        if (i9 < 10) {
            sb.append('0');
            sb.append(i9);
        } else {
            sb.append(i9);
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final Uri getAlbumArtUri() {
        return albumArtUri;
    }

    @Nullable
    public final byte[] getAlbumThumbnail(@Nullable String filePath) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(filePath);
            return mediaMetadataRetriever.getEmbeddedPicture();
        } catch (Exception e7) {
            L.e(TAG, e7);
            try {
                return null;
            } catch (RuntimeException unused) {
                return null;
            }
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused2) {
            }
        }
    }

    @Nullable
    public final Bitmap getArtworkBitmap(@Nullable Context context, int songId, int albumId) {
        FileDescriptor artworkFd;
        if (context != null) {
            if (songId > 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
                String str = String.format("content://media/external/audio/media/%s/albumart", Arrays.copyOf(new Object[]{Integer.valueOf(songId)}, 1));
                Intrinsics.i(str, "format(format, *args)");
                Uri uri = Uri.parse(str);
                Intrinsics.i(uri, "parse(...)");
                artworkFd = getArtworkFd(context, uri);
            } else {
                artworkFd = null;
            }
            if (artworkFd == null && albumId > 0) {
                Uri uriWithAppendedId = ContentUris.withAppendedId(Uri.parse("content://media/external/audio/albumart"), albumId);
                Intrinsics.i(uriWithAppendedId, "withAppendedId(...)");
                artworkFd = getArtworkFd(context, uriWithAppendedId);
            }
            if (artworkFd != null) {
                return BitmapFactory.decodeFileDescriptor(artworkFd, null, new BitmapFactory.Options());
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    @Nullable
    public final Bitmap getArtworkFromFile(@Nullable Context context, int songid, int albumid) {
        FileDescriptor fileDescriptor;
        if ((albumid < 0 && songid < 0) || context == null) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (albumid < 0) {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(Uri.parse("content://media/external/audio/media/" + songid + "/albumart"), "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                } else {
                    fileDescriptor = null;
                }
            } else {
                Uri uriWithAppendedId = ContentUris.withAppendedId(albumArtUri, albumid);
                Intrinsics.i(uriWithAppendedId, "withAppendedId(...)");
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = context.getContentResolver().openFileDescriptor(uriWithAppendedId, "r");
                if (parcelFileDescriptorOpenFileDescriptor2 != null) {
                    fileDescriptor = parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor();
                } else {
                    fileDescriptor = null;
                }
            }
            if (fileDescriptor != null) {
                return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            }
            return null;
        } catch (Throwable th) {
            L.e(TAG, th);
            return null;
        }
    }

    @Nullable
    public final Uri getArtworkUri(@Nullable Context context, int songid, int albumid) {
        Uri uriWithAppendedId;
        Uri uri = null;
        if ((albumid < 0 && songid < 0) || context == null) {
            return null;
        }
        try {
            if (albumid < 0) {
                uriWithAppendedId = Uri.parse("content://media/external/audio/media/" + songid + "/albumart");
            } else {
                uriWithAppendedId = ContentUris.withAppendedId(albumArtUri, albumid);
            }
            uri = uriWithAppendedId;
            return uri;
        } catch (Throwable th) {
            L.e(TAG, th);
            return uri;
        }
    }

    public final long getLowSize() {
        return lowSize;
    }

    @Nullable
    public final List<Integer> getRandoms(int min, int max, int current, int count) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (count > (max - min) + 1) {
            return null;
        }
        if (current > max || current < min) {
            current = 0;
        }
        if (min <= max) {
            while (true) {
                arrayList2.add(Integer.valueOf(min));
                if (min == max) {
                    break;
                }
                min++;
            }
        }
        for (int i7 = 0; i7 < count; i7++) {
            int random = getRandom(0, arrayList2.size() - 1);
            arrayList.add(arrayList2.get(random));
            arrayList2.remove(random);
        }
        if (current >= 0) {
            arrayList.remove(Integer.valueOf(current));
            arrayList.add(current, Integer.valueOf(current));
        }
        return arrayList;
    }

    @NotNull
    public final String getTAG() {
        return TAG;
    }

    public final boolean isHttpUrl(@Nullable String url) {
        if (url == null) {
            return false;
        }
        return m.I(url, "http://", false, 2, null) || m.I(url, "https://", false, 2, null);
    }

    public final void ktClick(@Nullable View view, @NotNull final Function0<Unit> action) {
        Intrinsics.j(action, "action");
        if (view != null) {
            view.setOnClickListener(new f() { // from class: net.easyconn.carman.music.utils.MusicUtils.ktClick.1
                @Override // net.easyconn.carman.common.view.f
                public void onSingleClick(@Nullable View v6) {
                    action.invoke();
                }
            });
        }
    }

    public final void refreshMusicList(@NotNull final Context context, @NotNull final Function1<? super ArrayList<AudioInfo>, Unit> finish) {
        Intrinsics.j(context, "context");
        Intrinsics.j(finish, "finish");
        ThreadsKt.b(false, false, null, null, 0, new Function0<Unit>() { // from class: net.easyconn.carman.music.utils.MusicUtils.refreshMusicList.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2463invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2463invoke() {
                finish.invoke(MusicUtils.INSTANCE.queryAllMusic(context));
            }
        }, 31, null);
    }
}
