package com.google.firebase.firestore.pipeline;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FindNearestOptions extends AbstractOptions<FindNearestOptions> {
    public FindNearestOptions() {
        this(InternalOptions.EMPTY);
    }

    @Override // com.google.firebase.firestore.pipeline.AbstractOptions
    public FindNearestOptions self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new FindNearestOptions(internalOptions);
    }

    public final FindNearestOptions withDistanceField(String str) {
        Expression.Companion companion = Expression.Companion;
        str.getClass();
        return withDistanceField(companion.field(str));
    }

    public final FindNearestOptions withLimit(long j) {
        return with("limit", j);
    }

    private FindNearestOptions(InternalOptions internalOptions) {
        super(internalOptions);
    }

    public final FindNearestOptions withDistanceField(Field field) {
        field.getClass();
        return with("distance_field", field);
    }
}
