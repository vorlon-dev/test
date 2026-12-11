package p000;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.internal.C0620b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yj5 implements OnSuccessListener, OnFailureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TaskCompletionSource f19801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f19802b;

    public yj5(C0620b c0620b, TaskCompletionSource taskCompletionSource, Context context, int i) {
        switch (i) {
            case 1:
                this.f19801a = taskCompletionSource;
                this.f19802b = context;
                Objects.requireNonNull(c0620b);
                break;
            default:
                this.f19801a = taskCompletionSource;
                this.f19802b = context;
                Objects.requireNonNull(c0620b);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        this.f19801a.setException(exc);
        C0620b.m2246c(this.f19802b);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public /* synthetic */ void onSuccess(Object obj) {
        this.f19801a.setResult((InterfaceC2792sg) obj);
        C0620b.m2246c(this.f19802b);
    }
}
