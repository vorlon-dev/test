package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class be1 {

    /* JADX INFO: renamed from: a */
    public final Context f1473a;

    /* JADX INFO: renamed from: b */
    public final String f1474b;

    /* JADX INFO: renamed from: c */
    public final gr3 f1475c;

    /* JADX INFO: renamed from: d */
    public final C2826t9 f1476d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2596o9 f1477e;

    /* JADX INFO: renamed from: f */
    public final C2910v9 f1478f;

    /* JADX INFO: renamed from: g */
    public final Looper f1479g;

    /* JADX INFO: renamed from: h */
    public final int f1480h;

    /* JADX INFO: renamed from: i */
    public final o35 f1481i;

    /* JADX INFO: renamed from: j */
    public final jc4 f1482j;

    /* JADX INFO: renamed from: k */
    public final he1 f1483k;

    public be1(Context context, HiddenActivity hiddenActivity, C2826t9 c2826t9, InterfaceC2596o9 interfaceC2596o9, ae1 ae1Var) {
        lh0.m7229l(context, "Null context is not permitted.");
        lh0.m7229l(c2826t9, "Api must not be null.");
        lh0.m7229l(ae1Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        lh0.m7229l(applicationContext, "The provided context did not have an application context.");
        this.f1473a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String attributionTag = (i < 30 || i < 30) ? null : context.getAttributionTag();
        this.f1474b = attributionTag;
        this.f1475c = i >= 31 ? new gr3(context.getAttributionSource(), 6) : null;
        this.f1476d = c2826t9;
        this.f1477e = interfaceC2596o9;
        this.f1479g = ae1Var.f232b;
        C2910v9 c2910v9 = new C2910v9(c2826t9, interfaceC2596o9, attributionTag);
        this.f1478f = c2910v9;
        this.f1481i = new o35(this);
        he1 he1VarM4499d = he1.m4499d(applicationContext);
        this.f1483k = he1VarM4499d;
        this.f1480h = he1VarM4499d.f6565w.getAndIncrement();
        this.f1482j = ae1Var.f231a;
        if (hiddenActivity != null && Looper.myLooper() == Looper.getMainLooper()) {
            d72 fragment = y62.getFragment((Activity) hiddenActivity);
            r25 r25Var = (r25) fragment.mo2917b(r25.class, "ConnectionlessLifecycleHelper");
            if (r25Var == null) {
                Object obj = ce1.f2195d;
                r25Var = new r25(fragment, he1VarM4499d);
            }
            r25Var.f14539e.add(c2910v9);
            he1VarM4499d.m4502e(r25Var);
        }
        pm2 pm2Var = he1VarM4499d.f6556C;
        pm2Var.sendMessage(pm2Var.obtainMessage(7, this));
    }

    /* JADX INFO: renamed from: a */
    public final lx4 m1431a() {
        lx4 lx4Var = new lx4(8);
        Set set = Collections.EMPTY_SET;
        if (((C1567ie) lx4Var.f10255b) == null) {
            lx4Var.f10255b = new C1567ie(0);
        }
        ((C1567ie) lx4Var.f10255b).addAll(set);
        Context context = this.f1473a;
        lx4Var.f10257d = context.getClass().getName();
        lx4Var.f10256c = context.getPackageName();
        return lx4Var;
    }

    /* JADX INFO: renamed from: b */
    public final Task m1432b(int i, nc4 nc4Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        he1 he1Var = this.f1483k;
        he1Var.getClass();
        he1Var.m4501b(taskCompletionSource, nc4Var.f11099c, this);
        x35 x35Var = new x35(new k45(i, nc4Var, taskCompletionSource, this.f1482j), he1Var.f6566x.get(), this);
        pm2 pm2Var = he1Var.f6556C;
        pm2Var.sendMessage(pm2Var.obtainMessage(4, x35Var));
        return taskCompletionSource.getTask();
    }
}
