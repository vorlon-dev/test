package com.google.firestore.admin.p004v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface IndexOrBuilder extends MessageLiteOrBuilder {
    Index.IndexField getFields(int i);

    int getFieldsCount();

    List<Index.IndexField> getFieldsList();

    String getName();

    ByteString getNameBytes();

    Index.QueryScope getQueryScope();

    int getQueryScopeValue();

    Index.State getState();

    int getStateValue();
}
