package p000;

import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xi3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0618a f19006a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi3(C0618a c0618a) {
        super(0);
        this.f19006a = c0618a;
    }

    @Override // p000.l91
    public final Object invoke() {
        Task taskM7028c = l11.m7025d(this.f19006a).m7028c();
        taskM7028c.getClass();
        return taskM7028c;
    }
}
