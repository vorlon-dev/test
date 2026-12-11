package p000;

import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uz5 {

    /* JADX INFO: renamed from: a */
    public final tw5 f17378a;

    public uz5(tw5 tw5Var) {
        this.f17378a = tw5Var;
    }

    /* JADX INFO: renamed from: b */
    public static C2502m m10542b(Task task) {
        jx5 jx5Var = new jx5();
        jx5Var.f8780w = task;
        f55 f55Var = new f55(jx5Var, 13);
        vm0 vm0Var = vm0.f17763a;
        task.addOnCompleteListener(vm0Var, f55Var);
        return va1.m10623a(jx5Var, C2865u9.class, qz5.f14478b, vm0Var);
    }

    /* JADX INFO: renamed from: a */
    public final C2502m m10543a(kx4 kx4Var) throws Throwable {
        String string;
        tw5 tw5Var = this.f17378a;
        String simpleName = gx5.class.getSimpleName();
        Looper looper = tw5Var.f1479g;
        lh0.m7229l(looper, "Looper must not be null");
        x82 x82Var = new x82(looper, kx4Var, simpleName);
        String strM8772h = p80.m8772h();
        if (strM8772h == null) {
            string = "__PH_INTERNAL__NO_PROCESS__";
        } else {
            int length = strM8772h.length() + 1;
            int iIdentityHashCode = System.identityHashCode(gx5.class);
            StringBuilder sb = new StringBuilder(length + String.valueOf(iIdentityHashCode).length());
            sb.append(strM8772h);
            sb.append("|");
            sb.append(iIdentityHashCode);
            string = sb.toString();
        }
        jf4 jf4Var = new jf4(tw5Var, string, x82Var, 26);
        ep5 ep5Var = ep5.f4518A;
        C2635p c2635p = new C2635p();
        c2635p.f13041d = x82Var;
        c2635p.f13039b = jf4Var;
        c2635p.f13040c = ep5Var;
        c2635p.f13042e = new sw0[]{im4.f7316g};
        c2635p.f13038a = false;
        w82 w82Var = ((x82) c2635p.f13041d).f18791b;
        lh0.m7229l(w82Var, "Key must not be null");
        x82 x82Var2 = (x82) c2635p.f13041d;
        u11 u11Var = new u11(c2635p, x82Var2, (sw0[]) c2635p.f13042e, c2635p.f13038a);
        r55 r55Var = new r55(c2635p, w82Var);
        lh0.m7229l(x82Var2.f18791b, "Listener has already been released.");
        he1 he1Var = tw5Var.f1483k;
        he1Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        he1Var.m4501b(taskCompletionSource, 0, tw5Var);
        x35 x35Var = new x35(new h45(new y35(u11Var, r55Var), taskCompletionSource), he1Var.f6566x.get(), tw5Var);
        pm2 pm2Var = he1Var.f6556C;
        pm2Var.sendMessage(pm2Var.obtainMessage(8, x35Var));
        return m10542b(taskCompletionSource.getTask());
    }
}
