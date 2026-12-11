package com.google.firebase.firestore.model.mutation;

import com.google.firestore.p005v1.Value;
import p000.gf4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface TransformOperation {
    Value applyToLocalView(Value value, gf4 gf4Var);

    Value applyToRemoteDocument(Value value, Value value2);

    Value computeBaseValue(Value value);
}
