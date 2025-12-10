@DslMarker
annotation class PcDsl

data class Computer(
    val cpu: CPU,
    val ramGb: Int,
    val storage: List<Storage>,
    val gpu: GPU?,
    val os: OS
)

data class CPU(val brand: String, val model: String, val cores: Int)
data class GPU(val brand: String, val model: String, val vramGb: Int)

sealed class Storage {
    abstract val capacityGb: Int
    data class HDD(override val capacityGb: Int, val rpm: Int) : Storage()
    data class SSD(override val capacityGb: Int, val nvme: Boolean) : Storage()
}

enum class OS { WINDOWS, LINUX, MACOS }

@PcDsl
class CPUBuilder {
    var brand: String? = null
    var model: String? = null
    var cores: Int? = null
    fun build(): CPU {
        val b = brand ?: error("CPU.brand")
        val m = model ?: error("CPU.model")
        val c = cores ?: error("CPU.cores")
        require(c > 0)
        return CPU(b, m, c)
    }
}

@PcDsl
class GPUBuilder {
    var brand: String? = null
    var model: String? = null
    var vramGb: Int? = null
    fun build(): GPU {
        val b = brand ?: error("GPU.brand")
        val m = model ?: error("GPU.model")
        val v = vramGb ?: error("GPU.vramGb")
        require(v > 0)
        return GPU(b, m, v)
    }
}

@PcDsl
class StorageListBuilder {
    private val items = mutableListOf<Storage>()
    fun hdd(capacityGb: Int, rpm: Int = 7200) {
        require(capacityGb > 0 && rpm in 5400..10000)
        items += Storage.HDD(capacityGb, rpm)
    }
    fun ssd(capacityGb: Int, nvme: Boolean = true) {
        require(capacityGb > 0)
        items += Storage.SSD(capacityGb, nvme)
    }
    fun build(): List<Storage> = items.toList()
}

@PcDsl
class ComputerBuilder {
    private var cpu: CPU? = null
    private var gpu: GPU? = null
    private var ramGb: Int? = null
    private var os: OS? = null
    private val storage = StorageListBuilder()

    fun cpu(block: CPUBuilder.() -> Unit) { cpu = CPUBuilder().apply(block).build() }
    fun gpu(block: GPUBuilder.() -> Unit) { gpu = GPUBuilder().apply(block).build() }
    fun storage(block: StorageListBuilder.() -> Unit) { storage.apply(block) }
    fun ram(gb: Int) { require(gb in 4..1024); ramGb = gb }
    fun os(value: OS) { os = value }

    fun build(): Computer {
        val c = cpu ?: error("cpu{}")
        val r = ramGb ?: error("ram()")
        val o = os ?: error("os()")
        val drives = storage.build().also { require(it.isNotEmpty()) }
        return Computer(c, r, drives, gpu, o)
    }
}

fun computer(block: ComputerBuilder.() -> Unit): Computer =
    ComputerBuilder().apply(block).build()

fun main() {
    val pc = computer {
        cpu {
            brand = "AMD"
            model = "Ryzen 5 5600"
            cores = 6
        }
        gpu {
            brand = "NVIDIA"
            model = "RTX 4070 Super"
            vramGb = 8
        }
        ram(32)
        storage {
            ssd(1000, nvme = true)
            hdd(2000)
        }
        os(OS.WINDOWS)
    }
    println(pc)
}
