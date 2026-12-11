package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final enum ig4 extends yi4 {
    public ig4() {
        super("RcdataLessthanSign", 10);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    @Override // p000.yi4
    /* JADX INFO: renamed from: d */
    public final void mo370d(gg4 gg4Var, C2393jy c2393jy) {
        Locale locale;
        int iM6631f0;
        if (c2393jy.m6627b0('/')) {
            gg4Var.m4163e();
            gg4Var.m4159a(yi4.f19705A);
            return;
        }
        if (c2393jy.f8793x && c2393jy.m6629d0() && gg4Var.f5891o != null) {
            if (gg4Var.f5892p == null) {
                gg4Var.f5892p = "</" + gg4Var.f5891o;
            }
            String str = gg4Var.f5892p;
            boolean z = true;
            if (str.equals(c2393jy.f8783A)) {
                int i = c2393jy.f8784B;
                if (i == -1) {
                    z = false;
                } else if (i < c2393jy.f8788d) {
                    c2393jy.f8783A = str;
                    locale = Locale.ENGLISH;
                    iM6631f0 = c2393jy.m6631f0(str.toLowerCase(locale));
                    if (iM6631f0 > -1) {
                        c2393jy.f8784B = c2393jy.f8788d + iM6631f0;
                    } else {
                        int iM6631f1 = c2393jy.m6631f0(str.toUpperCase(locale));
                        if (iM6631f1 > -1) {
                        }
                        c2393jy.f8784B = z ? c2393jy.f8788d + iM6631f1 : -1;
                    }
                }
            } else {
                c2393jy.f8783A = str;
                locale = Locale.ENGLISH;
                iM6631f0 = c2393jy.m6631f0(str.toLowerCase(locale));
                if (iM6631f0 > -1) {
                    c2393jy.f8784B = c2393jy.f8788d + iM6631f0;
                } else {
                    int iM6631f2 = c2393jy.m6631f0(str.toUpperCase(locale));
                    z = iM6631f2 > -1;
                    c2393jy.f8784B = z ? c2393jy.f8788d + iM6631f2 : -1;
                }
            }
            if (!z) {
                yf4 yf4VarM4162d = gg4Var.m4162d(false);
                yf4VarM4162d.m11598j(gg4Var.f5891o);
                gg4Var.f5886j = yf4VarM4162d;
                gg4Var.m4169k();
                gg4Var.m4173o(yi4.f19770w);
                return;
            }
        }
        gg4Var.m4164f('<');
        gg4Var.m4173o(yi4.f19745c);
    }
}
