package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p000.f72;
import p000.h51;
import p000.lx4;
import p000.qq0;
import p000.rq0;
import p000.tq0;
import p000.uw1;
import p000.w62;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements uw1 {
    @Override // p000.uw1
    /* JADX INFO: renamed from: a */
    public final List mo527a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p000.uw1
    /* JADX INFO: renamed from: b */
    public final Object mo528b(Context context) {
        Object objM7345w;
        h51 h51Var = new h51(new tq0(context, 0));
        h51Var.f6367b = 1;
        if (qq0.f14319k == null) {
            synchronized (qq0.f14318j) {
                try {
                    if (qq0.f14319k == null) {
                        qq0.f14319k = new qq0(h51Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        lx4 lx4VarM7323z = lx4.m7323z(context);
        lx4VarM7323z.getClass();
        synchronized (lx4.f10250f) {
            try {
                objM7345w = ((HashMap) lx4VarM7323z.f10255b).get(ProcessLifecycleInitializer.class);
                if (objM7345w == null) {
                    objM7345w = lx4VarM7323z.m7345w(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        w62 lifecycle = ((f72) objM7345w).getLifecycle();
        lifecycle.mo4828a(new rq0(this, lifecycle));
        return Boolean.TRUE;
    }
}
