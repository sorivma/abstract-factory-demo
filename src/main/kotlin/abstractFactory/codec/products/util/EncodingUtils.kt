package abstractFactory.codec.products.util

object EncodingUtils {
    fun assertPrefix(
        prefix: ByteArray,
        packet: ByteArray,
        codec: String
    ) {
        require(
            packet.copyOfRange(0, prefix.size).contentEquals(prefix)
        ) {
            "Not $codec packet"
        }
    }
}