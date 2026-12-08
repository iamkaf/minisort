plugins {
    id("dev.kikugie.stonecutter")
    id("com.iamkaf.amber.loom-remap") apply false
    id("com.iamkaf.amber.loom") apply false
    id("com.iamkaf.multiloader.root")
}

stonecutter active "26.2".let { multiloaderStonecutter.active(it) }

multiloaderArtifacts {
    horizontalMerge {
        enabled.set(true)
        publish.set(true)
        versions.addAll("1.21.1", "1.21.11", "26.1.2", "26.2", "26.3")
        acknowledgeUnsafeVersion("1.21.1")
        acknowledgeUnsafeVersion("1.21.11")
    }
}
