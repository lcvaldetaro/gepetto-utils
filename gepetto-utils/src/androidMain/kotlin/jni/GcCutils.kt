package jni



object GcCutils  {
    /**
     * Native function to check if the platform is running on a 64-bit architecture.
     *
     * @return 1 if the architecture is 64-bit, 0 otherwise
     */
    @JvmStatic private external fun nativeIs64Bits(): Int
    /**
     * Native function to check if the platform is running on an ARM processor architecture.
     *
     * @return 1 if the processor is ARM, 0 otherwise
     */
    @JvmStatic private external fun nativeIsArm(): Int

    private val libName = "gccutils"

    init {
        System.loadLibrary(libName)
    }

    /**
     * Checks if the platform is running on a 64-bit architecture.
     *
     * @return true if the architecture is 64-bit, false otherwise
     */
    fun is64Bits() = nativeIs64Bits() == 1

    /**
     * Checks if the platform is running on an ARM processor architecture.
     *
     * @return true if the processor is ARM, false otherwise
     */
    fun isArm() = nativeIsArm() == 1
}