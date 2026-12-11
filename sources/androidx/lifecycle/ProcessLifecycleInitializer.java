package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;
import p000.C0522cg;
import p000.a72;
import p000.b72;
import p000.fg3;
import p000.gg3;
import p000.lx4;
import p000.mr0;
import p000.u62;
import p000.uw1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements uw1 {
    @Override // p000.uw1
    /* JADX INFO: renamed from: a */
    public final List mo527a() {
        return mr0.f10746a;
    }

    @Override // p000.uw1
    /* JADX INFO: renamed from: b */
    public final Object mo528b(Context context) {
        context.getClass();
        lx4 lx4VarM7323z = lx4.m7323z(context);
        lx4VarM7323z.getClass();
        if (!((HashSet) lx4VarM7323z.f10256c).contains(ProcessLifecycleInitializer.class)) {
            C0522cg.m1953m("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!b72.f1371a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new a72());
        }
        gg3.Companion.getClass();
        gg3 gg3Var = gg3.f5866x;
        gg3Var.getClass();
        gg3Var.f5871e = new Handler();
        gg3Var.f5872f.m4832e(u62.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new fg3(gg3Var));
        return gg3Var;
    }
}
