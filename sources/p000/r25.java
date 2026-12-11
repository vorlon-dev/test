package p000;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r25 extends y62 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a */
    public volatile boolean f14535a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f14536b;

    /* JADX INFO: renamed from: c */
    public final pm2 f14537c;

    /* JADX INFO: renamed from: d */
    public final ce1 f14538d;

    /* JADX INFO: renamed from: e */
    public final C1567ie f14539e;

    /* JADX INFO: renamed from: f */
    public final he1 f14540f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r25(d72 d72Var, he1 he1Var) {
        super(d72Var);
        Object obj = ce1.f2195d;
        ce1 ce1Var = ce1.f2196e;
        this.f14536b = new AtomicReference(null);
        this.f14537c = new pm2(Looper.getMainLooper(), 1);
        this.f14538d = ce1Var;
        this.f14539e = new C1567ie(0);
        this.f14540f = he1Var;
        this.mLifecycleFragment.mo2916a("ConnectionlessLifecycleHelper", this);
    }

    /* JADX INFO: renamed from: a */
    public final void m9447a(n60 n60Var, int i) {
        this.f14540f.m4505h(n60Var, i);
    }

    /* JADX INFO: renamed from: b */
    public final void m9448b() {
        pm2 pm2Var = this.f14540f.f6556C;
        pm2Var.sendMessage(pm2Var.obtainMessage(3));
    }

    @Override // p000.y62
    public final void onActivityResult(int i, int i2, Intent intent) {
        AtomicReference atomicReference = this.f14536b;
        q45 q45Var = (q45) atomicReference.get();
        if (i != 1) {
            if (i == 2) {
                int iM3058c = this.f14538d.m3058c(getActivity(), de1.f3608a);
                if (iM3058c == 0) {
                    atomicReference.set(null);
                    m9448b();
                    return;
                } else {
                    if (q45Var == null) {
                        return;
                    }
                    if (q45Var.f13841b.f10988b == 18 && iM3058c == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            atomicReference.set(null);
            m9448b();
            return;
        } else if (i2 == 0) {
            if (q45Var != null) {
                n60 n60Var = new n60(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, q45Var.f13841b.toString());
                int i3 = q45Var.f13840a;
                atomicReference.set(null);
                m9447a(n60Var, i3);
                return;
            }
            return;
        }
        if (q45Var != null) {
            n60 n60Var2 = q45Var.f13841b;
            int i4 = q45Var.f13840a;
            atomicReference.set(null);
            m9447a(n60Var2, i4);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        n60 n60Var = new n60(13, null, null);
        AtomicReference atomicReference = this.f14536b;
        q45 q45Var = (q45) atomicReference.get();
        int i = q45Var == null ? -1 : q45Var.f13840a;
        atomicReference.set(null);
        m9447a(n60Var, i);
    }

    @Override // p000.y62
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f14536b.set(bundle.getBoolean("resolving_error", false) ? new q45(new n60(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // p000.y62
    public final void onResume() {
        super.onResume();
        if (this.f14539e.isEmpty()) {
            return;
        }
        this.f14540f.m4502e(this);
    }

    @Override // p000.y62
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        q45 q45Var = (q45) this.f14536b.get();
        if (q45Var == null) {
            return;
        }
        n60 n60Var = q45Var.f13841b;
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", q45Var.f13840a);
        bundle.putInt("failed_status", n60Var.f10988b);
        bundle.putParcelable("failed_resolution", n60Var.f10989c);
    }

    @Override // p000.y62
    public final void onStart() {
        super.onStart();
        this.f14535a = true;
        if (this.f14539e.isEmpty()) {
            return;
        }
        this.f14540f.m4502e(this);
    }

    @Override // p000.y62
    public final void onStop() {
        this.f14535a = false;
        he1 he1Var = this.f14540f;
        he1Var.getClass();
        synchronized (he1.f6552G) {
            try {
                if (he1Var.f6568z == this) {
                    he1Var.f6568z = null;
                    he1Var.f6554A.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
