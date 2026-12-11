package com.google.firebase.firestore.local;

import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.core.PipelineSourceType;
import com.google.firebase.firestore.core.PipelineUtilKt;
import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.core.QueryOrPipeline;
import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentCollections;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.model.mutation.FieldMask;
import com.google.firebase.firestore.model.mutation.Mutation;
import com.google.firebase.firestore.model.mutation.MutationBatch;
import com.google.firebase.firestore.model.mutation.Overlay;
import com.google.firebase.firestore.model.mutation.PatchMutation;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.Function;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import p000.C2450l7;
import p000.a73;
import p000.gf4;
import p000.yr1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class LocalDocumentsView {
    private final DocumentOverlayCache documentOverlayCache;
    private final IndexManager indexManager;
    private final MutationQueue mutationQueue;
    private final RemoteDocumentCache remoteDocumentCache;

    /* JADX INFO: renamed from: com.google.firebase.firestore.local.LocalDocumentsView$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C06561 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$core$PipelineSourceType;

        static {
            int[] iArr = new int[PipelineSourceType.values().length];
            $SwitchMap$com$google$firebase$firestore$core$PipelineSourceType = iArr;
            try {
                iArr[PipelineSourceType.COLLECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$core$PipelineSourceType[PipelineSourceType.DOCUMENTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public LocalDocumentsView(RemoteDocumentCache remoteDocumentCache, MutationQueue mutationQueue, DocumentOverlayCache documentOverlayCache, IndexManager indexManager) {
        this.remoteDocumentCache = remoteDocumentCache;
        this.mutationQueue = mutationQueue;
        this.documentOverlayCache = documentOverlayCache;
        this.indexManager = indexManager;
    }

    private Map<DocumentKey, OverlayedDocument> computeViews(Map<DocumentKey, MutableDocument> map, Map<DocumentKey, Overlay> map2, Set<DocumentKey> set) {
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        for (MutableDocument mutableDocument : map.values()) {
            Overlay overlay = map2.get(mutableDocument.getKey());
            if (set.contains(mutableDocument.getKey()) && (overlay == null || (overlay.getMutation() instanceof PatchMutation))) {
                map3.put(mutableDocument.getKey(), mutableDocument);
            } else if (overlay != null) {
                map4.put(mutableDocument.getKey(), overlay.getMutation().getFieldMask());
                overlay.getMutation().applyToLocalView(mutableDocument, overlay.getMutation().getFieldMask(), gf4.m4154b());
            } else {
                map4.put(mutableDocument.getKey(), FieldMask.EMPTY);
            }
        }
        map4.putAll(recalculateAndSaveOverlays(map3));
        HashMap map5 = new HashMap();
        for (Map.Entry<DocumentKey, MutableDocument> entry : map.entrySet()) {
            map5.put(entry.getKey(), new OverlayedDocument(entry.getValue(), (FieldMask) map4.get(entry.getKey())));
        }
        return map5;
    }

    private MutableDocument getBaseDocument(DocumentKey documentKey, Overlay overlay) {
        return (overlay == null || (overlay.getMutation() instanceof PatchMutation)) ? this.remoteDocumentCache.get(documentKey) : MutableDocument.newInvalidDocument(documentKey);
    }

    private yr1 getDocumentsMatchingCollectionGroupQuery(Query query, FieldIndex.IndexOffset indexOffset, QueryContext queryContext) {
        Assert.hardAssert(query.getPath().isEmpty(), "Currently we only support collection group queries at the root.", new Object[0]);
        String collectionGroup = query.getCollectionGroup();
        yr1 yr1VarEmptyDocumentMap = DocumentCollections.emptyDocumentMap();
        Iterator<ResourcePath> it = this.indexManager.getCollectionParents(collectionGroup).iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : getDocumentsMatchingCollectionQuery(query.asCollectionQueryAtPath(it.next().append(collectionGroup)), indexOffset, queryContext)) {
                yr1VarEmptyDocumentMap = yr1VarEmptyDocumentMap.mo6534h((DocumentKey) entry.getKey(), (Document) entry.getValue());
            }
        }
        return yr1VarEmptyDocumentMap;
    }

    private yr1 getDocumentsMatchingCollectionQuery(Query query, FieldIndex.IndexOffset indexOffset, QueryContext queryContext) {
        Map<DocumentKey, Overlay> overlays = this.documentOverlayCache.getOverlays(query.getPath(), indexOffset.getLargestBatchId());
        return retrieveMatchingLocalDocuments(overlays, this.remoteDocumentCache.getDocumentsMatchingQuery(new QueryOrPipeline.QueryWrapper(query), indexOffset, overlays.keySet(), queryContext), new C2450l7(query, 4));
    }

    private yr1 getDocumentsMatchingDocumentQuery(ResourcePath resourcePath) {
        yr1 yr1VarEmptyDocumentMap = DocumentCollections.emptyDocumentMap();
        Document document = getDocument(DocumentKey.fromPath(resourcePath));
        return document.isFoundDocument() ? yr1VarEmptyDocumentMap.mo6534h(document.getKey(), document) : yr1VarEmptyDocumentMap;
    }

    private yr1 getDocumentsMatchingPipeline(QueryOrPipeline queryOrPipeline, FieldIndex.IndexOffset indexOffset, QueryContext queryContext) {
        Map<DocumentKey, MutableDocument> documentsMatchingQuery;
        RealtimePipeline realtimePipelinePipeline$com_google_firebase_firebase_firestore = queryOrPipeline.pipeline$com_google_firebase_firebase_firestore();
        if (PipelineUtilKt.getPipelineSourceType(realtimePipelinePipeline$com_google_firebase_firebase_firestore) == PipelineSourceType.COLLECTION_GROUP) {
            String pipelineCollectionGroup = PipelineUtilKt.getPipelineCollectionGroup(realtimePipelinePipeline$com_google_firebase_firebase_firestore);
            Assert.hardAssert(pipelineCollectionGroup != null, "Pipeline source type is COLLECTION_GROUP but is missing", new Object[0]);
            yr1 yr1VarEmptyDocumentMap = DocumentCollections.emptyDocumentMap();
            Iterator<ResourcePath> it = this.indexManager.getCollectionParents(pipelineCollectionGroup).iterator();
            while (it.hasNext()) {
                for (Map.Entry entry : getDocumentsMatchingPipeline(new QueryOrPipeline.PipelineWrapper(PipelineUtilKt.asCollectionPipelineAtPath(realtimePipelinePipeline$com_google_firebase_firebase_firestore, it.next().append(pipelineCollectionGroup))), indexOffset, queryContext)) {
                    yr1VarEmptyDocumentMap = yr1VarEmptyDocumentMap.mo6534h((DocumentKey) entry.getKey(), (Document) entry.getValue());
                }
            }
            return yr1VarEmptyDocumentMap;
        }
        Map<DocumentKey, Overlay> overlaysForPipeline = getOverlaysForPipeline(realtimePipelinePipeline$com_google_firebase_firebase_firestore, indexOffset.getLargestBatchId());
        int i = C06561.$SwitchMap$com$google$firebase$firestore$core$PipelineSourceType[PipelineUtilKt.getPipelineSourceType(realtimePipelinePipeline$com_google_firebase_firebase_firestore).ordinal()];
        if (i == 1) {
            documentsMatchingQuery = this.remoteDocumentCache.getDocumentsMatchingQuery(queryOrPipeline, indexOffset, overlaysForPipeline.keySet(), queryContext);
        } else {
            if (i != 2) {
                a73.m208s(realtimePipelinePipeline$com_google_firebase_firebase_firestore, "Invalid pipeline source to execute offline: ");
                return null;
            }
            List listAsList = Arrays.asList(PipelineUtilKt.getPipelineDocuments(realtimePipelinePipeline$com_google_firebase_firebase_firestore));
            HashSet hashSet = new HashSet();
            Iterator it2 = listAsList.iterator();
            while (it2.hasNext()) {
                hashSet.add(DocumentKey.fromPathString((String) it2.next()));
            }
            documentsMatchingQuery = this.remoteDocumentCache.getAll(hashSet);
        }
        Objects.requireNonNull(realtimePipelinePipeline$com_google_firebase_firebase_firestore);
        return retrieveMatchingLocalDocuments(overlaysForPipeline, documentsMatchingQuery, new C2450l7(realtimePipelinePipeline$com_google_firebase_firebase_firestore, 5));
    }

    private Map<DocumentKey, Overlay> getOverlaysForPipeline(RealtimePipeline realtimePipeline, int i) {
        int i2 = C06561.$SwitchMap$com$google$firebase$firestore$core$PipelineSourceType[PipelineUtilKt.getPipelineSourceType(realtimePipeline).ordinal()];
        if (i2 == 1) {
            String pipelineCollection = PipelineUtilKt.getPipelineCollection(realtimePipeline);
            Assert.hardAssert(pipelineCollection != null, "Pipeline source type is COLLECTION but is missing", new Object[0]);
            return this.documentOverlayCache.getOverlays(ResourcePath.fromString(pipelineCollection), i);
        }
        if (i2 != 2) {
            a73.m208s(realtimePipeline, "GetOverlaysForPipeline: Unrecognized pipeline source type for pipeline ");
            return null;
        }
        List listAsList = Arrays.asList(PipelineUtilKt.getPipelineDocuments(realtimePipeline));
        Assert.hardAssert(listAsList != null, "Pipeline source type is DOCUMENTS but is missing", new Object[0]);
        TreeSet treeSet = new TreeSet();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            treeSet.add(DocumentKey.fromPathString((String) it.next()));
        }
        return this.documentOverlayCache.getOverlays(treeSet);
    }

    private void populateOverlays(Map<DocumentKey, Overlay> map, Set<DocumentKey> set) {
        TreeSet treeSet = new TreeSet();
        for (DocumentKey documentKey : set) {
            if (!map.containsKey(documentKey)) {
                treeSet.add(documentKey);
            }
        }
        map.putAll(this.documentOverlayCache.getOverlays(treeSet));
    }

    private Map<DocumentKey, FieldMask> recalculateAndSaveOverlays(Map<DocumentKey, MutableDocument> map) {
        List<MutationBatch> allMutationBatchesAffectingDocumentKeys = this.mutationQueue.getAllMutationBatchesAffectingDocumentKeys(map.keySet());
        HashMap map2 = new HashMap();
        TreeMap treeMap = new TreeMap();
        for (MutationBatch mutationBatch : allMutationBatchesAffectingDocumentKeys) {
            for (DocumentKey documentKey : mutationBatch.getKeys()) {
                MutableDocument mutableDocument = map.get(documentKey);
                if (mutableDocument != null) {
                    map2.put(documentKey, mutationBatch.applyToLocalView(mutableDocument, map2.containsKey(documentKey) ? (FieldMask) map2.get(documentKey) : FieldMask.EMPTY));
                    int batchId = mutationBatch.getBatchId();
                    if (!treeMap.containsKey(Integer.valueOf(batchId))) {
                        treeMap.put(Integer.valueOf(batchId), new HashSet());
                    }
                    ((Set) treeMap.get(Integer.valueOf(batchId))).add(documentKey);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : treeMap.descendingMap().entrySet()) {
            HashMap map3 = new HashMap();
            for (DocumentKey documentKey2 : (Set) entry.getValue()) {
                if (!hashSet.contains(documentKey2)) {
                    Mutation mutationCalculateOverlayMutation = Mutation.calculateOverlayMutation(map.get(documentKey2), (FieldMask) map2.get(documentKey2));
                    if (mutationCalculateOverlayMutation != null) {
                        map3.put(documentKey2, mutationCalculateOverlayMutation);
                    }
                    hashSet.add(documentKey2);
                }
            }
            this.documentOverlayCache.saveOverlays(((Integer) entry.getKey()).intValue(), map3);
        }
        return map2;
    }

    private yr1 retrieveMatchingLocalDocuments(Map<DocumentKey, Overlay> map, Map<DocumentKey, MutableDocument> map2, Function<Document, Boolean> function) {
        for (Map.Entry<DocumentKey, Overlay> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey())) {
                map2.put(entry.getKey(), MutableDocument.newInvalidDocument(entry.getKey()));
            }
        }
        yr1 yr1VarEmptyDocumentMap = DocumentCollections.emptyDocumentMap();
        for (Map.Entry<DocumentKey, MutableDocument> entry2 : map2.entrySet()) {
            Overlay overlay = map.get(entry2.getKey());
            if (overlay != null) {
                overlay.getMutation().applyToLocalView(entry2.getValue(), FieldMask.EMPTY, gf4.m4154b());
            }
            if (function.apply(entry2.getValue()).booleanValue()) {
                yr1VarEmptyDocumentMap = yr1VarEmptyDocumentMap.mo6534h(entry2.getKey(), entry2.getValue());
            }
        }
        return yr1VarEmptyDocumentMap;
    }

    public Document getDocument(DocumentKey documentKey) {
        Overlay overlay = this.documentOverlayCache.getOverlay(documentKey);
        MutableDocument baseDocument = getBaseDocument(documentKey, overlay);
        if (overlay != null) {
            overlay.getMutation().applyToLocalView(baseDocument, FieldMask.EMPTY, gf4.m4154b());
        }
        return baseDocument;
    }

    public DocumentOverlayCache getDocumentOverlayCache() {
        return this.documentOverlayCache;
    }

    public yr1 getDocuments(Iterable<DocumentKey> iterable) {
        return getLocalViewOfDocuments(this.remoteDocumentCache.getAll(iterable), new HashSet());
    }

    public yr1 getDocumentsMatchingQuery(QueryOrPipeline queryOrPipeline, FieldIndex.IndexOffset indexOffset, QueryContext queryContext) {
        if (!queryOrPipeline.isQuery()) {
            return getDocumentsMatchingPipeline(queryOrPipeline, indexOffset, queryContext);
        }
        if (queryOrPipeline.query().isDocumentQuery()) {
            return getDocumentsMatchingDocumentQuery(queryOrPipeline.query().getPath());
        }
        return queryOrPipeline.query().isCollectionGroupQuery() ? getDocumentsMatchingCollectionGroupQuery(queryOrPipeline.query(), indexOffset, queryContext) : getDocumentsMatchingCollectionQuery(queryOrPipeline.query(), indexOffset, queryContext);
    }

    public yr1 getLocalViewOfDocuments(Map<DocumentKey, MutableDocument> map, Set<DocumentKey> set) {
        HashMap map2 = new HashMap();
        populateOverlays(map2, map.keySet());
        yr1 yr1VarEmptyDocumentMap = DocumentCollections.emptyDocumentMap();
        for (Map.Entry<DocumentKey, OverlayedDocument> entry : computeViews(map, map2, set).entrySet()) {
            yr1VarEmptyDocumentMap = yr1VarEmptyDocumentMap.mo6534h(entry.getKey(), entry.getValue().getDocument());
        }
        return yr1VarEmptyDocumentMap;
    }

    public MutationQueue getMutationQueue() {
        return this.mutationQueue;
    }

    public LocalDocumentsResult getNextDocuments(String str, FieldIndex.IndexOffset indexOffset, int i) {
        Map<DocumentKey, MutableDocument> all = this.remoteDocumentCache.getAll(str, indexOffset, i);
        Map<DocumentKey, Overlay> overlays = i - all.size() > 0 ? this.documentOverlayCache.getOverlays(str, indexOffset.getLargestBatchId(), i - all.size()) : new HashMap<>();
        int iMax = -1;
        for (Overlay overlay : overlays.values()) {
            if (!all.containsKey(overlay.getKey())) {
                all.put(overlay.getKey(), getBaseDocument(overlay.getKey(), overlay));
            }
            iMax = Math.max(iMax, overlay.getLargestBatchId());
        }
        populateOverlays(overlays, all.keySet());
        return LocalDocumentsResult.fromOverlayedDocuments(iMax, computeViews(all, overlays, Collections.EMPTY_SET));
    }

    public Map<DocumentKey, OverlayedDocument> getOverlayedDocuments(Map<DocumentKey, MutableDocument> map) {
        HashMap map2 = new HashMap();
        populateOverlays(map2, map.keySet());
        return computeViews(map, map2, new HashSet());
    }

    public RemoteDocumentCache getRemoteDocumentCache() {
        return this.remoteDocumentCache;
    }

    public yr1 getDocumentsMatchingQuery(QueryOrPipeline queryOrPipeline, FieldIndex.IndexOffset indexOffset) {
        return getDocumentsMatchingQuery(queryOrPipeline, indexOffset, null);
    }

    public void recalculateAndSaveOverlays(Set<DocumentKey> set) {
        recalculateAndSaveOverlays(this.remoteDocumentCache.getAll(set));
    }
}
