package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j13 {

    /* JADX INFO: renamed from: a */
    public static final j13 f8108a = new j13();

    private j13() {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ix4 m6225a(Context context) {
        ix4 ix4VarM5792b;
        context.getClass();
        try {
            ix4VarM5792b = ix4.m5792b(context);
        } catch (IllegalStateException e) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "OSWorkManagerHelper.getInstance failed, attempting to initialize: ", e);
            try {
                context.getApplicationContext();
                ix4.m5793c(context, new k04(new xp0(12)));
            } catch (IllegalStateException e2) {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.WARN, "OSWorkManagerHelper initializing WorkManager failed: ", e2);
            }
            ix4VarM5792b = ix4.m5792b(context);
        }
        return ix4VarM5792b;
    }
}
