package com.google.firebase.firestore.core;

import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.DocumentSet;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.remote.TargetChange;
import com.google.firebase.firestore.util.Assert;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.a73;
import p000.ao0;
import p000.as1;
import p000.bs1;
import p000.yr1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class View {
    private boolean current;
    private DocumentSet documentSet;
    private final QueryOrPipeline query;
    private bs1 syncedDocuments;
    private ViewSnapshot.SyncState syncState = ViewSnapshot.SyncState.NONE;
    private bs1 limboDocuments = DocumentKey.emptyKeySet();
    private bs1 mutatedKeys = DocumentKey.emptyKeySet();

    /* JADX INFO: renamed from: com.google.firebase.firestore.core.View$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C06511 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$firebase$firestore$core$DocumentViewChange$Type */
        static final /* synthetic */ int[] f2717x33862af7;

        static {
            int[] iArr = new int[DocumentViewChange.Type.values().length];
            f2717x33862af7 = iArr;
            try {
                iArr[DocumentViewChange.Type.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2717x33862af7[DocumentViewChange.Type.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2717x33862af7[DocumentViewChange.Type.METADATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2717x33862af7[DocumentViewChange.Type.REMOVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class LimitEdges {
        final Document first;
        final Document second;

        public LimitEdges(Document document, Document document2) {
            this.first = document;
            this.second = document2;
        }
    }

    public View(QueryOrPipeline queryOrPipeline, bs1 bs1Var) {
        this.query = queryOrPipeline;
        this.documentSet = DocumentSet.emptySet(queryOrPipeline.comparator());
        this.syncedDocuments = bs1Var;
    }

    private void applyTargetChange(TargetChange targetChange) {
        if (targetChange == null) {
            return;
        }
        Iterator it = targetChange.getAddedDocuments().iterator();
        while (true) {
            as1 as1Var = (as1) it;
            if (!((Iterator) as1Var.f1074b).hasNext()) {
                break;
            }
            this.syncedDocuments = this.syncedDocuments.m1624a((DocumentKey) as1Var.next());
        }
        Iterator it2 = targetChange.getModifiedDocuments().iterator();
        while (true) {
            as1 as1Var2 = (as1) it2;
            if (!((Iterator) as1Var2.f1074b).hasNext()) {
                break;
            }
            DocumentKey documentKey = (DocumentKey) as1Var2.next();
            Assert.hardAssert(this.syncedDocuments.f1709a.mo6527a(documentKey), "Modified document %s not found in view.", documentKey);
        }
        Iterator it3 = targetChange.getRemovedDocuments().iterator();
        while (true) {
            as1 as1Var3 = (as1) it3;
            if (!((Iterator) as1Var3.f1074b).hasNext()) {
                this.current = targetChange.isCurrent();
                return;
            } else {
                this.syncedDocuments = this.syncedDocuments.m1626c((DocumentKey) as1Var3.next());
            }
        }
    }

    private static int changeTypeOrder(DocumentViewChange documentViewChange) {
        int i = C06511.f2717x33862af7[documentViewChange.getType().ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                if (i == 4) {
                    return 0;
                }
                a73.m205p(documentViewChange.getType(), "Unknown change type: ");
                return 0;
            }
        }
        return i2;
    }

    private static Long getLimit(QueryOrPipeline queryOrPipeline) {
        if (queryOrPipeline.isPipeline()) {
            Integer lastEffectiveLimit = PipelineUtilKt.getLastEffectiveLimit(queryOrPipeline.pipeline$com_google_firebase_firebase_firestore());
            if (lastEffectiveLimit == null) {
                return null;
            }
            return Long.valueOf(lastEffectiveLimit.intValue());
        }
        Query query = queryOrPipeline.query();
        if (query.hasLimit()) {
            return Long.valueOf(query.getLimit());
        }
        return null;
    }

    private static LimitEdges getLimitEdges(QueryOrPipeline queryOrPipeline, DocumentSet documentSet) {
        Long limit = getLimit(queryOrPipeline);
        if (limit == null) {
            return new LimitEdges(null, null);
        }
        if (!queryOrPipeline.isPipeline()) {
            Query query = queryOrPipeline.query();
            if (query.getLimitType() == Query.LimitType.LIMIT_TO_FIRST && documentSet.size() == query.getLimit()) {
                return new LimitEdges(documentSet.getLastDocument(), null);
            }
            if (query.getLimitType() == Query.LimitType.LIMIT_TO_LAST && documentSet.size() == query.getLimit()) {
                return new LimitEdges(null, documentSet.getFirstDocument());
            }
        } else {
            if (limit.longValue() > 0 && documentSet.size() == limit.longValue()) {
                return new LimitEdges(documentSet.getLastDocument(), null);
            }
            if (limit.longValue() < 0 && documentSet.size() == (-limit.longValue())) {
                return new LimitEdges(null, documentSet.getFirstDocument());
            }
        }
        return new LimitEdges(null, null);
    }

    private static Query.LimitType getLimitType(QueryOrPipeline queryOrPipeline) {
        if (!queryOrPipeline.isPipeline()) {
            return queryOrPipeline.query().getLimitType();
        }
        Long limit = getLimit(queryOrPipeline);
        return (limit == null || limit.longValue() <= 0) ? Query.LimitType.LIMIT_TO_LAST : Query.LimitType.LIMIT_TO_FIRST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$applyChanges$0(Comparator comparator, DocumentViewChange documentViewChange, DocumentViewChange documentViewChange2) {
        int iCompare = Integer.compare(changeTypeOrder(documentViewChange), changeTypeOrder(documentViewChange2));
        return iCompare != 0 ? iCompare : comparator.compare(documentViewChange.getDocument(), documentViewChange2.getDocument());
    }

    private boolean shouldBeLimboDoc(DocumentKey documentKey) {
        Document document;
        return (this.syncedDocuments.f1709a.mo6527a(documentKey) || (document = this.documentSet.getDocument(documentKey)) == null || document.hasLocalMutations()) ? false : true;
    }

    private boolean shouldWaitForSyncedDocument(Document document, Document document2) {
        return document.hasLocalMutations() && document2.hasCommittedMutations() && !document2.hasLocalMutations();
    }

    private List<LimboDocumentChange> updateLimboDocuments() {
        if (!this.current) {
            return Collections.EMPTY_LIST;
        }
        bs1 bs1Var = this.limboDocuments;
        this.limboDocuments = DocumentKey.emptyKeySet();
        for (Document document : this.documentSet) {
            if (shouldBeLimboDoc(document.getKey())) {
                this.limboDocuments = this.limboDocuments.m1624a(document.getKey());
            }
        }
        ArrayList arrayList = new ArrayList(this.limboDocuments.f1709a.size() + bs1Var.f1709a.size());
        Iterator it = bs1Var.iterator();
        while (true) {
            as1 as1Var = (as1) it;
            if (!((Iterator) as1Var.f1074b).hasNext()) {
                break;
            }
            DocumentKey documentKey = (DocumentKey) as1Var.next();
            if (!this.limboDocuments.f1709a.mo6527a(documentKey)) {
                arrayList.add(new LimboDocumentChange(LimboDocumentChange.Type.REMOVED, documentKey));
            }
        }
        Iterator it2 = this.limboDocuments.iterator();
        while (true) {
            as1 as1Var2 = (as1) it2;
            if (!((Iterator) as1Var2.f1074b).hasNext()) {
                return arrayList;
            }
            DocumentKey documentKey2 = (DocumentKey) as1Var2.next();
            if (!bs1Var.f1709a.mo6527a(documentKey2)) {
                arrayList.add(new LimboDocumentChange(LimboDocumentChange.Type.ADDED, documentKey2));
            }
        }
    }

    public ViewChange applyChanges(DocumentChanges documentChanges, TargetChange targetChange, boolean z) {
        ViewSnapshot viewSnapshot;
        Assert.hardAssert(!documentChanges.needsRefill, "Cannot apply changes that need a refill", new Object[0]);
        DocumentSet documentSet = this.documentSet;
        this.documentSet = documentChanges.documentSet;
        this.mutatedKeys = documentChanges.mutatedKeys;
        List<DocumentViewChange> changes = documentChanges.changeSet.getChanges();
        Collections.sort(changes, new ao0(this.query.comparator(), 2));
        applyTargetChange(targetChange);
        List<LimboDocumentChange> listUpdateLimboDocuments = z ? Collections.EMPTY_LIST : updateLimboDocuments();
        ViewSnapshot.SyncState syncState = (this.limboDocuments.f1709a.size() == 0 && this.current && !z) ? ViewSnapshot.SyncState.SYNCED : ViewSnapshot.SyncState.LOCAL;
        boolean z2 = syncState != this.syncState;
        this.syncState = syncState;
        if (changes.size() != 0 || z2) {
            viewSnapshot = new ViewSnapshot(this.query, documentChanges.documentSet, documentSet, changes, syncState == ViewSnapshot.SyncState.LOCAL, documentChanges.mutatedKeys, z2, false, (targetChange == null || targetChange.getResumeToken().isEmpty()) ? false : true);
        } else {
            viewSnapshot = null;
        }
        return new ViewChange(viewSnapshot, listUpdateLimboDocuments);
    }

    public ViewChange applyOnlineStateChange(OnlineState onlineState) {
        if (!this.current || onlineState != OnlineState.OFFLINE) {
            return new ViewChange(null, Collections.EMPTY_LIST);
        }
        this.current = false;
        return applyChanges(new DocumentChanges(this.documentSet, new DocumentViewChangeSet(), this.mutatedKeys, false, null));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    public DocumentChanges computeDocChanges(yr1 yr1Var, DocumentChanges documentChanges) {
        bs1 bs1Var;
        DocumentSet documentSet;
        boolean z;
        boolean z2;
        boolean z3;
        bs1 bs1VarM1626c;
        DocumentViewChangeSet documentViewChangeSet = documentChanges != null ? documentChanges.changeSet : new DocumentViewChangeSet();
        DocumentSet documentSet2 = documentChanges != null ? documentChanges.documentSet : this.documentSet;
        bs1 bs1VarM1626c2 = documentChanges != null ? documentChanges.mutatedKeys : this.mutatedKeys;
        LimitEdges limitEdges = getLimitEdges(this.query, documentSet2);
        Document document = limitEdges.first;
        Document document2 = limitEdges.second;
        Iterator it = yr1Var.iterator();
        DocumentSet documentSetRemove = documentSet2;
        boolean z4 = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            DocumentKey documentKey = (DocumentKey) entry.getKey();
            Document document3 = documentSet2.getDocument(documentKey);
            Document document4 = this.query.matches((Document) entry.getValue()) ? (Document) entry.getValue() : null;
            if (document3 == null) {
                z = false;
            } else if (this.mutatedKeys.f1709a.mo6527a(document3.getKey())) {
                z = true;
            } else {
                z = false;
            }
            if (document4 != null) {
                if (!document4.hasLocalMutations()) {
                    z2 = this.mutatedKeys.f1709a.mo6527a(document4.getKey()) && document4.hasCommittedMutations();
                }
            }
            if (document3 == null || document4 == null) {
                if (document3 == null && document4 != null) {
                    documentViewChangeSet.addChange(DocumentViewChange.create(DocumentViewChange.Type.ADDED, document4));
                } else if (document3 == null || document4 != null) {
                    z3 = false;
                } else {
                    documentViewChangeSet.addChange(DocumentViewChange.create(DocumentViewChange.Type.REMOVED, document3));
                    if (document != null || document2 != null) {
                        z4 = true;
                    }
                }
                z3 = true;
            } else if (document3.getData().equals(document4.getData())) {
                if (z != z2) {
                    documentViewChangeSet.addChange(DocumentViewChange.create(DocumentViewChange.Type.METADATA, document4));
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else if (shouldWaitForSyncedDocument(document3, document4)) {
                z3 = false;
            } else {
                documentViewChangeSet.addChange(DocumentViewChange.create(DocumentViewChange.Type.MODIFIED, document4));
                Comparator<Document> comparator = this.query.comparator();
                if ((document != null && comparator.compare(document4, document) > 0) || (document2 != null && comparator.compare(document4, document2) < 0)) {
                    z4 = true;
                }
                z3 = true;
            }
            if (z3) {
                if (document4 != null) {
                    documentSetRemove = documentSetRemove.add(document4);
                    bs1VarM1626c = document4.hasLocalMutations() ? bs1VarM1626c2.m1624a(document4.getKey()) : bs1VarM1626c2.m1626c(document4.getKey());
                } else {
                    documentSetRemove = documentSetRemove.remove(documentKey);
                    bs1VarM1626c = bs1VarM1626c2.m1626c(documentKey);
                }
                bs1VarM1626c2 = bs1VarM1626c;
            }
        }
        Long limit = getLimit(this.query);
        if (limit == null) {
            bs1Var = bs1VarM1626c2;
            documentSet = documentSetRemove;
        } else if (this.query.isPipeline()) {
            ArrayList arrayList = new ArrayList();
            Iterator<Document> it2 = documentSetRemove.iterator();
            while (it2.hasNext()) {
                arrayList.add((MutableDocument) it2.next());
            }
            List<MutableDocument> listEvaluate$com_google_firebase_firebase_firestore = this.query.pipeline$com_google_firebase_firebase_firestore().evaluate$com_google_firebase_firebase_firestore(arrayList);
            DocumentSet documentSetEmptySet = DocumentSet.emptySet(this.query.comparator());
            Iterator<MutableDocument> it3 = listEvaluate$com_google_firebase_firebase_firestore.iterator();
            while (it3.hasNext()) {
                documentSetEmptySet = documentSetEmptySet.add(it3.next());
            }
            for (Document document5 : documentSetRemove) {
                if (!documentSetEmptySet.contains(document5.getKey())) {
                    bs1VarM1626c2 = bs1VarM1626c2.m1626c(document5.getKey());
                    documentViewChangeSet.addChange(DocumentViewChange.create(DocumentViewChange.Type.REMOVED, document5));
                }
            }
            documentSet = documentSetEmptySet;
            bs1Var = bs1VarM1626c2;
        } else {
            long jAbs = Math.abs(limit.longValue());
            Query.LimitType limitType = getLimitType(this.query);
            long size = documentSetRemove.size();
            while (true) {
                size -= jAbs;
                if (size <= 0) {
                    break;
                }
                Document lastDocument = limitType == Query.LimitType.LIMIT_TO_FIRST ? documentSetRemove.getLastDocument() : documentSetRemove.getFirstDocument();
                documentSetRemove = documentSetRemove.remove(lastDocument.getKey());
                bs1VarM1626c2 = bs1VarM1626c2.m1626c(lastDocument.getKey());
                documentViewChangeSet.addChange(DocumentViewChange.create(DocumentViewChange.Type.REMOVED, lastDocument));
                jAbs = 1;
            }
            bs1Var = bs1VarM1626c2;
            documentSet = documentSetRemove;
        }
        Assert.hardAssert(!z4 || documentChanges == null, "View was refilled using docs that themselves needed refilling.", new Object[0]);
        return new DocumentChanges(documentSet, documentViewChangeSet, bs1Var, z4, null);
    }

    public bs1 getLimboDocuments() {
        return this.limboDocuments;
    }

    public ViewSnapshot.SyncState getSyncState() {
        return this.syncState;
    }

    public bs1 getSyncedDocuments() {
        return this.syncedDocuments;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class DocumentChanges {
        final DocumentViewChangeSet changeSet;
        final DocumentSet documentSet;
        final bs1 mutatedKeys;
        private final boolean needsRefill;

        private DocumentChanges(DocumentSet documentSet, DocumentViewChangeSet documentViewChangeSet, bs1 bs1Var, boolean z) {
            this.documentSet = documentSet;
            this.changeSet = documentViewChangeSet;
            this.mutatedKeys = bs1Var;
            this.needsRefill = z;
        }

        public boolean needsRefill() {
            return this.needsRefill;
        }

        public /* synthetic */ DocumentChanges(DocumentSet documentSet, DocumentViewChangeSet documentViewChangeSet, bs1 bs1Var, boolean z, C06511 c06511) {
            this(documentSet, documentViewChangeSet, bs1Var, z);
        }
    }

    public ViewChange applyChanges(DocumentChanges documentChanges, TargetChange targetChange) {
        return applyChanges(documentChanges, targetChange, false);
    }

    public ViewChange applyChanges(DocumentChanges documentChanges) {
        return applyChanges(documentChanges, null);
    }

    public DocumentChanges computeDocChanges(yr1 yr1Var) {
        return computeDocChanges(yr1Var, null);
    }
}
