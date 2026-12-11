package p000;

import io.ktor.util.StringValuesBuilderImpl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k74 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8994a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ StringValuesBuilderImpl f8995b;

    public /* synthetic */ k74(StringValuesBuilderImpl stringValuesBuilderImpl, int i) {
        this.f8994a = i;
        this.f8995b = stringValuesBuilderImpl;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f8994a;
        StringValuesBuilderImpl stringValuesBuilderImpl = this.f8995b;
        String str = (String) obj;
        List list = (List) obj2;
        switch (i) {
            case 0:
                return StringValuesBuilderImpl.appendMissing$lambda$1(stringValuesBuilderImpl, str, list);
            default:
                return StringValuesBuilderImpl.appendAll$lambda$0(stringValuesBuilderImpl, str, list);
        }
    }
}
