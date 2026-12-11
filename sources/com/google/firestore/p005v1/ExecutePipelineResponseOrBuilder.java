package com.google.firestore.p005v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Timestamp;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ExecutePipelineResponseOrBuilder extends MessageLiteOrBuilder {
    Timestamp getExecutionTime();

    Document getResults(int i);

    int getResultsCount();

    List<Document> getResultsList();

    ByteString getTransaction();

    boolean hasExecutionTime();
}
