package p000;

import com.google.android.gms.tasks.OnFailureListener;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: nf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2562nf implements OnFailureListener {

    /* JADX INFO: renamed from: a */
    public long f11122a;

    /* JADX INFO: renamed from: b */
    public final Object f11123b;

    public C2562nf(jc4 jc4Var) {
        lh0.m7228k(jc4Var);
        this.f11123b = jc4Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public /* synthetic */ void onFailure(Exception exc) {
        jf4 jf4Var = (jf4) this.f11123b;
        ((AtomicLong) jf4Var.f8405d).set(this.f11122a);
    }

    public /* synthetic */ C2562nf(Object obj, long j) {
        this.f11123b = obj;
        this.f11122a = j;
    }
}
