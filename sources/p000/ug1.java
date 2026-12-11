package p000;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ug1 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17004a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HiddenActivity f17005b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f17006c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ug1(HiddenActivity hiddenActivity, int i, int i2) {
        super(1);
        this.f17004a = i2;
        this.f17005b = hiddenActivity;
        this.f17006c = i;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        switch (this.f17004a) {
            case 0:
                HiddenActivity hiddenActivity = this.f17005b;
                C2668pp c2668pp = (C2668pp) obj;
                try {
                    hiddenActivity.f672b = true;
                    hiddenActivity.startIntentSenderForResult(c2668pp.f13581a.getIntentSender(), this.f17006c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e) {
                    ResultReceiver resultReceiver = hiddenActivity.f671a;
                    resultReceiver.getClass();
                    hiddenActivity.m526a(resultReceiver, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + e.getMessage());
                }
                break;
            case 1:
                HiddenActivity hiddenActivity2 = this.f17005b;
                bt3 bt3Var = (bt3) obj;
                try {
                    hiddenActivity2.f672b = true;
                    hiddenActivity2.startIntentSenderForResult(bt3Var.f1726a.getIntentSender(), this.f17006c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e2) {
                    ResultReceiver resultReceiver2 = hiddenActivity2.f671a;
                    resultReceiver2.getClass();
                    hiddenActivity2.m526a(resultReceiver2, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + e2.getMessage());
                }
                break;
            case 2:
                HiddenActivity hiddenActivity3 = this.f17005b;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                try {
                    hiddenActivity3.f672b = true;
                    hiddenActivity3.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f17006c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e3) {
                    ResultReceiver resultReceiver3 = hiddenActivity3.f671a;
                    resultReceiver3.getClass();
                    hiddenActivity3.m526a(resultReceiver3, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + e3.getMessage());
                }
                break;
            default:
                HiddenActivity hiddenActivity4 = this.f17005b;
                PendingIntent pendingIntent2 = (PendingIntent) obj;
                try {
                    hiddenActivity4.f672b = true;
                    hiddenActivity4.startIntentSenderForResult(pendingIntent2.getIntentSender(), this.f17006c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e4) {
                    ResultReceiver resultReceiver4 = hiddenActivity4.f671a;
                    resultReceiver4.getClass();
                    hiddenActivity4.m526a(resultReceiver4, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + e4.getMessage());
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
