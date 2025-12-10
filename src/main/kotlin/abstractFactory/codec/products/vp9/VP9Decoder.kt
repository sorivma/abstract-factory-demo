package abstractFactory.codec.products.vp9

import abstractFactory.codec.products.Decoder
import abstractFactory.codec.products.util.EncodingUtils
import abstractFactory.codec.products.vp9.const.VP9

internal class VP9Decoder : Decoder {
    override fun decode(packet: ByteArray): ByteArray {
        EncodingUtils.assertPrefix(
            prefix = VP9.PREFIX,
            packet = packet,
            codec = VP9.CODEC
        )

        val body = packet.copyOfRange(VP9.PREFIX.size, packet.size)
        return body.map {
            ((it.toInt() - 1) and 0xFF).toByte()
        }.toByteArray()
    }
}