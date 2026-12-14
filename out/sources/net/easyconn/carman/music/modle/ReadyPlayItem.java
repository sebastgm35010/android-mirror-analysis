package net.easyconn.carman.music.modle;

import com.spotify.protocol.types.ImageUri;
import com.spotify.protocol.types.ListItem;

/* JADX INFO: loaded from: classes7.dex */
public class ReadyPlayItem extends ListItem {
    private boolean isSingleItem;

    public ReadyPlayItem(String str, String str2, ImageUri imageUri, String str3, String str4, boolean z6, boolean z7) {
        super(str, str2, imageUri, str3, str4, z6, z7);
    }

    public static ReadyPlayItem clone(ListItem listItem, boolean z6) {
        ReadyPlayItem readyPlayItem = new ReadyPlayItem(listItem.id, listItem.uri, listItem.imageUri, listItem.title, listItem.subtitle, listItem.playable, listItem.hasChildren);
        readyPlayItem.setSingleItem(z6);
        return readyPlayItem;
    }

    public boolean isSingleItem() {
        return this.isSingleItem;
    }

    public void setSingleItem(boolean z6) {
        this.isSingleItem = z6;
    }
}
