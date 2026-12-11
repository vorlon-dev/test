package p000;

import androidx.webkit.ProxyConfig;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.GMTDateParser;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nj3 implements AutoCloseable {

    /* JADX INFO: renamed from: d */
    public static final char[] f11190d = {'>', '+', '~'};

    /* JADX INFO: renamed from: e */
    public static final String[] f11191e = {"=", "!=", "^=", "$=", "*=", "~="};

    /* JADX INFO: renamed from: f */
    public static final char[] f11192f = {',', ')'};

    /* JADX INFO: renamed from: v */
    public static final Pattern f11193v = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* JADX INFO: renamed from: w */
    public static final Pattern f11194w = Pattern.compile("([+-])?(\\d+)");

    /* JADX INFO: renamed from: a */
    public final eg4 f11195a;

    /* JADX INFO: renamed from: b */
    public final String f11196b;

    /* JADX INFO: renamed from: c */
    public boolean f11197c;

    public nj3(String str) {
        oq4.m8561A(str);
        String strTrim = str.trim();
        this.f11196b = strTrim;
        this.f11195a = new eg4(strTrim);
    }

    /* JADX INFO: renamed from: U */
    public static at0 m7743U(String str) {
        try {
            nj3 nj3Var = new nj3(str);
            try {
                at0 at0VarM7750W = nj3Var.m7750W();
                eg4 eg4Var = nj3Var.f11195a;
                eg4Var.m3404p();
                C2393jy c2393jy = eg4Var.f4374a;
                if (!c2393jy.m6622X()) {
                    throw new hw3("Could not parse query '%s': unexpected token at '%s'", nj3Var.f11196b, c2393jy.m6620V());
                }
                nj3Var.close();
                return at0VarM7750W;
            } catch (Throwable th) {
                try {
                    nj3Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalArgumentException e) {
            throw new hw3(e.getMessage());
        }
        throw new hw3(e.getMessage());
    }

    /* JADX INFO: renamed from: b */
    public static at0 m7744b(at0 at0Var, at0 at0Var2) {
        if (at0Var == null) {
            return at0Var2;
        }
        if (!(at0Var instanceof s10)) {
            return new s10(Arrays.asList(at0Var, at0Var2));
        }
        s10 s10Var = (s10) at0Var;
        s10Var.f16660a.add(at0Var2);
        s10Var.m10228g();
        return at0Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX INFO: renamed from: L */
    public final ys0 m7745L(boolean z, boolean z2) {
        int i;
        int i2;
        String strM7920z = nz1.m7920z(m7754o());
        if (!"odd".equals(strM7920z)) {
            if ("even".equals(strM7920z)) {
                i = 0;
            } else {
                Matcher matcher = f11193v.matcher(strM7920z);
                if (matcher.matches()) {
                    if (matcher.group(3) != null) {
                        i2 = Integer.parseInt(matcher.group(1).replaceFirst("^\\+", ""));
                    } else {
                        i2 = "-".equals(matcher.group(2)) ? -1 : 1;
                    }
                    i = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                } else {
                    Matcher matcher2 = f11194w.matcher(strM7920z);
                    if (!matcher2.matches()) {
                        throw new hw3("Could not parse nth-index '%s': unexpected format", strM7920z);
                    }
                    i = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                    i2 = 0;
                }
            }
            if (z2) {
                return z ? new ys0(i2, i, 2) : new ys0(i2, i, 3);
            }
            return z ? new ys0(i2, i, 1) : new ys0(i2, i, 0);
        }
        i = 1;
        i2 = 2;
        if (z2) {
            if (z) {
            }
        }
        if (z) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final at0 m7746Q(eg4 eg4Var) {
        int i;
        Object[] objArr;
        C2393jy c2393jy = eg4Var.f4374a;
        StringBuilder sbM6343b = j74.m6343b();
        loop0: while (true) {
            i = 0;
            objArr = 0;
            if (c2393jy.m6622X()) {
                break;
            }
            for (int i2 = 0; i2 < 6; i2++) {
                if (c2393jy.m6630e0(f11191e[i2])) {
                    break loop0;
                }
            }
            sbM6343b.append(c2393jy.m6637p());
        }
        String strM7920z = nz1.m7920z(j74.m6352k(sbM6343b));
        oq4.m8561A(strM7920z);
        if (strM7920z.equals("abs:")) {
            throw new pq4("Absolute attribute key must have a name");
        }
        eg4Var.m3404p();
        if (c2393jy.m6622X()) {
            if (strM7920z.startsWith("^")) {
                return new ss0(strM7920z.substring(1), 1);
            }
            return strM7920z.equals(ProxyConfig.MATCH_ALL_SCHEMES) ? new ss0("", 1) : new ss0(strM7920z, i, objArr == true ? 1 : 0);
        }
        if (eg4Var.m3400L('=')) {
            return new ts0(strM7920z, c2393jy.m6620V(), 0);
        }
        if (c2393jy.m6625a0("!=")) {
            return new ts0(strM7920z, c2393jy.m6620V(), 3);
        }
        if (c2393jy.m6625a0("^=")) {
            return new ts0(strM7920z, c2393jy.m6620V(), 4);
        }
        if (c2393jy.m6625a0("$=")) {
            return new ts0(strM7920z, c2393jy.m6620V(), 2);
        }
        if (c2393jy.m6625a0("*=")) {
            return new ts0(strM7920z, c2393jy.m6620V(), 1);
        }
        if (c2393jy.m6625a0("~=")) {
            return new us0(strM7920z, qm3.m9292a(c2393jy.m6620V()));
        }
        throw new hw3("Could not parse attribute query '%s': unexpected token at '%s'", this.f11196b, c2393jy.m6620V());
    }

    /* JADX INFO: renamed from: S */
    public final at0 m7747S(boolean z) {
        String str = z ? ":matchesOwn" : ":matches";
        String strM7754o = m7754o();
        oq4.m8562B(strM7754o, str.concat("(regex) query must not be empty"));
        qm3 qm3VarM9292a = qm3.m9292a(strM7754o);
        if (this.f11197c) {
            return new au2(qm3VarM9292a);
        }
        return z ? new zs0(qm3VarM9292a, 1) : new zs0(qm3VarM9292a, 0);
    }

    /* JADX INFO: renamed from: T */
    public final at0 m7748T(boolean z) {
        String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
        String strM7754o = m7754o();
        oq4.m8562B(strM7754o, str.concat("(regex) query must not be empty"));
        qm3 qm3VarM9292a = qm3.m9292a(strM7754o);
        return z ? new zs0(qm3VarM9292a, 2) : new zs0(qm3VarM9292a, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [at0] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [at0] */
    /* JADX WARN: Type inference failed for: r3v4, types: [at0] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [c84, z74] */
    /* JADX WARN: Type inference failed for: r3v8, types: [at0] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: V */
    public final at0 m7749V() {
        eg4 eg4Var = this.f11195a;
        eg4Var.m3404p();
        C2393jy c2393jy = eg4Var.f4374a;
        char[] cArr = f11190d;
        ?? rs0Var = c2393jy.m6628c0(cArr) ? new rs0(8) : m7751X();
        while (true) {
            int i = 0;
            char cM6637p = eg4Var.m3404p() ? ' ' : (char) 0;
            if (!c2393jy.m6628c0(cArr)) {
                if (!c2393jy.m6628c0(f11192f)) {
                    break;
                }
                break;
            }
            cM6637p = c2393jy.m6637p();
            if (cM6637p == 0) {
                break;
            }
            at0 at0VarM7751X = m7751X();
            if (cM6637p == ' ') {
                rs0Var = m7744b(new x74(rs0Var, i), at0VarM7751X);
            } else if (cM6637p == '+') {
                rs0Var = m7744b(new a84(rs0Var), at0VarM7751X);
            } else if (cM6637p == '>') {
                rs0Var = rs0Var instanceof z74 ? (z74) rs0Var : new z74(rs0Var);
                rs0Var.f20377d.add(at0VarM7751X);
                rs0Var.f20378e = at0VarM7751X.mo222a() + rs0Var.f20378e;
                rs0Var.f2115b |= at0VarM7751X.mo1232f();
            } else {
                if (cM6637p != '~') {
                    throw new hw3("Unknown combinator '%s'", Character.valueOf(cM6637p));
                }
                rs0Var = m7744b(new b84(rs0Var), at0VarM7751X);
            }
        }
        return rs0Var;
    }

    /* JADX INFO: renamed from: W */
    public final at0 m7750W() {
        at0 at0VarM7749V = m7749V();
        while (this.f11195a.m3400L(',')) {
            at0 at0VarM7749V2 = m7749V();
            if (at0VarM7749V instanceof t10) {
                t10 t10Var = (t10) at0VarM7749V;
                t10Var.f16660a.add(at0VarM7749V2);
                t10Var.m10228g();
            } else {
                at0VarM7749V = new t10(at0VarM7749V, at0VarM7749V2);
            }
        }
        return at0VarM7749V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X */
    public final at0 m7751X() {
        at0 ss0Var;
        at0 at0VarM7744b;
        eg4 eg4Var = this.f11195a;
        eg4Var.m3404p();
        C2393jy c2393jy = eg4Var.f4374a;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        if (Character.isLetterOrDigit(c2393jy.m6621W()) || c2393jy.m6630e0("*|")) {
            StringBuilder sbM6343b = j74.m6343b();
            while (!c2393jy.m6622X()) {
                char cM6621W = c2393jy.m6621W();
                if (cM6621W != '\\') {
                    if (!Character.isLetterOrDigit(c2393jy.m6621W()) && !c2393jy.m6628c0(eg4.f4373b)) {
                        break;
                    }
                    sbM6343b.append(cM6621W);
                    eg4Var.m3401b();
                } else {
                    eg4Var.m3401b();
                    if (c2393jy.m6622X()) {
                        break;
                    }
                    sbM6343b.append(c2393jy.m6637p());
                }
            }
            String strM7920z = nz1.m7920z(j74.m6352k(sbM6343b));
            oq4.m8561A(strM7920z);
            int i2 = 9;
            if (strM7920z.startsWith("*|")) {
                String strSubstring = strM7920z.substring(2);
                ss0Var = new t10(new ss0(strSubstring, i2, objArr4 == true ? 1 : 0), new ss0(ServerSentEventKt.COLON.concat(strSubstring), 10, objArr3 == true ? 1 : 0));
            } else if (strM7920z.endsWith("|*")) {
                ss0Var = new ss0(strM7920z.substring(0, strM7920z.length() - 2).concat(ServerSentEventKt.COLON), 11, objArr2 == true ? 1 : 0);
            } else {
                if (strM7920z.contains("|")) {
                    strM7920z = strM7920z.replace("|", ServerSentEventKt.COLON);
                }
                ss0Var = new ss0(strM7920z, i2, objArr == true ? 1 : 0);
            }
            at0VarM7744b = ss0Var;
        } else {
            at0VarM7744b = eg4Var.m3400L(GMTDateParser.ANY) ? new rs0(i) : null;
        }
        while (true) {
            at0 at0VarM7752Y = m7752Y();
            if (at0VarM7752Y == null) {
                break;
            }
            at0VarM7744b = m7744b(at0VarM7744b, at0VarM7752Y);
        }
        if (at0VarM7744b != null) {
            return at0VarM7744b;
        }
        throw new hw3("Could not parse query '%s': unexpected token at '%s'", this.f11196b, c2393jy.m6620V());
    }

    /* JADX WARN: Code restructure failed: missing block: B:256:?, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:?, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:?, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:?, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:?, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:?, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        if (r0.equals("leafnode") != true) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        r5 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        if (r0.equals("comment") != true) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008d, code lost:
    
        r5 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if (r0.equals("cdata") != true) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        r5 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        if (r0.equals("text") == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a9, code lost:
    
        if (r0.equals("node") != true) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b4, code lost:
    
        if (r0.equals("data") != true) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b7, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b8, code lost:
    
        switch(r5) {
            case 0: goto L58;
            case 1: goto L57;
            case 2: goto L56;
            case 3: goto L55;
            case 4: goto L54;
            case 5: goto L53;
            default: goto L51;
        };
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v0 int, still in use, count: 4, list:
  (r5v0 int) from 0x00b8: PHI (r5v12 int) = 
  (r5v1 int)
  (r5v2 int)
  (r5v3 int)
  (r5v4 int)
  (r5v0 int)
  (r5v5 int)
  (r5v6 int)
  (r5v7 int)
  (r5v8 int)
  (r5v9 int)
  (r5v10 int)
  (r5v11 int)
  (r5v13 int)
 binds: [B:261:?, B:49:0x00b7, B:260:?, B:45:0x00ac, B:40:0x00a0, B:259:?, B:258:?, B:38:0x0098, B:257:?, B:34:0x008d, B:256:?, B:30:0x0082, B:26:0x0077] A[DONT_GENERATE, DONT_INLINE, REMOVE]
  (r5v0 int) from 0x0032: CONSTRUCTOR 
  (wrap java.lang.String:0x002e: INVOKE (r15v37 java.lang.String) VIRTUAL call: java.lang.String.trim():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:47))
  (r5v0 int)
  (r4v0 boolean)
 A[MD:(java.lang.String, int, boolean):void (m), REMOVE, WRAPPED] (LINE:51) call: ss0.<init>(java.lang.String, int, boolean):void type: CONSTRUCTOR
  (r5v0 int) from 0x0310: CONSTRUCTOR 
  (wrap at0:0x030c: INVOKE (r15v18 java.lang.String) STATIC call: nj3.U(java.lang.String):at0 A[MD:(java.lang.String):at0 (m), WRAPPED] (LINE:781))
  (r5v0 int)
 A[MD:(at0, int):void (m), REMOVE, WRAPPED] (LINE:785) call: x74.<init>(at0, int):void type: CONSTRUCTOR
  (r5v0 int) from 0x0391: CONSTRUCTOR (r5v0 int) A[MD:(int):void (m), REMOVE, WRAPPED] (LINE:914) call: rs0.<init>(int):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX INFO: renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.at0 m7752Y() {
        /*
            Method dump skipped, instruction units count: 1160
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nj3.m7752Y():at0");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f11195a.close();
    }

    /* JADX INFO: renamed from: i */
    public final int m7753i() {
        String strTrim = m7754o().trim();
        boolean z = false;
        if (strTrim != null && strTrim.length() != 0) {
            int length = strTrim.length();
            for (int i = 0; i < length; i++) {
                if (j74.m6348g(strTrim.charAt(i))) {
                }
            }
            z = true;
        }
        oq4.m8614x("Index must be numeric", z);
        return Integer.parseInt(strTrim);
    }

    /* JADX INFO: renamed from: o */
    public final String m7754o() {
        return this.f11195a.m3402i('(', ')');
    }

    /* JADX INFO: renamed from: p */
    public final at0 m7755p(boolean z) {
        String str = z ? ":containsOwn" : ":contains";
        String strM3398Q = eg4.m3398Q(m7754o());
        oq4.m8562B(strM3398Q, str.concat("(text) query must not be empty"));
        if (this.f11197c) {
            return new au2(strM3398Q);
        }
        return z ? new ss0(strM3398Q, 4) : new ss0(strM3398Q, 5);
    }

    public final String toString() {
        return this.f11196b;
    }

    /* JADX INFO: renamed from: z */
    public final at0 m7756z(boolean z) {
        String str = z ? ":containsWholeOwnText" : ":containsWholeText";
        String strM3398Q = eg4.m3398Q(m7754o());
        oq4.m8562B(strM3398Q, str.concat("(text) query must not be empty"));
        boolean z2 = false;
        return z ? new ss0(strM3398Q, 6, z2) : new ss0(strM3398Q, 7, z2);
    }
}
