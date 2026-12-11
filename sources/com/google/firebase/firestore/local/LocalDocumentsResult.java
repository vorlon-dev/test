package com.google.firebase.firestore.local;

import com.google.firebase.firestore.model.DocumentCollections;
import com.google.firebase.firestore.model.DocumentKey;
import java.util.Map;
import p000.yr1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class LocalDocumentsResult {
    private final int batchId;
    private final yr1 documents;

    public LocalDocumentsResult(int i, yr1 yr1Var) {
        this.batchId = i;
        this.documents = yr1Var;
    }

    public static LocalDocumentsResult fromOverlayedDocuments(int i, Map<DocumentKey, OverlayedDocument> map) {
        yr1 yr1VarEmptyDocumentMap = DocumentCollections.emptyDocumentMap();
        for (Map.Entry<DocumentKey, OverlayedDocument> entry : map.entrySet()) {
            yr1VarEmptyDocumentMap = yr1VarEmptyDocumentMap.mo6534h(entry.getKey(), entry.getValue().getDocument());
        }
        return new LocalDocumentsResult(i, yr1VarEmptyDocumentMap);
    }

    public int getBatchId() {
        return this.batchId;
    }

    public yr1 getDocuments() {
        return this.documents;
    }
}
