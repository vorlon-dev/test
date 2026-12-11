package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zv0 {

    /* JADX INFO: renamed from: a */
    public static final zv0 f20762a = new zv0();

    /* JADX INFO: renamed from: zv0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3110a {

        /* JADX INFO: renamed from: a */
        public final boolean f20763a;

        /* JADX INFO: renamed from: b */
        public final String f20764b;

        public C3110a(boolean z, String str) {
            str.getClass();
            this.f20763a = z;
            this.f20764b = str;
        }
    }

    /* JADX INFO: renamed from: zv0$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3111b {

        /* JADX INFO: renamed from: a */
        public final String f20765a;

        /* JADX INFO: renamed from: b */
        public final l91 f20766b;

        /* JADX INFO: renamed from: c */
        public final l91 f20767c;

        /* JADX INFO: renamed from: d */
        public final l91 f20768d;

        public C3111b(String str, l91 l91Var, l91 l91Var2, l91 l91Var3) {
            l91Var.getClass();
            l91Var2.getClass();
            l91Var3.getClass();
            this.f20765a = str;
            this.f20766b = l91Var;
            this.f20767c = l91Var2;
            this.f20768d = l91Var3;
        }
    }

    private zv0() {
    }

    /* JADX INFO: renamed from: a */
    public static String m12086a(String str, sv0 sv0Var) throws ExecutionException, IOException {
        C3111b c3111b = sv0Var.f15709b;
        if (c3111b == null) {
            throw new tv0(uv0.NO_DEFAULT_FIREBASE_APP, "Firebase Installation ID registration cannot start because this app has no default FirebaseApp (" + sv0Var.m9914a() + "). Add google-services.json and apply the com.google.gms.google-services Gradle plugin. If another dependency enabled firebase_messaging_installation_id_enabled through manifest merging, override it to false in your application manifest to use the legacy FCM token API.", null, 4, null);
        }
        String str2 = c3111b.f20765a;
        str.getClass();
        if (!nz1.m7903b(str2, str)) {
            throw new yv0(vc4.m10664q("The default FirebaseApp uses sender id ", str2, ", while OneSignal is configured with sender id ", str, ". Point both at the same Firebase project."));
        }
        if (!sv0Var.f15710c) {
            throw new tv0(uv0.REGISTER_API_UNAVAILABLE, "Firebase Installation ID registration cannot start because FirebaseMessaging.register() is unavailable (" + sv0Var.m9914a() + "). Use firebase-messaging 25.1.2 or newer and ensure OneSignal's consumer ProGuard rules are applied. If another dependency enabled firebase_messaging_installation_id_enabled through manifest merging, override it to false in your application manifest to use the legacy FCM token API.", null, 4, null);
        }
        int iIntValue = ((Number) c3111b.f20768d.invoke()).intValue();
        if (iIntValue < 261200000) {
            uv0 uv0Var = uv0.PLAY_SERVICES_OUTDATED;
            StringBuilder sbM7639o = n32.m7639o(iIntValue, "Firebase Installation ID registration needs Google Play services 261200000 or newer, but this device has ", " (");
            sbM7639o.append(sv0Var.m9914a());
            sbM7639o.append("). It will be tried again on the next session.");
            throw new tv0(uv0Var, sbM7639o.toString(), null, 4, null);
        }
        try {
            Task task = (Task) c3111b.f20766b.invoke();
            try {
                Tasks.await(task);
                Task task2 = (Task) c3111b.f20767c.invoke();
                try {
                    return (String) Tasks.await(task2);
                } catch (ExecutionException e) {
                    Exception exception = task2.getException();
                    if (exception == null) {
                        throw e;
                    }
                    throw exception;
                }
            } catch (ExecutionException e2) {
                Exception exception2 = task.getException();
                if (exception2 == null) {
                    throw e2;
                }
                throw exception2;
            }
        } catch (IOException e3) {
            qw3 qw3VarM10159R = tw3.m10159R(cw0.f3280a, e3);
            bw0 bw0Var = bw0.f1799a;
            bw0Var.getClass();
            sz0 sz0Var = (sz0) new tz0(qw3VarM10159R, bw0Var, 0).iterator();
            n11 n11Var = (n11) (!sz0Var.hasNext() ? null : sz0Var.next());
            if (n11Var == null) {
                throw e3;
            }
            throw m12087b(sv0Var, e3, n11Var.f10920a);
        } catch (tv0 e4) {
            throw e4;
        } catch (Exception e5) {
            throw m12087b(sv0Var, e5, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static tv0 m12087b(sv0 sv0Var, Exception exc, int i) {
        String str;
        int i2 = i == 0 ? -1 : aw0.f1152a[ba0.m1357C(i)];
        if (i2 != 1) {
            str = (i2 == 2 || i2 == 3) ? "Firebase Installations was unavailable and will be tried again on the next session. If it persists, verify the api_key and mobilesdk_app_id in google-services.json." : "If it persists, verify the api_key and mobilesdk_app_id in google-services.json, the com.google.gms.google-services Gradle plugin, and that the default Firebase project matches the OneSignal Android configuration.";
        } else {
            str = "Firebase rejected the api_key or mobilesdk_app_id in google-services.json.";
        }
        return new tv0(uv0.REGISTRATION_FAILED, "Firebase Installation ID registration failed and can be retried on the next session (" + sv0Var.m9914a() + "). " + str, exc);
    }
}
