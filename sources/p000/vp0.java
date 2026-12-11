package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vp0 {

    /* JADX INFO: renamed from: a */
    public boolean f17794a;

    /* JADX INFO: renamed from: c */
    public int f17796c;

    /* JADX INFO: renamed from: e */
    public int f17798e;

    /* JADX INFO: renamed from: h */
    public final String f17801h;

    /* JADX INFO: renamed from: k */
    public int f17804k;

    /* JADX INFO: renamed from: l */
    public int f17805l;

    /* JADX INFO: renamed from: b */
    public char[] f17795b = new char[128];

    /* JADX INFO: renamed from: d */
    public final int[] f17797d = new int[3];

    /* JADX INFO: renamed from: f */
    public int f17799f = -1;

    /* JADX INFO: renamed from: i */
    public int f17802i = 0;

    /* JADX INFO: renamed from: j */
    public int f17803j = 0;

    /* JADX INFO: renamed from: g */
    public int f17800g = 0;

    public vp0(String str) {
        this.f17801h = str;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m10700d(int i) {
        return 48 <= i && i <= 57;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10701e(int i, int i2) {
        if (i == 10 && m10700d(i2)) {
            return true;
        }
        if (i == 16) {
            if (48 <= i2 && i2 <= 57) {
                return true;
            }
            if (97 <= i2 && i2 <= 102) {
                return true;
            }
            if (65 <= i2 && i2 <= 70) {
                return true;
            }
        }
        if (i == 8 && 48 <= i2 && i2 <= 55) {
            return true;
        }
        if (i == 2) {
            return 48 == i2 || i2 == 49;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m10702a(int i) {
        int i2 = this.f17796c;
        char[] cArr = this.f17795b;
        if (i2 == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            this.f17795b = cArr2;
        }
        this.f17795b[i2] = (char) i;
        this.f17796c = i2 + 1;
    }

    /* JADX INFO: renamed from: b */
    public final int m10703b(boolean z, boolean z2) {
        int i;
        int i2 = this.f17798e;
        if (i2 != 0) {
            this.f17803j++;
            int i3 = i2 - 1;
            this.f17798e = i3;
            return this.f17797d[i3];
        }
        while (true) {
            int i4 = this.f17802i;
            String str = this.f17801h;
            if (i4 == str.length()) {
                return -1;
            }
            this.f17803j++;
            int i5 = this.f17802i;
            this.f17802i = i5 + 1;
            char cCharAt = str.charAt(i5);
            if (!z2 && (i = this.f17799f) >= 0) {
                if (i == 13 && cCharAt == '\n') {
                    this.f17799f = 10;
                } else {
                    this.f17799f = -1;
                    this.f17800g++;
                }
            }
            if (cCharAt <= 127) {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    this.f17799f = cCharAt;
                    return 10;
                }
            } else if (cCharAt != 65279) {
                if (!z || cCharAt <= 127 || Character.getType(cCharAt) != 16) {
                    if (bu3.m1651a(cCharAt)) {
                        this.f17799f = cCharAt;
                        return 10;
                    }
                }
            }
            return cCharAt;
        }
    }

    /* JADX WARN: Code duplicated, block: B:379:0x04d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:381:0x04d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:517:0x0615 A[PHI: r6 r9
  0x0615: PHI (r6v32 int) = (r6v31 int), (r6v31 int), (r6v36 int), (r6v36 int) binds: [B:509:0x05f8, B:510:0x05fa, B:512:0x0604, B:513:0x0606] A[DONT_GENERATE, DONT_INLINE]
  0x0615: PHI (r9v16 int) = (r9v15 int), (r9v15 int), (r9v18 int), (r9v18 int) binds: [B:509:0x05f8, B:510:0x05fa, B:512:0x0604, B:513:0x0606] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:675:0x04e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x04de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x04d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x04d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x04cc A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:379:0x04d2 -> B:375:0x04c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public final int m10704c() {
        /*
            Method dump skipped, instruction units count: 2302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.vp0.m10704c():int");
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10705f(int i) {
        int iM10703b = m10703b(true, true);
        if (iM10703b == i) {
            this.f17805l = this.f17803j;
            return true;
        }
        m10709j(iM10703b);
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final int m10706g(int i, int i2) {
        if (!m10701e(i, i2)) {
            return i2;
        }
        m10702a(i2);
        int iM10703b = m10703b(true, false);
        if (iM10703b == -1) {
            return -1;
        }
        while (true) {
            if (iM10703b == 95) {
                iM10703b = m10703b(true, false);
                if (iM10703b == 10 || iM10703b == -1) {
                    return -2;
                }
                if (!m10701e(i, iM10703b)) {
                    m10708i(iM10703b);
                    return 95;
                }
                m10702a(95);
            } else {
                if (!m10701e(i, iM10703b)) {
                    return iM10703b;
                }
                m10702a(iM10703b);
                iM10703b = m10703b(true, false);
                if (iM10703b == -1) {
                    return -1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10707h() {
        int iM10703b;
        do {
            iM10703b = m10703b(true, false);
            if (iM10703b == -1) {
                break;
            }
        } while (iM10703b != 10);
        m10708i(iM10703b);
        this.f17805l = this.f17803j;
    }

    /* JADX INFO: renamed from: i */
    public final void m10708i(int i) {
        int i2 = this.f17798e;
        int[] iArr = this.f17797d;
        if (i2 != 0 && iArr[i2 - 1] == 10) {
            t93.m9974i();
            throw null;
        }
        this.f17798e = i2 + 1;
        iArr[i2] = i;
        this.f17803j--;
    }

    /* JADX INFO: renamed from: j */
    public final void m10709j(int i) {
        int i2 = this.f17798e;
        this.f17798e = i2 + 1;
        this.f17797d[i2] = i;
        this.f17803j--;
    }
}
