package io.flutter.plugins.firebase.auth;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.auth.FirebaseAuthHostApi;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import p000.bb4;
import p000.n91;
import p000.p01;
import p000.v90;
import p000.w52;
import p000.zz0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface FirebaseAuthHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void applyActionCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void checkActionCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void confirmPasswordReset(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var);

    void createUserWithEmailAndPassword(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var);

    void fetchSignInMethodsForEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void initializeRecaptchaConfig(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void registerAuthStateListener(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void registerIdTokenListener(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void revokeAccessToken(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void revokeTokenWithAuthorizationCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void sendPasswordResetEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, InternalActionCodeSettings internalActionCodeSettings, n91 n91Var);

    void sendSignInLinkToEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, InternalActionCodeSettings internalActionCodeSettings, n91 n91Var);

    void setLanguageCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void setSettings(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalFirebaseAuthSettings internalFirebaseAuthSettings, n91 n91Var);

    void signInAnonymously(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void signInWithCredential(AuthPigeonFirebaseApp authPigeonFirebaseApp, Map<String, ? extends Object> map, n91 n91Var);

    void signInWithCustomToken(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void signInWithEmailAndPassword(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var);

    void signInWithEmailLink(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var);

    void signInWithProvider(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalSignInProvider internalSignInProvider, n91 n91Var);

    void signOut(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void useEmulator(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, long j, n91 n91Var);

    void verifyPasswordResetCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void verifyPhoneNumber(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalVerifyPhoneNumberRequest internalVerifyPhoneNumberRequest, n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new v90(19));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAuthPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAuthPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebaseAuthHostApi firebaseAuthHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, firebaseAuthHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAuthHostApi.registerIdTokenListener((AuthPigeonFirebaseApp) obj2, new zz0(reply, 18));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((String) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAuthHostApi.registerAuthStateListener((AuthPigeonFirebaseApp) obj2, new zz0(reply, 21));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((String) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            Object obj4 = list.get(2);
            obj4.getClass();
            firebaseAuthHostApi.signInWithEmailAndPassword((AuthPigeonFirebaseApp) obj2, (String) obj3, (String) obj4, new p01(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$10$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            Object obj4 = list.get(2);
            obj4.getClass();
            firebaseAuthHostApi.signInWithEmailLink((AuthPigeonFirebaseApp) obj2, (String) obj3, (String) obj4, new zz0(reply, 22));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$11$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.signInWithProvider((AuthPigeonFirebaseApp) obj2, (InternalSignInProvider) obj3, new p01(reply, 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$12$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$13$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAuthHostApi.signOut((AuthPigeonFirebaseApp) obj2, new zz0(reply, 19));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$13$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$14$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.fetchSignInMethodsForEmail((AuthPigeonFirebaseApp) obj2, (String) obj3, new p01(reply, 8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$14$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((List) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$15$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.sendPasswordResetEmail((AuthPigeonFirebaseApp) obj2, (String) obj3, (InternalActionCodeSettings) list.get(2), new zz0(reply, 15));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$15$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$16$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            Object obj4 = list.get(2);
            obj4.getClass();
            firebaseAuthHostApi.sendSignInLinkToEmail((AuthPigeonFirebaseApp) obj2, (String) obj3, (InternalActionCodeSettings) obj4, new zz0(reply, 25));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$16$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$17$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            firebaseAuthHostApi.setLanguageCode((AuthPigeonFirebaseApp) obj2, (String) list.get(1), new zz0(reply, 29));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$17$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((String) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$18$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.setSettings((AuthPigeonFirebaseApp) obj2, (InternalFirebaseAuthSettings) obj3, new p01(reply, 3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$18$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserDetails) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$19$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.verifyPasswordResetCode((AuthPigeonFirebaseApp) obj2, (String) obj3, new zz0(reply, 27));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$19$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((String) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            AuthPigeonFirebaseApp authPigeonFirebaseApp = (AuthPigeonFirebaseApp) obj2;
            Object obj3 = list.get(1);
            obj3.getClass();
            Object obj4 = list.get(2);
            obj4.getClass();
            firebaseAuthHostApi.useEmulator(authPigeonFirebaseApp, (String) obj3, ((Long) obj4).longValue(), new p01(reply, 7));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$20$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.verifyPhoneNumber((AuthPigeonFirebaseApp) obj2, (InternalVerifyPhoneNumberRequest) obj3, new zz0(reply, 20));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$20$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((String) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$21$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.revokeTokenWithAuthorizationCode((AuthPigeonFirebaseApp) obj2, (String) obj3, new zz0(reply, 17));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$21$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$22$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.revokeAccessToken((AuthPigeonFirebaseApp) obj2, (String) obj3, new p01(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$22$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$23$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAuthHostApi.initializeRecaptchaConfig((AuthPigeonFirebaseApp) obj2, new p01(reply, 4));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$23$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.applyActionCode((AuthPigeonFirebaseApp) obj2, (String) obj3, new zz0(reply, 28));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.checkActionCode((AuthPigeonFirebaseApp) obj2, (String) obj3, new zz0(reply, 24));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$4$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalActionCodeInfo) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            Object obj4 = list.get(2);
            obj4.getClass();
            firebaseAuthHostApi.confirmPasswordReset((AuthPigeonFirebaseApp) obj2, (String) obj3, (String) obj4, new zz0(reply, 26));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$5$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            Object obj4 = list.get(2);
            obj4.getClass();
            firebaseAuthHostApi.createUserWithEmailAndPassword((AuthPigeonFirebaseApp) obj2, (String) obj3, (String) obj4, new zz0(reply, 16));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$6$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAuthHostApi.signInAnonymously((AuthPigeonFirebaseApp) obj2, new zz0(reply, 23));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$7$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.signInWithCredential((AuthPigeonFirebaseApp) obj2, (Map) obj3, new p01(reply, 6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$8$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$0(FirebaseAuthHostApi firebaseAuthHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthHostApi.signInWithCustomToken((AuthPigeonFirebaseApp) obj2, (String) obj3, new p01(reply, 5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$9$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final FirebaseAuthHostApi firebaseAuthHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.registerIdTokenListener".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i2) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.registerAuthStateListener".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i2 = 11;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i3) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.useEmulator".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i3 = 16;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i4) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.applyActionCode".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i4 = 17;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i5) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.checkActionCode".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i5 = 18;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i6) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.confirmPasswordReset".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i6 = 19;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i7 = i6;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i7) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.createUserWithEmailAndPassword".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i7 = 20;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i8 = i7;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i8) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInAnonymously".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i8 = 21;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i9 = i8;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i9) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithCredential".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i9 = 22;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i10 = i9;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i10) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithCustomToken".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i10 = 23;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i11 = i10;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i11) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithEmailAndPassword".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i11 = 1;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i12 = i11;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i12) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithEmailLink".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i12 = 2;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i13 = i12;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i13) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithProvider".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i13 = 3;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i14 = i13;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i14) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signOut".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i14 = 4;
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i15 = i14;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i15) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.fetchSignInMethodsForEmail".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i15 = 5;
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i16 = i15;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i16) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.sendPasswordResetEmail".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i16 = 6;
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i17 = i16;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i17) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.sendSignInLinkToEmail".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i17 = 7;
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i18 = i17;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i18) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.setLanguageCode".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i18 = 8;
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i19 = i18;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i19) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.setSettings".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i19 = 9;
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i19;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i110) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.verifyPasswordResetCode".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i20 = 10;
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i20;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i110) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.verifyPhoneNumber".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i21 = 12;
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i21;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i110) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.revokeTokenWithAuthorizationCode".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i22 = 13;
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i22;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i110) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.revokeAccessToken".concat(strConcat), getCodec());
            if (firebaseAuthHostApi != null) {
                final int i23 = 14;
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i23;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i110) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.initializeRecaptchaConfig".concat(strConcat), getCodec());
            if (firebaseAuthHostApi == null) {
                basicMessageChannel24.setMessageHandler(null);
            } else {
                final int i24 = 15;
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: o01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i24;
                        FirebaseAuthHostApi firebaseAuthHostApi2 = firebaseAuthHostApi;
                        switch (i110) {
                            case 0:
                                FirebaseAuthHostApi.Companion.setUp$lambda$0$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthHostApi.Companion.setUp$lambda$10$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthHostApi.Companion.setUp$lambda$11$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthHostApi.Companion.setUp$lambda$12$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthHostApi.Companion.setUp$lambda$13$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthHostApi.Companion.setUp$lambda$14$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthHostApi.Companion.setUp$lambda$15$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthHostApi.Companion.setUp$lambda$16$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthHostApi.Companion.setUp$lambda$17$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthHostApi.Companion.setUp$lambda$18$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthHostApi.Companion.setUp$lambda$19$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthHostApi.Companion.setUp$lambda$1$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthHostApi.Companion.setUp$lambda$20$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 13:
                                FirebaseAuthHostApi.Companion.setUp$lambda$21$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 14:
                                FirebaseAuthHostApi.Companion.setUp$lambda$22$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 15:
                                FirebaseAuthHostApi.Companion.setUp$lambda$23$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 16:
                                FirebaseAuthHostApi.Companion.setUp$lambda$2$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 17:
                                FirebaseAuthHostApi.Companion.setUp$lambda$3$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 18:
                                FirebaseAuthHostApi.Companion.setUp$lambda$4$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 19:
                                FirebaseAuthHostApi.Companion.setUp$lambda$5$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 20:
                                FirebaseAuthHostApi.Companion.setUp$lambda$6$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 21:
                                FirebaseAuthHostApi.Companion.setUp$lambda$7$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            case 22:
                                FirebaseAuthHostApi.Companion.setUp$lambda$8$0(firebaseAuthHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthHostApi.Companion.setUp$lambda$9$0(firebaseAuthHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseAuthHostApi firebaseAuthHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, firebaseAuthHostApi, null, 4, null);
        }
    }
}
