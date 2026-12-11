package p000;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h95 implements my1 {

    /* JADX INFO: renamed from: a */
    public final C0618a f6453a;

    /* JADX INFO: renamed from: b */
    public final uh3 f6454b;

    /* JADX INFO: renamed from: c */
    public final uh3 f6455c;

    /* JADX INFO: renamed from: d */
    public final Executor f6456d;

    /* JADX INFO: renamed from: e */
    public final Executor f6457e;

    /* JADX INFO: renamed from: f */
    public final Executor f6458f;

    /* JADX INFO: renamed from: g */
    public final ScheduledExecutorService f6459g;

    /* JADX INFO: renamed from: h */
    public final Executor f6460h;

    /* JADX INFO: renamed from: i */
    public final ConcurrentHashMap f6461i = new ConcurrentHashMap();

    public h95(C0618a c0618a, uh3 uh3Var, uh3 uh3Var2, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService, Executor executor4) {
        this.f6453a = c0618a;
        this.f6454b = uh3Var;
        this.f6455c = uh3Var2;
        this.f6456d = executor;
        this.f6457e = executor2;
        this.f6458f = executor3;
        this.f6459g = scheduledExecutorService;
        this.f6460h = executor4;
    }

    /* JADX INFO: renamed from: e */
    public static h95 m4453e(C0618a c0618a) {
        return (h95) c0618a.m2202c(h95.class);
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: a */
    public final void mo2215a(hq1 hq1Var) {
        m4455f().mo2215a(hq1Var);
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: b */
    public final void mo2216b(hq1 hq1Var) {
        m4455f().mo2216b(hq1Var);
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: c */
    public final Task mo2217c(boolean z) {
        return m4455f().mo2217c(z);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized FirebaseAuth m4454d() {
        if (this.f6461i.containsKey("default")) {
            FirebaseAuth firebaseAuth = (FirebaseAuth) this.f6461i.get("default");
            if (firebaseAuth != null) {
                return firebaseAuth;
            }
            this.f6461i.remove("default");
        }
        if (!this.f6461i.isEmpty()) {
            throw new IllegalStateException("FirebaseAuth instance has already been instantiated with different configuration.");
        }
        l75 l75Var = new l75(this.f6453a, this.f6454b, this.f6457e, this.f6458f, this.f6459g, this.f6460h);
        this.f6461i.put("default", l75Var);
        return l75Var;
    }

    /* JADX INFO: renamed from: f */
    public final FirebaseAuth m4455f() {
        ConcurrentHashMap concurrentHashMap = this.f6461i;
        if (!concurrentHashMap.isEmpty()) {
            return (FirebaseAuth) concurrentHashMap.values().iterator().next();
        }
        Log.i("FirebaseAuthComponent", "getAuth() called before any FirebaseAuth instance was initialized.");
        Log.i("FirebaseAuthComponent", "Creating a default instance to use.");
        return m4454d();
    }

    @Override // p000.my1
    public final String getUid() {
        return m4455f().getUid();
    }
}
