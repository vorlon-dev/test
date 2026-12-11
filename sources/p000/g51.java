package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g51 implements pq0 {

    /* JADX INFO: renamed from: a */
    public final Context f5622a;

    /* JADX INFO: renamed from: b */
    public final f51 f5623b;

    /* JADX INFO: renamed from: c */
    public final jc4 f5624c;

    /* JADX INFO: renamed from: d */
    public final Object f5625d = new Object();

    /* JADX INFO: renamed from: e */
    public Handler f5626e;

    /* JADX INFO: renamed from: f */
    public ThreadPoolExecutor f5627f;

    /* JADX INFO: renamed from: g */
    public ThreadPoolExecutor f5628g;

    /* JADX INFO: renamed from: h */
    public vx5 f5629h;

    public g51(Context context, f51 f51Var) {
        t93.m9972g(context, "Context cannot be null");
        this.f5622a = context.getApplicationContext();
        this.f5623b = f51Var;
        this.f5624c = h51.f6365d;
    }

    @Override // p000.pq0
    /* JADX INFO: renamed from: a */
    public final void mo4047a(vx5 vx5Var) {
        synchronized (this.f5625d) {
            this.f5629h = vx5Var;
        }
        synchronized (this.f5625d) {
            try {
                if (this.f5629h == null) {
                    return;
                }
                if (this.f5627f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new z50("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f5628g = threadPoolExecutor;
                    this.f5627f = threadPoolExecutor;
                }
                this.f5627f.execute(new k61(this, 24));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4048b() {
        synchronized (this.f5625d) {
            try {
                this.f5629h = null;
                Handler handler = this.f5626e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f5626e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f5628g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f5627f = null;
                this.f5628g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final q51 m4049c() {
        try {
            jc4 jc4Var = this.f5624c;
            Context context = this.f5622a;
            f51 f51Var = this.f5623b;
            jc4Var.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{f51Var}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            C2990x7 c2990x7M3315a = e51.m3315a(context, Collections.unmodifiableList(arrayList));
            int i = c2990x7M3315a.f18754b;
            if (i != 0) {
                gu0.m4315f(vc4.m10662o(i, "fetchFonts failed (", ")"));
                return null;
            }
            q51[] q51VarArr = (q51[]) ((List) c2990x7M3315a.f18755c).get(0);
            if (q51VarArr != null && q51VarArr.length != 0) {
                return q51VarArr[0];
            }
            gu0.m4315f("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            xh2.m11308n("provider not found", e);
            return null;
        }
    }
}
