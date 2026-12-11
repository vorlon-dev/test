package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mq5 extends go5 {

    /* JADX INFO: renamed from: a */
    public final po5 f10742a;

    /* JADX INFO: renamed from: b */
    public final String f10743b;

    /* JADX INFO: renamed from: c */
    public final zm5 f10744c;

    /* JADX INFO: renamed from: d */
    public final go5 f10745d;

    public mq5(po5 po5Var, String str, zm5 zm5Var, go5 go5Var) {
        this.f10742a = po5Var;
        this.f10743b = str;
        this.f10744c = zm5Var;
        this.f10745d = go5Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f10742a != po5.f13577y;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mq5) {
            mq5 mq5Var = (mq5) obj;
            return mq5Var.f10744c == this.f10744c && mq5Var.f10745d.equals(this.f10745d) && mq5Var.f10743b.equals(this.f10743b) && mq5Var.f10742a == this.f10742a;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(mq5.class, this.f10743b, this.f10744c, this.f10745d, this.f10742a);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f10744c);
        return ba0.m1380s(vc4.m10666s("LegacyKmsEnvelopeAead Parameters (kekUri: ", this.f10743b, ", dekParsingStrategy: ", strValueOf, ", dekParametersForNewKeys: "), String.valueOf(this.f10745d), ", variant: ", String.valueOf(this.f10742a), ")");
    }
}
