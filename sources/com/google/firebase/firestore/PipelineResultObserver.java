package com.google.firebase.firestore;

import com.google.firebase.firestore.model.DocumentKey;
import com.google.firestore.p005v1.Value;
import java.util.Map;
import p000.gf4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface PipelineResultObserver {
    void onComplete(gf4 gf4Var);

    void onDocument(DocumentKey documentKey, Map<String, Value> map, gf4 gf4Var, gf4 gf4Var2);

    void onError(FirebaseFirestoreException firebaseFirestoreException);
}
