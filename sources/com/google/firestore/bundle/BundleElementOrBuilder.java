package com.google.firestore.bundle;

import com.google.firestore.p005v1.Document;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface BundleElementOrBuilder extends MessageLiteOrBuilder {
    Document getDocument();

    BundledDocumentMetadata getDocumentMetadata();

    BundleElement.ElementTypeCase getElementTypeCase();

    BundleMetadata getMetadata();

    NamedQuery getNamedQuery();

    boolean hasDocument();

    boolean hasDocumentMetadata();

    boolean hasMetadata();

    boolean hasNamedQuery();
}
