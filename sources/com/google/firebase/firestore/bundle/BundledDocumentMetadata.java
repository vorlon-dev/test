package com.google.firebase.firestore.bundle;

import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.SnapshotVersion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class BundledDocumentMetadata implements BundleElement {
    private final boolean exists;
    private final DocumentKey key;
    private final List<String> queries;
    private final SnapshotVersion readTime;

    public BundledDocumentMetadata(DocumentKey documentKey, SnapshotVersion snapshotVersion, boolean z, List<String> list) {
        this.key = documentKey;
        this.readTime = snapshotVersion;
        this.exists = z;
        this.queries = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BundledDocumentMetadata bundledDocumentMetadata = (BundledDocumentMetadata) obj;
        if (this.exists == bundledDocumentMetadata.exists && this.key.equals(bundledDocumentMetadata.key) && this.readTime.equals(bundledDocumentMetadata.readTime)) {
            return this.queries.equals(bundledDocumentMetadata.queries);
        }
        return false;
    }

    public boolean exists() {
        return this.exists;
    }

    public DocumentKey getKey() {
        return this.key;
    }

    public List<String> getQueries() {
        return this.queries;
    }

    public SnapshotVersion getReadTime() {
        return this.readTime;
    }

    public int hashCode() {
        return this.queries.hashCode() + ((((this.readTime.hashCode() + (this.key.hashCode() * 31)) * 31) + (this.exists ? 1 : 0)) * 31);
    }
}
