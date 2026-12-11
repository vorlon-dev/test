package com.google.firebase.firestore.local;

import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.core.QueryOrPipeline;
import com.google.firebase.firestore.core.Target;
import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.FieldIndex;
import com.google.firebase.firestore.model.SnapshotVersion;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.Logger;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.bs1;
import p000.yr1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class QueryEngine {
    private static final int DEFAULT_INDEX_AUTO_CREATION_MIN_COLLECTION_SIZE = 100;
    private static final double DEFAULT_RELATIVE_INDEX_READ_COST_PER_DOCUMENT = 2.0d;
    private static final String LOG_TAG = "QueryEngine";
    private IndexManager indexManager;
    private boolean initialized;
    private LocalDocumentsView localDocumentsView;
    private boolean indexAutoCreationEnabled = false;
    private int indexAutoCreationMinCollectionSize = 100;
    private double relativeIndexReadCostPerDocument = DEFAULT_RELATIVE_INDEX_READ_COST_PER_DOCUMENT;

    private yr1 appendRemainingResults(Iterable<Document> iterable, QueryOrPipeline queryOrPipeline, FieldIndex.IndexOffset indexOffset) {
        yr1 documentsMatchingQuery = this.localDocumentsView.getDocumentsMatchingQuery(queryOrPipeline, indexOffset);
        for (Document document : iterable) {
            documentsMatchingQuery = documentsMatchingQuery.mo6534h(document.getKey(), document);
        }
        return documentsMatchingQuery;
    }

    private bs1 applyQuery(QueryOrPipeline queryOrPipeline, yr1 yr1Var) {
        bs1 bs1Var = new bs1(queryOrPipeline.comparator(), Collections.EMPTY_LIST);
        Iterator it = yr1Var.iterator();
        while (it.hasNext()) {
            Document document = (Document) ((Map.Entry) it.next()).getValue();
            if (queryOrPipeline.matches(document)) {
                bs1Var = bs1Var.m1624a(document);
            }
        }
        return bs1Var;
    }

    private void createCacheIndexes(QueryOrPipeline queryOrPipeline, QueryContext queryContext, int i) {
        if (queryOrPipeline.isPipeline()) {
            Logger.debug(LOG_TAG, "SDK will skip creating cache indexes for pipelines.", new Object[0]);
            return;
        }
        if (queryContext.getDocumentReadCount() < this.indexAutoCreationMinCollectionSize) {
            Logger.debug(LOG_TAG, "SDK will not create cache indexes for query: %s, since it only creates cache indexes for collection contains more than or equal to %s documents.", queryOrPipeline.toString(), Integer.valueOf(this.indexAutoCreationMinCollectionSize));
            return;
        }
        Logger.debug(LOG_TAG, "Query: %s, scans %s local documents and returns %s documents as results.", queryOrPipeline.toString(), Integer.valueOf(queryContext.getDocumentReadCount()), Integer.valueOf(i));
        if (queryContext.getDocumentReadCount() > this.relativeIndexReadCostPerDocument * ((double) i)) {
            this.indexManager.createTargetIndexes(queryOrPipeline.query().toTarget());
            Logger.debug(LOG_TAG, "The SDK decides to create cache indexes for query: %s, as using cache indexes may help improve performance.", queryOrPipeline.toString());
        }
    }

    private yr1 executeFullCollectionScan(QueryOrPipeline queryOrPipeline, QueryContext queryContext) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(LOG_TAG, "Using full collection scan to execute query: %s", queryOrPipeline.toString());
        }
        return this.localDocumentsView.getDocumentsMatchingQuery(queryOrPipeline, FieldIndex.IndexOffset.NONE, queryContext);
    }

    private boolean needsRefill(QueryOrPipeline queryOrPipeline, int i, bs1 bs1Var, SnapshotVersion snapshotVersion) {
        if (queryOrPipeline.isPipeline()) {
            return queryOrPipeline.hasLimit();
        }
        if (!queryOrPipeline.query().hasLimit()) {
            return false;
        }
        if (i != bs1Var.f1709a.size()) {
            return true;
        }
        Query.LimitType limitType = queryOrPipeline.query().getLimitType();
        Query.LimitType limitType2 = Query.LimitType.LIMIT_TO_FIRST;
        yr1 yr1Var = bs1Var.f1709a;
        Document document = limitType == limitType2 ? (Document) yr1Var.mo6530d() : (Document) yr1Var.mo6531e();
        if (document == null) {
            return false;
        }
        return document.hasPendingWrites() || document.getVersion().compareTo(snapshotVersion) > 0;
    }

    private yr1 performQueryUsingIndex(QueryOrPipeline queryOrPipeline) {
        if (queryOrPipeline.isPipeline()) {
            Logger.debug(LOG_TAG, "Skipping using indexes for pipelines.", new Object[0]);
            return null;
        }
        if (queryOrPipeline.query().matchesAllDocuments()) {
            return null;
        }
        Target target = queryOrPipeline.query().toTarget();
        IndexManager.IndexType indexType = this.indexManager.getIndexType(target);
        if (indexType.equals(IndexManager.IndexType.NONE)) {
            return null;
        }
        if (queryOrPipeline.query().hasLimit() && indexType.equals(IndexManager.IndexType.PARTIAL)) {
            return performQueryUsingIndex(new QueryOrPipeline.QueryWrapper(queryOrPipeline.query().limitToFirst(-1L)));
        }
        List<DocumentKey> documentsMatchingTarget = this.indexManager.getDocumentsMatchingTarget(target);
        Assert.hardAssert(documentsMatchingTarget != null, "index manager must return results for partial and full indexes.", new Object[0]);
        yr1 documents = this.localDocumentsView.getDocuments(documentsMatchingTarget);
        FieldIndex.IndexOffset minOffset = this.indexManager.getMinOffset(target);
        bs1 bs1VarApplyQuery = applyQuery(queryOrPipeline, documents);
        return needsRefill(queryOrPipeline, documentsMatchingTarget.size(), bs1VarApplyQuery, minOffset.getReadTime()) ? performQueryUsingIndex(new QueryOrPipeline.QueryWrapper(queryOrPipeline.query().limitToFirst(-1L))) : appendRemainingResults(bs1VarApplyQuery, queryOrPipeline, minOffset);
    }

    private yr1 performQueryUsingRemoteKeys(QueryOrPipeline queryOrPipeline, bs1 bs1Var, SnapshotVersion snapshotVersion) {
        if (queryOrPipeline.matchesAllDocuments() || snapshotVersion.equals(SnapshotVersion.NONE)) {
            return null;
        }
        bs1 bs1VarApplyQuery = applyQuery(queryOrPipeline, this.localDocumentsView.getDocuments(bs1Var));
        if (needsRefill(queryOrPipeline, bs1Var.f1709a.size(), bs1VarApplyQuery, snapshotVersion)) {
            return null;
        }
        if (Logger.isDebugEnabled()) {
            Logger.debug(LOG_TAG, "Re-using previous result from %s to execute query: %s", snapshotVersion.toString(), queryOrPipeline.toString());
        }
        return appendRemainingResults(bs1VarApplyQuery, queryOrPipeline, FieldIndex.IndexOffset.createSuccessor(snapshotVersion, -1));
    }

    public yr1 getDocumentsMatchingQuery(QueryOrPipeline queryOrPipeline, SnapshotVersion snapshotVersion, bs1 bs1Var) {
        Assert.hardAssert(this.initialized, "initialize() not called", new Object[0]);
        yr1 yr1VarPerformQueryUsingIndex = performQueryUsingIndex(queryOrPipeline);
        if (yr1VarPerformQueryUsingIndex != null) {
            return yr1VarPerformQueryUsingIndex;
        }
        yr1 yr1VarPerformQueryUsingRemoteKeys = performQueryUsingRemoteKeys(queryOrPipeline, bs1Var, snapshotVersion);
        if (yr1VarPerformQueryUsingRemoteKeys != null) {
            return yr1VarPerformQueryUsingRemoteKeys;
        }
        QueryContext queryContext = new QueryContext();
        yr1 yr1VarExecuteFullCollectionScan = executeFullCollectionScan(queryOrPipeline, queryContext);
        if (yr1VarExecuteFullCollectionScan != null && this.indexAutoCreationEnabled) {
            createCacheIndexes(queryOrPipeline, queryContext, yr1VarExecuteFullCollectionScan.size());
        }
        return yr1VarExecuteFullCollectionScan;
    }

    public void initialize(LocalDocumentsView localDocumentsView, IndexManager indexManager) {
        this.localDocumentsView = localDocumentsView;
        this.indexManager = indexManager;
        this.initialized = true;
    }

    public void setIndexAutoCreationEnabled(boolean z) {
        this.indexAutoCreationEnabled = z;
    }

    public void setIndexAutoCreationMinCollectionSize(int i) {
        this.indexAutoCreationMinCollectionSize = i;
    }

    public void setRelativeIndexReadCostPerDocument(double d) {
        this.relativeIndexReadCostPerDocument = d;
    }
}
