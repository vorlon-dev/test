package p000;

import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp f10964b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.VoidResult f10965c;

    public /* synthetic */ n41(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult, int i) {
        this.f10963a = i;
        this.f10964b = firestorePigeonFirebaseApp;
        this.f10965c = voidResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10963a) {
            case 0:
                FlutterFirebaseFirestorePlugin.lambda$clearPersistence$3(this.f10964b, this.f10965c);
                break;
            case 1:
                FlutterFirebaseFirestorePlugin.lambda$enableNetwork$5(this.f10964b, this.f10965c);
                break;
            case 2:
                FlutterFirebaseFirestorePlugin.lambda$terminate$6(this.f10964b, this.f10965c);
                break;
            case 3:
                FlutterFirebaseFirestorePlugin.lambda$disableNetwork$4(this.f10964b, this.f10965c);
                break;
            default:
                FlutterFirebaseFirestorePlugin.lambda$waitForPendingWrites$7(this.f10964b, this.f10965c);
                break;
        }
    }
}
