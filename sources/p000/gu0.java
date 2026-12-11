package p000;

import android.app.ApplicationExitInfo;
import android.util.Log;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.firestore.FirestoreRegistrar;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.util.Listener;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthPlugin;
import io.flutter.plugins.firebase.auth.PhoneNumberVerificationStreamHandler;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gu0 implements h50, Continuation, InterfaceC2992x9, OnFailureListener, OnSuccessListener, Listener, PhoneNumberVerificationStreamHandler.OnCredentialsListener, ExoMediaDrm.Provider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6136a;

    public /* synthetic */ gu0(int i) {
        this.f6136a = i;
    }

    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ ApplicationExitInfo m4310a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m4313d(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m4314e(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m4315f(String str) {
        throw new RuntimeException(str);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m4316g(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m4317h(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m4318i(String str) throws IOException {
        throw new IOException(str);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m4319j(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.Provider
    public ExoMediaDrm acquireExoMediaDrm(UUID uuid) {
        return FrameworkMediaDrm.lambda$static$0(uuid);
    }

    @Override // io.flutter.plugins.firebase.auth.PhoneNumberVerificationStreamHandler.OnCredentialsListener
    public void onCredentialsReceived(wa3 wa3Var) {
        FlutterFirebaseAuthPlugin.verifyPhoneNumber$lambda$0(wa3Var);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((AbstractC2634oz) obj).halfClose();
    }

    @Override // com.google.firebase.firestore.util.Listener
    public void onValue(Object obj) {
        FirestoreClient.lambda$new$3((String) obj);
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        switch (this.f6136a) {
            case 0:
                return (ScheduledExecutorService) ExecutorsRegistrar.f2693b.get();
            case 1:
                x52 x52Var = ExecutorsRegistrar.f2692a;
                return xn4.f19083a;
            case 12:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(mj4Var);
            case 13:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(mj4Var);
            case 14:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(mj4Var);
            default:
                return FirestoreRegistrar.lambda$getComponents$0(mj4Var);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        int i;
        switch (this.f6136a) {
            case 2:
                i = 403;
                break;
            case 3:
                i = -1;
                break;
            default:
                return FirestoreClient.lambda$getDocumentFromLocalCache$10(task);
        }
        return Integer.valueOf(i);
    }
}
