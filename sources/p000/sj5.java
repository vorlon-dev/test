package p000;

import android.content.Context;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.internal.C0620b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sj5 implements OnSuccessListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15490a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TaskCompletionSource f15491b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f15492c;

    public sj5(C0620b c0620b, TaskCompletionSource taskCompletionSource, Context context, int i) {
        this.f15490a = i;
        switch (i) {
            case 1:
                this.f15491b = taskCompletionSource;
                this.f15492c = context;
                Objects.requireNonNull(c0620b);
                break;
            default:
                this.f15491b = taskCompletionSource;
                this.f15492c = context;
                Objects.requireNonNull(c0620b);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        switch (this.f15490a) {
            case 0:
                this.f15491b.setResult((InterfaceC2792sg) obj);
                C0620b.m2246c(this.f15492c);
                break;
            default:
                this.f15491b.setResult((InterfaceC2792sg) obj);
                C0620b.m2246c(this.f15492c);
                break;
        }
    }
}
