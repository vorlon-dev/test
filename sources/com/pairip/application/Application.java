package com.pairip.application;

import android.content.Context;
import com.pairip.licensecheck.LicenseClient;
import com.zen.music.zenmusic.ZenApp;

/* JADX INFO: loaded from: classes.dex */
public class Application extends ZenApp {
    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        LicenseClient.checkLicense(context);
        super.attachBaseContext(context);
    }
}
