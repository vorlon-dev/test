package p008j$.nio.file;

import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.l */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2208l implements OpenOption {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ OpenOption f7775a;

    public /* synthetic */ C2208l(OpenOption openOption) {
        this.f7775a = openOption;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [j$.nio.file.OpenOption, java.nio.file.StandardOpenOption] */
    /* JADX WARN: Type inference failed for: r1v4, types: [j$.nio.file.OpenOption, java.nio.file.LinkOption] */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ OpenOption m5936a(OpenOption openOption) {
        if (openOption == 0) {
            return null;
        }
        if (openOption instanceof C2209m) {
            return ((C2209m) openOption).f7776a;
        }
        if (!(openOption instanceof LinkOption)) {
            return openOption instanceof EnumC2223x ? AbstractC2148g.m5831b((EnumC2223x) openOption) : new C2208l(openOption);
        }
        return LinkOption.NOFOLLOW_LINKS;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        OpenOption openOption = this.f7775a;
        if (obj instanceof C2208l) {
            obj = ((C2208l) obj).f7775a;
        }
        return openOption.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7775a.hashCode();
    }
}
