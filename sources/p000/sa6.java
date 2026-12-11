package p000;

import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sa6 {

    /* JADX INFO: renamed from: a */
    public final um3 f15311a;

    /* JADX INFO: renamed from: b */
    public final um3 f15312b;

    /* JADX INFO: renamed from: c */
    public final UUID f15313c;

    public sa6(um3 um3Var, um3 um3Var2, UUID uuid) {
        this.f15311a = um3Var;
        this.f15312b = um3Var2;
        this.f15313c = uuid;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sa6)) {
            return false;
        }
        sa6 sa6Var = (sa6) obj;
        return this.f15311a.equals(sa6Var.f15311a) && this.f15312b.equals(sa6Var.f15312b) && this.f15313c.equals(sa6Var.f15313c);
    }

    public final int hashCode() {
        return (this.f15313c.hashCode() ^ ((((this.f15311a.hashCode() ^ 1000003) * 1000003) ^ this.f15312b.hashCode()) * 1000003)) * 1000003;
    }

    public final String toString() {
        return TextUtils.join(" -> ", this.f15311a);
    }
}
