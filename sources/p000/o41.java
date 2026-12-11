package p000;

import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11591a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp f11592b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest f11593c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.VoidResult f11594d;

    public /* synthetic */ o41(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult, int i) {
        this.f11591a = i;
        this.f11592b = firestorePigeonFirebaseApp;
        this.f11593c = documentReferenceRequest;
        this.f11594d = voidResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11591a) {
            case 0:
                FlutterFirebaseFirestorePlugin.lambda$documentReferenceUpdate$14(this.f11592b, this.f11593c, this.f11594d);
                break;
            case 1:
                FlutterFirebaseFirestorePlugin.lambda$documentReferenceDelete$16(this.f11592b, this.f11593c, this.f11594d);
                break;
            default:
                FlutterFirebaseFirestorePlugin.lambda$documentReferenceSet$13(this.f11592b, this.f11593c, this.f11594d);
                break;
        }
    }
}
