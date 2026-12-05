package com.samsung.context.sdk.samsunganalytics;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public abstract class NativeHelper {
    static {
        System.loadLibrary("DiagMonKey");
    }

    public static native char[] getSALTKey();
}
