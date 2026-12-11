package io.flutter.plugins.firebase.crashlytics.generated;

import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import p000.bb4;
import p000.n91;
import p000.p01;
import p000.v90;
import p000.w52;
import p000.y01;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface FirebaseCrashlyticsHostApi {
    public static final Companion Companion = Companion.$$INSTANCE;

    void checkForUnsentReports(n91 n91Var);

    void crash(n91 n91Var);

    void deleteUnsentReports(n91 n91Var);

    void didCrashOnPreviousExecution(n91 n91Var);

    void log(String str, n91 n91Var);

    void recordError(RecordErrorRequest recordErrorRequest, n91 n91Var);

    void sendUnsentReports(n91 n91Var);

    void setCrashlyticsCollectionEnabled(boolean z, n91 n91Var);

    void setCustomKey(String str, String str2, n91 n91Var);

    void setUserIdentifier(String str, n91 n91Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final w52 codec$delegate = new bb4(new v90(22));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GeneratedAndroidFirebaseCrashlyticsPigeonCodec codec_delegate$lambda$0() {
            return new GeneratedAndroidFirebaseCrashlyticsPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, BinaryMessenger binaryMessenger, FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            companion.setUp(binaryMessenger, firebaseCrashlyticsHostApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$0$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseCrashlyticsHostApi.checkForUnsentReports(new y01(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$0$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult((Boolean) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$1$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseCrashlyticsHostApi.crash(new y01(reply, 3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$1$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseCrashlyticsHostApi.deleteUnsentReports(new y01(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$2$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseCrashlyticsHostApi.didCrashOnPreviousExecution(new p01(reply, 29));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult((Boolean) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseCrashlyticsHostApi.recordError((RecordErrorRequest) obj2, new y01(reply, 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$4$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseCrashlyticsHostApi.log((String) obj2, new p01(reply, 26));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$5$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            firebaseCrashlyticsHostApi.sendUnsentReports(new p01(reply, 28));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$6$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseCrashlyticsHostApi.setCrashlyticsCollectionEnabled(((Boolean) obj2).booleanValue(), new y01(reply, 5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$7$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                Object objM12282unboximpl = result.m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult((Boolean) objM12282unboximpl));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            Object obj2 = ((List) obj).get(0);
            obj2.getClass();
            firebaseCrashlyticsHostApi.setUserIdentifier((String) obj2, new p01(reply, 27));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$8$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$0(FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, Object obj, BasicMessageChannel.Reply reply) {
            reply.getClass();
            obj.getClass();
            List list = (List) obj;
            Object obj2 = list.get(0);
            obj2.getClass();
            Object obj3 = list.get(1);
            obj3.getClass();
            firebaseCrashlyticsHostApi.setCustomKey((String) obj2, (String) obj3, new y01(reply, 4));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$9$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(result.m12282unboximpl());
            if (thM12276exceptionOrNullimpl != null) {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapError(thM12276exceptionOrNullimpl));
            } else {
                reply.reply(GeneratedAndroidFirebaseCrashlyticsPigeonUtils.INSTANCE.wrapResult(null));
            }
            return Unit.INSTANCE;
        }

        public final MessageCodec<Object> getCodec() {
            return (MessageCodec) codec$delegate.getValue();
        }

        public final void setUp(BinaryMessenger binaryMessenger, final FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi, String str) {
            binaryMessenger.getClass();
            str.getClass();
            String strConcat = str.length() > 0 ? ".".concat(str) : "";
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.checkForUnsentReports".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i2) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.crash".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i2 = 1;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i3) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.deleteUnsentReports".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i3 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i4) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.didCrashOnPreviousExecution".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i4 = 3;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i5) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.recordError".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i5 = 4;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i6) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.log".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i6 = 5;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i7 = i6;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i7) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.sendUnsentReports".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i7 = 6;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i8 = i7;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i8) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.setCrashlyticsCollectionEnabled".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i8 = 7;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i9 = i8;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i9) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.setUserIdentifier".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi != null) {
                final int i9 = 8;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i10 = i9;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i10) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.firebase_crashlytics_platform_interface.FirebaseCrashlyticsHostApi.setCustomKey".concat(strConcat), getCodec());
            if (firebaseCrashlyticsHostApi == null) {
                basicMessageChannel10.setMessageHandler(null);
            } else {
                final int i10 = 9;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: x01
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i11 = i10;
                        FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi2 = firebaseCrashlyticsHostApi;
                        switch (i11) {
                            case 0:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$0$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 1:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$1$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 2:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$2$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 3:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$3$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 4:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$4$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 5:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$5$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 6:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$6$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 7:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$7$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            case 8:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$8$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                            default:
                                FirebaseCrashlyticsHostApi.Companion.setUp$lambda$9$0(firebaseCrashlyticsHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        public final void setUp(BinaryMessenger binaryMessenger, FirebaseCrashlyticsHostApi firebaseCrashlyticsHostApi) {
            binaryMessenger.getClass();
            setUp$default(this, binaryMessenger, firebaseCrashlyticsHostApi, null, 4, null);
        }
    }
}
