package codec.products

interface Encoder {
    fun encode(frame: ByteArray): ByteArray
}