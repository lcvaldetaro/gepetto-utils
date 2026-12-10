package jni

object GcCutils {
    /**
     * Checks whether the current system architecture is 64-bit.
     *
     * @return True if the system architecture is 64-bit, false otherwise.
     */
    fun is64Bits(): Boolean {
        return System.getProperty("os.arch").contains("64")
    }

    /**
     * Checks whether the current system architecture is ARM.
     *
     * @return True if the system architecture is ARM/aarch64, false otherwise.
     */
    fun isArm(): Boolean {
        val arch = System.getProperty("os.arch").lowercase()
        return arch.contains("arm") || arch.contains("aarch64")
    }
}
