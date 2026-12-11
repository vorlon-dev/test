package p000;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.C0538b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class iv5 extends wk5 implements zq5 {

    /* JADX INFO: renamed from: a */
    public final C0538b f7556a;

    /* JADX INFO: renamed from: b */
    public Boolean f7557b;

    /* JADX INFO: renamed from: c */
    public String f7558c;

    public iv5(C0538b c0538b) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        lh0.m7228k(c0538b);
        this.f7556a = c0538b;
        this.f7558c = null;
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: A */
    public final void mo5755A(Bundle bundle, t56 t56Var) {
        m5778u(t56Var);
        String str = t56Var.f15895a;
        lh0.m7228k(str);
        m5763R(new RunnableC2679q(this, bundle, str, t56Var, 7, false));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: B */
    public final void mo5756B(t56 t56Var) {
        lh0.m7225h(t56Var.f15895a);
        lh0.m7228k(t56Var.f15881H);
        m5765c(new ju5(this, t56Var, 6));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: C */
    public final void mo5757C(rk5 rk5Var, t56 t56Var) {
        lh0.m7228k(rk5Var);
        m5778u(t56Var);
        m5763R(new uk0(this, rk5Var, t56Var, 15));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: D */
    public final void mo5758D(t56 t56Var) {
        lh0.m7225h(t56Var.f15895a);
        lh0.m7228k(t56Var.f15881H);
        m5765c(new ju5(this, t56Var, 4));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: E */
    public final ni5 mo5759E(t56 t56Var) {
        m5778u(t56Var);
        String str = t56Var.f15895a;
        lh0.m7225h(str);
        C0538b c0538b = this.f7556a;
        try {
            return (ni5) c0538b.mo2084c().m1248W(new iu5(this, t56Var, 1)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str), e, "Failed to get consent. appId");
            return new ni5(null);
        }
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: G */
    public final void mo5760G(t56 t56Var) {
        String str = t56Var.f15895a;
        lh0.m7225h(str);
        m5762Q(str, false);
        m5763R(new ju5(this, t56Var, 3));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: M */
    public final void mo5761M(t56 t56Var) {
        m5778u(t56Var);
        m5763R(new ju5(this, t56Var, 1));
    }

    /* JADX INFO: renamed from: Q */
    public final void m5762Q(String str, boolean z) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        C0538b c0538b = this.f7556a;
        if (zIsEmpty) {
            c0538b.mo2082b().f3248f.m12035a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.f7557b == null) {
                    boolean z2 = true;
                    if (!"com.google.android.gms".equals(this.f7558c) && !dc0.m2992h0(c0538b.f2458A.f6165a, Binder.getCallingUid()) && !re1.m9504a(c0538b.f2458A.f6165a).m9507b(Binder.getCallingUid())) {
                        z2 = false;
                    }
                    this.f7557b = Boolean.valueOf(z2);
                }
                if (this.f7557b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                c0538b.mo2082b().f3248f.m12036b(cs5.m2778W(str), "Measurement Service called with invalid calling package. appId");
                throw e;
            }
        }
        if (this.f7558c == null) {
            Context context = c0538b.f2458A.f6165a;
            int callingUid = Binder.getCallingUid();
            int i = oe1.f11779e;
            if (dc0.m3003s0(callingUid, context, str)) {
                this.f7558c = str;
            }
        }
        if (str.equals(this.f7558c)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    /* JADX INFO: renamed from: R */
    public final void m5763R(Runnable runnable) {
        C0538b c0538b = this.f7556a;
        if (c0538b.mo2084c().m1246U()) {
            runnable.run();
        } else {
            c0538b.mo2084c().m1249X(runnable);
        }
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: a */
    public final List mo5764a(String str, String str2, String str3, boolean z) {
        m5762Q(str, true);
        C0538b c0538b = this.f7556a;
        try {
            List<h46> list = (List) c0538b.mo2084c().m1247V(new pu5(this, str, str2, str3, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (h46 h46Var : list) {
                if (z || !j46.m6262t0(h46Var.f6351c)) {
                    arrayList.add(new f46(h46Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str), e, "Failed to get user properties as. appId");
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.wk5
    /* JADX INFO: renamed from: b */
    public final boolean mo3494b(int i, Parcel parcel, Parcel parcel2) {
        List list;
        C0538b c0538b = this.f7556a;
        ArrayList arrayList = null;
        cr5 ar5Var = null;
        hr5 er5Var = null;
        boolean z = false;
        int i2 = 1;
        switch (i) {
            case 1:
                rk5 rk5Var = (rk5) zk5.m12011a(parcel, rk5.CREATOR);
                t56 t56Var = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5757C(rk5Var, t56Var);
                parcel2.writeNoException();
                return true;
            case 2:
                f46 f46Var = (f46) zk5.m12011a(parcel, f46.CREATOR);
                t56 t56Var2 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5777s(f46Var, t56Var2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                t56 t56Var3 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5779x(t56Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                rk5 rk5Var2 = (rk5) zk5.m12011a(parcel, rk5.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                zk5.m12014d(parcel);
                lh0.m7228k(rk5Var2);
                lh0.m7225h(string);
                m5762Q(string, true);
                m5763R(new uk0(this, rk5Var2, string, 16));
                parcel2.writeNoException();
                return true;
            case 6:
                t56 t56Var4 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5774m(t56Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                t56 t56Var5 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                Object[] objArr = parcel.readInt() != 0;
                zk5.m12014d(parcel);
                m5778u(t56Var5);
                String str = t56Var5.f15895a;
                lh0.m7228k(str);
                try {
                    List<h46> list2 = (List) c0538b.mo2084c().m1247V(new iu5(this, str, z ? 1 : 0)).get();
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    for (h46 h46Var : list2) {
                        if (objArr != false || !j46.m6262t0(h46Var.f6351c)) {
                            arrayList2.add(new f46(h46Var));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException e) {
                    e = e;
                    c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str), e, "Failed to get user properties. appId");
                } catch (ExecutionException e2) {
                    e = e2;
                    c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str), e, "Failed to get user properties. appId");
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                rk5 rk5Var3 = (rk5) zk5.m12011a(parcel, rk5.CREATOR);
                String string2 = parcel.readString();
                zk5.m12014d(parcel);
                byte[] bArrMo5772k = mo5772k(string2, rk5Var3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrMo5772k);
                return true;
            case 10:
                long j = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                zk5.m12014d(parcel);
                mo5776r(string3, string4, j, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                t56 t56Var6 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                String strMo5769h = mo5769h(t56Var6);
                parcel2.writeNoException();
                parcel2.writeString(strMo5769h);
                return true;
            case 12:
                kd5 kd5Var = (kd5) zk5.m12011a(parcel, kd5.CREATOR);
                t56 t56Var7 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5771j(kd5Var, t56Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                kd5 kd5Var2 = (kd5) zk5.m12011a(parcel, kd5.CREATOR);
                zk5.m12014d(parcel);
                lh0.m7228k(kd5Var2);
                lh0.m7228k(kd5Var2.f9121c);
                lh0.m7225h(kd5Var2.f9119a);
                m5762Q(kd5Var2.f9119a, true);
                m5763R(new eo3(this, new kd5(kd5Var2), 23, z));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = zk5.f20603a;
                z = parcel.readInt() != 0;
                t56 t56Var8 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                List listMo5766e = mo5766e(string6, string7, z, t56Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo5766e);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = zk5.f20603a;
                boolean z2 = parcel.readInt() != 0;
                zk5.m12014d(parcel);
                List listMo5764a = mo5764a(string8, string9, string10, z2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo5764a);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                t56 t56Var9 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                List listMo5770i = mo5770i(string11, string12, t56Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo5770i);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                zk5.m12014d(parcel);
                List listMo5767f = mo5767f(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo5767f);
                return true;
            case 18:
                t56 t56Var10 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5760G(t56Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                t56 t56Var11 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5755A(bundle, t56Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                t56 t56Var12 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5758D(t56Var12);
                parcel2.writeNoException();
                return true;
            case 21:
                t56 t56Var13 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                ni5 ni5VarMo5759E = mo5759E(t56Var13);
                parcel2.writeNoException();
                if (ni5VarMo5759E == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                ni5VarMo5759E.writeToParcel(parcel2, 1);
                return true;
            case 24:
                t56 t56Var14 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                Bundle bundle2 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                zk5.m12014d(parcel);
                m5778u(t56Var14);
                String str2 = t56Var14.f15895a;
                lh0.m7228k(str2);
                if (!c0538b.m2091f0().m3630Z(null, tq5.f16376T0)) {
                    try {
                        list = (List) c0538b.mo2084c().m1247V(new yu5(this, t56Var14, bundle2, i2)).get();
                    } catch (InterruptedException | ExecutionException e3) {
                        c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str2), e3, "Failed to get trigger URIs. appId");
                        list = Collections.EMPTY_LIST;
                    }
                    break;
                } else {
                    try {
                        list = (List) c0538b.mo2084c().m1248W(new yu5(this, t56Var14, bundle2, z ? 1 : 0)).get(10000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException e4) {
                        c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str2), e4, "Failed to get trigger URIs. appId");
                        list = Collections.EMPTY_LIST;
                    }
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(list);
                return true;
            case 25:
                t56 t56Var15 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5756B(t56Var15);
                parcel2.writeNoException();
                return true;
            case 26:
                t56 t56Var16 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5775o(t56Var16);
                parcel2.writeNoException();
                return true;
            case 27:
                t56 t56Var17 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                zk5.m12014d(parcel);
                mo5761M(t56Var17);
                parcel2.writeNoException();
                return true;
            case 29:
                t56 t56Var18 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                c36 c36Var = (c36) zk5.m12011a(parcel, c36.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    er5Var = iInterfaceQueryLocalInterface instanceof hr5 ? (hr5) iInterfaceQueryLocalInterface : new er5(strongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback", 4);
                }
                zk5.m12014d(parcel);
                mo5773l(t56Var18, c36Var, er5Var);
                parcel2.writeNoException();
                return true;
            case 30:
                t56 t56Var19 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                gb5 gb5Var = (gb5) zk5.m12011a(parcel, gb5.CREATOR);
                zk5.m12014d(parcel);
                mo5768g(t56Var19, gb5Var);
                parcel2.writeNoException();
                return true;
            case 31:
                t56 t56Var20 = (t56) zk5.m12011a(parcel, t56.CREATOR);
                Bundle bundle3 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    ar5Var = iInterfaceQueryLocalInterface2 instanceof cr5 ? (cr5) iInterfaceQueryLocalInterface2 : new ar5(strongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback", 4);
                }
                zk5.m12014d(parcel);
                mo5780z(t56Var20, bundle3, ar5Var);
                parcel2.writeNoException();
                return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5765c(Runnable runnable) {
        C0538b c0538b = this.f7556a;
        if (c0538b.mo2084c().m1246U()) {
            runnable.run();
        } else {
            c0538b.mo2084c().m1251Z(runnable);
        }
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: e */
    public final List mo5766e(String str, String str2, boolean z, t56 t56Var) {
        m5778u(t56Var);
        String str3 = t56Var.f15895a;
        lh0.m7228k(str3);
        C0538b c0538b = this.f7556a;
        try {
            List<h46> list = (List) c0538b.mo2084c().m1247V(new pu5(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (h46 h46Var : list) {
                if (z || !j46.m6262t0(h46Var.f6351c)) {
                    arrayList.add(new f46(h46Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: f */
    public final List mo5767f(String str, String str2, String str3) {
        m5762Q(str, true);
        C0538b c0538b = this.f7556a;
        try {
            return (List) c0538b.mo2084c().m1247V(new pu5(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e) {
            c0538b.mo2082b().f3248f.m12036b(e, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: g */
    public final void mo5768g(t56 t56Var, gb5 gb5Var) {
        m5778u(t56Var);
        m5763R(new uk0(this, t56Var, gb5Var, 18, false));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: h */
    public final String mo5769h(t56 t56Var) {
        m5778u(t56Var);
        C0538b c0538b = this.f7556a;
        try {
            return (String) c0538b.mo2084c().m1247V(new iu5(c0538b, t56Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            c0538b.mo2082b().f3248f.m12037c(cs5.m2778W(t56Var.f15895a), e, "Failed to get app instance id. appId");
            return null;
        }
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: i */
    public final List mo5770i(String str, String str2, t56 t56Var) {
        m5778u(t56Var);
        String str3 = t56Var.f15895a;
        lh0.m7228k(str3);
        C0538b c0538b = this.f7556a;
        try {
            return (List) c0538b.mo2084c().m1247V(new pu5(this, str3, str, str2, 2)).get();
        } catch (InterruptedException | ExecutionException e) {
            c0538b.mo2082b().f3248f.m12036b(e, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: j */
    public final void mo5771j(kd5 kd5Var, t56 t56Var) {
        lh0.m7228k(kd5Var);
        lh0.m7228k(kd5Var.f9121c);
        m5778u(t56Var);
        kd5 kd5Var2 = new kd5(kd5Var);
        kd5Var2.f9119a = t56Var.f15895a;
        m5763R(new uk0(this, kd5Var2, t56Var, 14));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: k */
    public final byte[] mo5772k(String str, rk5 rk5Var) {
        lh0.m7225h(str);
        lh0.m7228k(rk5Var);
        m5762Q(str, true);
        C0538b c0538b = this.f7556a;
        zr5 zr5Var = c0538b.mo2082b().f3243B;
        gu5 gu5Var = c0538b.f2458A;
        sr5 sr5Var = gu5Var.f6174y;
        String str2 = rk5Var.f14853a;
        zr5Var.m12036b(sr5Var.m9900a(str2), "Log and bundle. event");
        c0538b.mo2088e().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) c0538b.mo2084c().m1248W(new ta1(this, rk5Var, str)).get();
            if (bArr == null) {
                c0538b.mo2082b().f3248f.m12036b(cs5.m2778W(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            c0538b.mo2088e().getClass();
            c0538b.mo2082b().f3243B.m12038d("Log and bundle processed. event, size, time_ms", gu5Var.f6174y.m9900a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            c0538b.mo2082b().f3248f.m12038d("Failed to log and bundle. appId, event, error", cs5.m2778W(str), gu5Var.f6174y.m9900a(str2), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            c0538b.mo2082b().f3248f.m12038d("Failed to log and bundle. appId, event, error", cs5.m2778W(str), gu5Var.f6174y.m9900a(str2), e);
            return null;
        }
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: l */
    public final void mo5773l(t56 t56Var, c36 c36Var, hr5 hr5Var) {
        m5778u(t56Var);
        String str = t56Var.f15895a;
        lh0.m7228k(str);
        this.f7556a.mo2084c().m1249X(new RunnableC2679q(this, str, c36Var, hr5Var, 5, false));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: m */
    public final void mo5774m(t56 t56Var) {
        m5778u(t56Var);
        m5763R(new ju5(this, t56Var, 2));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: o */
    public final void mo5775o(t56 t56Var) {
        lh0.m7225h(t56Var.f15895a);
        lh0.m7228k(t56Var.f15881H);
        m5765c(new ju5(this, t56Var, 5));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: r */
    public final void mo5776r(String str, String str2, long j, String str3) {
        m5763R(new lu5(this, str2, str3, str, j, 0));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: s */
    public final void mo5777s(f46 f46Var, t56 t56Var) {
        lh0.m7228k(f46Var);
        m5778u(t56Var);
        m5763R(new uk0(this, f46Var, t56Var, 17));
    }

    /* JADX INFO: renamed from: u */
    public final void m5778u(t56 t56Var) {
        lh0.m7228k(t56Var);
        String str = t56Var.f15895a;
        lh0.m7225h(str);
        m5762Q(str, false);
        this.f7556a.m2103l0().m6281U(t56Var.f15896b);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: x */
    public final void mo5779x(t56 t56Var) {
        m5778u(t56Var);
        m5763R(new ju5(this, t56Var, 0));
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: z */
    public final void mo5780z(t56 t56Var, Bundle bundle, cr5 cr5Var) {
        m5778u(t56Var);
        String str = t56Var.f15895a;
        lh0.m7228k(str);
        this.f7556a.mo2084c().m1249X(new vp3(this, t56Var, bundle, cr5Var, str));
    }
}
