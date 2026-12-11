package p000;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p66 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f13192a;

    /* JADX INFO: renamed from: b */
    public final String f13193b;

    public p66(IBinder iBinder, String str) {
        this.f13192a = iBinder;
        this.f13193b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13192a;
    }
}
