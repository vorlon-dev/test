package com.google.firebase.firestore.bundle;

import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.MutableDocument;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class BundleDocument implements BundleElement {
    private MutableDocument document;

    public BundleDocument(MutableDocument mutableDocument) {
        this.document = mutableDocument;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.document.equals(((BundleDocument) obj).document);
    }

    public MutableDocument getDocument() {
        return this.document;
    }

    public DocumentKey getKey() {
        return this.document.getKey();
    }

    public int hashCode() {
        return this.document.hashCode();
    }
}
