package com.google.firebase.firestore.core;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class QueryView {
    private final QueryOrPipeline query;
    private final int targetId;
    private final View view;

    public QueryView(QueryOrPipeline queryOrPipeline, int i, View view) {
        this.query = queryOrPipeline;
        this.targetId = i;
        this.view = view;
    }

    public QueryOrPipeline getQuery() {
        return this.query;
    }

    public int getTargetId() {
        return this.targetId;
    }

    public View getView() {
        return this.view;
    }
}
