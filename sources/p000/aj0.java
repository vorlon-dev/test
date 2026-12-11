package p000;

import android.content.Context;
import android.os.UserManager;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class aj0 implements kg1, lg1 {

    /* JADX INFO: renamed from: a */
    public final x52 f380a;

    /* JADX INFO: renamed from: b */
    public final Context f381b;

    /* JADX INFO: renamed from: c */
    public final uh3 f382c;

    /* JADX INFO: renamed from: d */
    public final Set f383d;

    /* JADX INFO: renamed from: e */
    public final Executor f384e;

    public aj0(Context context, String str, Set set, uh3 uh3Var, Executor executor) {
        this.f380a = new x52(new j50(1, context, str));
        this.f383d = set;
        this.f384e = executor;
        this.f382c = uh3Var;
        this.f381b = context;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m387a() {
        boolean zM8128e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        og1 og1Var = (og1) this.f380a.get();
        synchronized (og1Var) {
            zM8128e = og1Var.m8128e(og1.f11805b, jCurrentTimeMillis);
        }
        if (!zM8128e) {
            return 1;
        }
        synchronized (og1Var) {
            og1Var.f11808a.m1767a(new f41(og1Var, og1.m8124b(System.currentTimeMillis())));
        }
        return 3;
    }

    /* JADX INFO: renamed from: b */
    public final void m388b() {
        if (this.f383d.size() <= 0) {
            Tasks.forResult(null);
        } else if (!((UserManager) this.f381b.getSystemService(UserManager.class)).isUserUnlocked()) {
            Tasks.forResult(null);
        } else {
            Tasks.call(this.f384e, new zi0(this, 1));
        }
    }
}
