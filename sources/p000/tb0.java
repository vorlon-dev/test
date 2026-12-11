package p000;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.C0618a;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tb0 {

    /* JADX INFO: renamed from: a */
    public final Context f16000a;

    /* JADX INFO: renamed from: b */
    public final C1466g5 f16001b;

    /* JADX INFO: renamed from: c */
    public final wx4 f16002c;

    /* JADX INFO: renamed from: d */
    public final long f16003d;

    /* JADX INFO: renamed from: e */
    public se3 f16004e;

    /* JADX INFO: renamed from: f */
    public se3 f16005f;

    /* JADX INFO: renamed from: g */
    public boolean f16006g;

    /* JADX INFO: renamed from: h */
    public mb0 f16007h;

    /* JADX INFO: renamed from: i */
    public final fq1 f16008i;

    /* JADX INFO: renamed from: j */
    public final kz0 f16009j;

    /* JADX INFO: renamed from: k */
    public final C1512h8 f16010k;

    /* JADX INFO: renamed from: l */
    public final C1512h8 f16011l;

    /* JADX INFO: renamed from: m */
    public final gb0 f16012m;

    /* JADX INFO: renamed from: n */
    public final vb0 f16013n;

    /* JADX INFO: renamed from: o */
    public final r55 f16014o;

    /* JADX INFO: renamed from: p */
    public final gd0 f16015p;

    public tb0(C0618a c0618a, fq1 fq1Var, vb0 vb0Var, C1466g5 c1466g5, C1512h8 c1512h8, C1512h8 c1512h9, kz0 kz0Var, gb0 gb0Var, r55 r55Var, gd0 gd0Var) {
        this.f16001b = c1466g5;
        c0618a.m2200a();
        this.f16000a = c0618a.f2641a;
        this.f16008i = fq1Var;
        this.f16013n = vb0Var;
        this.f16010k = c1512h8;
        this.f16011l = c1512h9;
        this.f16009j = kz0Var;
        this.f16012m = gb0Var;
        this.f16014o = r55Var;
        this.f16015p = gd0Var;
        this.f16003d = System.currentTimeMillis();
        this.f16002c = new wx4(11);
    }

    /* JADX INFO: renamed from: a */
    public final void m10005a(C2527ml c2527ml) {
        gd0.m4141a();
        gd0.m4141a();
        this.f16004e.m9819i();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                this.f16010k.mo4443a(new sb0(this));
                this.f16007h.m7445j();
                if (!c2527ml.m7523b().f3352b.f1930a) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                    }
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f16007h.m7441f(c2527ml)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                this.f16007h.m7447l(((TaskCompletionSource) ((AtomicReference) c2527ml.f10679y).get()).getTask());
                m10007c();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
                m10007c();
            }
        } catch (Throwable th) {
            m10007c();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10006b(C2527ml c2527ml) {
        Future<?> futureSubmit = ((ExecutorService) this.f16015p.f5782a.f3595b).submit(new nb0(this, c2527ml, 1));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10007c() {
        gd0.m4141a();
        try {
            se3 se3Var = this.f16004e;
            kz0 kz0Var = (kz0) se3Var.f15405c;
            String str = (String) se3Var.f15404b;
            kz0Var.getClass();
            if (new File((File) kz0Var.f9546c, str).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }
}
