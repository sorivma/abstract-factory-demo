package codec.products

interface Decoder {
    fun decode(packet: ByteArray): ByteArray
}