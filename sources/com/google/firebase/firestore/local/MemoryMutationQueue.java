package com.google.firebase.firestore.local;

import com.google.firebase.firestore.auth.User;
import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.model.mutation.Mutation;
import com.google.firebase.firestore.model.mutation.MutationBatch;
import com.google.firebase.firestore.remote.WriteStream;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.Preconditions;
import com.google.protobuf.ByteString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000.C2955we;
import p000.as1;
import p000.bs1;
import p000.gf4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class MemoryMutationQueue implements MutationQueue {
    private final MemoryIndexManager indexManager;
    private final MemoryPersistence persistence;
    private final List<MutationBatch> queue = new ArrayList();
    private bs1 batchesByDocumentKey = new bs1(DocumentReference.BY_KEY, Collections.EMPTY_LIST);
    private int nextBatchId = 1;
    private ByteString lastStreamToken = WriteStream.EMPTY_STREAM_TOKEN;

    public MemoryMutationQueue(MemoryPersistence memoryPersistence, User user) {
        this.persistence = memoryPersistence;
        this.indexManager = memoryPersistence.getIndexManager(user);
    }

    private int indexOfBatchId(int i) {
        if (this.queue.isEmpty()) {
            return 0;
        }
        return i - this.queue.get(0).getBatchId();
    }

    private int indexOfExistingBatchId(int i, String str) {
        int iIndexOfBatchId = indexOfBatchId(i);
        Assert.hardAssert(iIndexOfBatchId >= 0 && iIndexOfBatchId < this.queue.size(), "Batches must exist to be %s", str);
        return iIndexOfBatchId;
    }

    private List<MutationBatch> lookupMutationBatches(bs1 bs1Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = bs1Var.iterator();
        while (true) {
            as1 as1Var = (as1) it;
            if (!((Iterator) as1Var.f1074b).hasNext()) {
                return arrayList;
            }
            MutationBatch mutationBatchLookupMutationBatch = lookupMutationBatch(((Integer) as1Var.next()).intValue());
            if (mutationBatchLookupMutationBatch != null) {
                arrayList.add(mutationBatchLookupMutationBatch);
            }
        }
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public void acknowledgeBatch(MutationBatch mutationBatch, ByteString byteString) {
        int batchId = mutationBatch.getBatchId();
        int iIndexOfExistingBatchId = indexOfExistingBatchId(batchId, "acknowledged");
        Assert.hardAssert(iIndexOfExistingBatchId == 0, "Can only acknowledge the first batch in the mutation queue", new Object[0]);
        MutationBatch mutationBatch2 = this.queue.get(iIndexOfExistingBatchId);
        Assert.hardAssert(batchId == mutationBatch2.getBatchId(), "Queue ordering failure: expected batch %d, got batch %d", Integer.valueOf(batchId), Integer.valueOf(mutationBatch2.getBatchId()));
        this.lastStreamToken = (ByteString) Preconditions.checkNotNull(byteString);
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public MutationBatch addMutationBatch(gf4 gf4Var, List<Mutation> list, List<Mutation> list2) {
        Assert.hardAssert(!list2.isEmpty(), "Mutation batches should not be empty", new Object[0]);
        int i = this.nextBatchId;
        this.nextBatchId = i + 1;
        int size = this.queue.size();
        if (size > 0) {
            Assert.hardAssert(this.queue.get(size - 1).getBatchId() < i, "Mutation batchIds must be monotonically increasing order", new Object[0]);
        }
        MutationBatch mutationBatch = new MutationBatch(i, gf4Var, list, list2);
        this.queue.add(mutationBatch);
        for (Mutation mutation : list2) {
            this.batchesByDocumentKey = this.batchesByDocumentKey.m1624a(new DocumentReference(mutation.getKey(), i));
            this.indexManager.addToCollectionParentIndex(mutation.getKey().getCollectionPath());
        }
        return mutationBatch;
    }

    public boolean containsKey(DocumentKey documentKey) {
        as1 as1VarM1625b = this.batchesByDocumentKey.m1625b(new DocumentReference(documentKey, 0));
        if (((Iterator) as1VarM1625b.f1074b).hasNext()) {
            return ((DocumentReference) as1VarM1625b.next()).getKey().equals(documentKey);
        }
        return false;
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public List<MutationBatch> getAllMutationBatches() {
        return Collections.unmodifiableList(this.queue);
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public List<MutationBatch> getAllMutationBatchesAffectingDocumentKey(DocumentKey documentKey) {
        DocumentReference documentReference = new DocumentReference(documentKey, 0);
        ArrayList arrayList = new ArrayList();
        as1 as1VarM1625b = this.batchesByDocumentKey.m1625b(documentReference);
        while (((Iterator) as1VarM1625b.f1074b).hasNext()) {
            DocumentReference documentReference2 = (DocumentReference) as1VarM1625b.next();
            if (!documentKey.equals(documentReference2.getKey())) {
                break;
            }
            MutationBatch mutationBatchLookupMutationBatch = lookupMutationBatch(documentReference2.getId());
            Assert.hardAssert(mutationBatchLookupMutationBatch != null, "Batches in the index must exist in the main table", new Object[0]);
            arrayList.add(mutationBatchLookupMutationBatch);
        }
        return arrayList;
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public List<MutationBatch> getAllMutationBatchesAffectingDocumentKeys(Iterable<DocumentKey> iterable) {
        bs1 bs1Var = new bs1(new C2955we(15), Collections.EMPTY_LIST);
        for (DocumentKey documentKey : iterable) {
            as1 as1VarM1625b = this.batchesByDocumentKey.m1625b(new DocumentReference(documentKey, 0));
            while (((Iterator) as1VarM1625b.f1074b).hasNext()) {
                DocumentReference documentReference = (DocumentReference) as1VarM1625b.next();
                if (!documentKey.equals(documentReference.getKey())) {
                    break;
                }
                bs1Var = bs1Var.m1624a(Integer.valueOf(documentReference.getId()));
            }
        }
        return lookupMutationBatches(bs1Var);
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public List<MutationBatch> getAllMutationBatchesAffectingQuery(Query query) {
        Assert.hardAssert(!query.isCollectionGroupQuery(), "CollectionGroup queries should be handled in LocalDocumentsView", new Object[0]);
        ResourcePath path = query.getPath();
        int length = path.length() + 1;
        DocumentReference documentReference = new DocumentReference(DocumentKey.fromPath(!DocumentKey.isDocumentKey(path) ? path.append("") : path), 0);
        bs1 bs1Var = new bs1(new C2955we(15), Collections.EMPTY_LIST);
        as1 as1VarM1625b = this.batchesByDocumentKey.m1625b(documentReference);
        while (((Iterator) as1VarM1625b.f1074b).hasNext()) {
            DocumentReference documentReference2 = (DocumentReference) as1VarM1625b.next();
            ResourcePath path2 = documentReference2.getKey().getPath();
            if (!path.isPrefixOf(path2)) {
                break;
            }
            if (path2.length() == length) {
                bs1Var = bs1Var.m1624a(Integer.valueOf(documentReference2.getId()));
            }
        }
        return lookupMutationBatches(bs1Var);
    }

    public long getByteSize(LocalSerializer localSerializer) {
        Iterator<MutationBatch> it = this.queue.iterator();
        long serializedSize = 0;
        while (it.hasNext()) {
            serializedSize += (long) localSerializer.encodeMutationBatch(it.next()).getSerializedSize();
        }
        return serializedSize;
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public int getHighestUnacknowledgedBatchId() {
        if (this.queue.isEmpty()) {
            return -1;
        }
        return this.nextBatchId - 1;
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public ByteString getLastStreamToken() {
        return this.lastStreamToken;
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public MutationBatch getNextMutationBatchAfterBatchId(int i) {
        int iIndexOfBatchId = indexOfBatchId(i + 1);
        if (iIndexOfBatchId < 0) {
            iIndexOfBatchId = 0;
        }
        if (this.queue.size() > iIndexOfBatchId) {
            return this.queue.get(iIndexOfBatchId);
        }
        return null;
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public MutationBatch lookupMutationBatch(int i) {
        int iIndexOfBatchId = indexOfBatchId(i);
        if (iIndexOfBatchId < 0 || iIndexOfBatchId >= this.queue.size()) {
            return null;
        }
        MutationBatch mutationBatch = this.queue.get(iIndexOfBatchId);
        Assert.hardAssert(mutationBatch.getBatchId() == i, "If found batch must match", new Object[0]);
        return mutationBatch;
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public void performConsistencyCheck() {
        if (this.queue.isEmpty()) {
            Assert.hardAssert(this.batchesByDocumentKey.f1709a.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty.", new Object[0]);
        }
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public void removeMutationBatch(MutationBatch mutationBatch) {
        Assert.hardAssert(indexOfExistingBatchId(mutationBatch.getBatchId(), "removed") == 0, "Can only remove the first entry of the mutation queue", new Object[0]);
        this.queue.remove(0);
        bs1 bs1VarM1626c = this.batchesByDocumentKey;
        Iterator<Mutation> it = mutationBatch.getMutations().iterator();
        while (it.hasNext()) {
            DocumentKey key = it.next().getKey();
            this.persistence.getReferenceDelegate().removeMutationReference(key);
            bs1VarM1626c = bs1VarM1626c.m1626c(new DocumentReference(key, mutationBatch.getBatchId()));
        }
        this.batchesByDocumentKey = bs1VarM1626c;
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public void setLastStreamToken(ByteString byteString) {
        this.lastStreamToken = (ByteString) Preconditions.checkNotNull(byteString);
    }

    @Override // com.google.firebase.firestore.local.MutationQueue
    public void start() {
        if (isEmpty()) {
            this.nextBatchId = 1;
        }
    }
}
