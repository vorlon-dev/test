package com.google.firebase.firestore.model;

import p000.C2411ke;
import p000.yr1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class DocumentCollections {
    private static final yr1 EMPTY_DOCUMENT_MAP = new C2411ke(DocumentKey.comparator());

    public static yr1 emptyDocumentMap() {
        return EMPTY_DOCUMENT_MAP;
    }

    public static yr1 emptyMutableDocumentMap() {
        return EMPTY_DOCUMENT_MAP;
    }

    public static yr1 emptyVersionMap() {
        return EMPTY_DOCUMENT_MAP;
    }
}
