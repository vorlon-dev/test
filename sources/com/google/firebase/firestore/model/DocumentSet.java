package com.google.firebase.firestore.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p000.a73;
import p000.ao0;
import p000.bs1;
import p000.yr1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DocumentSet implements Iterable<Document> {
    private final yr1 keyIndex;
    private final bs1 sortedSet;

    private DocumentSet(yr1 yr1Var, bs1 bs1Var) {
        this.keyIndex = yr1Var;
        this.sortedSet = bs1Var;
    }

    public static DocumentSet emptySet(Comparator<Document> comparator) {
        return new DocumentSet(DocumentCollections.emptyDocumentMap(), new bs1(new ao0(comparator, 0), Collections.EMPTY_LIST));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$emptySet$0(Comparator comparator, Document document, Document document2) {
        int iCompare = comparator.compare(document, document2);
        return iCompare == 0 ? Document.KEY_COMPARATOR.compare(document, document2) : iCompare;
    }

    public DocumentSet add(Document document) {
        DocumentSet documentSetRemove = remove(document.getKey());
        return new DocumentSet(documentSetRemove.keyIndex.mo6534h(document.getKey(), document), documentSetRemove.sortedSet.m1624a(document));
    }

    public boolean contains(DocumentKey documentKey) {
        return this.keyIndex.mo6527a(documentKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DocumentSet.class != obj.getClass()) {
            return false;
        }
        DocumentSet documentSet = (DocumentSet) obj;
        if (size() != documentSet.size()) {
            return false;
        }
        Iterator<Document> it = iterator();
        Iterator<Document> it2 = documentSet.iterator();
        while (it.hasNext()) {
            if (!it.next().equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public Document getDocument(DocumentKey documentKey) {
        return (Document) this.keyIndex.mo6528b(documentKey);
    }

    public Document getFirstDocument() {
        return (Document) this.sortedSet.f1709a.mo6531e();
    }

    public Document getLastDocument() {
        return (Document) this.sortedSet.f1709a.mo6530d();
    }

    public Document getPredecessor(DocumentKey documentKey) {
        Document document = (Document) this.keyIndex.mo6528b(documentKey);
        if (document != null) {
            return (Document) this.sortedSet.f1709a.mo6532f(document);
        }
        a73.m208s(documentKey, "Key not contained in DocumentSet: ");
        return null;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (Document document : this) {
            iHashCode = document.getData().hashCode() + ((document.getKey().hashCode() + (iHashCode * 31)) * 31);
        }
        return iHashCode;
    }

    public int indexOf(DocumentKey documentKey) {
        Document document = (Document) this.keyIndex.mo6528b(documentKey);
        if (document == null) {
            return -1;
        }
        return this.sortedSet.f1709a.mo6533g(document);
    }

    public boolean isEmpty() {
        return this.keyIndex.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<Document> iterator() {
        return this.sortedSet.iterator();
    }

    public DocumentSet remove(DocumentKey documentKey) {
        Document document = (Document) this.keyIndex.mo6528b(documentKey);
        return document == null ? this : new DocumentSet(this.keyIndex.mo6536j(documentKey), this.sortedSet.m1626c(document));
    }

    public int size() {
        return this.keyIndex.size();
    }

    public List<Document> toList() {
        ArrayList arrayList = new ArrayList(size());
        Iterator<Document> it = iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        for (Document document : this) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(document);
        }
        sb.append("]");
        return sb.toString();
    }
}
