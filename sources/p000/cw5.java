package p000;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cw5 {

    /* JADX INFO: renamed from: a */
    public final Context f3295a;

    /* JADX INFO: renamed from: b */
    public final Boolean f3296b;

    /* JADX INFO: renamed from: c */
    public final long f3297c;

    /* JADX INFO: renamed from: d */
    public final qn5 f3298d;

    /* JADX INFO: renamed from: e */
    public final boolean f3299e;

    /* JADX INFO: renamed from: f */
    public final Long f3300f;

    /* JADX INFO: renamed from: g */
    public final Long f3301g;

    /* JADX INFO: renamed from: h */
    public final String f3302h;

    public cw5(Context context, qn5 qn5Var, Long l, Long l2) {
        this.f3299e = true;
        lh0.m7228k(context);
        Context applicationContext = context.getApplicationContext();
        lh0.m7228k(applicationContext);
        this.f3295a = applicationContext;
        this.f3300f = l;
        this.f3301g = l2;
        if (qn5Var != null) {
            this.f3298d = qn5Var;
            this.f3299e = qn5Var.f14275c;
            this.f3297c = qn5Var.f14274b;
            this.f3302h = qn5Var.f14277e;
            Bundle bundle = qn5Var.f14276d;
            if (bundle != null) {
                this.f3296b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
