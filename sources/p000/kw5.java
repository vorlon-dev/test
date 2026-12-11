package p000;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kw5 extends wk5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9510a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f9511b;

    public kw5(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
        this.f9511b = taskCompletionSource;
    }

    @Override // p000.wk5
    /* JADX INFO: renamed from: b */
    public final boolean mo3494b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.f9510a) {
            case 0:
                if (i != 2) {
                    return false;
                }
                Status status = (Status) zk5.m12011a(parcel, Status.CREATOR);
                byte[] bArrCreateByteArray = parcel.createByteArray();
                zk5.m12014d(parcel);
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f9511b;
                if (status.f2424a <= 0) {
                    try {
                        o95 o95Var = o95.f11676a;
                        int i2 = q85.f13994a;
                        tx3.m10166D(status, f16.m3511v(bArrCreateByteArray, o95.f11677b), taskCompletionSource);
                    } catch (pa5 e) {
                        taskCompletionSource.setException(e);
                    }
                } else {
                    tx3.m10166D(status, null, taskCompletionSource);
                }
                return true;
            case 1:
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f9511b;
                switch (i) {
                    case 1:
                        Status status2 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status2, null, taskCompletionSource2);
                        break;
                    case 2:
                        Status status3 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status3, null, taskCompletionSource2);
                        break;
                    case 3:
                        Status status4 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status4, null, taskCompletionSource2);
                        break;
                    case 4:
                        Status status5 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        ov5 ov5Var = (ov5) zk5.m12011a(parcel, ov5.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status5, ov5Var, taskCompletionSource2);
                        break;
                    case 5:
                        Status status6 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status6, null, taskCompletionSource2);
                        break;
                    case 6:
                        Status status7 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        uv5 uv5Var = (uv5) zk5.m12011a(parcel, uv5.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status7, uv5Var, taskCompletionSource2);
                        break;
                    case 7:
                        Status status8 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        sv5 sv5Var = (sv5) zk5.m12011a(parcel, sv5.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status8, sv5Var, taskCompletionSource2);
                        break;
                    case 8:
                        Status status9 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status9, null, taskCompletionSource2);
                        break;
                    case 9:
                        Status status10 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        xv5 xv5Var = (xv5) zk5.m12011a(parcel, xv5.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status10, xv5Var, taskCompletionSource2);
                        break;
                    case 10:
                        Status status11 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        ov5 ov5Var2 = (ov5) zk5.m12011a(parcel, ov5.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status11, ov5Var2, taskCompletionSource2);
                        break;
                    case 11:
                        Status status12 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        parcel.readLong();
                        zk5.m12014d(parcel);
                        tx3.m10166D(status12, null, taskCompletionSource2);
                        break;
                    case 12:
                        Status status13 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status13, null, taskCompletionSource2);
                        break;
                    case 13:
                        Status status14 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        bw5 bw5Var = (bw5) zk5.m12011a(parcel, bw5.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status14, bw5Var, taskCompletionSource2);
                        break;
                    case 14:
                        Status status15 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status15, null, taskCompletionSource2);
                        break;
                    case 15:
                        Status status16 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        zk5.m12014d(parcel);
                        tx3.m10166D(status16, null, taskCompletionSource2);
                        break;
                    case 16:
                        Status status17 = (Status) zk5.m12011a(parcel, Status.CREATOR);
                        long j = parcel.readLong();
                        zk5.m12014d(parcel);
                        tx3.m10166D(status17, Long.valueOf(j), taskCompletionSource2);
                        break;
                    default:
                        return false;
                }
                return true;
            default:
                if (i != 2) {
                    return false;
                }
                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                zk5.m12014d(parcel);
                m75 m75Var = new m75(this, bArrCreateByteArray2);
                x82 x82Var = (x82) this.f9511b;
                x82Var.f18790a.execute(new eo3(14, x82Var, m75Var));
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw5(tw5 tw5Var, x82 x82Var) {
        super("com.google.android.gms.phenotype.internal.IFlagUpdateListener");
        this.f9511b = x82Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw5(tw5 tw5Var, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
        this.f9511b = taskCompletionSource;
    }
}
