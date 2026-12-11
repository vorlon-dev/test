package p000;

import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yq0 implements InputFilter {

    /* JADX INFO: renamed from: a */
    public final TextView f19925a;

    /* JADX INFO: renamed from: b */
    public xq0 f19926b;

    public yq0(TextView textView) {
        this.f19925a = textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r1 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence filter(java.lang.CharSequence r4, int r5, int r6, android.text.Spanned r7, int r8, int r9) {
        /*
            r3 = this;
            android.widget.TextView r0 = r3.f19925a
            boolean r1 = r0.isInEditMode()
            if (r1 == 0) goto L9
            goto L48
        L9:
            qq0 r1 = p000.qq0.m9316a()
            int r1 = r1.m9317b()
            if (r1 == 0) goto L49
            r2 = 1
            if (r1 == r2) goto L1a
            r5 = 3
            if (r1 == r5) goto L49
            goto L48
        L1a:
            if (r9 != 0) goto L2b
            if (r8 != 0) goto L2b
            int r3 = r7.length()
            if (r3 != 0) goto L2b
            java.lang.CharSequence r3 = r0.getText()
            if (r4 != r3) goto L2b
            goto L48
        L2b:
            if (r4 == 0) goto L48
            if (r5 != 0) goto L36
            int r3 = r4.length()
            if (r6 != r3) goto L36
            goto L3a
        L36:
            java.lang.CharSequence r4 = r4.subSequence(r5, r6)
        L3a:
            qq0 r3 = p000.qq0.m9316a()
            int r5 = r4.length()
            r6 = 0
            java.lang.CharSequence r3 = r3.m9320e(r4, r6, r5)
            return r3
        L48:
            return r4
        L49:
            qq0 r5 = p000.qq0.m9316a()
            xq0 r6 = r3.f19926b
            if (r6 != 0) goto L58
            xq0 r6 = new xq0
            r6.<init>(r0, r3)
            r3.f19926b = r6
        L58:
            xq0 r3 = r3.f19926b
            r5.m9321f(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.yq0.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
    }
}
