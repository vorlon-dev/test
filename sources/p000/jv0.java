package p000;

import androidx.window.extensions.layout.WindowLayoutInfo;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jv0 extends oa1 implements n91 {
    @Override // p000.n91
    public final Object invoke(Object obj) {
        WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) obj;
        windowLayoutInfo.getClass();
        ((qn2) this.receiver).accept(windowLayoutInfo);
        return Unit.INSTANCE;
    }
}
