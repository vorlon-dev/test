package p000;

import com.music.innertube.models.body.FeedbackBody$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sx0 {
    public static final FeedbackBody$Companion Companion = new FeedbackBody$Companion();

    /* JADX INFO: renamed from: e */
    public static final w52[] f15737e = {null, tx3.m10190r(i62.f6985a, new v90(12)), null, null};

    /* JADX INFO: renamed from: a */
    public final n80 f15738a;

    /* JADX INFO: renamed from: b */
    public final List f15739b;

    /* JADX INFO: renamed from: c */
    public final boolean f15740c;

    /* JADX INFO: renamed from: d */
    public final boolean f15741d;

    public /* synthetic */ sx0(int i, n80 n80Var, List list, boolean z, boolean z2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, rx0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15738a = n80Var;
        this.f15739b = list;
        if ((i & 4) == 0) {
            this.f15740c = false;
        } else {
            this.f15740c = z;
        }
        if ((i & 8) == 0) {
            this.f15741d = false;
        } else {
            this.f15741d = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx0)) {
            return false;
        }
        sx0 sx0Var = (sx0) obj;
        return nz1.m7903b(this.f15738a, sx0Var.f15738a) && nz1.m7903b(this.f15739b, sx0Var.f15739b) && this.f15740c == sx0Var.f15740c && this.f15741d == sx0Var.f15741d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f15741d) + n32.m7626b(n32.m7627c(this.f15739b, this.f15738a.hashCode() * 31, 31), 31, this.f15740c);
    }

    public final String toString() {
        return "FeedbackBody(context=" + this.f15738a + ", feedbackTokens=" + this.f15739b + ", isFeedbackTokenUnencrypted=" + this.f15740c + ", shouldMerge=" + this.f15741d + ")";
    }
}
