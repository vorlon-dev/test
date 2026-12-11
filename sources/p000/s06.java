package p000;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.security.GeneralSecurityException;
import java.security.Provider;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s06 implements m06, r26, p46, m26, gn3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15118a;

    public /* synthetic */ s06(by0 by0Var) {
        this.f15118a = 6;
    }

    @Override // p000.m06
    /* JADX INFO: renamed from: a */
    public byte[] mo6736a(byte[] bArr, byte[] bArr2) {
        return q65.m9070J(bArr, bArr2);
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        ms5 ms5Var = (ms5) ((ib6) obj).m11717m();
        sp5 sp5Var = new sp5(2, (TaskCompletionSource) obj2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = zl5.f20620a;
        parcelObtain.writeStrongBinder(sp5Var);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            ms5Var.f10783a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // p000.p46
    /* JADX INFO: renamed from: b */
    public Object mo1598b(dc0 dc0Var) throws GeneralSecurityException {
        switch (this.f15118a) {
            case 2:
                k56 k56Var = (k56) dc0Var;
                if (k56Var.f8963j.f18072a != 32) {
                    nl5.m7797e("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                if (!vc4.m10652e(1)) {
                    nl5.m7797e("Cannot use AES-CMAC in FIPS-mode.");
                    return null;
                }
                Provider providerM4202Q = gk5.m4202Q();
                if (providerM4202Q != null) {
                    try {
                        return v66.m10590a(k56Var, providerM4202Q);
                    } catch (GeneralSecurityException unused) {
                    }
                }
                return new v66();
            default:
                xp0 xp0Var = xp0.f19108v;
                w92 w92Var = ((a36) dc0Var).f67j;
                a36.m147D0(w92Var, xp0Var);
                xm5 xm5Var = (xm5) w92Var.f18168e;
                jd1.m6427e0(xm5Var);
                jd1.m6430h0(xm5Var, (Integer) w92Var.f18169f).m3329b();
                return new c76();
        }
    }

    @Override // p000.m26
    /* JADX INFO: renamed from: d */
    public dc0 mo1600d(w92 w92Var) throws GeneralSecurityException {
        switch (this.f15118a) {
            case 4:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    C0522cg.m1952l("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
                    return null;
                }
                try {
                    s76 s76VarM9754u = s76.m9754u((xg5) w92Var.f18166c, hh5.f6619a);
                    if (s76VarM9754u.m9758t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    o36 o36VarM10841b = w56.m10841b();
                    o36VarM10841b.m7955e(s76VarM9754u.m9760z().mo372b());
                    o36VarM10841b.m7956f(s76VarM9754u.m9759y().m11899t());
                    o36VarM10841b.f11582c = pd6.m8859c0((xm5) w92Var.f18168e);
                    w56 w56VarM7953c = o36VarM10841b.m7953c();
                    o36 o36Var = new o36(2);
                    o36Var.f11583d = null;
                    o36Var.f11582c = null;
                    o36Var.f11581b = w56VarM7953c;
                    o36Var.f11583d = new v45(e75.m3328a(s76VarM9754u.m9760z().m11296m()), 2);
                    o36Var.f11582c = (Integer) w92Var.f18169f;
                    return o36Var.m7952a();
                } catch (IllegalArgumentException | th5 unused) {
                    nl5.m7797e("Parsing AesCmacKey failed");
                    return null;
                }
            default:
                if (!((String) w92Var.f18165b).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    C0522cg.m1952l("Wrong type URL in call to HmacProtoSerialization.parseKey");
                    return null;
                }
                try {
                    vb6 vb6VarM10637v = vb6.m10637v((xg5) w92Var.f18166c, hh5.f6619a);
                    if (vb6VarM10637v.m10644u() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    lb4 lb4VarM2910b = d66.m2910b();
                    lb4VarM2910b.f9770b = Integer.valueOf(vb6VarM10637v.m10643B().mo372b());
                    lb4VarM2910b.f9771c = Integer.valueOf(vb6VarM10637v.m10642A().m4486t());
                    lb4VarM2910b.f9772d = (c66) w66.f18089a.m1531G(vb6VarM10637v.m10642A().m4487w());
                    lb4VarM2910b.f9773e = w66.m10847a((xm5) w92Var.f18168e);
                    d66 d66VarM7131q = lb4VarM2910b.m7131q();
                    o36 o36Var2 = new o36(4);
                    o36Var2.f11583d = null;
                    o36Var2.f11582c = null;
                    o36Var2.f11581b = d66VarM7131q;
                    o36Var2.f11583d = new v45(e75.m3328a(vb6VarM10637v.m10643B().m11296m()), 2);
                    o36Var2.f11582c = (Integer) w92Var.f18169f;
                    return o36Var2.m7954d();
                } catch (IllegalArgumentException | th5 unused2) {
                    nl5.m7797e("Parsing HmacKey failed");
                    return null;
                }
        }
    }

    public /* synthetic */ s06(int i) {
        this.f15118a = i;
    }

    @Override // p000.r26, p000.p46
    /* JADX INFO: renamed from: b */
    public w92 mo1598b(dc0 dc0Var) {
        xp0 xp0Var = xp0.f19108v;
        w92 w92Var = ((a36) dc0Var).f67j;
        a36.m147D0(w92Var, xp0Var);
        return w92Var;
    }
}
