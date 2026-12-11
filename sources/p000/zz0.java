package p000;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi;
import io.flutter.plugins.firebase.auth.FirebaseAuthHostApi;
import io.flutter.plugins.firebase.core.FirebaseAppHostApi;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zz0 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20864a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasicMessageChannel.Reply f20865b;

    public /* synthetic */ zz0(BasicMessageChannel.Reply reply, int i) {
        this.f20864a = i;
        this.f20865b = reply;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f20864a;
        BasicMessageChannel.Reply reply = this.f20865b;
        Result result = (Result) obj;
        switch (i) {
            case 0:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$7$0$0(reply, result);
            case 1:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$1$0$0(reply, result);
            case 2:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$11$0$0(reply, result);
            case 3:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 4:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$9$0$0(reply, result);
            case 5:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$3$0$0(reply, result);
            case 6:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$6$0$0(reply, result);
            case 7:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$2$0$0(reply, result);
            case 8:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$5$0$0(reply, result);
            case 9:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$10$0$0(reply, result);
            case 10:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$8$0$0(reply, result);
            case 11:
                return FirebaseAnalyticsHostApi.Companion.setUp$lambda$4$0$0(reply, result);
            case 12:
                return FirebaseAppHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 13:
                return FirebaseAppHostApi.Companion.setUp$lambda$2$0$0(reply, result);
            case 14:
                return FirebaseAppHostApi.Companion.setUp$lambda$1$0$0(reply, result);
            case 15:
                return FirebaseAuthHostApi.Companion.setUp$lambda$15$0$0(reply, result);
            case 16:
                return FirebaseAuthHostApi.Companion.setUp$lambda$6$0$0(reply, result);
            case 17:
                return FirebaseAuthHostApi.Companion.setUp$lambda$21$0$0(reply, result);
            case 18:
                return FirebaseAuthHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 19:
                return FirebaseAuthHostApi.Companion.setUp$lambda$13$0$0(reply, result);
            case 20:
                return FirebaseAuthHostApi.Companion.setUp$lambda$20$0$0(reply, result);
            case 21:
                return FirebaseAuthHostApi.Companion.setUp$lambda$1$0$0(reply, result);
            case 22:
                return FirebaseAuthHostApi.Companion.setUp$lambda$11$0$0(reply, result);
            case 23:
                return FirebaseAuthHostApi.Companion.setUp$lambda$7$0$0(reply, result);
            case 24:
                return FirebaseAuthHostApi.Companion.setUp$lambda$4$0$0(reply, result);
            case 25:
                return FirebaseAuthHostApi.Companion.setUp$lambda$16$0$0(reply, result);
            case 26:
                return FirebaseAuthHostApi.Companion.setUp$lambda$5$0$0(reply, result);
            case 27:
                return FirebaseAuthHostApi.Companion.setUp$lambda$19$0$0(reply, result);
            case 28:
                return FirebaseAuthHostApi.Companion.setUp$lambda$3$0$0(reply, result);
            default:
                return FirebaseAuthHostApi.Companion.setUp$lambda$17$0$0(reply, result);
        }
    }
}
