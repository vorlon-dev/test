package p000;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.firebase.auth.FirebaseAuthHostApi;
import io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi;
import io.flutter.plugins.firebase.core.FirebaseCoreHostApi;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p01 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasicMessageChannel.Reply f13044b;

    public /* synthetic */ p01(BasicMessageChannel.Reply reply, int i) {
        this.f13043a = i;
        this.f13044b = reply;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f13043a;
        BasicMessageChannel.Reply reply = this.f13044b;
        Result result = (Result) obj;
        switch (i) {
            case 0:
                return FirebaseAuthHostApi.Companion.setUp$lambda$10$0$0(reply, result);
            case 1:
                return FirebaseAuthHostApi.Companion.setUp$lambda$22$0$0(reply, result);
            case 2:
                return FirebaseAuthHostApi.Companion.setUp$lambda$12$0$0(reply, result);
            case 3:
                return FirebaseAuthHostApi.Companion.setUp$lambda$18$0$0(reply, result);
            case 4:
                return FirebaseAuthHostApi.Companion.setUp$lambda$23$0$0(reply, result);
            case 5:
                return FirebaseAuthHostApi.Companion.setUp$lambda$9$0$0(reply, result);
            case 6:
                return FirebaseAuthHostApi.Companion.setUp$lambda$8$0$0(reply, result);
            case 7:
                return FirebaseAuthHostApi.Companion.setUp$lambda$2$0$0(reply, result);
            case 8:
                return FirebaseAuthHostApi.Companion.setUp$lambda$14$0$0(reply, result);
            case 9:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0$0(reply, result);
            case 10:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0$0(reply, result);
            case 11:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0$0(reply, result);
            case 12:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0$0(reply, result);
            case 13:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0$0(reply, result);
            case 14:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0$0(reply, result);
            case 15:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 16:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0$0(reply, result);
            case 17:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0$0(reply, result);
            case 18:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0$0(reply, result);
            case 19:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0$0(reply, result);
            case 20:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0$0(reply, result);
            case 21:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0$0(reply, result);
            case 22:
                return FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0$0(reply, result);
            case 23:
                return FirebaseCoreHostApi.Companion.setUp$lambda$1$0$0(reply, result);
            case 24:
                return FirebaseCoreHostApi.Companion.setUp$lambda$2$0$0(reply, result);
            case 25:
                return FirebaseCoreHostApi.Companion.setUp$lambda$0$0$0(reply, result);
            case 26:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0$0(reply, result);
            case 27:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0$0(reply, result);
            case 28:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0$0(reply, result);
            default:
                return FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0$0(reply, result);
        }
    }
}
