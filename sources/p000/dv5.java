package p000;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv5 extends w35 implements IInterface {

    /* JADX INFO: renamed from: b */
    public final int f3929b;

    public dv5(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 2);
        lh0.m7223f(bArr.length == 25);
        this.f3929b = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: V */
    public static byte[] m3207V(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            C0522cg.m1948h(e);
            return null;
        }
    }

    @Override // p000.w35
    /* JADX INFO: renamed from: S */
    public final boolean mo3208S(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            yn1 yn1VarM3210U = m3210U();
            parcel2.writeNoException();
            bm5.m1577b(parcel2, yn1VarM3210U);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f3929b);
        return true;
    }

    /* JADX INFO: renamed from: T */
    public abstract byte[] mo3209T();

    /* JADX INFO: renamed from: U */
    public final yn1 m3210U() {
        return new o13(mo3209T());
    }

    public final boolean equals(Object obj) {
        yn1 yn1VarM3210U;
        if (obj instanceof dv5) {
            try {
                dv5 dv5Var = (dv5) obj;
                if (dv5Var.f3929b == this.f3929b && (yn1VarM3210U = dv5Var.m3210U()) != null) {
                    return Arrays.equals(mo3209T(), (byte[]) o13.m7943U(yn1VarM3210U));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3929b;
    }
}
