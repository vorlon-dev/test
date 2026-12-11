package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rp5 extends f65 {

    /* JADX INFO: renamed from: g */
    public final IBinder f14934g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC3053yn f14935h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp5(AbstractC3053yn abstractC3053yn, int i, IBinder iBinder, Bundle bundle) {
        super(abstractC3053yn, i, bundle);
        this.f14935h = abstractC3053yn;
        this.f14934g = iBinder;
    }

    @Override // p000.f65
    /* JADX INFO: renamed from: a */
    public final boolean mo3560a() {
        IBinder iBinder = this.f14934g;
        try {
            lh0.m7228k(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC3053yn abstractC3053yn = this.f14935h;
            if (!abstractC3053yn.mo3294n().equals(interfaceDescriptor)) {
                String strMo3294n = abstractC3053yn.mo3294n();
                Log.w("GmsClient", ba0.m1380s(new StringBuilder(strMo3294n.length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", strMo3294n, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceMo3291c = abstractC3053yn.mo3291c(iBinder);
            if (iInterfaceMo3291c == null || !(abstractC3053yn.m11720v(2, 4, iInterfaceMo3291c) || abstractC3053yn.m11720v(3, 4, iInterfaceMo3291c))) {
                return false;
            }
            abstractC3053yn.f19878z = null;
            InterfaceC2879un interfaceC2879un = abstractC3053yn.f19872t;
            if (interfaceC2879un == null) {
                return true;
            }
            interfaceC2879un.onConnected();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // p000.f65
    /* JADX INFO: renamed from: b */
    public final void mo3561b(n60 n60Var) {
        AbstractC3053yn abstractC3053yn = this.f14935h;
        InterfaceC2925vn interfaceC2925vn = abstractC3053yn.f19873u;
        if (interfaceC2925vn != null) {
            interfaceC2925vn.mo4283b(n60Var);
        }
        abstractC3053yn.f19856d = n60Var.f10988b;
        abstractC3053yn.f19857e = System.currentTimeMillis();
    }
}
