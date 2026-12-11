package p000;

import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kl4 implements np1, pm1 {

    /* JADX INFO: renamed from: a */
    public final jp0 f9335a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f9336b;

    public kl4(ml4 ml4Var, jp0 jp0Var) {
        ml4Var.getClass();
        jp0Var.getClass();
        this.f9335a = jp0Var;
        this.f9336b = new ConcurrentHashMap();
        ml4Var.f10081c.mo237d(this);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054 A[RETURN] */
    /* JADX INFO: renamed from: i */
    public static boolean m6865i(Number number, Number number2, gl4.EnumC1487b enumC1487b) {
        double dDoubleValue = number.doubleValue();
        double dDoubleValue2 = number2.doubleValue();
        switch (hl4.f6698a[enumC1487b.ordinal()]) {
            case 1:
                if (dDoubleValue2 == dDoubleValue) {
                    return true;
                }
                return false;
            case 2:
                if (dDoubleValue2 == dDoubleValue) {
                    return false;
                }
                return true;
            case 3:
            case 4:
            case 5:
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Attempted to use an invalid operator with a numeric value: " + enumC1487b, null);
                return false;
            case 6:
                if (dDoubleValue2 < dDoubleValue) {
                    return true;
                }
                return false;
            case 7:
                if (dDoubleValue2 > dDoubleValue) {
                    return true;
                }
                return false;
            case 8:
                if (dDoubleValue2 < dDoubleValue || dDoubleValue2 == dDoubleValue) {
                    return true;
                }
                return false;
            case 9:
                if (dDoubleValue2 > dDoubleValue || dDoubleValue2 == dDoubleValue) {
                    return true;
                }
                return false;
            default:
                C0522cg.m1945e();
                return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6866j(String str, String str2, gl4.EnumC1487b enumC1487b) {
        int i = hl4.f6698a[enumC1487b.ordinal()];
        if (i == 1) {
            return nz1.m7903b(str, str2);
        }
        if (i == 2) {
            return !nz1.m7903b(str, str2);
        }
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.ERROR, "Attempted to use an invalid operator for a string trigger comparison: " + enumC1487b, null);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x018a  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:134:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c3 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:21:0x004f, B:25:0x0057, B:45:0x009b, B:46:0x00c0, B:47:0x00c3, B:70:0x010b, B:77:0x0123, B:81:0x012d, B:49:0x00dc, B:52:0x00e4, B:55:0x00ed, B:63:0x00fd, B:30:0x0069, B:34:0x0071, B:37:0x0079, B:44:0x009a, B:40:0x0085, B:42:0x0091, B:43:0x0096), top: B:146:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:21:0x004f, B:25:0x0057, B:45:0x009b, B:46:0x00c0, B:47:0x00c3, B:70:0x010b, B:77:0x0123, B:81:0x012d, B:49:0x00dc, B:52:0x00e4, B:55:0x00ed, B:63:0x00fd, B:30:0x0069, B:34:0x0071, B:37:0x0079, B:44:0x009a, B:40:0x0085, B:42:0x0091, B:43:0x0096), top: B:146:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:21:0x004f, B:25:0x0057, B:45:0x009b, B:46:0x00c0, B:47:0x00c3, B:70:0x010b, B:77:0x0123, B:81:0x012d, B:49:0x00dc, B:52:0x00e4, B:55:0x00ed, B:63:0x00fd, B:30:0x0069, B:34:0x0071, B:37:0x0079, B:44:0x009a, B:40:0x0085, B:42:0x0091, B:43:0x0096), top: B:146:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #0 {all -> 0x0082, blocks: (B:21:0x004f, B:25:0x0057, B:45:0x009b, B:46:0x00c0, B:47:0x00c3, B:70:0x010b, B:77:0x0123, B:81:0x012d, B:49:0x00dc, B:52:0x00e4, B:55:0x00ed, B:63:0x00fd, B:30:0x0069, B:34:0x0071, B:37:0x0079, B:44:0x009a, B:40:0x0085, B:42:0x0091, B:43:0x0096), top: B:146:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0116 A[PHI: r15 r21
  0x0116: PHI (r15v4 boolean) = (r15v2 boolean), (r15v2 boolean), (r15v2 boolean), (r15v2 boolean), (r15v2 boolean), (r15v6 boolean) binds: [B:92:0x0159, B:116:0x019d, B:109:0x0187, B:102:0x0171, B:89:0x0154, B:71:0x0115] A[DONT_GENERATE, DONT_INLINE]
  0x0116: PHI (r21v4 boolean) = (r21v2 boolean), (r21v2 boolean), (r21v2 boolean), (r21v2 boolean), (r21v2 boolean), (r21v5 boolean) binds: [B:92:0x0159, B:116:0x019d, B:109:0x0187, B:102:0x0171, B:89:0x0154, B:71:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f A[PHI: r15 r21
  0x011f: PHI (r15v3 boolean) = 
  (r15v2 boolean)
  (r15v2 boolean)
  (r15v2 boolean)
  (r15v2 boolean)
  (r15v2 boolean)
  (r15v2 boolean)
  (r15v2 boolean)
  (r15v2 boolean)
  (r15v6 boolean)
  (r15v6 boolean)
  (r15v6 boolean)
 binds: [B:95:0x015e, B:119:0x01a2, B:126:0x01b2, B:128:0x01b6, B:145:0x011f, B:100:0x0167, B:102:0x0171, B:89:0x0154, B:82:0x013f, B:79:0x012b, B:75:0x011e] A[DONT_GENERATE, DONT_INLINE]
  0x011f: PHI (r21v3 boolean) = 
  (r21v2 boolean)
  (r21v2 boolean)
  (r21v2 boolean)
  (r21v2 boolean)
  (r21v2 boolean)
  (r21v2 boolean)
  (r21v2 boolean)
  (r21v2 boolean)
  (r21v5 boolean)
  (r21v5 boolean)
  (r21v5 boolean)
 binds: [B:95:0x015e, B:119:0x01a2, B:126:0x01b2, B:128:0x01b6, B:145:0x011f, B:100:0x0167, B:102:0x0171, B:89:0x0154, B:82:0x013f, B:79:0x012b, B:75:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00c3, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final boolean m6867a(at1 at1Var) {
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        Object obj2;
        String string;
        boolean zM6866j;
        long jCurrentTimeMillis;
        long startTime;
        long j;
        String str;
        long jDoubleValue;
        double d;
        double d2;
        gl4.EnumC1487b enumC1487b;
        boolean zM6560a;
        long j2;
        at1Var.getClass();
        boolean z4 = true;
        if (at1Var.f1082c.isEmpty()) {
            return true;
        }
        Iterator it = at1Var.f1082c.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (true) {
                if (it2.hasNext()) {
                    gl4 gl4Var = (gl4) it2.next();
                    gl4.EnumC1486a enumC1486a = gl4Var.f6015b;
                    if (enumC1486a == gl4.EnumC1486a.UNKNOWN) {
                        z = z4;
                        z3 = false;
                        zM6866j = false;
                    } else if (enumC1486a != gl4.EnumC1486a.CUSTOM) {
                        jp0 jp0Var = this.f9335a;
                        if (gl4Var.f6018e != null) {
                            synchronized (jp0Var.f8602d) {
                                try {
                                    if (gl4Var.f6018e instanceof Number) {
                                        int i = kp0.f9386a[gl4Var.f6015b.ordinal()];
                                        if (i != z4) {
                                            if (i != 2) {
                                                j = 0;
                                            } else {
                                                yv1 yv1Var = jp0Var.f8599a;
                                                if (yv1Var.f20033b == null) {
                                                    Long l = yv1Var.f20034c;
                                                    if (l == null) {
                                                        j = 999999;
                                                    } else {
                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                        startTime = l.longValue();
                                                    }
                                                }
                                            }
                                            str = gl4Var.f6014a;
                                            Number number = (Number) gl4Var.f6018e;
                                            number.getClass();
                                            jDoubleValue = (long) (number.doubleValue() * 1000.0d);
                                            z = z4;
                                            z3 = false;
                                            d = jDoubleValue;
                                            d2 = j;
                                            enumC1487b = gl4Var.f6017d;
                                            switch (kp0.f9387b[enumC1487b.ordinal()]) {
                                                case 1:
                                                    if (d2 < d) {
                                                        zM6560a = false;
                                                    } else {
                                                        zM6560a = z;
                                                    }
                                                    break;
                                                case 2:
                                                    if (d2 <= d && !jp0.m6560a(d, d2)) {
                                                        zM6560a = false;
                                                    } else {
                                                        zM6560a = z;
                                                    }
                                                    break;
                                                case 3:
                                                    if (d2 >= d) {
                                                        zM6560a = false;
                                                    } else {
                                                        zM6560a = z;
                                                    }
                                                    break;
                                                case 4:
                                                    if (d2 >= d && !jp0.m6560a(d, d2)) {
                                                        zM6560a = false;
                                                    } else {
                                                        zM6560a = z;
                                                    }
                                                    break;
                                                case 5:
                                                    zM6560a = jp0.m6560a(d, d2);
                                                    break;
                                                case 6:
                                                    if (jp0.m6560a(d, d2)) {
                                                        zM6560a = z;
                                                    } else {
                                                        zM6560a = false;
                                                    }
                                                    break;
                                                default:
                                                    qd2 qd2Var = qd2.f14085a;
                                                    qd2.m9188c(gc2.ERROR, "Attempted to apply an invalid operator on a time-based in-app-message trigger: " + enumC1487b, null);
                                                    zM6560a = false;
                                                    break;
                                            }
                                            if (zM6560a) {
                                                jp0Var.f8601c.m9398a(new lp0(str));
                                                zM6866j = z;
                                            } else {
                                                j2 = jDoubleValue - j;
                                                if (j2 > 0 && !jp0Var.f8602d.contains(str)) {
                                                    op0 op0Var = op0.f12826a;
                                                    np0 np0Var = new np0(jp0Var, str);
                                                    op0Var.getClass();
                                                    op0.m8555a(np0Var, str, j2);
                                                    jp0Var.f8602d.add(str);
                                                }
                                                zM6866j = z3;
                                            }
                                        } else {
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            zy3 zy3Var = ((kz3) jp0Var.f8600b).f9559e;
                                            startTime = zy3Var != null ? zy3Var.getStartTime() : System.currentTimeMillis();
                                        }
                                        j = jCurrentTimeMillis - startTime;
                                        str = gl4Var.f6014a;
                                        Number number2 = (Number) gl4Var.f6018e;
                                        number2.getClass();
                                        jDoubleValue = (long) (number2.doubleValue() * 1000.0d);
                                        z = z4;
                                        z3 = false;
                                        d = jDoubleValue;
                                        d2 = j;
                                        enumC1487b = gl4Var.f6017d;
                                        switch (kp0.f9387b[enumC1487b.ordinal()]) {
                                            case 1:
                                                if (d2 < d) {
                                                    zM6560a = false;
                                                } else {
                                                    zM6560a = z;
                                                }
                                                break;
                                            case 2:
                                                if (d2 <= d) {
                                                }
                                                zM6560a = z;
                                                break;
                                            case 3:
                                                if (d2 >= d) {
                                                    zM6560a = false;
                                                } else {
                                                    zM6560a = z;
                                                }
                                                break;
                                            case 4:
                                                if (d2 >= d) {
                                                }
                                                zM6560a = z;
                                                break;
                                            case 5:
                                                zM6560a = jp0.m6560a(d, d2);
                                                break;
                                            case 6:
                                                if (jp0.m6560a(d, d2)) {
                                                    zM6560a = false;
                                                } else {
                                                    zM6560a = z;
                                                }
                                                break;
                                            default:
                                                qd2 qd2Var2 = qd2.f14085a;
                                                qd2.m9188c(gc2.ERROR, "Attempted to apply an invalid operator on a time-based in-app-message trigger: " + enumC1487b, null);
                                                zM6560a = false;
                                                break;
                                        }
                                        if (zM6560a) {
                                            jp0Var.f8601c.m9398a(new lp0(str));
                                            zM6866j = z;
                                        } else {
                                            j2 = jDoubleValue - j;
                                            if (j2 > 0) {
                                                op0 op0Var2 = op0.f12826a;
                                                np0 np0Var2 = new np0(jp0Var, str);
                                                op0Var2.getClass();
                                                op0.m8555a(np0Var2, str, j2);
                                                jp0Var.f8602d.add(str);
                                            }
                                            zM6866j = z3;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        z = z4;
                        z3 = false;
                        zM6866j = false;
                    } else {
                        z = z4;
                        z3 = false;
                        gl4.EnumC1487b enumC1487b2 = gl4Var.f6017d;
                        Object obj3 = this.f9336b.get(gl4Var.f6016c);
                        if (obj3 == null) {
                            if (enumC1487b2 == gl4.EnumC1487b.NOT_EXISTS) {
                                zM6866j = z;
                            } else {
                                zM6866j = z3;
                            }
                        } else if (enumC1487b2 == gl4.EnumC1487b.EXISTS) {
                            zM6866j = z;
                        } else if (enumC1487b2 == gl4.EnumC1487b.NOT_EXISTS) {
                            zM6866j = z3;
                        } else if (enumC1487b2 != gl4.EnumC1487b.CONTAINS) {
                            boolean z5 = obj3 instanceof String;
                            if (z5) {
                                Object obj4 = gl4Var.f6018e;
                                if ((obj4 instanceof String) && m6866j((String) obj4, (String) obj3, enumC1487b2)) {
                                    zM6866j = z;
                                } else {
                                    obj = gl4Var.f6018e;
                                    if (!(obj instanceof Number) && (obj3 instanceof Number) && m6865i((Number) obj, (Number) obj3, enumC1487b2)) {
                                        zM6866j = z;
                                    } else {
                                        obj2 = gl4Var.f6018e;
                                        if (obj2 == null) {
                                            zM6866j = z3;
                                        } else {
                                            enumC1487b2.getClass();
                                            if (enumC1487b2 != gl4.EnumC1487b.EQUAL_TO || enumC1487b2 == gl4.EnumC1487b.NOT_EQUAL_TO) {
                                                String string2 = obj2.toString();
                                                string = obj3.toString();
                                                if (obj3 instanceof Number) {
                                                    string = new DecimalFormat("0.#").format(obj3);
                                                    string.getClass();
                                                }
                                                zM6866j = m6866j(string2, string, enumC1487b2);
                                            } else if (z5 && (obj2 instanceof Number)) {
                                                try {
                                                    zM6866j = m6865i(Double.valueOf(((Number) obj2).doubleValue()), Double.valueOf(Double.parseDouble((String) obj3)), enumC1487b2);
                                                } catch (NumberFormatException unused) {
                                                    zM6866j = z3;
                                                }
                                            } else {
                                                zM6866j = z3;
                                            }
                                        }
                                    }
                                }
                            } else {
                                obj = gl4Var.f6018e;
                                if (!(obj instanceof Number)) {
                                }
                                obj2 = gl4Var.f6018e;
                                if (obj2 == null) {
                                    zM6866j = z3;
                                } else {
                                    enumC1487b2.getClass();
                                    if (enumC1487b2 != gl4.EnumC1487b.EQUAL_TO) {
                                        String string3 = obj2.toString();
                                        string = obj3.toString();
                                        if (obj3 instanceof Number) {
                                            string = new DecimalFormat("0.#").format(obj3);
                                            string.getClass();
                                        }
                                        zM6866j = m6866j(string3, string, enumC1487b2);
                                    } else {
                                        String string4 = obj2.toString();
                                        string = obj3.toString();
                                        if (obj3 instanceof Number) {
                                            string = new DecimalFormat("0.#").format(obj3);
                                            string.getClass();
                                        }
                                        zM6866j = m6866j(string4, string, enumC1487b2);
                                    }
                                }
                            }
                        } else if ((obj3 instanceof Collection) && ((Collection) obj3).contains(gl4Var.f6018e)) {
                            zM6866j = z;
                        } else {
                            zM6866j = z3;
                        }
                    }
                    if (zM6866j) {
                        z4 = z;
                    } else {
                        z2 = z3;
                    }
                } else {
                    z = z4;
                    z2 = z;
                }
            }
            if (z2) {
                return z;
            }
            z4 = z;
        }
        return false;
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: b */
    public final void mo236b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
        ll4 ll4Var = (ll4) gm2Var.f6021a;
        String key = ll4Var.getKey();
        Object value = ll4Var.getValue();
        synchronized (this.f9336b) {
            this.f9336b.put(key, value);
            Unit unit = Unit.INSTANCE;
        }
        this.f9335a.f8601c.m9398a(new jl4(ll4Var));
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: d */
    public final void mo237d(Object obj) {
        this.f9335a.f8601c.mo237d((op1) obj);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6868e(at1 at1Var, Collection collection) {
        at1Var.getClass();
        collection.getClass();
        List list = at1Var.f1082c;
        if (list == null) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                for (gl4 gl4Var : (List) it2.next()) {
                    if (nz1.m7903b(str, gl4Var.f6016c) || nz1.m7903b(str, gl4Var.f6014a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6869f(at1 at1Var) {
        List list = at1Var.f1082c;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                gl4.EnumC1486a enumC1486a = ((gl4) it2.next()).f6015b;
                if (enumC1486a == gl4.EnumC1486a.CUSTOM || enumC1486a == gl4.EnumC1486a.UNKNOWN) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: o */
    public final void mo244o(fm2 fm2Var, String str) {
        ll4 ll4Var = (ll4) fm2Var;
        ll4Var.getClass();
        str.getClass();
        String key = ll4Var.getKey();
        Object value = ll4Var.getValue();
        synchronized (this.f9336b) {
            this.f9336b.put(key, value);
            Unit unit = Unit.INSTANCE;
        }
        this.f9335a.f8601c.m9398a(new il4(ll4Var));
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: p */
    public final void mo245p(fm2 fm2Var, String str) {
        ll4 ll4Var = (ll4) fm2Var;
        ll4Var.getClass();
        str.getClass();
        String key = ll4Var.getKey();
        synchronized (this.f9336b) {
            this.f9336b.remove(key);
        }
    }
}
