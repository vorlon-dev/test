package p000;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yc6 implements Iterator {

    /* JADX INFO: renamed from: b */
    public String f19587b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f19588c;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f19591f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f19592v;

    /* JADX INFO: renamed from: a */
    public int f19586a = 2;

    /* JADX INFO: renamed from: d */
    public int f19589d = 0;

    /* JADX INFO: renamed from: e */
    public int f19590e = Integer.MAX_VALUE;

    public yc6(f55 f55Var, CharSequence charSequence, Object obj, int i) {
        this.f19591f = i;
        this.f19592v = obj;
        this.f19588c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int iEnd;
        int i = this.f19586a;
        if (i == 4) {
            a73.m192c();
            return false;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            return true;
        }
        if (i2 != 2) {
            this.f19586a = 4;
            int i3 = this.f19589d;
            while (true) {
                int iStart = this.f19589d;
                if (iStart != -1) {
                    int i4 = this.f19591f;
                    CharSequence charSequence = this.f19588c;
                    Object obj = this.f19592v;
                    switch (i4) {
                        case 0:
                            Matcher matcher = ((nm3) obj).f11269a;
                            iStart = !matcher.find(iStart) ? -1 : matcher.start();
                            break;
                        default:
                            os5 os5Var = (os5) obj;
                            int length = charSequence.length();
                            if (iStart >= 0 && iStart <= length) {
                                while (true) {
                                    if (iStart < length) {
                                        if (!(charSequence.charAt(iStart) == os5Var.f12894a)) {
                                            iStart++;
                                        }
                                    }
                                }
                            } else {
                                C0522cg.m1949i(oq4.m8594d0(iStart, length, "index"));
                                iStart = 0;
                            }
                            break;
                    }
                    if (iStart == -1) {
                        iStart = charSequence.length();
                        this.f19589d = -1;
                    } else {
                        switch (i4) {
                            case 0:
                                iEnd = ((nm3) obj).f11269a.end();
                                break;
                            default:
                                iEnd = iStart + 1;
                                break;
                        }
                        this.f19589d = iEnd;
                    }
                    int i5 = this.f19589d;
                    if (i5 == i3) {
                        int i6 = i5 + 1;
                        this.f19589d = i6;
                        if (i6 > charSequence.length()) {
                            this.f19589d = -1;
                        }
                    } else {
                        if (i3 < iStart) {
                            charSequence.charAt(i3);
                        }
                        if (iStart > i3) {
                            charSequence.charAt(iStart - 1);
                        }
                        int i7 = this.f19590e;
                        if (i7 == 1) {
                            iStart = charSequence.length();
                            this.f19589d = -1;
                            if (iStart > i3) {
                                charSequence.charAt(iStart - 1);
                            }
                        } else {
                            this.f19590e = i7 - 1;
                        }
                        string = charSequence.subSequence(i3, iStart).toString();
                    }
                } else {
                    this.f19586a = 3;
                    string = null;
                }
            }
            this.f19587b = string;
            if (this.f19586a != 3) {
                this.f19586a = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        this.f19586a = 2;
        String str = this.f19587b;
        this.f19587b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
