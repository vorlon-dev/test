package p000;

import androidx.media3.extractor.p003ts.TsExtractor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gg4 {

    /* JADX INFO: renamed from: u */
    public static final char[] f5875u;

    /* JADX INFO: renamed from: v */
    public static final int[] f5876v = {8364, TsExtractor.TS_STREAM_TYPE_AC3, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* JADX INFO: renamed from: a */
    public final C2393jy f5877a;

    /* JADX INFO: renamed from: b */
    public final u93 f5878b;

    /* JADX INFO: renamed from: h */
    public final xf4 f5884h;

    /* JADX INFO: renamed from: i */
    public final wf4 f5885i;

    /* JADX INFO: renamed from: j */
    public yf4 f5886j;

    /* JADX INFO: renamed from: n */
    public final zf4 f5890n;

    /* JADX INFO: renamed from: o */
    public String f5891o;

    /* JADX INFO: renamed from: p */
    public String f5892p;

    /* JADX INFO: renamed from: q */
    public int f5893q;

    /* JADX INFO: renamed from: c */
    public yi4 f5879c = yi4.f19741a;

    /* JADX INFO: renamed from: d */
    public ag4 f5880d = null;

    /* JADX INFO: renamed from: e */
    public boolean f5881e = false;

    /* JADX INFO: renamed from: f */
    public final bm0 f5882f = new bm0(17, false);

    /* JADX INFO: renamed from: k */
    public final sf4 f5887k = new sf4();

    /* JADX INFO: renamed from: l */
    public final uf4 f5888l = new uf4();

    /* JADX INFO: renamed from: m */
    public final tf4 f5889m = new tf4();

    /* JADX INFO: renamed from: r */
    public int f5894r = 0;

    /* JADX INFO: renamed from: s */
    public final int[] f5895s = new int[1];

    /* JADX INFO: renamed from: t */
    public final int[] f5896t = new int[2];

    /* JADX INFO: renamed from: g */
    public final int f5883g = 1;

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        f5875u = cArr;
        Arrays.sort(cArr);
    }

    public gg4(kh1 kh1Var) {
        xf4 xf4Var = new xf4(2, kh1Var);
        this.f5884h = xf4Var;
        this.f5886j = xf4Var;
        this.f5885i = new wf4(3, kh1Var);
        zf4 zf4Var = new zf4(6, kh1Var);
        zf4Var.f20485k = true;
        this.f5890n = zf4Var;
        this.f5877a = kh1Var.f9216b;
        this.f5878b = kh1Var.f9215a.f19485b;
    }

    /* JADX INFO: renamed from: a */
    public final void m4159a(yi4 yi4Var) {
        m4173o(yi4Var);
        this.f5877a.m6626b();
    }

    /* JADX INFO: renamed from: b */
    public final void m4160b(String str, Object... objArr) {
        u93 u93Var = this.f5878b;
        if (u93Var.m10338a()) {
            u93Var.add(new tx1(this.f5877a, String.format("Invalid character reference: ".concat(str), objArr)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01be  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x0200  */
    /* JADX WARN: Code duplicated, block: B:122:0x020e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0218  */
    /* JADX WARN: Code duplicated, block: B:125:0x021d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0220  */
    /* JADX WARN: Code duplicated, block: B:128:0x0224  */
    /* JADX WARN: Code duplicated, block: B:130:0x0227  */
    /* JADX WARN: Code duplicated, block: B:132:0x022c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x022e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x022f  */
    /* JADX WARN: Code duplicated, block: B:149:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:150:? A[LOOP:4: B:95:0x0198->B:150:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:62:0x0100  */
    /* JADX WARN: Code duplicated, block: B:64:0x0113  */
    /* JADX WARN: Code duplicated, block: B:78:0x0163  */
    /* JADX WARN: Code duplicated, block: B:79:0x0168  */
    /* JADX WARN: Code duplicated, block: B:82:0x016c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0176  */
    /* JADX WARN: Code duplicated, block: B:85:0x017b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0186  */
    /* JADX WARN: Code duplicated, block: B:94:0x0192  */
    /* JADX WARN: Code duplicated, block: B:97:0x019e  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01dc, code lost:
    
        if (r0.m6628c0('=', '-', '_') == false) goto L116;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] m4161c(java.lang.Character r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.gg4.m4161c(java.lang.Character, boolean):int[]");
    }

    /* JADX INFO: renamed from: d */
    public final yf4 m4162d(boolean z) {
        yf4 yf4Var;
        if (z) {
            yf4Var = this.f5884h;
            yf4Var.mo367f();
        } else {
            yf4Var = this.f5885i;
            yf4Var.mo367f();
        }
        this.f5886j = yf4Var;
        return yf4Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m4163e() {
        this.f5882f.m1565u();
    }

    /* JADX INFO: renamed from: f */
    public final void m4164f(char c) {
        sf4 sf4Var = this.f5887k;
        sf4Var.f15422d.m1554i(c);
        sf4Var.f300b = this.f5894r;
        sf4Var.f301c = this.f5877a.m6632g0();
    }

    /* JADX INFO: renamed from: g */
    public final void m4165g(ag4 ag4Var) {
        if (this.f5881e) {
            throw new pq4("Must be false");
        }
        this.f5880d = ag4Var;
        this.f5881e = true;
        ag4Var.f300b = this.f5893q;
        C2393jy c2393jy = this.f5877a;
        ag4Var.f301c = c2393jy.m6632g0();
        this.f5894r = c2393jy.m6632g0();
        int i = ag4Var.f299a;
        if (i == 2) {
            this.f5891o = ((xf4) ag4Var).f19644d.m1568x();
            this.f5892p = null;
        } else if (i == 3) {
            wf4 wf4Var = (wf4) ag4Var;
            if (wf4Var.f19647g != null) {
                Object[] objArr = {wf4Var.m11600l()};
                u93 u93Var = this.f5878b;
                if (u93Var.m10338a()) {
                    u93Var.add(new tx1(c2393jy, "Attributes incorrectly present on end tag [/%s]", objArr));
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4166h(String str) {
        sf4 sf4Var = this.f5887k;
        sf4Var.f15422d.m1555j(str);
        sf4Var.f300b = this.f5894r;
        sf4Var.f301c = this.f5877a.m6632g0();
    }

    /* JADX INFO: renamed from: i */
    public final void m4167i() {
        m4165g(this.f5889m);
    }

    /* JADX INFO: renamed from: j */
    public final void m4168j() {
        m4165g(this.f5888l);
    }

    /* JADX INFO: renamed from: k */
    public final void m4169k() {
        yf4 yf4Var = this.f5886j;
        if (yf4Var.f19648h.m1559o()) {
            yf4Var.m11599k();
        }
        m4165g(this.f5886j);
    }

    /* JADX INFO: renamed from: l */
    public final void m4170l(yi4 yi4Var) {
        u93 u93Var = this.f5878b;
        if (u93Var.m10338a()) {
            u93Var.add(new tx1(this.f5877a, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{yi4Var}));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4171m(yi4 yi4Var) {
        u93 u93Var = this.f5878b;
        if (u93Var.m10338a()) {
            C2393jy c2393jy = this.f5877a;
            u93Var.add(new tx1(c2393jy, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(c2393jy.m6621W()), yi4Var}));
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m4172n() {
        return this.f5891o != null && this.f5886j.f19644d.m1568x().equalsIgnoreCase(this.f5891o);
    }

    /* JADX INFO: renamed from: o */
    public final void m4173o(yi4 yi4Var) {
        if (yi4Var == yi4.f19770w) {
            this.f5893q = this.f5877a.m6632g0();
        }
        this.f5879c = yi4Var;
    }
}
