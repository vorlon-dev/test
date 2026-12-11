package com.google.firebase.firestore.local;

/* JADX INFO: renamed from: com.google.firebase.firestore.local.s */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0683s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2787a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SQLiteSchema f2788b;

    public /* synthetic */ RunnableC0683s(SQLiteSchema sQLiteSchema, int i) {
        this.f2787a = i;
        this.f2788b = sQLiteSchema;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2787a;
        SQLiteSchema sQLiteSchema = this.f2788b;
        switch (i) {
            case 0:
                sQLiteSchema.lambda$createV8CollectionParentsIndex$9();
                break;
            case 1:
                sQLiteSchema.lambda$createBundleCache$15();
                break;
            case 2:
                sQLiteSchema.lambda$createOverlays$16();
                break;
            case 3:
                sQLiteSchema.lambda$createV1MutationQueue$0();
                break;
            case 4:
                sQLiteSchema.lambda$createFieldIndex$5();
                break;
            case 5:
                sQLiteSchema.lambda$createV1TargetCache$3();
                break;
            case 6:
                sQLiteSchema.lambda$createDataMigrationTable$17();
                break;
            case 7:
                sQLiteSchema.lambda$createGlobalsTable$18();
                break;
            default:
                sQLiteSchema.lambda$createV1RemoteDocumentCache$4();
                break;
        }
    }
}
