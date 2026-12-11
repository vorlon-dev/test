package p000;

import android.os.Build;
import androidx.media3.common.C0104C;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hu5 extends aa5 {
    private static final hu5 zzaw;
    private static volatile qb5 zzax;
    private long zzA;
    private int zzB;
    private String zzC;
    private String zzD;
    private boolean zzE;
    private ma5 zzF;
    private String zzG;
    private int zzH;
    private int zzI;
    private int zzJ;
    private String zzK;
    private long zzL;
    private long zzM;
    private String zzN;
    private String zzO;
    private int zzP;
    private String zzQ;
    private ku5 zzR;
    private ha5 zzS;
    private long zzT;
    private long zzU;
    private String zzV;
    private String zzW;
    private int zzX;
    private boolean zzY;
    private String zzZ;
    private boolean zzaa;
    private yt5 zzab;
    private String zzac;
    private ma5 zzad;
    private String zzae;
    private long zzaf;
    private boolean zzag;
    private String zzah;
    private boolean zzai;
    private String zzaj;
    private int zzak;
    private String zzal;
    private vs5 zzam;
    private int zzan;
    private qs5 zzao;
    private String zzap;
    private uu5 zzaq;
    private long zzar;
    private String zzas;
    private it5 zzat;
    private String zzau;
    private ma5 zzav;
    private int zzb;
    private int zze;
    private int zzf;
    private ma5 zzg;
    private ma5 zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private String zzn;
    private String zzo;
    private String zzp;
    private String zzq;
    private int zzr;
    private String zzs;
    private String zzt;
    private String zzu;
    private long zzv;
    private long zzw;
    private String zzx;
    private boolean zzy;
    private String zzz;

    static {
        hu5 hu5Var = new hu5();
        zzaw = hu5Var;
        aa5.m272o(hu5.class, hu5Var);
    }

    public hu5() {
        ub5 ub5Var = ub5.f16878e;
        this.zzg = ub5Var;
        this.zzh = ub5Var;
        this.zzn = "";
        this.zzo = "";
        this.zzp = "";
        this.zzq = "";
        this.zzs = "";
        this.zzt = "";
        this.zzu = "";
        this.zzx = "";
        this.zzz = "";
        this.zzC = "";
        this.zzD = "";
        this.zzF = ub5Var;
        this.zzG = "";
        this.zzK = "";
        this.zzN = "";
        this.zzO = "";
        this.zzQ = "";
        this.zzS = ca5.f2146e;
        this.zzV = "";
        this.zzW = "";
        this.zzZ = "";
        this.zzac = "";
        this.zzad = ub5Var;
        this.zzae = "";
        this.zzah = "";
        this.zzaj = "";
        this.zzal = "";
        this.zzap = "";
        this.zzas = "";
        this.zzau = "";
        this.zzav = ub5Var;
    }

    /* JADX INFO: renamed from: Y */
    public static fu5 m4567Y() {
        return (fu5) zzaw.m281j();
    }

    /* JADX INFO: renamed from: Z */
    public static fu5 m4568Z(hu5 hu5Var) {
        x95 x95VarM281j = zzaw.m281j();
        x95VarM281j.m11223f(hu5Var);
        return (fu5) x95VarM281j;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m4569A() {
        return (this.zzb & 131072) != 0;
    }

    /* JADX INFO: renamed from: A0 */
    public final String m4570A0() {
        return this.zzac;
    }

    /* JADX INFO: renamed from: A1 */
    public final /* synthetic */ void m4571A1(long j) {
        this.zzb |= 16384;
        this.zzv = j;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m4572B() {
        return this.zzy;
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m4573B0() {
        return (this.zze & 32768) != 0;
    }

    /* JADX INFO: renamed from: B1 */
    public final /* synthetic */ void m4574B1() {
        this.zzb |= 32768;
        this.zzw = 161000L;
    }

    /* JADX INFO: renamed from: C */
    public final String m4575C() {
        return this.zzz;
    }

    /* JADX INFO: renamed from: C0 */
    public final long m4576C0() {
        return this.zzaf;
    }

    /* JADX INFO: renamed from: C1 */
    public final /* synthetic */ void m4577C1(String str) {
        str.getClass();
        this.zzb |= 65536;
        this.zzx = str;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m4578D() {
        return (this.zzb & 524288) != 0;
    }

    /* JADX INFO: renamed from: D0 */
    public final boolean m4579D0() {
        return this.zzag;
    }

    /* JADX INFO: renamed from: D1 */
    public final /* synthetic */ void m4580D1() {
        this.zzb &= -65537;
        this.zzx = zzaw.zzx;
    }

    /* JADX INFO: renamed from: E */
    public final long m4581E() {
        return this.zzA;
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m4582E0() {
        return (this.zze & 131072) != 0;
    }

    /* JADX INFO: renamed from: E1 */
    public final /* synthetic */ void m4583E1(boolean z) {
        this.zzb |= 131072;
        this.zzy = z;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m4584F() {
        return (this.zzb & 1048576) != 0;
    }

    /* JADX INFO: renamed from: F0 */
    public final String m4585F0() {
        return this.zzah;
    }

    /* JADX INFO: renamed from: F1 */
    public final /* synthetic */ void m4586F1() {
        this.zzb &= -131073;
        this.zzy = false;
    }

    /* JADX INFO: renamed from: G */
    public final int m4587G() {
        return this.zzB;
    }

    /* JADX INFO: renamed from: G0 */
    public final boolean m4588G0() {
        return (this.zze & FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW) != 0;
    }

    /* JADX INFO: renamed from: G1 */
    public final /* synthetic */ void m4589G1(String str) {
        this.zzb |= FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW;
        this.zzz = str;
    }

    /* JADX INFO: renamed from: H */
    public final String m4590H() {
        return this.zzC;
    }

    /* JADX INFO: renamed from: H0 */
    public final boolean m4591H0() {
        return this.zzai;
    }

    /* JADX INFO: renamed from: H1 */
    public final /* synthetic */ void m4592H1() {
        this.zzb &= -262145;
        this.zzz = zzaw.zzz;
    }

    /* JADX INFO: renamed from: I */
    public final String m4593I() {
        return this.zzD;
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m4594I0() {
        return (this.zze & 524288) != 0;
    }

    /* JADX INFO: renamed from: I1 */
    public final /* synthetic */ void m4595I1(long j) {
        this.zzb |= 524288;
        this.zzA = j;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m4596J() {
        return (this.zzb & 8388608) != 0;
    }

    /* JADX INFO: renamed from: J0 */
    public final String m4597J0() {
        return this.zzaj;
    }

    /* JADX INFO: renamed from: J1 */
    public final /* synthetic */ void m4598J1(int i) {
        this.zzb |= 1048576;
        this.zzB = i;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m4599K() {
        return this.zzE;
    }

    /* JADX INFO: renamed from: K0 */
    public final int m4600K0() {
        return this.zzak;
    }

    /* JADX INFO: renamed from: K1 */
    public final /* synthetic */ void m4601K1(String str) {
        this.zzb |= 2097152;
        this.zzC = str;
    }

    /* JADX INFO: renamed from: L */
    public final ma5 m4602L() {
        return this.zzF;
    }

    /* JADX INFO: renamed from: L0 */
    public final boolean m4603L0() {
        return (this.zze & 4194304) != 0;
    }

    /* JADX INFO: renamed from: L1 */
    public final /* synthetic */ void m4604L1() {
        this.zzb &= -2097153;
        this.zzC = zzaw.zzC;
    }

    /* JADX INFO: renamed from: M */
    public final String m4605M() {
        return this.zzG;
    }

    /* JADX INFO: renamed from: M0 */
    public final vs5 m4606M0() {
        vs5 vs5Var = this.zzam;
        return vs5Var == null ? vs5.m10720B() : vs5Var;
    }

    /* JADX INFO: renamed from: M1 */
    public final /* synthetic */ void m4607M1(String str) {
        str.getClass();
        this.zzb |= 4194304;
        this.zzD = str;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m4608N() {
        return (this.zzb & 33554432) != 0;
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m4609N0() {
        return (this.zze & 8388608) != 0;
    }

    /* JADX INFO: renamed from: N1 */
    public final /* synthetic */ void m4610N1() {
        this.zzb |= 8388608;
        this.zzE = false;
    }

    /* JADX INFO: renamed from: O */
    public final int m4611O() {
        return this.zzH;
    }

    /* JADX INFO: renamed from: O0 */
    public final int m4612O0() {
        return this.zzan;
    }

    /* JADX INFO: renamed from: O1 */
    public final void m4613O1(ArrayList arrayList) {
        ma5 ma5Var = this.zzF;
        if (!((p85) ma5Var).f13257a) {
            this.zzF = vc4.m10667t(ma5Var);
        }
        o85.m8007d(arrayList, this.zzF);
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4614P() {
        return (this.zzb & C0104C.BUFFER_FLAG_LAST_SAMPLE) != 0;
    }

    /* JADX INFO: renamed from: P0 */
    public final boolean m4615P0() {
        return (this.zze & 16777216) != 0;
    }

    /* JADX INFO: renamed from: P1 */
    public final void m4616P1() {
        this.zzF = ub5.f16878e;
    }

    /* JADX INFO: renamed from: Q */
    public final long m4617Q() {
        return this.zzL;
    }

    /* JADX INFO: renamed from: Q0 */
    public final qs5 m4618Q0() {
        qs5 qs5Var = this.zzao;
        return qs5Var == null ? qs5.m9361Z() : qs5Var;
    }

    /* JADX INFO: renamed from: Q1 */
    public final /* synthetic */ void m4619Q1(String str) {
        this.zzb |= 16777216;
        this.zzG = str;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m4620R() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m4621R0() {
        return (this.zze & C0104C.BUFFER_FLAG_NOT_DEPENDED_ON) != 0;
    }

    /* JADX INFO: renamed from: R1 */
    public final /* synthetic */ void m4622R1(int i) {
        this.zzb |= 33554432;
        this.zzH = i;
    }

    /* JADX INFO: renamed from: S */
    public final String m4623S() {
        return this.zzN;
    }

    /* JADX INFO: renamed from: S0 */
    public final uu5 m4624S0() {
        uu5 uu5Var = this.zzaq;
        return uu5Var == null ? uu5.m10461v() : uu5Var;
    }

    /* JADX INFO: renamed from: S1 */
    public final /* synthetic */ void m4625S1() {
        this.zzb &= -268435457;
        this.zzK = zzaw.zzK;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m4626T() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: T0 */
    public final int m4627T0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: T1 */
    public final List m4628T1() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m4629U() {
        return (this.zze & C0104C.BUFFER_FLAG_FIRST_SAMPLE) != 0;
    }

    /* JADX INFO: renamed from: U0 */
    public final /* synthetic */ void m4630U0(long j) {
        this.zzb |= C0104C.BUFFER_FLAG_LAST_SAMPLE;
        this.zzL = j;
    }

    /* JADX INFO: renamed from: U1 */
    public final void m4631U1() {
        ma5 ma5Var = this.zzg;
        if (((p85) ma5Var).f13257a) {
            return;
        }
        this.zzg = vc4.m10667t(ma5Var);
    }

    /* JADX INFO: renamed from: V */
    public final long m4632V() {
        return this.zzar;
    }

    /* JADX INFO: renamed from: V0 */
    public final /* synthetic */ void m4633V0(String str) {
        str.getClass();
        this.zzb |= Integer.MIN_VALUE;
        this.zzN = str;
    }

    /* JADX INFO: renamed from: V1 */
    public final void m4634V1() {
        ma5 ma5Var = this.zzh;
        if (((p85) ma5Var).f13257a) {
            return;
        }
        this.zzh = vc4.m10667t(ma5Var);
    }

    /* JADX INFO: renamed from: W */
    public final boolean m4635W() {
        return (this.zze & C0104C.BUFFER_FLAG_LAST_SAMPLE) != 0;
    }

    /* JADX INFO: renamed from: W0 */
    public final /* synthetic */ void m4636W0() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzN = zzaw.zzN;
    }

    /* JADX INFO: renamed from: W1 */
    public final void m4637W1(List list) {
        ma5 ma5Var = this.zzav;
        if (!((p85) ma5Var).f13257a) {
            this.zzav = vc4.m10667t(ma5Var);
        }
        o85.m8007d(list, this.zzav);
    }

    /* JADX INFO: renamed from: X */
    public final it5 m4638X() {
        it5 it5Var = this.zzat;
        return it5Var == null ? it5.m5747v() : it5Var;
    }

    /* JADX INFO: renamed from: X0 */
    public final /* synthetic */ void m4639X0(int i) {
        this.zze |= 2;
        this.zzP = i;
    }

    /* JADX INFO: renamed from: X1 */
    public final int m4640X1() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m4641Y0(List list) {
        RandomAccess randomAccess = this.zzS;
        if (!((p85) randomAccess).f13257a) {
            ca5 ca5Var = (ca5) randomAccess;
            int i = ca5Var.f2148c;
            this.zzS = ca5Var.zzg(i + i);
        }
        o85.m8007d(list, this.zzS);
    }

    /* JADX INFO: renamed from: Y1 */
    public final ot5 m4642Y1(int i) {
        return (ot5) this.zzg.get(i);
    }

    /* JADX INFO: renamed from: Z0 */
    public final /* synthetic */ void m4643Z0(long j) {
        this.zze |= 16;
        this.zzT = j;
    }

    /* JADX INFO: renamed from: Z1 */
    public final ma5 m4644Z1() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: a0 */
    public final /* synthetic */ void m4645a0() {
        this.zzb |= 1;
        this.zzf = 1;
    }

    /* JADX INFO: renamed from: a1 */
    public final /* synthetic */ void m4646a1(long j) {
        this.zze |= 32;
        this.zzU = j;
    }

    /* JADX INFO: renamed from: a2 */
    public final int m4647a2() {
        return this.zzh.size();
    }

    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ void m4648b0(int i, ot5 ot5Var) {
        m4631U1();
        this.zzg.set(i, ot5Var);
    }

    /* JADX INFO: renamed from: b1 */
    public final /* synthetic */ void m4649b1(String str) {
        this.zze |= 128;
        this.zzW = str;
    }

    /* JADX INFO: renamed from: b2 */
    public final xu5 m4650b2(int i) {
        return (xu5) this.zzh.get(i);
    }

    /* JADX INFO: renamed from: c0 */
    public final /* synthetic */ void m4651c0(ot5 ot5Var) {
        m4631U1();
        this.zzg.add(ot5Var);
    }

    /* JADX INFO: renamed from: c1 */
    public final /* synthetic */ void m4652c1(String str) {
        str.getClass();
        this.zze |= 8192;
        this.zzac = str;
    }

    /* JADX INFO: renamed from: c2 */
    public final boolean m4653c2() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final /* synthetic */ void m4654d0(Iterable iterable) {
        m4631U1();
        o85.m8007d(iterable, this.zzg);
    }

    /* JADX INFO: renamed from: d1 */
    public final /* synthetic */ void m4655d1() {
        this.zze &= -8193;
        this.zzac = zzaw.zzac;
    }

    /* JADX INFO: renamed from: d2 */
    public final long m4656d2() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4657e0() {
        this.zzg = ub5.f16878e;
    }

    /* JADX INFO: renamed from: e1 */
    public final void m4658e1(Set set) {
        ma5 ma5Var = this.zzad;
        if (!((p85) ma5Var).f13257a) {
            this.zzad = vc4.m10667t(ma5Var);
        }
        o85.m8007d(set, this.zzad);
    }

    /* JADX INFO: renamed from: e2 */
    public final boolean m4659e2() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ void m4660f0(int i) {
        m4631U1();
        this.zzg.remove(i);
    }

    /* JADX INFO: renamed from: f1 */
    public final /* synthetic */ void m4661f1(String str) {
        str.getClass();
        this.zze |= 16384;
        this.zzae = str;
    }

    /* JADX INFO: renamed from: f2 */
    public final long m4662f2() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m4663g0(int i, xu5 xu5Var) {
        m4634V1();
        this.zzh.set(i, xu5Var);
    }

    /* JADX INFO: renamed from: g1 */
    public final /* synthetic */ void m4664g1(long j) {
        this.zze |= 32768;
        this.zzaf = j;
    }

    /* JADX INFO: renamed from: g2 */
    public final boolean m4665g2() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m4666h0(xu5 xu5Var) {
        m4634V1();
        this.zzh.add(xu5Var);
    }

    /* JADX INFO: renamed from: h1 */
    public final /* synthetic */ void m4667h1(boolean z) {
        this.zze |= 65536;
        this.zzag = z;
    }

    /* JADX INFO: renamed from: h2 */
    public final long m4668h2() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m4669i0(int i) {
        m4634V1();
        this.zzh.remove(i);
    }

    /* JADX INFO: renamed from: i1 */
    public final /* synthetic */ void m4670i1(String str) {
        this.zze |= 131072;
        this.zzah = str;
    }

    /* JADX INFO: renamed from: i2 */
    public final boolean m4671i2() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m4672j0(long j) {
        this.zzb |= 2;
        this.zzi = j;
    }

    /* JADX INFO: renamed from: j1 */
    public final /* synthetic */ void m4673j1(boolean z) {
        this.zze |= FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW;
        this.zzai = z;
    }

    /* JADX INFO: renamed from: j2 */
    public final long m4674j2() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m4675k0() {
        this.zzb &= -3;
        this.zzi = 0L;
    }

    /* JADX INFO: renamed from: k1 */
    public final /* synthetic */ void m4676k1(String str) {
        str.getClass();
        this.zze |= 524288;
        this.zzaj = str;
    }

    /* JADX INFO: renamed from: k2 */
    public final boolean m4677k2() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m4678l0(long j) {
        this.zzb |= 4;
        this.zzj = j;
    }

    /* JADX INFO: renamed from: l1 */
    public final /* synthetic */ void m4679l1(int i) {
        this.zze |= 1048576;
        this.zzak = i;
    }

    /* JADX INFO: renamed from: l2 */
    public final long m4680l2() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m4681m0(long j) {
        this.zzb |= 8;
        this.zzk = j;
    }

    /* JADX INFO: renamed from: m1 */
    public final /* synthetic */ void m4682m1(vs5 vs5Var) {
        this.zzam = vs5Var;
        this.zze |= 4194304;
    }

    /* JADX INFO: renamed from: m2 */
    public final String m4683m2() {
        return this.zzn;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m4684n0(long j) {
        this.zzb |= 16;
        this.zzl = j;
    }

    /* JADX INFO: renamed from: n1 */
    public final /* synthetic */ void m4685n1(int i) {
        this.zze |= 8388608;
        this.zzan = i;
    }

    /* JADX INFO: renamed from: n2 */
    public final String m4686n2() {
        return this.zzo;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m4687o0() {
        this.zzb &= -17;
        this.zzl = 0L;
    }

    /* JADX INFO: renamed from: o1 */
    public final /* synthetic */ void m4688o1(qs5 qs5Var) {
        this.zzao = qs5Var;
        this.zze |= 16777216;
    }

    /* JADX INFO: renamed from: o2 */
    public final String m4689o2() {
        return this.zzp;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m4690p0(long j) {
        this.zzb |= 32;
        this.zzm = j;
    }

    /* JADX INFO: renamed from: p1 */
    public final /* synthetic */ void m4691p1(uu5 uu5Var) {
        this.zzaq = uu5Var;
        this.zze |= C0104C.BUFFER_FLAG_NOT_DEPENDED_ON;
    }

    /* JADX INFO: renamed from: p2 */
    public final String m4692p2() {
        return this.zzq;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m4693q0() {
        this.zzb &= -33;
        this.zzm = 0L;
    }

    /* JADX INFO: renamed from: q1 */
    public final /* synthetic */ void m4694q1(long j) {
        this.zze |= C0104C.BUFFER_FLAG_FIRST_SAMPLE;
        this.zzar = j;
    }

    /* JADX INFO: renamed from: q2 */
    public final boolean m4695q2() {
        return (this.zzb & 1024) != 0;
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m4696r0() {
        this.zzb |= 64;
        this.zzn = "android";
    }

    /* JADX INFO: renamed from: r1 */
    public final /* synthetic */ void m4697r1(it5 it5Var) {
        this.zzat = it5Var;
        this.zze |= C0104C.BUFFER_FLAG_LAST_SAMPLE;
    }

    /* JADX INFO: renamed from: r2 */
    public final int m4698r2() {
        return this.zzr;
    }

    @Override // p000.aa5
    /* JADX INFO: renamed from: s */
    public final Object mo285s(int i) {
        qb5 y95Var;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wb5(zzaw, "\u0004E\u0000\u0002\u0001YE\u0000\u0006\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=Xဈ>Y\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", ot5.class, "zzh", xu5.class, "zzi", "zzj", "zzk", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzl", "zzE", "zzF", zs5.class, "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", j85.f8267h, "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", xp5.class});
        }
        if (i2 == 3) {
            return new hu5();
        }
        if (i2 == 4) {
            return new fu5(zzaw);
        }
        if (i2 == 5) {
            return zzaw;
        }
        if (i2 != 6) {
            throw null;
        }
        qb5 qb5Var = zzax;
        if (qb5Var != null) {
            return qb5Var;
        }
        synchronized (hu5.class) {
            try {
                y95Var = zzax;
                if (y95Var == null) {
                    y95Var = new y95(zzaw);
                    zzax = y95Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y95Var;
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m4699s0(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzo = str;
    }

    /* JADX INFO: renamed from: s1 */
    public final /* synthetic */ void m4700s1(String str) {
        str.getClass();
        this.zze |= 1073741824;
        this.zzau = str;
    }

    /* JADX INFO: renamed from: s2 */
    public final String m4701s2() {
        return this.zzs;
    }

    /* JADX INFO: renamed from: t */
    public final String m4702t() {
        return this.zzt;
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m4703t0() {
        return (this.zze & 2) != 0;
    }

    /* JADX INFO: renamed from: t1 */
    public final /* synthetic */ void m4704t1() {
        String str = Build.MODEL;
        str.getClass();
        this.zzb |= 256;
        this.zzp = str;
    }

    /* JADX INFO: renamed from: u */
    public final String m4705u() {
        return this.zzu;
    }

    /* JADX INFO: renamed from: u0 */
    public final int m4706u0() {
        return this.zzP;
    }

    /* JADX INFO: renamed from: u1 */
    public final /* synthetic */ void m4707u1() {
        this.zzb &= -257;
        this.zzp = zzaw.zzp;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m4708v() {
        return (this.zzb & 16384) != 0;
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m4709v0() {
        return (this.zze & 16) != 0;
    }

    /* JADX INFO: renamed from: v1 */
    public final /* synthetic */ void m4710v1(String str) {
        str.getClass();
        this.zzb |= 512;
        this.zzq = str;
    }

    /* JADX INFO: renamed from: w */
    public final long m4711w() {
        return this.zzv;
    }

    /* JADX INFO: renamed from: w0 */
    public final long m4712w0() {
        return this.zzT;
    }

    /* JADX INFO: renamed from: w1 */
    public final /* synthetic */ void m4713w1(int i) {
        this.zzb |= 1024;
        this.zzr = i;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m4714x() {
        return (this.zzb & 32768) != 0;
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m4715x0() {
        return (this.zze & 128) != 0;
    }

    /* JADX INFO: renamed from: x1 */
    public final /* synthetic */ void m4716x1(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzs = str;
    }

    /* JADX INFO: renamed from: y */
    public final long m4717y() {
        return this.zzw;
    }

    /* JADX INFO: renamed from: y0 */
    public final String m4718y0() {
        return this.zzW;
    }

    /* JADX INFO: renamed from: y1 */
    public final /* synthetic */ void m4719y1(String str) {
        str.getClass();
        this.zzb |= 4096;
        this.zzt = str;
    }

    /* JADX INFO: renamed from: z */
    public final String m4720z() {
        return this.zzx;
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m4721z0() {
        return (this.zze & 8192) != 0;
    }

    /* JADX INFO: renamed from: z1 */
    public final /* synthetic */ void m4722z1(String str) {
        str.getClass();
        this.zzb |= 8192;
        this.zzu = str;
    }
}
