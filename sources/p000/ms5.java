package p000;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ms5 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f10783a;

    public ms5(IBinder iBinder) {
        this.f10783a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f10783a;
    }
}
