package p000;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.firestore.core.ComponentProvider;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.remote.GrpcMetadataProvider;
import com.zen.music.zenmusic.MainActivity;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.CoreFirebaseOptions;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xt0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19166a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19167b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19168c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19169d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f19170e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f19171f;

    public /* synthetic */ xt0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f19166a = i;
        this.f19167b = obj;
        this.f19168c = obj2;
        this.f19169d = obj3;
        this.f19170e = obj4;
        this.f19171f = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f19166a;
        Object obj = this.f19171f;
        Object obj2 = this.f19170e;
        Object obj3 = this.f19169d;
        Object obj4 = this.f19168c;
        Object obj5 = this.f19167b;
        switch (i) {
            case 0:
                ql4 ql4Var = (ql4) obj5;
                a04 a04Var = (a04) obj4;
                ListenableFuture listenableFuture = (ListenableFuture) obj3;
                ListenableFuture listenableFuture2 = (ListenableFuture) obj2;
                zt0 zt0Var = (zt0) obj;
                if (ql4Var.isDone()) {
                    a04Var.m10225n(listenableFuture);
                } else if (listenableFuture2.isCancelled()) {
                    int i2 = zt0.f20732e;
                    if (zt0Var.compareAndSet(yt0.f19994a, yt0.f19995b)) {
                        ql4Var.cancel(false);
                    }
                }
                break;
            case 1:
                ((FirestoreClient) obj5).lambda$new$0((TaskCompletionSource) obj4, (Context) obj3, (ComponentProvider) obj2, (GrpcMetadataProvider) obj);
                break;
            case 2:
                FlutterFirebaseCorePlugin.initializeApp$lambda$0((Context) obj5, (CoreFirebaseOptions) obj4, (String) obj3, (TaskCompletionSource) obj2, (FlutterFirebaseCorePlugin) obj);
                break;
            case 3:
                ((FlutterFirebaseFirestorePlugin) obj5).lambda$transactionGet$12((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) obj4, (String) obj3, (String) obj2, (GeneratedAndroidFirebaseFirestore.Result) obj);
                break;
            default:
                MainActivity.registerAiRemixChannel$lambda$0$0((String) obj5, (String) obj4, (Map) obj3, (MainActivity) obj2, (MethodChannel.Result) obj);
                break;
        }
    }
}
