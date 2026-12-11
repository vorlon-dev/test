package p000;

import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sp5 extends Binder implements IInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15630a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TaskCompletionSource f15631b;

    public sp5(int i, TaskCompletionSource taskCompletionSource) {
        this.f15630a = i;
        switch (i) {
            case 2:
                this.f15631b = taskCompletionSource;
                attachInterface(this, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverResultCallback");
                break;
            default:
                this.f15631b = taskCompletionSource;
                attachInterface(this, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppCallbacks");
                break;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.f15630a;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.f15630a) {
            case 0:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator = Status.CREATOR;
                int i3 = ql5.f14239a;
                Status statusCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                PendingIntent pendingIntent = (PendingIntent) (parcel.readInt() != 0 ? (Parcelable) PendingIntent.CREATOR.createFromParcel(parcel) : null);
                int iDataAvail = parcel.dataAvail();
                if (iDataAvail > 0) {
                    throw new BadParcelableException(n32.m7629e(iDataAvail, "Parcel data not fully consumed, unread size: "));
                }
                tx3.m10166D(statusCreateFromParcel, pendingIntent, this.f15631b);
                return true;
            case 1:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator2 = Status.CREATOR;
                int i4 = am5.f430a;
                Status statusCreateFromParcel2 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                String string = parcel.readString();
                int iDataAvail2 = parcel.dataAvail();
                if (iDataAvail2 > 0) {
                    throw new BadParcelableException(vc4.m10663p(iDataAvail2, "Parcel data not fully consumed, unread size: ", new StringBuilder(String.valueOf(iDataAvail2).length() + 45)));
                }
                tx3.m10166D(statusCreateFromParcel2, string, this.f15631b);
                return true;
            default:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator3 = Status.CREATOR;
                int i5 = zl5.f20620a;
                Status statusCreateFromParcel3 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                int iDataAvail3 = parcel.dataAvail();
                if (iDataAvail3 > 0) {
                    throw new BadParcelableException(n32.m7629e(iDataAvail3, "Parcel data not fully consumed, unread size: "));
                }
                tx3.m10166D(statusCreateFromParcel3, null, this.f15631b);
                return true;
        }
    }

    public sp5(by0 by0Var, TaskCompletionSource taskCompletionSource) {
        this.f15630a = 1;
        this.f15631b = taskCompletionSource;
        Objects.requireNonNull(by0Var);
        attachInterface(this, "com.google.android.gms.cloudmessaging.internal.IRegisterCallback");
    }
}
