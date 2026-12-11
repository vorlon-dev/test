package p000;

import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j55 {

    /* JADX INFO: renamed from: a */
    public s92 f8193a;

    /* JADX INFO: renamed from: b */
    public boolean f8194b;

    /* JADX INFO: renamed from: c */
    public boolean f8195c;

    /* JADX INFO: renamed from: d */
    public boolean f8196d;

    /* JADX INFO: renamed from: e */
    public boolean f8197e;

    /* JADX INFO: renamed from: f */
    public final Executor f8198f;

    /* JADX INFO: renamed from: g */
    public volatile RunnableC1386ef f8199g;

    /* JADX INFO: renamed from: h */
    public volatile RunnableC1386ef f8200h;

    /* JADX INFO: renamed from: i */
    public final Semaphore f8201i;

    /* JADX INFO: renamed from: j */
    public final Set f8202j;

    public j55(SignInHubActivity signInHubActivity, Set set) {
        ThreadPoolExecutor threadPoolExecutor = RunnableC1386ef.f4284w;
        this.f8194b = false;
        this.f8195c = false;
        this.f8196d = true;
        this.f8197e = false;
        signInHubActivity.getApplicationContext();
        this.f8198f = threadPoolExecutor;
        this.f8201i = new Semaphore(0);
        this.f8202j = set;
    }

    /* JADX INFO: renamed from: a */
    public final void m6310a() {
        if (this.f8199g != null) {
            if (!this.f8194b) {
                this.f8197e = true;
            }
            RunnableC1386ef runnableC1386ef = this.f8200h;
            RunnableC1386ef runnableC1386ef2 = this.f8199g;
            if (runnableC1386ef != null) {
                runnableC1386ef2.getClass();
                this.f8199g = null;
                return;
            }
            runnableC1386ef2.getClass();
            RunnableC1386ef runnableC1386ef3 = this.f8199g;
            runnableC1386ef3.f4290d.set(true);
            if (runnableC1386ef3.f4288b.cancel(false)) {
                this.f8200h = this.f8199g;
            }
            this.f8199g = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6311b() {
        if (this.f8200h != null || this.f8199g == null) {
            return;
        }
        this.f8199g.getClass();
        RunnableC1386ef runnableC1386ef = this.f8199g;
        Executor executor = this.f8198f;
        if (runnableC1386ef.f4289c == 1) {
            runnableC1386ef.f4289c = 2;
            runnableC1386ef.f4287a.getClass();
            executor.execute(runnableC1386ef.f4288b);
            return;
        }
        int iM1357C = ba0.m1357C(runnableC1386ef.f4289c);
        if (iM1357C == 1) {
            C0522cg.m1953m("Cannot execute task: the task is already running.");
        } else if (iM1357C != 2) {
            C0522cg.m1953m("We should never reach this state");
        } else {
            C0522cg.m1953m("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        jd1.m6426e(this, sb);
        sb.append(" id=");
        sb.append(0);
        sb.append("}");
        return sb.toString();
    }
}
