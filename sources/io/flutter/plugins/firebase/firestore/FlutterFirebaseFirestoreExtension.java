package io.flutter.plugins.firebase.firestore;

import com.google.firebase.firestore.FirebaseFirestore;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class FlutterFirebaseFirestoreExtension {
    private final String databaseURL;
    private final FirebaseFirestore instance;

    public FlutterFirebaseFirestoreExtension(FirebaseFirestore firebaseFirestore, String str) {
        this.instance = firebaseFirestore;
        this.databaseURL = str;
    }

    public String getDatabaseURL() {
        return this.databaseURL;
    }

    public FirebaseFirestore getInstance() {
        return this.instance;
    }
}
