package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c45 extends BasePendingResult {

    /* JADX INFO: renamed from: m */
    public final Status f2049m;

    public c45(Status status) {
        super(null);
        this.f2049m = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: c */
    public final op3 mo1834c(Status status) {
        return this.f2049m;
    }
}
