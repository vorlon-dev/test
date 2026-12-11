package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.core.PipelineUtilKt;
import com.google.firebase.firestore.core.QueryOrPipeline;
import com.google.firebase.firestore.model.DocumentCollections;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.model.SnapshotVersion;
import com.google.firebase.firestore.proto.MaybeDocument;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.BackgroundQueue;
import com.google.firebase.firestore.util.Function;
import com.google.firebase.firestore.util.Util;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p000.C0522cg;
import p000.gf4;
import p000.n32;
import p000.vc4;
import p000.yr1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class SQLiteRemoteDocumentCache implements RemoteDocumentCache {
    static final int BINDS_PER_STATEMENT = 9;
    static int SAFE_CURSOR_LIMIT = 1048576;

    /* JADX INFO: renamed from: db */
    private final SQLitePersistence f2734db;
    private final DocumentTypeBackfiller documentTypeBackfiller = new DocumentTypeBackfiller();
    private IndexManager indexManager;
    private final LocalSerializer serializer;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum DocumentType {
        NO_DOCUMENT(1),
        FOUND_DOCUMENT(2),
        UNKNOWN_DOCUMENT(3),
        INVALID_DOCUMENT(4);

        final int dbValue;

        DocumentType(int i) {
            this.dbValue = i;
        }

        public static DocumentType forMutableDocument(MutableDocument mutableDocument) {
            if (mutableDocument.isNoDocument()) {
                return NO_DOCUMENT;
            }
            if (mutableDocument.isFoundDocument()) {
                return FOUND_DOCUMENT;
            }
            if (mutableDocument.isUnknownDocument()) {
                return UNKNOWN_DOCUMENT;
            }
            Assert.hardAssert(!mutableDocument.isValidDocument(), "MutableDocument has an unknown type", new Object[0]);
            return INVALID_DOCUMENT;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class DocumentTypeBackfiller {
        private final ConcurrentHashMap<BackfillKey, DocumentType> documentTypeByBackfillKey;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static class BackfillKey {
            final String path;
            final int readTimeNanos;
            final int readTimeSeconds;

            public BackfillKey(String str, int i, int i2) {
                this.path = str;
                this.readTimeSeconds = i;
                this.readTimeNanos = i2;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BackfillKey)) {
                    return false;
                }
                BackfillKey backfillKey = (BackfillKey) obj;
                return this.readTimeSeconds == backfillKey.readTimeSeconds && this.readTimeNanos == backfillKey.readTimeNanos && Objects.equals(this.path, backfillKey.path);
            }

            public int hashCode() {
                return Objects.hash(this.path, Integer.valueOf(this.readTimeSeconds), Integer.valueOf(this.readTimeNanos));
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("DocumentTypeBackfiller.BackfillKey(path=");
                sb.append(this.path);
                sb.append(", readTimeSeconds=");
                sb.append(this.readTimeSeconds);
                sb.append(", readTimeNanos=");
                return n32.m7630f(this.readTimeNanos, ")", sb);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static class BackfillSqlInfo {
            final Object[] bindings;
            final int numDocumentsAffected;
            final String sql;

            public BackfillSqlInfo(String str, Object[] objArr, int i) {
                this.sql = str;
                this.bindings = objArr;
                this.numDocumentsAffected = i;
            }
        }

        private DocumentTypeBackfiller() {
            this.documentTypeByBackfillKey = new ConcurrentHashMap<>();
        }

        public void backfill(SQLitePersistence sQLitePersistence) {
            while (true) {
                BackfillSqlInfo backfillSqlInfoCalculateBackfillSql = calculateBackfillSql();
                if (backfillSqlInfoCalculateBackfillSql == null) {
                    return;
                } else {
                    sQLitePersistence.execute(backfillSqlInfoCalculateBackfillSql.sql, backfillSqlInfoCalculateBackfillSql.bindings);
                }
            }
        }

        public BackfillSqlInfo calculateBackfillSql() {
            if (this.documentTypeByBackfillKey.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            Iterator<BackfillKey> it = this.documentTypeByBackfillKey.keySet().iterator();
            int i = 0;
            while (it.hasNext() && arrayList.size() < 900) {
                BackfillKey next = it.next();
                DocumentType documentTypeRemove = this.documentTypeByBackfillKey.remove(next);
                if (documentTypeRemove != null) {
                    i++;
                    arrayList.add(next.path);
                    int size = arrayList.size();
                    arrayList.add(Integer.valueOf(next.readTimeSeconds));
                    int size2 = arrayList.size();
                    arrayList.add(Integer.valueOf(next.readTimeNanos));
                    int size3 = arrayList.size();
                    arrayList.add(Integer.valueOf(documentTypeRemove.dbValue));
                    int size4 = arrayList.size();
                    sb.append(" WHEN path=?");
                    sb.append(size);
                    sb.append(" AND read_time_seconds=?");
                    sb.append(size2);
                    sb.append(" AND read_time_nanos=?");
                    sb.append(size3);
                    sb.append(" THEN ?");
                    sb.append(size4);
                    if (sb2.length() > 0) {
                        sb2.append(" OR");
                    }
                    sb2.append(" (path=?");
                    sb2.append(size);
                    sb2.append(" AND read_time_seconds=?");
                    sb2.append(size2);
                    sb2.append(" AND read_time_nanos=?");
                    sb2.append(size3);
                    sb2.append(')');
                }
            }
            if (i == 0) {
                return null;
            }
            return new BackfillSqlInfo("UPDATE remote_documents SET document_type = CASE" + ((Object) sb) + " ELSE NULL END WHERE" + ((Object) sb2), arrayList.toArray(), i);
        }

        public void enqueue(String str, int i, int i2, MutableDocument mutableDocument) {
            this.documentTypeByBackfillKey.putIfAbsent(new BackfillKey(str, i, i2), DocumentType.forMutableDocument(mutableDocument));
        }
    }

    public SQLiteRemoteDocumentCache(SQLitePersistence sQLitePersistence, LocalSerializer localSerializer) {
        this.f2734db = sQLitePersistence;
        this.serializer = localSerializer;
    }

    private MutableDocument decodeMaybeDocument(byte[] bArr, int i, int i2) {
        try {
            return this.serializer.decodeMaybeDocument(MaybeDocument.parseFrom(bArr)).setReadTime(new SnapshotVersion(new gf4(i, i2)));
        } catch (InvalidProtocolBufferException e) {
            throw Assert.fail("MaybeDocument failed to parse: %s", e);
        }
    }

    private Map<DocumentKey, MutableDocument> getAll(List<ResourcePath> list, FieldIndex.IndexOffset indexOffset, int i, DocumentType documentType, Function<MutableDocument, Boolean> function, QueryContext queryContext) throws InterruptedException {
        gf4 timestamp = indexOffset.getReadTime().getTimestamp();
        DocumentKey documentKey = indexOffset.getDocumentKey();
        StringBuilder sb = new StringBuilder("SELECT CASE WHEN LENGTH(contents) <= ");
        sb.append(SAFE_CURSOR_LIMIT);
        sb.append(" THEN contents ELSE NULL END, read_time_seconds, read_time_nanos, document_type, path, LENGTH(contents) FROM remote_documents WHERE path >= ? AND path < ? AND path_length = ? ");
        StringBuilder sbRepeatSequence = Util.repeatSequence(vc4.m10665r(sb, documentType == null ? "" : " AND (document_type IS NULL OR document_type = ?) ", "AND (read_time_seconds > ? OR ( read_time_seconds = ? AND read_time_nanos > ?) OR ( read_time_seconds = ? AND read_time_nanos = ? and path > ?)) "), list.size(), " UNION ");
        sbRepeatSequence.append("ORDER BY read_time_seconds, read_time_nanos, path LIMIT ?");
        int i2 = 0;
        Object[] objArr = new Object[(list.size() * ((documentType != null ? 1 : 0) + 9)) + 1];
        for (ResourcePath resourcePath : list) {
            String strEncode = EncodedPath.encode(resourcePath);
            objArr[i2] = strEncode;
            objArr[i2 + 1] = EncodedPath.prefixSuccessor(strEncode);
            int i3 = i2 + 3;
            objArr[i2 + 2] = Integer.valueOf(resourcePath.length() + 1);
            if (documentType != null) {
                objArr[i3] = Integer.valueOf(documentType.dbValue);
                i3 = i2 + 4;
            }
            objArr[i3] = Long.valueOf(timestamp.f5846a);
            objArr[i3 + 1] = Long.valueOf(timestamp.f5846a);
            objArr[i3 + 2] = Integer.valueOf(timestamp.f5847b);
            objArr[i3 + 3] = Long.valueOf(timestamp.f5846a);
            objArr[i3 + 4] = Integer.valueOf(timestamp.f5847b);
            objArr[i3 + 5] = EncodedPath.encode(documentKey.getPath());
            i2 = i3 + 6;
        }
        objArr[i2] = Integer.valueOf(i);
        BackgroundQueue backgroundQueue = new BackgroundQueue();
        HashMap map = new HashMap();
        int iForEach = this.f2734db.query(sbRepeatSequence.toString()).binding(objArr).forEach(new C0675k(this, backgroundQueue, map, function, 1));
        if (queryContext != null) {
            queryContext.incrementDocumentReadCount(iForEach);
        }
        backgroundQueue.drain();
        this.documentTypeBackfiller.backfill(this.f2734db);
        synchronized (map) {
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$fetchMassiveDocumentInChunks$1(Cursor cursor) {
        return cursor.getBlob(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAll$0(BackgroundQueue backgroundQueue, Map map, Cursor cursor) {
        byte[] blob = cursor.getBlob(0);
        int i = cursor.getInt(5);
        if (blob == null && i > 0) {
            blob = fetchMassiveDocumentInChunks(this.f2734db, cursor.getString(4), i, SAFE_CURSOR_LIMIT);
        }
        processRowInBackground(backgroundQueue, map, cursor, blob, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAll$2(BackgroundQueue backgroundQueue, Map map, Function function, Cursor cursor) {
        byte[] blob = cursor.getBlob(0);
        int i = cursor.getInt(5);
        if (blob == null && i > 0) {
            blob = fetchMassiveDocumentInChunks(this.f2734db, cursor.getString(4), i, SAFE_CURSOR_LIMIT);
        }
        processRowInBackground(backgroundQueue, map, cursor, blob, function);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$getDocumentsMatchingQuery$4(QueryOrPipeline queryOrPipeline, Set set, MutableDocument mutableDocument) {
        return Boolean.valueOf(queryOrPipeline.matches(mutableDocument) || set.contains(mutableDocument.getKey()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processRowInBackground$3(byte[] bArr, int i, int i2, boolean z, String str, Function function, Map map) {
        MutableDocument mutableDocumentDecodeMaybeDocument = decodeMaybeDocument(bArr, i, i2);
        if (z) {
            this.documentTypeBackfiller.enqueue(str, i, i2, mutableDocumentDecodeMaybeDocument);
        }
        if (function == null || ((Boolean) function.apply(mutableDocumentDecodeMaybeDocument)).booleanValue()) {
            synchronized (map) {
                map.put(mutableDocumentDecodeMaybeDocument.getKey(), mutableDocumentDecodeMaybeDocument);
            }
        }
    }

    private void processRowInBackground(BackgroundQueue backgroundQueue, final Map<DocumentKey, MutableDocument> map, Cursor cursor, final byte[] bArr, final Function<MutableDocument, Boolean> function) {
        final int i = cursor.getInt(1);
        final int i2 = cursor.getInt(2);
        final boolean zIsNull = cursor.isNull(3);
        final String string = cursor.getString(4);
        Runnable runnable = new Runnable() { // from class: com.google.firebase.firestore.local.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f2779a.lambda$processRowInBackground$3(bArr, i, i2, zIsNull, string, function, map);
            }
        };
        if (cursor.isFirst() && cursor.isLast()) {
            runnable.run();
        } else {
            backgroundQueue.submit(runnable);
        }
    }

    @Override // com.google.firebase.firestore.local.RemoteDocumentCache
    public void add(MutableDocument mutableDocument, SnapshotVersion snapshotVersion) {
        Assert.hardAssert(!snapshotVersion.equals(SnapshotVersion.NONE), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        DocumentKey key = mutableDocument.getKey();
        gf4 timestamp = snapshotVersion.getTimestamp();
        this.f2734db.execute("INSERT OR REPLACE INTO remote_documents (path, path_length, read_time_seconds, read_time_nanos, document_type, contents) VALUES (?, ?, ?, ?, ?, ?)", EncodedPath.encode(key.getPath()), Integer.valueOf(key.getPath().length()), Long.valueOf(timestamp.f5846a), Integer.valueOf(timestamp.f5847b), Integer.valueOf(DocumentType.forMutableDocument(mutableDocument).dbValue), this.serializer.encodeMaybeDocument(mutableDocument).toByteArray());
        this.indexManager.addToCollectionParentIndex(mutableDocument.getKey().getCollectionPath());
    }

    public byte[] fetchMassiveDocumentInChunks(SQLitePersistence sQLitePersistence, String str, int i, int i2) {
        byte[] bArr = new byte[i];
        int length = 1;
        int length2 = 0;
        while (length <= i) {
            byte[] bArr2 = (byte[]) sQLitePersistence.query("SELECT SUBSTR(contents, ?, ?) FROM remote_documents WHERE path = ?").binding(Integer.valueOf(length), Integer.valueOf(i2), str).firstValue(new C0676l(2));
            if (bArr2 == null || bArr2.length <= 0) {
                C0522cg.m1953m(n32.m7632h("Failed to fetch chunk for massive document at path: ", str));
                return null;
            }
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
            length += bArr2.length;
        }
        if (length2 == i) {
            return bArr;
        }
        StringBuilder sb = new StringBuilder("Failed to fetch all chunks for massive document at path: ");
        sb.append(str);
        sb.append(". Expected ");
        sb.append(i);
        sb.append(" bytes, but read ");
        C0522cg.m1953m(n32.m7630f(length2, " bytes.", sb));
        return null;
    }

    @Override // com.google.firebase.firestore.local.RemoteDocumentCache
    public MutableDocument get(DocumentKey documentKey) {
        return getAll(Collections.singletonList(documentKey)).get(documentKey);
    }

    @Override // com.google.firebase.firestore.local.RemoteDocumentCache
    public Map<DocumentKey, MutableDocument> getDocumentsMatchingQuery(QueryOrPipeline queryOrPipeline, FieldIndex.IndexOffset indexOffset, Set<DocumentKey> set, QueryContext queryContext) {
        ResourcePath resourcePathFromString;
        ResourcePath resourcePath = ResourcePath.EMPTY;
        int i = 1;
        if (queryOrPipeline.isQuery()) {
            resourcePathFromString = queryOrPipeline.query().getPath();
        } else {
            String pipelineCollection = PipelineUtilKt.getPipelineCollection(queryOrPipeline.pipeline$com_google_firebase_firebase_firestore());
            Assert.hardAssert(pipelineCollection != null, "SQLiteRemoteDocumentCache.getDocumentsMatchingQuery receives pipeline without collection source.", new Object[0]);
            resourcePathFromString = ResourcePath.fromString(pipelineCollection);
        }
        return getAll(Collections.singletonList(resourcePathFromString), indexOffset, Integer.MAX_VALUE, DocumentType.FOUND_DOCUMENT, new C0670f(i, queryOrPipeline, set), queryContext);
    }

    @Override // com.google.firebase.firestore.local.RemoteDocumentCache
    public void removeAll(Collection<DocumentKey> collection) {
        if (collection.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        yr1 yr1VarEmptyDocumentMap = DocumentCollections.emptyDocumentMap();
        for (DocumentKey documentKey : collection) {
            arrayList.add(EncodedPath.encode(documentKey.getPath()));
            yr1VarEmptyDocumentMap = yr1VarEmptyDocumentMap.mo6534h(documentKey, MutableDocument.newNoDocument(documentKey, SnapshotVersion.NONE));
        }
        SQLitePersistence.LongQuery longQuery = new SQLitePersistence.LongQuery(this.f2734db, "DELETE FROM remote_documents WHERE path IN (", arrayList, ")");
        while (longQuery.hasMoreSubqueries()) {
            longQuery.executeNextSubquery();
        }
        this.indexManager.updateIndexEntries(yr1VarEmptyDocumentMap);
    }

    @Override // com.google.firebase.firestore.local.RemoteDocumentCache
    public void setIndexManager(IndexManager indexManager) {
        this.indexManager = indexManager;
    }

    @Override // com.google.firebase.firestore.local.RemoteDocumentCache
    public Map<DocumentKey, MutableDocument> getDocumentsMatchingQuery(QueryOrPipeline queryOrPipeline, FieldIndex.IndexOffset indexOffset, Set<DocumentKey> set) {
        return getDocumentsMatchingQuery(queryOrPipeline, indexOffset, set, null);
    }

    @Override // com.google.firebase.firestore.local.RemoteDocumentCache
    public Map<DocumentKey, MutableDocument> getAll(String str, FieldIndex.IndexOffset indexOffset, int i) {
        List<ResourcePath> collectionParents = this.indexManager.getCollectionParents(str);
        ArrayList arrayList = new ArrayList(collectionParents.size());
        Iterator<ResourcePath> it = collectionParents.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().append(str));
        }
        if (arrayList.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        if (arrayList.size() * 9 < 900) {
            return getAll(arrayList, indexOffset, i, null);
        }
        HashMap map = new HashMap();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            int i3 = i2 + 100;
            map.putAll(getAll(arrayList.subList(i2, Math.min(arrayList.size(), i3)), indexOffset, i, null));
            i2 = i3;
        }
        return Util.firstNEntries(map, i, FieldIndex.IndexOffset.DOCUMENT_COMPARATOR);
    }

    @Override // com.google.firebase.firestore.local.RemoteDocumentCache
    public Map<DocumentKey, MutableDocument> getAll(Iterable<DocumentKey> iterable) throws InterruptedException {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (DocumentKey documentKey : iterable) {
            arrayList.add(EncodedPath.encode(documentKey.getPath()));
            map.put(documentKey, MutableDocument.newInvalidDocument(documentKey));
        }
        SQLitePersistence.LongQuery longQuery = new SQLitePersistence.LongQuery(this.f2734db, n32.m7630f(SAFE_CURSOR_LIMIT, " THEN contents ELSE NULL END, read_time_seconds, read_time_nanos, document_type, path, LENGTH(contents) FROM remote_documents WHERE path IN (", new StringBuilder("SELECT CASE WHEN LENGTH(contents) <= ")), arrayList, ") ORDER BY path");
        BackgroundQueue backgroundQueue = new BackgroundQueue();
        while (longQuery.hasMoreSubqueries()) {
            longQuery.performNextSubquery().forEach(new C0673i(this, backgroundQueue, map, 2));
        }
        backgroundQueue.drain();
        this.documentTypeBackfiller.backfill(this.f2734db);
        synchronized (map) {
        }
        return map;
    }

    private Map<DocumentKey, MutableDocument> getAll(List<ResourcePath> list, FieldIndex.IndexOffset indexOffset, int i, Function<MutableDocument, Boolean> function) {
        return getAll(list, indexOffset, i, null, function, null);
    }
}
