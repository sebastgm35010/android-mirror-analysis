package net.easyconn.carman.music.callback;

import kotlin.Metadata;
import net.easyconn.carman.music.modle.AudioInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lnet/easyconn/carman/music/callback/IPlayingListItemListener;", "", "itemClick", "", "info", "Lnet/easyconn/carman/music/modle/AudioInfo;", "position", "", "module_music_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IPlayingListItemListener {
    void itemClick(@NotNull AudioInfo info, int position);
}
