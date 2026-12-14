package org.apache.ftpserver.message;

import java.io.File;
import java.util.List;
import org.apache.ftpserver.message.impl.DefaultMessageResource;

/* JADX INFO: loaded from: classes8.dex */
public class MessageResourceFactory {
    private File customMessageDirectory;
    private List<String> languages;

    public MessageResource createMessageResource() {
        return new DefaultMessageResource(this.languages, this.customMessageDirectory);
    }

    public File getCustomMessageDirectory() {
        return this.customMessageDirectory;
    }

    public List<String> getLanguages() {
        return this.languages;
    }

    public void setCustomMessageDirectory(File file) {
        this.customMessageDirectory = file;
    }

    public void setLanguages(List<String> list) {
        this.languages = list;
    }
}
