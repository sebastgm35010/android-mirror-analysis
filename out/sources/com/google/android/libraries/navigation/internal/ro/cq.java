package com.google.android.libraries.navigation.internal.ro;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.media.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class cq implements cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f34427a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34428b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.cq");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final MediaPlayer.OnErrorListener f34429c = new co();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final MediaPlayer.OnInfoListener f34430d = new cp();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f34431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f34432f;

    public cq(Executor executor, com.google.android.libraries.navigation.internal.p003if.h hVar) {
        this.f34431e = executor;
        this.f34432f = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.cn
    public final c a(Resources resources, int i7, com.google.android.libraries.navigation.internal.rp.r rVar) {
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd;
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.e();
        try {
            assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(i7);
        } catch (Resources.NotFoundException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f34428b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1417)).o();
            assetFileDescriptorOpenRawResourceFd = null;
        }
        if (assetFileDescriptorOpenRawResourceFd == null) {
            return null;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnErrorListener(f34429c);
        mediaPlayer.setOnInfoListener(f34430d);
        try {
            assetFileDescriptorOpenRawResourceFd.getFileDescriptor();
            assetFileDescriptorOpenRawResourceFd.getStartOffset();
            assetFileDescriptorOpenRawResourceFd.getLength();
            mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
            assetFileDescriptorOpenRawResourceFd.close();
            mediaPlayer.setAudioStreamType(3);
            int i8 = b.f34308f;
            resources.getResourceName(i7);
            return c(mediaPlayer, rVar, i8);
        } catch (Exception unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1416)).p("Error loading sound file from resource");
            mediaPlayer.release();
            return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.cn
    public final c b(File file, com.google.android.libraries.navigation.internal.rp.r rVar, int i7) {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.e();
        if (!file.exists()) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.FULL)).F(1412)).p("MediaAlert file doesn't exist");
            return null;
        }
        if (!file.canRead()) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.FULL)).F(1411)).p("MediaAlert file doesn't have read permissions");
            return null;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnErrorListener(f34429c);
        mediaPlayer.setOnInfoListener(f34430d);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                mediaPlayer.setDataSource(fileInputStream.getFD());
                mediaPlayer.setAudioStreamType(3);
                file.getPath();
                c cVarC = c(mediaPlayer, rVar, i7);
                fileInputStream.close();
                return cVarC;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1410)).p("Exception creating MediaAlert from file");
            mediaPlayer.release();
            return null;
        }
    }

    public final c c(MediaPlayer mediaPlayer, com.google.android.libraries.navigation.internal.rp.r rVar, int i7) {
        return new cm(mediaPlayer, rVar, this.f34431e, i7, this.f34432f);
    }
}
