package io.flutter.plugins.firebase.auth;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import p000.bb4;
import p000.n91;
import p000.p01;
import p000.v90;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface FirebaseAuthUserHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void delete(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void getIdToken(AuthPigeonFirebaseApp authPigeonFirebaseApp, boolean z, n91 n91Var);

    void linkWithCredential(AuthPigeonFirebaseApp authPigeonFirebaseApp, Map<String, ? extends Object> map, n91 n91Var);

    void linkWithProvider(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalSignInProvider internalSignInProvider, n91 n91Var);

    void reauthenticateWithCredential(AuthPigeonFirebaseApp authPigeonFirebaseApp, Map<String, ? extends Object> map, n91 n91Var);

    void reauthenticateWithProvider(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalSignInProvider internalSignInProvider, n91 n91Var);

    void reload(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var);

    void sendEmailVerification(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalActionCodeSettings internalActionCodeSettings, n91 n91Var);

    void unlink(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void updateEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void updatePassword(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var);

    void updatePhoneNumber(AuthPigeonFirebaseApp authPigeonFirebaseApp, Map<String, ? extends Object> map, n91 n91Var);

    void updateProfile(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalUserProfile internalUserProfile, n91 n91Var);

    void verifyBeforeUpdateEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, InternalActionCodeSettings internalActionCodeSettings, n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new v90(20));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseAuthPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseAuthPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebaseAuthUserHostApi firebaseAuthUserHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, firebaseAuthUserHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAuthUserHostApi.delete((AuthPigeonFirebaseApp) obj2, new p01(reply, 15));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.getIdToken((AuthPigeonFirebaseApp) obj2, ((Boolean) obj3).booleanValue(), new p01(reply, 18));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalIdTokenResult) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.updatePassword((AuthPigeonFirebaseApp) obj2, (String) obj3, new p01(reply, 14));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserDetails) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.updatePhoneNumber((AuthPigeonFirebaseApp) obj2, (Map) obj3, new p01(reply, 11));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserDetails) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.updateProfile((AuthPigeonFirebaseApp) obj2, (InternalUserProfile) obj3, new p01(reply, 12));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserDetails) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$13$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.verifyBeforeUpdateEmail((AuthPigeonFirebaseApp) obj2, (String) obj3, (InternalActionCodeSettings) list.get(2), new p01(reply, 16));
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
        public static final void setUp$lambda$2$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.linkWithCredential((AuthPigeonFirebaseApp) obj2, (Map) obj3, new p01(reply, 10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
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
        public static final void setUp$lambda$3$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.linkWithProvider((AuthPigeonFirebaseApp) obj2, (InternalSignInProvider) obj3, new p01(reply, 13));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$0$0(BasicMessageChannel.Reply reply, Result result) {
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
        public static final void setUp$lambda$4$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.reauthenticateWithCredential((AuthPigeonFirebaseApp) obj2, (Map) obj3, new p01(reply, 22));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserCredential) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.reauthenticateWithProvider((AuthPigeonFirebaseApp) obj2, (InternalSignInProvider) obj3, new p01(reply, 20));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$5$0$0(BasicMessageChannel.Reply reply, Result result) {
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
        public static final void setUp$lambda$6$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseAuthUserHostApi.reload((AuthPigeonFirebaseApp) obj2, new p01(reply, 21));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserDetails) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            firebaseAuthUserHostApi.sendEmailVerification((AuthPigeonFirebaseApp) obj2, (InternalActionCodeSettings) list.get(1), new p01(reply, 9));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$7$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.unlink((AuthPigeonFirebaseApp) obj2, (String) obj3, new p01(reply, 19));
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
        public static final void setUp$lambda$9$0(FirebaseAuthUserHostApi firebaseAuthUserHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseAuthUserHostApi.updateEmail((AuthPigeonFirebaseApp) obj2, (String) obj3, new p01(reply, 17));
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
                reply.reply(GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE.wrapResult((InternalUserDetails) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final FirebaseAuthUserHostApi firebaseAuthUserHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.delete".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i = 8;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i2) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.getIdToken".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i2 = 13;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i3) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.linkWithCredential".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i3 = 0;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i4) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.linkWithProvider".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i4 = 1;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i5) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.reauthenticateWithCredential".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i5 = 2;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i6) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.reauthenticateWithProvider".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i6 = 3;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i7 = i6;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i7) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.reload".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i7 = 4;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i8 = i7;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i8) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.sendEmailVerification".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i8 = 5;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i9 = i8;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i9) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.unlink".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i9 = 6;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i10 = i9;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i10) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.updateEmail".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i10 = 7;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i11 = i10;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i11) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.updatePassword".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i11 = 9;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i12 = i11;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i12) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.updatePhoneNumber".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i12 = 10;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i13 = i12;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i13) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.updateProfile".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi != null) {
                final int i13 = 11;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i14 = i13;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i14) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.verifyBeforeUpdateEmail".concat(strConcat), getCodec());
            if (firebaseAuthUserHostApi == null) {
                basicMessageChannel14.setMessageHandler(null);
            } else {
                final int i14 = 12;
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: t01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i15 = i14;
                        FirebaseAuthUserHostApi firebaseAuthUserHostApi2 = firebaseAuthUserHostApi;
                        switch (i15) {
                            case 0:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$2$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$3$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$4$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$5$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$6$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$7$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$8$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$9$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$0$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 9:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$10$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 10:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$11$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 11:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$12$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            case 12:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$13$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseAuthUserHostApi.Companion.setUp$lambda$1$0(firebaseAuthUserHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseAuthUserHostApi firebaseAuthUserHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, firebaseAuthUserHostApi, null, 4, null);
        }
    }
}
