package com.google.firestore.p005v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Timestamp;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ExecutePipelineRequestOrBuilder extends MessageLiteOrBuilder {
    ExecutePipelineRequest.ConsistencySelectorCase getConsistencySelectorCase();

    String getDatabase();

    ByteString getDatabaseBytes();

    TransactionOptions getNewTransaction();

    ExecutePipelineRequest.PipelineTypeCase getPipelineTypeCase();

    Timestamp getReadTime();

    StructuredPipeline getStructuredPipeline();

    ByteString getTransaction();

    boolean hasNewTransaction();

    boolean hasReadTime();

    boolean hasStructuredPipeline();

    boolean hasTransaction();
}
