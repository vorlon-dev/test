package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wg2 {

    /* JADX INFO: renamed from: a */
    public final lx4 f18306a;

    public wg2(uw4 uw4Var, uw4 uw4Var2, if3 if3Var) {
        this.f18306a = new lx4(uw4Var, uw4Var2, if3Var, 18);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0109  */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x0116  */
    /* JADX WARN: Code duplicated, block: B:44:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0143  */
    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0167  */
    /* JADX WARN: Code duplicated, block: B:53:0x016b  */
    /* JADX WARN: Code duplicated, block: B:55:0x017a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0183  */
    /* JADX WARN: Code duplicated, block: B:57:0x0191  */
    /* JADX WARN: Code duplicated, block: B:58:0x019b  */
    /* JADX WARN: Code duplicated, block: B:60:0x019f  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f6  */
    /* JADX INFO: renamed from: a */
    public static int m11014a(lx4 lx4Var, Object obj, Object obj2) {
        int iM1739j;
        int size;
        int iM1738i;
        int i;
        uw4 uw4Var;
        int iM1737h;
        int size2;
        int iM1738i2;
        uw4 uw4Var2 = (uw4) lx4Var.f10255b;
        int i2 = ey0.f4662c;
        int iM1739j2 = 1;
        int iM1737h2 = c10.m1737h(1);
        rw4 rw4Var = uw4.f17316d;
        if (uw4Var2 == rw4Var) {
            iM1737h2 *= 2;
        }
        switch (uw4Var2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iM1739j = 8;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue >> 31) ^ (iIntValue << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue >> 63) ^ (jLongValue << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 1:
                ((Float) obj).getClass();
                iM1739j = 4;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 2:
                iM1739j = c10.m1739j(((Long) obj).longValue());
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 3:
                iM1739j = c10.m1739j(((Long) obj).longValue());
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 4:
                iM1739j = c10.m1739j(((Integer) obj).intValue());
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 5:
                ((Long) obj).getClass();
                iM1739j = 8;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 6:
                ((Integer) obj).getClass();
                iM1739j = 4;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 7:
                ((Boolean) obj).getClass();
                iM1739j = 1;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 8:
                if (obj instanceof C1454fu) {
                    size = ((C1454fu) obj).size();
                    iM1738i = c10.m1738i(size);
                    iM1739j = size + iM1738i;
                } else {
                    iM1739j = c10.m1736g((String) obj);
                }
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 9:
                iM1739j = ((kb1) ((AbstractC2817t1) obj)).mo6711a(null);
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 10:
                size = ((kb1) ((AbstractC2817t1) obj)).mo6711a(null);
                iM1738i = c10.m1738i(size);
                iM1739j = size + iM1738i;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 11:
                if (obj instanceof C1454fu) {
                    size = ((C1454fu) obj).size();
                    iM1738i = c10.m1738i(size);
                } else {
                    size = ((byte[]) obj).length;
                    iM1738i = c10.m1738i(size);
                }
                iM1739j = size + iM1738i;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 12:
                iM1739j = c10.m1738i(((Integer) obj).intValue());
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 13:
                iM1739j = c10.m1739j(((Integer) obj).intValue());
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 14:
                ((Integer) obj).getClass();
                iM1739j = 4;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 15:
                ((Long) obj).getClass();
                iM1739j = 8;
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                iM1739j = c10.m1738i((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue17 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 17:
                long jLongValue18 = ((Long) obj).longValue();
                iM1739j = c10.m1739j((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                i = iM1739j + iM1737h2;
                uw4Var = (uw4) lx4Var.f10256c;
                iM1737h = c10.m1737h(2);
                if (uw4Var == rw4Var) {
                    iM1737h *= 2;
                }
                switch (uw4Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 1:
                        ((Float) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 2:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 3:
                        iM1739j2 = c10.m1739j(((Long) obj2).longValue());
                        return iM1739j2 + iM1737h + i;
                    case 4:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 5:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 6:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iM1739j2 + iM1737h + i;
                    case 8:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                            iM1739j2 = iM1738i2 + size2;
                        } else {
                            iM1739j2 = c10.m1736g((String) obj2);
                        }
                        return iM1739j2 + iM1737h + i;
                    case 9:
                        iM1739j2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        return iM1739j2 + iM1737h + i;
                    case 10:
                        size2 = ((kb1) ((AbstractC2817t1) obj2)).mo6711a(null);
                        iM1738i2 = c10.m1738i(size2);
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 11:
                        if (obj2 instanceof C1454fu) {
                            size2 = ((C1454fu) obj2).size();
                            iM1738i2 = c10.m1738i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iM1738i2 = c10.m1738i(size2);
                        }
                        iM1739j2 = iM1738i2 + size2;
                        return iM1739j2 + iM1737h + i;
                    case 12:
                        iM1739j2 = c10.m1738i(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 13:
                        iM1739j2 = c10.m1739j(((Integer) obj2).intValue());
                        return iM1739j2 + iM1737h + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iM1739j2 = 4;
                        return iM1739j2 + iM1737h + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iM1739j2 = 8;
                        return iM1739j2 + iM1737h + i;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iM1739j2 = c10.m1738i((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iM1739j2 + iM1737h + i;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iM1739j2 = c10.m1739j((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iM1739j2 + iM1737h + i;
                    default:
                        gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            default:
                gu0.m4315f("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }
}
