package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface FieldMaskOrBuilder extends MessageLiteOrBuilder {
    String getPaths(int i7);

    ByteString getPathsBytes(int i7);

    int getPathsCount();

    List<String> getPathsList();
}
