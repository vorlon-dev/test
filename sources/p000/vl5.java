package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vl5 {

    /* JADX INFO: renamed from: a */
    public static final xr1 f17756a;

    /* JADX INFO: renamed from: b */
    public static final um3 f17757b;

    /* JADX INFO: renamed from: c */
    public static final um3 f17758c;

    /* JADX INFO: renamed from: d */
    public static final um3 f17759d;

    static {
        int i = xr1.f19133c;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(new String[]{"_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"}, 0, objArr, 6, 9);
        f17756a = xr1.m11375i(15, objArr);
        fr1 fr1Var = ir1.f7484b;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        yk3.m11646g(7, objArr2);
        f17757b = ir1.m5731h(7, objArr2);
        Object[] objArr3 = {TtmlNode.TEXT_EMPHASIS_AUTO, "app", "am"};
        yk3.m11646g(3, objArr3);
        f17758c = ir1.m5731h(3, objArr3);
        f17759d = ir1.m5739q("_r", "_dbg");
        er1 er1Var = new er1(4);
        er1Var.m12028d(oq4.f12858h);
        er1Var.m12028d(oq4.f12859i);
        er1Var.m3438g();
        ir1.m5739q("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }
}
