package p000;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface sk1 extends IInterface {

    /* JADX INFO: renamed from: i */
    public static final String f15500i = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: renamed from: F */
    boolean mo486F(pk1 pk1Var, IBinder iBinder, Bundle bundle);

    /* JADX INFO: renamed from: H */
    boolean mo487H(pk1 pk1Var, Uri uri);

    /* JADX INFO: renamed from: I */
    boolean mo488I(pk1 pk1Var, Uri uri, Bundle bundle, List list);

    /* JADX INFO: renamed from: L */
    boolean mo489L(pk1 pk1Var, Bundle bundle);

    /* JADX INFO: renamed from: P */
    boolean mo490P();

    /* JADX INFO: renamed from: n */
    boolean mo492n(ke0 ke0Var);

    /* JADX INFO: renamed from: q */
    boolean mo493q(pk1 pk1Var, int i, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: t */
    boolean mo494t(pk1 pk1Var, Bundle bundle);

    /* JADX INFO: renamed from: w */
    boolean mo496w(pk1 pk1Var, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: y */
    int mo497y(pk1 pk1Var, String str, Bundle bundle);
}
