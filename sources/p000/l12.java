package p000;

import android.content.Intent;
import androidx.core.app.JobIntentService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l12 implements m12 {

    /* JADX INFO: renamed from: a */
    public final Intent f9603a;

    /* JADX INFO: renamed from: b */
    public final int f9604b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ JobIntentService f9605c;

    public l12(JobIntentService jobIntentService, Intent intent, int i) {
        this.f9605c = jobIntentService;
        this.f9603a = intent;
        this.f9604b = i;
    }

    @Override // p000.m12
    /* JADX INFO: renamed from: a */
    public final void mo7035a() {
        this.f9605c.stopSelf(this.f9604b);
    }

    @Override // p000.m12
    public final Intent getIntent() {
        return this.f9603a;
    }
}
