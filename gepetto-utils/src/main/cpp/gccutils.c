#define PGMNAME "GCCUTILS.C"
#define LIBNAME "gccutils.so"

#include <stdio.h>
#include <stdlib.h>
#include <stdarg.h>
#include <fcntl.h>
#include <pthread.h>
#include <sys/stat.h>
#include <android/log.h>
#include <unistd.h>
#include <string.h>
#include <jni.h>

static JavaVM *g_VM;       // Global env ref (for callbacks)
static jclass jNativesCls; // Global Reference to the native Java class jni.Natives.java

void ii_printf(const char *fmt, ...) {
    static char var_buf1[16384];
    va_list marker;
    va_start (marker, fmt);
    memset(var_buf1, 0, sizeof(var_buf1));
    vsprintf(var_buf1, fmt, marker);
    __android_log_print(ANDROID_LOG_INFO, PGMNAME, LIBNAME "-%s", var_buf1);
}

jint JNI_OnLoad(JavaVM *vm, void *reserved) {
    ii_printf(LIBNAME " OnLoad");

    // save the VM
    g_VM = vm;

    return JNI_VERSION_1_4;
}

JNIEXPORT jint JNICALL Java_jni_GcCutils_nativeIs64Bits(JNIEnv *env, jclass class) {
    int result = 0;

    #ifdef BITS64
        result = 1;
    #endif
        
    return result;
}

JNIEXPORT jint JNICALL Java_jni_GcCutils_nativeIsArm(JNIEnv *env, jclass class) {
    int result = 0;

    #ifdef ARM
        result = 1;
    #endif

    return result;
}
